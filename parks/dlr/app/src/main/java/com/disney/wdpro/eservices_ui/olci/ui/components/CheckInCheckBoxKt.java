package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.gf;
import i1.jg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a[\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aU\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001d\u0010\u001c¨\u0006 ²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u001f\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0003\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0003\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"", "message", "", "isChecked", "Lkotlin/Function1;", "", "onCheck", "Lx3/h;", "surfaceHeight", "checkBoxSize", "Lx3/v;", "lineHeight", "Landroidx/compose/ui/e;", "modifier", "CheckInCheckBox-IW66GUw", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;FFJLandroidx/compose/ui/e;Ln1/m;II)V", "CheckInCheckBox", "Landroidx/compose/ui/graphics/i0;", "borderColor", "checkmarkColor", "backgroundColor", "size", "strokeWidth", "cornerRadius", "CustomCheckbox-gdAXFTI", "(ZJJJFFFLandroidx/compose/ui/e;Ln1/m;II)V", "CustomCheckbox", "CheckBoxPreview", "(Ln1/m;I)V", "CheckBoxLargeTextPreview", "checkboxBackgroundColor", "textColor", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInCheckBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInCheckBox.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInCheckBoxKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 15 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,215:1\n113#2:216\n113#2:217\n113#2:255\n113#2:256\n118#2:267\n113#2:268\n113#2:304\n113#2:348\n113#2:414\n113#2:452\n113#2:453\n113#2:460\n113#2:468\n113#2:506\n113#2:513\n87#3:218\n84#3,9:219\n94#3:266\n87#3:415\n84#3,9:416\n94#3:464\n87#3:469\n84#3,9:470\n94#3:517\n80#4,6:228\n87#4,3:243\n90#4,2:252\n94#4:265\n80#4,6:315\n87#4,3:330\n90#4,2:339\n94#4:357\n80#4,6:425\n87#4,3:440\n90#4,2:449\n94#4:463\n80#4,6:479\n87#4,3:494\n90#4,2:503\n94#4:516\n391#5,9:234\n400#5:254\n401#5,2:263\n391#5,9:321\n400#5:341\n401#5,2:355\n391#5,9:431\n400#5:451\n401#5,2:461\n391#5,9:485\n400#5:505\n401#5,2:514\n4360#6,6:246\n4360#6,6:333\n4360#6,6:443\n4360#6,6:497\n1282#7,6:257\n1282#7,6:269\n1282#7,6:275\n1282#7,6:281\n1282#7,6:292\n1282#7,6:298\n1282#7,6:342\n1282#7,6:349\n1282#7,6:454\n1282#7,6:507\n85#8:287\n85#8:288\n85#8:289\n85#8:290\n85#8:291\n85#8:411\n117#8,2:412\n85#8:465\n117#8,2:466\n99#9:305\n96#9,9:306\n106#9:358\n33#10:359\n53#11,3:360\n53#11,3:364\n60#11:368\n70#11:371\n53#11,3:373\n53#11,3:377\n60#11:381\n70#11:384\n53#11,3:386\n60#11:390\n70#11:393\n53#11,3:396\n53#11,3:400\n53#11,3:404\n53#11,3:408\n30#12:363\n30#12:376\n30#12:395\n30#12:399\n30#12:403\n30#12:407\n57#13:367\n61#13:370\n57#13:380\n61#13:383\n57#13:389\n61#13:392\n22#14:369\n22#14:382\n22#14:391\n22#14:394\n33#15:372\n33#15:385\n*S KotlinDebug\n*F\n+ 1 CheckInCheckBox.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInCheckBoxKt\n*L\n53#1:216\n54#1:217\n81#1:255\n83#1:256\n132#1:267\n133#1:268\n100#1:304\n112#1:348\n185#1:414\n186#1:452\n189#1:453\n193#1:460\n203#1:468\n204#1:506\n211#1:513\n79#1:218\n79#1:219,9\n79#1:266\n185#1:415\n185#1:416,9\n185#1:464\n203#1:469\n203#1:470,9\n203#1:517\n79#1:228,6\n79#1:243,3\n79#1:252,2\n79#1:265\n89#1:315,6\n89#1:330,3\n89#1:339,2\n89#1:357\n185#1:425,6\n185#1:440,3\n185#1:449,2\n185#1:463\n203#1:479,6\n203#1:494,3\n203#1:503,2\n203#1:516\n79#1:234,9\n79#1:254\n79#1:263,2\n89#1:321,9\n89#1:341\n89#1:355,2\n185#1:431,9\n185#1:451\n185#1:461,2\n203#1:485,9\n203#1:505\n203#1:514,2\n79#1:246,6\n89#1:333,6\n185#1:443,6\n203#1:497,6\n87#1:257,6\n136#1:269,6\n183#1:275,6\n201#1:281,6\n93#1:292,6\n96#1:298,6\n110#1:342,6\n118#1:349,6\n191#1:454,6\n209#1:507,6\n58#1:287\n62#1:288\n66#1:289\n70#1:290\n74#1:291\n183#1:411\n183#1:412,2\n201#1:465\n201#1:466,2\n89#1:305\n89#1:306,9\n89#1:358\n138#1:359\n138#1:360,3\n144#1:364,3\n145#1:368\n145#1:371\n145#1:373,3\n152#1:377,3\n153#1:381\n153#1:384\n153#1:386,3\n160#1:390\n161#1:393\n164#1:396,3\n165#1:400,3\n171#1:404,3\n172#1:408,3\n144#1:363\n152#1:376\n164#1:395\n165#1:399\n171#1:403\n172#1:407\n145#1:367\n145#1:370\n153#1:380\n153#1:383\n160#1:389\n161#1:392\n145#1:369\n153#1:382\n160#1:391\n161#1:394\n145#1:372\n153#1:385\n*E\n"})
public final class CheckInCheckBoxKt {
    public static final void CheckBoxLargeTextPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-761502709);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-761502709, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckBoxLargeTextPreview (CheckInCheckBox.kt:199)");
            }
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = n1.j4.i(Boolean.TRUE, (n1.i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final n1.b2 b2Var = (n1.b2) objN;
            ThemeKt.VistaTheme(v1.v.e(978768340, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCheckBoxKt.CheckBoxLargeTextPreview$lambda$3(b2Var, (n1.m) obj, ((Integer) obj2).intValue());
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCheckBoxKt.CheckBoxLargeTextPreview$lambda$4(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean CheckBoxLargeTextPreview$lambda$1(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void CheckBoxLargeTextPreview$lambda$2(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckBoxLargeTextPreview$lambda$3(final n1.b2 b2Var, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(978768340, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckBoxLargeTextPreview.<anonymous> (CheckInCheckBox.kt:202)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(aVar, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarP);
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
            float f = 16;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVar, 6);
            boolean zCheckBoxLargeTextPreview$lambda$1 = CheckBoxLargeTextPreview$lambda$1(b2Var);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d0
                    public final Object invoke(Object obj) {
                        return CheckInCheckBoxKt.CheckBoxLargeTextPreview$lambda$3$0$0$0(b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN);
            }
            m302CheckInCheckBoxIW66GUw("Prioritize having my room ready early\n over these room requests", zCheckBoxLargeTextPreview$lambda$1, (Function1) objN, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 0L, null, mVar, 384, 120);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVar, 6);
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
    public static final Unit CheckBoxLargeTextPreview$lambda$3$0$0$0(n1.b2 b2Var, boolean z) {
        CheckBoxLargeTextPreview$lambda$2(b2Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckBoxLargeTextPreview$lambda$4(int i, n1.m mVar, int i2) {
        CheckBoxLargeTextPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckBoxPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(765646373);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(765646373, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckBoxPreview (CheckInCheckBox.kt:181)");
            }
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final n1.b2 b2Var = (n1.b2) objN;
            ThemeKt.VistaTheme(v1.v.e(1699025468, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCheckBoxKt.CheckBoxPreview$lambda$3(b2Var, (n1.m) obj, ((Integer) obj2).intValue());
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.f0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCheckBoxKt.CheckBoxPreview$lambda$4(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean CheckBoxPreview$lambda$1(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void CheckBoxPreview$lambda$2(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckBoxPreview$lambda$3(final n1.b2 b2Var, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1699025468, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckBoxPreview.<anonymous> (CheckInCheckBox.kt:184)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(aVar, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarP);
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
            float f = 16;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVar, 6);
            float fH = x3.h.h(56);
            boolean zCheckBoxPreview$lambda$1 = CheckBoxPreview$lambda$1(b2Var);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.y
                    public final Object invoke(Object obj) {
                        return CheckInCheckBoxKt.CheckBoxPreview$lambda$3$0$0$0(b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN);
            }
            m302CheckInCheckBoxIW66GUw("Apply PIN to all Guests", zCheckBoxPreview$lambda$1, (Function1) objN, fH, ResortKeyFragment.ALPHA_INVISIBLE, 0L, null, mVar, 3462, 112);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVar, 6);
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
    public static final Unit CheckBoxPreview$lambda$3$0$0$0(n1.b2 b2Var, boolean z) {
        CheckBoxPreview$lambda$2(b2Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckBoxPreview$lambda$4(int i, n1.m mVar, int i2) {
        CheckBoxPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019d  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:105:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:106:0x01df  */
    /* JADX WARN: Code duplicated, block: B:109:0x022d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:113:0x023d  */
    /* JADX WARN: Code duplicated, block: B:116:0x025c  */
    /* JADX WARN: Code duplicated, block: B:118:0x026a  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:124:0x0307  */
    /* JADX WARN: Code duplicated, block: B:126:0x0311  */
    /* JADX WARN: Code duplicated, block: B:129:0x0320  */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:90:0x0116  */
    /* JADX WARN: Code duplicated, block: B:93:0x013a  */
    /* JADX WARN: Code duplicated, block: B:94:0x014a  */
    /* JADX WARN: Code duplicated, block: B:97:0x016b  */
    /* JADX WARN: Code duplicated, block: B:98:0x017b  */
    /* JADX INFO: renamed from: CheckInCheckBox-IW66GUw, reason: not valid java name */
    public static final void m302CheckInCheckBoxIW66GUw(@NotNull final String str, final boolean z, @NotNull final Function1<? super Boolean, Unit> function1, float f, float f2, long j, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        float f3;
        int i4;
        float fH;
        int i5;
        int i6;
        long j2;
        int i7;
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        boolean z2;
        n1.m mVar2;
        final float f4;
        final float f5;
        final long j3;
        final androidx.compose.ui.e eVar3;
        n1.w3 w3VarC;
        float fH2;
        long jI;
        androidx.compose.ui.e eVar4;
        long jA;
        long jA2;
        long jI2;
        long jI3;
        long jA3;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN;
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(function1, "onCheck");
        n1.m mVarA2 = mVar.A(-1876436006);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA2.P(function1) ? 256 : 128;
        }
        int i10 = i2 & 8;
        if (i10 == 0) {
            if ((i & 3072) == 0) {
                f3 = f;
                i3 |= mVarA2.u(f3) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    fH = f2;
                    if (mVarA2.u(fH)) {
                        i5 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        j2 = j;
                        if (mVarA2.x(j2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        if ((1572864 & i) == 0) {
                            eVar2 = eVar;
                            if (mVarA2.changed(eVar2)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                            i3 |= i9;
                        }
                        if ((i3 & 599187) != 599186) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (mVarA2.e(z2, i3 & 1)) {
                            if (i10 != 0) {
                                fH2 = x3.h.h(80);
                            } else {
                                fH2 = f3;
                            }
                            if (i4 != 0) {
                                fH = x3.h.h(20);
                            }
                            if (i6 != 0) {
                                jI = x3.w.i(25);
                            } else {
                                jI = j2;
                            }
                            if (i8 != 0) {
                                eVar4 = androidx.compose.ui.e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (n1.w.P()) {
                                n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                            }
                            if (z) {
                                mVarA2.s(631272582);
                                jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(631274448);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                            final n1.v4 v4VarB = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                            if (z) {
                                mVarA2.s(631279114);
                                jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(631281089);
                                jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                                mVarA2.q();
                            }
                            n1.v4 v4VarB2 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                            if (z) {
                                mVarA2.s(631285534);
                                jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(631287301);
                                mVarA2.q();
                                jI2 = androidx.compose.ui.graphics.i0.b.i();
                            }
                            final n1.v4 v4VarB3 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                            if (z) {
                                mVarA2.s(631290593);
                                jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(631292453);
                                mVarA2.q();
                                jI3 = androidx.compose.ui.graphics.i0.b.i();
                            }
                            final n1.v4 v4VarB4 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                            if (z) {
                                mVarA2.s(631295588);
                                jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(631297385);
                                jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                                mVarA2.q();
                            }
                            final n1.v4 v4VarB5 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                            n1.i0 i0VarF = mVarA2.f();
                            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, aVar);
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
                            long jCheckInCheckBox_IW66GUw$lambda$1 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB2);
                            androidx.compose.foundation.t tVarA = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB));
                            androidx.compose.ui.e eVarI = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                                    public final Object invoke(Object obj) {
                                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            androidx.compose.ui.e eVarA = androidx.compose.ui.focus.b.a(eVarI, (Function1) objN);
                            float f6 = fH2;
                            androidx.compose.ui.e eVar5 = eVar4;
                            final long j4 = jI;
                            final float f7 = fH;
                            gf.c(eVarA, gVarD, jCheckInCheckBox_IW66GUw$lambda$1, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                                public final Object invoke(Object obj, Object obj2) {
                                    return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f7, j4, v4VarB, v4VarB4, v4VarB3, v4VarB5, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            }, mVarA2, 54), mVarA2, 12582912, 56);
                            mVar2 = mVarA2;
                            mVar2.i();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            j3 = j4;
                            eVar3 = eVar5;
                            f5 = f7;
                            f4 = f6;
                        } else {
                            mVar2 = mVarA2;
                            mVar2.n();
                            f4 = f3;
                            f5 = fH;
                            j3 = j2;
                            eVar3 = eVar2;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                                public final Object invoke(Object obj, Object obj2) {
                                    return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 1572864;
                    eVar2 = eVar;
                    if ((i3 & 599187) != 599186) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (mVarA2.e(z2, i3 & 1)) {
                        if (i10 != 0) {
                            fH2 = x3.h.h(80);
                        } else {
                            fH2 = f3;
                        }
                        if (i4 != 0) {
                            fH = x3.h.h(20);
                        }
                        if (i6 != 0) {
                            jI = x3.w.i(25);
                        } else {
                            jI = j2;
                        }
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                        }
                        if (z) {
                            mVarA2.s(631272582);
                            jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631274448);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                        final n1.v4 v4VarB6 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631279114);
                            jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631281089);
                            jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                            mVarA2.q();
                        }
                        n1.v4 v4VarB7 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631285534);
                            jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631287301);
                            mVarA2.q();
                            jI2 = androidx.compose.ui.graphics.i0.b.i();
                        }
                        final n1.v4 v4VarB8 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631290593);
                            jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631292453);
                            mVarA2.q();
                            jI3 = androidx.compose.ui.graphics.i0.b.i();
                        }
                        final n1.v4 v4VarB9 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631295588);
                            jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631297385);
                            jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                            mVarA2.q();
                        }
                        final n1.v4 v4VarB10 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                        x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF2 = mVarA2.f();
                        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, aVar3);
                        z2.g.a aVar4 = z2.g.k0;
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
                        long jCheckInCheckBox_IW66GUw$lambda$2 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB7);
                        androidx.compose.foundation.t tVarA2 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB6));
                        androidx.compose.ui.e eVarI2 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                                public final Object invoke(Object obj) {
                                    return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        androidx.compose.ui.e eVarA2 = androidx.compose.ui.focus.b.a(eVarI2, (Function1) objN);
                        float f8 = fH2;
                        androidx.compose.ui.e eVar6 = eVar4;
                        final long j5 = jI;
                        final float f9 = fH;
                        gf.c(eVarA2, gVarD2, jCheckInCheckBox_IW66GUw$lambda$2, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA2, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f9, j5, v4VarB6, v4VarB9, v4VarB8, v4VarB10, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, 12582912, 56);
                        mVar2 = mVarA2;
                        mVar2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        j3 = j5;
                        eVar3 = eVar6;
                        f5 = f9;
                        f4 = f8;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.n();
                        f4 = f3;
                        f5 = fH;
                        j3 = j2;
                        eVar3 = eVar2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                j2 = j;
                i8 = i2 & 64;
                if (i8 != 0) {
                    if ((1572864 & i) == 0) {
                        eVar2 = eVar;
                        if (mVarA2.changed(eVar2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 599187) != 599186) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (mVarA2.e(z2, i3 & 1)) {
                        if (i10 != 0) {
                            fH2 = x3.h.h(80);
                        } else {
                            fH2 = f3;
                        }
                        if (i4 != 0) {
                            fH = x3.h.h(20);
                        }
                        if (i6 != 0) {
                            jI = x3.w.i(25);
                        } else {
                            jI = j2;
                        }
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                        }
                        if (z) {
                            mVarA2.s(631272582);
                            jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631274448);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                        final n1.v4 v4VarB11 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631279114);
                            jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631281089);
                            jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                            mVarA2.q();
                        }
                        n1.v4 v4VarB12 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631285534);
                            jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631287301);
                            mVarA2.q();
                            jI2 = androidx.compose.ui.graphics.i0.b.i();
                        }
                        final n1.v4 v4VarB13 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631290593);
                            jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631292453);
                            mVarA2.q();
                            jI3 = androidx.compose.ui.graphics.i0.b.i();
                        }
                        final n1.v4 v4VarB14 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631295588);
                            jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631297385);
                            jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                            mVarA2.q();
                        }
                        final n1.v4 v4VarB15 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
                        x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF3 = mVarA2.f();
                        androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, aVar5);
                        z2.g.a aVar6 = z2.g.k0;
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
                        long jCheckInCheckBox_IW66GUw$lambda$3 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB12);
                        androidx.compose.foundation.t tVarA3 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB11));
                        androidx.compose.ui.e eVarI3 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                                public final Object invoke(Object obj) {
                                    return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        androidx.compose.ui.e eVarA3 = androidx.compose.ui.focus.b.a(eVarI3, (Function1) objN);
                        float f10 = fH2;
                        androidx.compose.ui.e eVar7 = eVar4;
                        final long j6 = jI;
                        final float f11 = fH;
                        gf.c(eVarA3, gVarD3, jCheckInCheckBox_IW66GUw$lambda$3, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA3, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f11, j6, v4VarB11, v4VarB14, v4VarB13, v4VarB15, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, 12582912, 56);
                        mVar2 = mVarA2;
                        mVar2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        j3 = j6;
                        eVar3 = eVar7;
                        f5 = f11;
                        f4 = f10;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.n();
                        f4 = f3;
                        f5 = fH;
                        j3 = j2;
                        eVar3 = eVar2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 1572864;
                eVar2 = eVar;
                if ((i3 & 599187) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (mVarA2.e(z2, i3 & 1)) {
                    if (i10 != 0) {
                        fH2 = x3.h.h(80);
                    } else {
                        fH2 = f3;
                    }
                    if (i4 != 0) {
                        fH = x3.h.h(20);
                    }
                    if (i6 != 0) {
                        jI = x3.w.i(25);
                    } else {
                        jI = j2;
                    }
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                    }
                    if (z) {
                        mVarA2.s(631272582);
                        jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631274448);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB16 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631279114);
                        jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631281089);
                        jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB17 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631285534);
                        jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631287301);
                        mVarA2.q();
                        jI2 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB18 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631290593);
                        jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631292453);
                        mVarA2.q();
                        jI3 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB19 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631295588);
                        jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631297385);
                        jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB110 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
                    x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF4 = mVarA2.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, aVar7);
                    z2.g.a aVar8 = z2.g.k0;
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
                    long jCheckInCheckBox_IW66GUw$lambda$4 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB17);
                    androidx.compose.foundation.t tVarA4 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB16));
                    androidx.compose.ui.e eVarI4 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                            public final Object invoke(Object obj) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarA4 = androidx.compose.ui.focus.b.a(eVarI4, (Function1) objN);
                    float f12 = fH2;
                    androidx.compose.ui.e eVar8 = eVar4;
                    final long j7 = jI;
                    final float f13 = fH;
                    gf.c(eVarA4, gVarD4, jCheckInCheckBox_IW66GUw$lambda$4, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA4, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f13, j7, v4VarB16, v4VarB19, v4VarB18, v4VarB110, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 56);
                    mVar2 = mVarA2;
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    j3 = j7;
                    eVar3 = eVar8;
                    f5 = f13;
                    f4 = f12;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    f4 = f3;
                    f5 = fH;
                    j3 = j2;
                    eVar3 = eVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            fH = f2;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    j2 = j;
                    if (mVarA2.x(j2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    if ((1572864 & i) == 0) {
                        eVar2 = eVar;
                        if (mVarA2.changed(eVar2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 599187) != 599186) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (mVarA2.e(z2, i3 & 1)) {
                        if (i10 != 0) {
                            fH2 = x3.h.h(80);
                        } else {
                            fH2 = f3;
                        }
                        if (i4 != 0) {
                            fH = x3.h.h(20);
                        }
                        if (i6 != 0) {
                            jI = x3.w.i(25);
                        } else {
                            jI = j2;
                        }
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                        }
                        if (z) {
                            mVarA2.s(631272582);
                            jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631274448);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                        final n1.v4 v4VarB111 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631279114);
                            jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631281089);
                            jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                            mVarA2.q();
                        }
                        n1.v4 v4VarB112 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631285534);
                            jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631287301);
                            mVarA2.q();
                            jI2 = androidx.compose.ui.graphics.i0.b.i();
                        }
                        final n1.v4 v4VarB113 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631290593);
                            jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631292453);
                            mVarA2.q();
                            jI3 = androidx.compose.ui.graphics.i0.b.i();
                        }
                        final n1.v4 v4VarB114 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631295588);
                            jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631297385);
                            jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                            mVarA2.q();
                        }
                        final n1.v4 v4VarB115 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        androidx.compose.ui.e.a aVar9 = androidx.compose.ui.e.a;
                        x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF5 = mVarA2.f();
                        androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, aVar9);
                        z2.g.a aVar10 = z2.g.k0;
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
                        long jCheckInCheckBox_IW66GUw$lambda$5 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB112);
                        androidx.compose.foundation.t tVarA5 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB111));
                        androidx.compose.ui.e eVarI5 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                                public final Object invoke(Object obj) {
                                    return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        androidx.compose.ui.e eVarA5 = androidx.compose.ui.focus.b.a(eVarI5, (Function1) objN);
                        float f14 = fH2;
                        androidx.compose.ui.e eVar9 = eVar4;
                        final long j8 = jI;
                        final float f15 = fH;
                        gf.c(eVarA5, gVarD5, jCheckInCheckBox_IW66GUw$lambda$5, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA5, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f15, j8, v4VarB111, v4VarB114, v4VarB113, v4VarB115, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, 12582912, 56);
                        mVar2 = mVarA2;
                        mVar2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        j3 = j8;
                        eVar3 = eVar9;
                        f5 = f15;
                        f4 = f14;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.n();
                        f4 = f3;
                        f5 = fH;
                        j3 = j2;
                        eVar3 = eVar2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 1572864;
                eVar2 = eVar;
                if ((i3 & 599187) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (mVarA2.e(z2, i3 & 1)) {
                    if (i10 != 0) {
                        fH2 = x3.h.h(80);
                    } else {
                        fH2 = f3;
                    }
                    if (i4 != 0) {
                        fH = x3.h.h(20);
                    }
                    if (i6 != 0) {
                        jI = x3.w.i(25);
                    } else {
                        jI = j2;
                    }
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                    }
                    if (z) {
                        mVarA2.s(631272582);
                        jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631274448);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB116 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631279114);
                        jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631281089);
                        jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB117 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631285534);
                        jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631287301);
                        mVarA2.q();
                        jI2 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB118 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631290593);
                        jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631292453);
                        mVarA2.q();
                        jI3 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB119 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631295588);
                        jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631297385);
                        jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB1110 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    androidx.compose.ui.e.a aVar11 = androidx.compose.ui.e.a;
                    x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF6 = mVarA2.f();
                    androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, aVar11);
                    z2.g.a aVar12 = z2.g.k0;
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
                    long jCheckInCheckBox_IW66GUw$lambda$6 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB117);
                    androidx.compose.foundation.t tVarA6 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB116));
                    androidx.compose.ui.e eVarI6 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                            public final Object invoke(Object obj) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarA6 = androidx.compose.ui.focus.b.a(eVarI6, (Function1) objN);
                    float f16 = fH2;
                    androidx.compose.ui.e eVar10 = eVar4;
                    final long j9 = jI;
                    final float f17 = fH;
                    gf.c(eVarA6, gVarD6, jCheckInCheckBox_IW66GUw$lambda$6, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA6, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f17, j9, v4VarB116, v4VarB119, v4VarB118, v4VarB1110, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 56);
                    mVar2 = mVarA2;
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    j3 = j9;
                    eVar3 = eVar10;
                    f5 = f17;
                    f4 = f16;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    f4 = f3;
                    f5 = fH;
                    j3 = j2;
                    eVar3 = eVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            j2 = j;
            i8 = i2 & 64;
            if (i8 != 0) {
                if ((1572864 & i) == 0) {
                    eVar2 = eVar;
                    if (mVarA2.changed(eVar2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i3 & 599187) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (mVarA2.e(z2, i3 & 1)) {
                    if (i10 != 0) {
                        fH2 = x3.h.h(80);
                    } else {
                        fH2 = f3;
                    }
                    if (i4 != 0) {
                        fH = x3.h.h(20);
                    }
                    if (i6 != 0) {
                        jI = x3.w.i(25);
                    } else {
                        jI = j2;
                    }
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                    }
                    if (z) {
                        mVarA2.s(631272582);
                        jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631274448);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB1111 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631279114);
                        jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631281089);
                        jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB1112 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631285534);
                        jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631287301);
                        mVarA2.q();
                        jI2 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB1113 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631290593);
                        jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631292453);
                        mVarA2.q();
                        jI3 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB1114 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631295588);
                        jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631297385);
                        jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB1115 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    androidx.compose.ui.e.a aVar13 = androidx.compose.ui.e.a;
                    x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF7 = mVarA2.f();
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, aVar13);
                    z2.g.a aVar14 = z2.g.k0;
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
                    long jCheckInCheckBox_IW66GUw$lambda$7 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB1112);
                    androidx.compose.foundation.t tVarA7 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB1111));
                    androidx.compose.ui.e eVarI7 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                            public final Object invoke(Object obj) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarA7 = androidx.compose.ui.focus.b.a(eVarI7, (Function1) objN);
                    float f18 = fH2;
                    androidx.compose.ui.e eVar11 = eVar4;
                    final long j10 = jI;
                    final float f19 = fH;
                    gf.c(eVarA7, gVarD7, jCheckInCheckBox_IW66GUw$lambda$7, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA7, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f19, j10, v4VarB1111, v4VarB1114, v4VarB1113, v4VarB1115, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 56);
                    mVar2 = mVarA2;
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    j3 = j10;
                    eVar3 = eVar11;
                    f5 = f19;
                    f4 = f18;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    f4 = f3;
                    f5 = fH;
                    j3 = j2;
                    eVar3 = eVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            eVar2 = eVar;
            if ((i3 & 599187) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA2.e(z2, i3 & 1)) {
                if (i10 != 0) {
                    fH2 = x3.h.h(80);
                } else {
                    fH2 = f3;
                }
                if (i4 != 0) {
                    fH = x3.h.h(20);
                }
                if (i6 != 0) {
                    jI = x3.w.i(25);
                } else {
                    jI = j2;
                }
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                }
                if (z) {
                    mVarA2.s(631272582);
                    jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631274448);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                }
                final n1.v4 v4VarB1116 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631279114);
                    jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631281089);
                    jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                    mVarA2.q();
                }
                n1.v4 v4VarB1117 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631285534);
                    jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631287301);
                    mVarA2.q();
                    jI2 = androidx.compose.ui.graphics.i0.b.i();
                }
                final n1.v4 v4VarB1118 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631290593);
                    jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631292453);
                    mVarA2.q();
                    jI3 = androidx.compose.ui.graphics.i0.b.i();
                }
                final n1.v4 v4VarB1119 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631295588);
                    jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631297385);
                    jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                    mVarA2.q();
                }
                final n1.v4 v4VarB11110 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                androidx.compose.ui.e.a aVar15 = androidx.compose.ui.e.a;
                x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF8 = mVarA2.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, aVar15);
                z2.g.a aVar16 = z2.g.k0;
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
                long jCheckInCheckBox_IW66GUw$lambda$8 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB1117);
                androidx.compose.foundation.t tVarA8 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB1116));
                androidx.compose.ui.e eVarI8 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                        public final Object invoke(Object obj) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarA8 = androidx.compose.ui.focus.b.a(eVarI8, (Function1) objN);
                float f110 = fH2;
                androidx.compose.ui.e eVar12 = eVar4;
                final long j11 = jI;
                final float f111 = fH;
                gf.c(eVarA8, gVarD8, jCheckInCheckBox_IW66GUw$lambda$8, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA8, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f111, j11, v4VarB1116, v4VarB1119, v4VarB1118, v4VarB11110, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 12582912, 56);
                mVar2 = mVarA2;
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                j3 = j11;
                eVar3 = eVar12;
                f5 = f111;
                f4 = f110;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                f4 = f3;
                f5 = fH;
                j3 = j2;
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        f3 = f;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                fH = f2;
                if (mVarA2.u(fH)) {
                    i5 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    j2 = j;
                    if (mVarA2.x(j2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    if ((1572864 & i) == 0) {
                        eVar2 = eVar;
                        if (mVarA2.changed(eVar2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 599187) != 599186) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (mVarA2.e(z2, i3 & 1)) {
                        if (i10 != 0) {
                            fH2 = x3.h.h(80);
                        } else {
                            fH2 = f3;
                        }
                        if (i4 != 0) {
                            fH = x3.h.h(20);
                        }
                        if (i6 != 0) {
                            jI = x3.w.i(25);
                        } else {
                            jI = j2;
                        }
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                        }
                        if (z) {
                            mVarA2.s(631272582);
                            jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631274448);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                        final n1.v4 v4VarB11111 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631279114);
                            jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631281089);
                            jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                            mVarA2.q();
                        }
                        n1.v4 v4VarB11112 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631285534);
                            jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631287301);
                            mVarA2.q();
                            jI2 = androidx.compose.ui.graphics.i0.b.i();
                        }
                        final n1.v4 v4VarB11113 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631290593);
                            jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631292453);
                            mVarA2.q();
                            jI3 = androidx.compose.ui.graphics.i0.b.i();
                        }
                        final n1.v4 v4VarB11114 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (z) {
                            mVarA2.s(631295588);
                            jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(631297385);
                            jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                            mVarA2.q();
                        }
                        final n1.v4 v4VarB11115 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        androidx.compose.ui.e.a aVar17 = androidx.compose.ui.e.a;
                        x2.d0 d0VarA9 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF9 = mVarA2.f();
                        androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA2, aVar17);
                        z2.g.a aVar18 = z2.g.k0;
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
                        long jCheckInCheckBox_IW66GUw$lambda$9 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB11112);
                        androidx.compose.foundation.t tVarA9 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB11111));
                        androidx.compose.ui.e eVarI9 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                                public final Object invoke(Object obj) {
                                    return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        androidx.compose.ui.e eVarA9 = androidx.compose.ui.focus.b.a(eVarI9, (Function1) objN);
                        float f112 = fH2;
                        androidx.compose.ui.e eVar13 = eVar4;
                        final long j12 = jI;
                        final float f113 = fH;
                        gf.c(eVarA9, gVarD9, jCheckInCheckBox_IW66GUw$lambda$9, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA9, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f113, j12, v4VarB11111, v4VarB11114, v4VarB11113, v4VarB11115, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, 12582912, 56);
                        mVar2 = mVarA2;
                        mVar2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        j3 = j12;
                        eVar3 = eVar13;
                        f5 = f113;
                        f4 = f112;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.n();
                        f4 = f3;
                        f5 = fH;
                        j3 = j2;
                        eVar3 = eVar2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 1572864;
                eVar2 = eVar;
                if ((i3 & 599187) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (mVarA2.e(z2, i3 & 1)) {
                    if (i10 != 0) {
                        fH2 = x3.h.h(80);
                    } else {
                        fH2 = f3;
                    }
                    if (i4 != 0) {
                        fH = x3.h.h(20);
                    }
                    if (i6 != 0) {
                        jI = x3.w.i(25);
                    } else {
                        jI = j2;
                    }
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                    }
                    if (z) {
                        mVarA2.s(631272582);
                        jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631274448);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB11116 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631279114);
                        jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631281089);
                        jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB11117 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631285534);
                        jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631287301);
                        mVarA2.q();
                        jI2 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB11118 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631290593);
                        jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631292453);
                        mVarA2.q();
                        jI3 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB11119 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631295588);
                        jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631297385);
                        jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB111110 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    androidx.compose.ui.e.a aVar19 = androidx.compose.ui.e.a;
                    x2.d0 d0VarA10 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF10 = mVarA2.f();
                    androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA2, aVar19);
                    z2.g.a aVar110 = z2.g.k0;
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
                    long jCheckInCheckBox_IW66GUw$lambda$10 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB11117);
                    androidx.compose.foundation.t tVarA10 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB11116));
                    androidx.compose.ui.e eVarI10 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                            public final Object invoke(Object obj) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarA10 = androidx.compose.ui.focus.b.a(eVarI10, (Function1) objN);
                    float f114 = fH2;
                    androidx.compose.ui.e eVar14 = eVar4;
                    final long j13 = jI;
                    final float f115 = fH;
                    gf.c(eVarA10, gVarD10, jCheckInCheckBox_IW66GUw$lambda$10, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA10, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f115, j13, v4VarB11116, v4VarB11119, v4VarB11118, v4VarB111110, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 56);
                    mVar2 = mVarA2;
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    j3 = j13;
                    eVar3 = eVar14;
                    f5 = f115;
                    f4 = f114;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    f4 = f3;
                    f5 = fH;
                    j3 = j2;
                    eVar3 = eVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            j2 = j;
            i8 = i2 & 64;
            if (i8 != 0) {
                if ((1572864 & i) == 0) {
                    eVar2 = eVar;
                    if (mVarA2.changed(eVar2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i3 & 599187) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (mVarA2.e(z2, i3 & 1)) {
                    if (i10 != 0) {
                        fH2 = x3.h.h(80);
                    } else {
                        fH2 = f3;
                    }
                    if (i4 != 0) {
                        fH = x3.h.h(20);
                    }
                    if (i6 != 0) {
                        jI = x3.w.i(25);
                    } else {
                        jI = j2;
                    }
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                    }
                    if (z) {
                        mVarA2.s(631272582);
                        jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631274448);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB111111 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631279114);
                        jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631281089);
                        jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB111112 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631285534);
                        jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631287301);
                        mVarA2.q();
                        jI2 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB111113 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631290593);
                        jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631292453);
                        mVarA2.q();
                        jI3 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB111114 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631295588);
                        jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631297385);
                        jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB111115 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    androidx.compose.ui.e.a aVar111 = androidx.compose.ui.e.a;
                    x2.d0 d0VarA11 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF11 = mVarA2.f();
                    androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA2, aVar111);
                    z2.g.a aVar112 = z2.g.k0;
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
                    long jCheckInCheckBox_IW66GUw$lambda$11 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB111112);
                    androidx.compose.foundation.t tVarA11 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB111111));
                    androidx.compose.ui.e eVarI11 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                            public final Object invoke(Object obj) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarA11 = androidx.compose.ui.focus.b.a(eVarI11, (Function1) objN);
                    float f116 = fH2;
                    androidx.compose.ui.e eVar15 = eVar4;
                    final long j14 = jI;
                    final float f117 = fH;
                    gf.c(eVarA11, gVarD11, jCheckInCheckBox_IW66GUw$lambda$11, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA11, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f117, j14, v4VarB111111, v4VarB111114, v4VarB111113, v4VarB111115, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 56);
                    mVar2 = mVarA2;
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    j3 = j14;
                    eVar3 = eVar15;
                    f5 = f117;
                    f4 = f116;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    f4 = f3;
                    f5 = fH;
                    j3 = j2;
                    eVar3 = eVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            eVar2 = eVar;
            if ((i3 & 599187) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA2.e(z2, i3 & 1)) {
                if (i10 != 0) {
                    fH2 = x3.h.h(80);
                } else {
                    fH2 = f3;
                }
                if (i4 != 0) {
                    fH = x3.h.h(20);
                }
                if (i6 != 0) {
                    jI = x3.w.i(25);
                } else {
                    jI = j2;
                }
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                }
                if (z) {
                    mVarA2.s(631272582);
                    jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631274448);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                }
                final n1.v4 v4VarB111116 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631279114);
                    jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631281089);
                    jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                    mVarA2.q();
                }
                n1.v4 v4VarB111117 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631285534);
                    jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631287301);
                    mVarA2.q();
                    jI2 = androidx.compose.ui.graphics.i0.b.i();
                }
                final n1.v4 v4VarB111118 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631290593);
                    jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631292453);
                    mVarA2.q();
                    jI3 = androidx.compose.ui.graphics.i0.b.i();
                }
                final n1.v4 v4VarB111119 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631295588);
                    jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631297385);
                    jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                    mVarA2.q();
                }
                final n1.v4 v4VarB1111110 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                androidx.compose.ui.e.a aVar113 = androidx.compose.ui.e.a;
                x2.d0 d0VarA12 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF12 = mVarA2.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA2, aVar113);
                z2.g.a aVar114 = z2.g.k0;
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
                long jCheckInCheckBox_IW66GUw$lambda$12 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB111117);
                androidx.compose.foundation.t tVarA12 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB111116));
                androidx.compose.ui.e eVarI12 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                        public final Object invoke(Object obj) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarA12 = androidx.compose.ui.focus.b.a(eVarI12, (Function1) objN);
                float f118 = fH2;
                androidx.compose.ui.e eVar16 = eVar4;
                final long j15 = jI;
                final float f119 = fH;
                gf.c(eVarA12, gVarD12, jCheckInCheckBox_IW66GUw$lambda$12, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA12, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f119, j15, v4VarB111116, v4VarB111119, v4VarB111118, v4VarB1111110, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 12582912, 56);
                mVar2 = mVarA2;
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                j3 = j15;
                eVar3 = eVar16;
                f5 = f119;
                f4 = f118;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                f4 = f3;
                f5 = fH;
                j3 = j2;
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        fH = f2;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                j2 = j;
                if (mVarA2.x(j2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                if ((1572864 & i) == 0) {
                    eVar2 = eVar;
                    if (mVarA2.changed(eVar2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i3 & 599187) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (mVarA2.e(z2, i3 & 1)) {
                    if (i10 != 0) {
                        fH2 = x3.h.h(80);
                    } else {
                        fH2 = f3;
                    }
                    if (i4 != 0) {
                        fH = x3.h.h(20);
                    }
                    if (i6 != 0) {
                        jI = x3.w.i(25);
                    } else {
                        jI = j2;
                    }
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                    }
                    if (z) {
                        mVarA2.s(631272582);
                        jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631274448);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB1111111 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631279114);
                        jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631281089);
                        jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB1111112 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631285534);
                        jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631287301);
                        mVarA2.q();
                        jI2 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB1111113 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631290593);
                        jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631292453);
                        mVarA2.q();
                        jI3 = androidx.compose.ui.graphics.i0.b.i();
                    }
                    final n1.v4 v4VarB1111114 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (z) {
                        mVarA2.s(631295588);
                        jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(631297385);
                        jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                        mVarA2.q();
                    }
                    final n1.v4 v4VarB1111115 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    androidx.compose.ui.e.a aVar115 = androidx.compose.ui.e.a;
                    x2.d0 d0VarA13 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF13 = mVarA2.f();
                    androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA2, aVar115);
                    z2.g.a aVar116 = z2.g.k0;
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
                    long jCheckInCheckBox_IW66GUw$lambda$13 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB1111112);
                    androidx.compose.foundation.t tVarA13 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB1111111));
                    androidx.compose.ui.e eVarI13 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                            public final Object invoke(Object obj) {
                                return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarA13 = androidx.compose.ui.focus.b.a(eVarI13, (Function1) objN);
                    float f1110 = fH2;
                    androidx.compose.ui.e eVar17 = eVar4;
                    final long j16 = jI;
                    final float f1111 = fH;
                    gf.c(eVarA13, gVarD13, jCheckInCheckBox_IW66GUw$lambda$13, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA13, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f1111, j16, v4VarB1111111, v4VarB1111114, v4VarB1111113, v4VarB1111115, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 56);
                    mVar2 = mVarA2;
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    j3 = j16;
                    eVar3 = eVar17;
                    f5 = f1111;
                    f4 = f1110;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    f4 = f3;
                    f5 = fH;
                    j3 = j2;
                    eVar3 = eVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            eVar2 = eVar;
            if ((i3 & 599187) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA2.e(z2, i3 & 1)) {
                if (i10 != 0) {
                    fH2 = x3.h.h(80);
                } else {
                    fH2 = f3;
                }
                if (i4 != 0) {
                    fH = x3.h.h(20);
                }
                if (i6 != 0) {
                    jI = x3.w.i(25);
                } else {
                    jI = j2;
                }
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                }
                if (z) {
                    mVarA2.s(631272582);
                    jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631274448);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                }
                final n1.v4 v4VarB1111116 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631279114);
                    jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631281089);
                    jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                    mVarA2.q();
                }
                n1.v4 v4VarB1111117 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631285534);
                    jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631287301);
                    mVarA2.q();
                    jI2 = androidx.compose.ui.graphics.i0.b.i();
                }
                final n1.v4 v4VarB1111118 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631290593);
                    jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631292453);
                    mVarA2.q();
                    jI3 = androidx.compose.ui.graphics.i0.b.i();
                }
                final n1.v4 v4VarB1111119 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631295588);
                    jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631297385);
                    jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                    mVarA2.q();
                }
                final n1.v4 v4VarB11111110 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                androidx.compose.ui.e.a aVar117 = androidx.compose.ui.e.a;
                x2.d0 d0VarA14 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF14 = mVarA2.f();
                androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA2, aVar117);
                z2.g.a aVar118 = z2.g.k0;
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
                long jCheckInCheckBox_IW66GUw$lambda$14 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB1111117);
                androidx.compose.foundation.t tVarA14 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB1111116));
                androidx.compose.ui.e eVarI14 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                        public final Object invoke(Object obj) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarA14 = androidx.compose.ui.focus.b.a(eVarI14, (Function1) objN);
                float f1112 = fH2;
                androidx.compose.ui.e eVar18 = eVar4;
                final long j17 = jI;
                final float f1113 = fH;
                gf.c(eVarA14, gVarD14, jCheckInCheckBox_IW66GUw$lambda$14, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA14, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f1113, j17, v4VarB1111116, v4VarB1111119, v4VarB1111118, v4VarB11111110, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 12582912, 56);
                mVar2 = mVarA2;
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                j3 = j17;
                eVar3 = eVar18;
                f5 = f1113;
                f4 = f1112;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                f4 = f3;
                f5 = fH;
                j3 = j2;
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        j2 = j;
        i8 = i2 & 64;
        if (i8 != 0) {
            if ((1572864 & i) == 0) {
                eVar2 = eVar;
                if (mVarA2.changed(eVar2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            if ((i3 & 599187) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA2.e(z2, i3 & 1)) {
                if (i10 != 0) {
                    fH2 = x3.h.h(80);
                } else {
                    fH2 = f3;
                }
                if (i4 != 0) {
                    fH = x3.h.h(20);
                }
                if (i6 != 0) {
                    jI = x3.w.i(25);
                } else {
                    jI = j2;
                }
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
                }
                if (z) {
                    mVarA2.s(631272582);
                    jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631274448);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                }
                final n1.v4 v4VarB11111111 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631279114);
                    jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631281089);
                    jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                    mVarA2.q();
                }
                n1.v4 v4VarB11111112 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631285534);
                    jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631287301);
                    mVarA2.q();
                    jI2 = androidx.compose.ui.graphics.i0.b.i();
                }
                final n1.v4 v4VarB11111113 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631290593);
                    jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631292453);
                    mVarA2.q();
                    jI3 = androidx.compose.ui.graphics.i0.b.i();
                }
                final n1.v4 v4VarB11111114 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (z) {
                    mVarA2.s(631295588);
                    jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(631297385);
                    jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                    mVarA2.q();
                }
                final n1.v4 v4VarB11111115 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                androidx.compose.ui.e.a aVar119 = androidx.compose.ui.e.a;
                x2.d0 d0VarA15 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF15 = mVarA2.f();
                androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA2, aVar119);
                z2.g.a aVar1110 = z2.g.k0;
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
                long jCheckInCheckBox_IW66GUw$lambda$15 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB11111112);
                androidx.compose.foundation.t tVarA15 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB11111111));
                androidx.compose.ui.e eVarI15 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                        public final Object invoke(Object obj) {
                            return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarA15 = androidx.compose.ui.focus.b.a(eVarI15, (Function1) objN);
                float f1114 = fH2;
                androidx.compose.ui.e eVar19 = eVar4;
                final long j18 = jI;
                final float f1115 = fH;
                gf.c(eVarA15, gVarD15, jCheckInCheckBox_IW66GUw$lambda$15, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA15, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f1115, j18, v4VarB11111111, v4VarB11111114, v4VarB11111113, v4VarB11111115, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 12582912, 56);
                mVar2 = mVarA2;
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                j3 = j18;
                eVar3 = eVar19;
                f5 = f1115;
                f4 = f1114;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                f4 = f3;
                f5 = fH;
                j3 = j2;
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        eVar2 = eVar;
        if ((i3 & 599187) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (mVarA2.e(z2, i3 & 1)) {
            if (i10 != 0) {
                fH2 = x3.h.h(80);
            } else {
                fH2 = f3;
            }
            if (i4 != 0) {
                fH = x3.h.h(20);
            }
            if (i6 != 0) {
                jI = x3.w.i(25);
            } else {
                jI = j2;
            }
            if (i8 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-1876436006, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox (CheckInCheckBox.kt:56)");
            }
            if (z) {
                mVarA2.s(631272582);
                jA = e3.a.a(R.color.vista_border_checkbox, mVarA2, 0);
                mVarA2.q();
            } else {
                mVarA2.s(631274448);
                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                mVarA2.q();
            }
            final n1.v4 v4VarB11111116 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
            if (z) {
                mVarA2.s(631279114);
                jA2 = e3.a.a(R.color.vista_selected_background, mVarA2, 0);
                mVarA2.q();
            } else {
                mVarA2.s(631281089);
                jA2 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                mVarA2.q();
            }
            n1.v4 v4VarB11111117 = z.t.b(jA2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
            if (z) {
                mVarA2.s(631285534);
                jI2 = e3.a.a(R.color.vista_primary, mVarA2, 0);
                mVarA2.q();
            } else {
                mVarA2.s(631287301);
                mVarA2.q();
                jI2 = androidx.compose.ui.graphics.i0.b.i();
            }
            final n1.v4 v4VarB11111118 = z.t.b(jI2, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
            if (z) {
                mVarA2.s(631290593);
                jI3 = e3.a.a(R.color.vista_on_primary, mVarA2, 0);
                mVarA2.q();
            } else {
                mVarA2.s(631292453);
                mVarA2.q();
                jI3 = androidx.compose.ui.graphics.i0.b.i();
            }
            final n1.v4 v4VarB11111119 = z.t.b(jI3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
            if (z) {
                mVarA2.s(631295588);
                jA3 = e3.a.a(R.color.vista_text_checkbox, mVarA2, 0);
                mVarA2.q();
            } else {
                mVarA2.s(631297385);
                jA3 = e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0);
                mVarA2.q();
            }
            final n1.v4 v4VarB111111110 = z.t.b(jA3, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
            androidx.compose.ui.e.a aVar1111 = androidx.compose.ui.e.a;
            x2.d0 d0VarA16 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF16 = mVarA2.f();
            androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA2, aVar1111);
            z2.g.a aVar1112 = z2.g.k0;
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
            long jCheckInCheckBox_IW66GUw$lambda$16 = CheckInCheckBox_IW66GUw$lambda$1(v4VarB11111117);
            androidx.compose.foundation.t tVarA16 = androidx.compose.foundation.u.a(x3.h.h(1), CheckInCheckBox_IW66GUw$lambda$0(v4VarB11111116));
            androidx.compose.ui.e eVarI16 = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), fH2);
            objN = mVarA2.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g0
                    public final Object invoke(Object obj) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$0$0((g2.q) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarA16 = androidx.compose.ui.focus.b.a(eVarI16, (Function1) objN);
            float f1116 = fH2;
            androidx.compose.ui.e eVar110 = eVar4;
            final long j19 = jI;
            final float f1117 = fH;
            gf.c(eVarA16, gVarD16, jCheckInCheckBox_IW66GUw$lambda$16, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA16, v1.v.e(-2001364375, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1(z, function1, str, f1117, j19, v4VarB11111116, v4VarB11111119, v4VarB11111118, v4VarB111111110, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54), mVarA2, 12582912, 56);
            mVar2 = mVarA2;
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            j3 = j19;
            eVar3 = eVar110;
            f5 = f1117;
            f4 = f1116;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            f4 = f3;
            f5 = fH;
            j3 = j2;
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$6(str, z, function1, f4, f5, j3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long CheckInCheckBox_IW66GUw$lambda$0(n1.v4<androidx.compose.ui.graphics.i0> v4Var) {
        return ((androidx.compose.ui.graphics.i0) v4Var.getValue()).A();
    }

    private static final long CheckInCheckBox_IW66GUw$lambda$1(n1.v4<androidx.compose.ui.graphics.i0> v4Var) {
        return ((androidx.compose.ui.graphics.i0) v4Var.getValue()).A();
    }

    private static final long CheckInCheckBox_IW66GUw$lambda$2(n1.v4<androidx.compose.ui.graphics.i0> v4Var) {
        return ((androidx.compose.ui.graphics.i0) v4Var.getValue()).A();
    }

    private static final long CheckInCheckBox_IW66GUw$lambda$3(n1.v4<androidx.compose.ui.graphics.i0> v4Var) {
        return ((androidx.compose.ui.graphics.i0) v4Var.getValue()).A();
    }

    private static final long CheckInCheckBox_IW66GUw$lambda$4(n1.v4<androidx.compose.ui.graphics.i0> v4Var) {
        return ((androidx.compose.ui.graphics.i0) v4Var.getValue()).A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCheckBox_IW66GUw$lambda$5$0$0(g2.q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCheckBox_IW66GUw$lambda$5$1(boolean z, final Function1 function1, final String str, float f, long j, n1.v4 v4Var, n1.v4 v4Var2, n1.v4 v4Var3, n1.v4 v4Var4, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2001364375, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBox.<anonymous>.<anonymous> (CheckInCheckBox.kt:88)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            g3.j jVarJ = g3.j.j(g3.j.b.c());
            boolean zChanged = mVar.changed(function1);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j0
                    public final Object invoke(Object obj) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1$0$0(function1, ((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarC = androidx.compose.foundation.selection.c.c(aVar, z, false, jVarJ, (f0.m) null, (Function1) objN, 10, (Object) null);
            boolean zChanged2 = mVar.changed(str);
            Object objN2 = mVar.N();
            if (zChanged2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k0
                    public final Object invoke(Object obj) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1$1$0(str, (g3.g0) obj);
                    }
                };
                mVar.G(objN2);
            }
            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(g3.u.e(eVarC, true, (Function1) objN2), x3.h.h(16));
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarN);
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
            long jCheckInCheckBox_IW66GUw$lambda$0 = CheckInCheckBox_IW66GUw$lambda$0(v4Var);
            long jCheckInCheckBox_IW66GUw$lambda$3 = CheckInCheckBox_IW66GUw$lambda$3(v4Var2);
            long jCheckInCheckBox_IW66GUw$lambda$2 = CheckInCheckBox_IW66GUw$lambda$2(v4Var3);
            Object objN3 = mVar.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN3 == aVar3.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.l0
                    public final Object invoke(Object obj) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1$2$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN3);
            }
            m303CustomCheckboxgdAXFTI(z, jCheckInCheckBox_IW66GUw$lambda$0, jCheckInCheckBox_IW66GUw$lambda$3, jCheckInCheckBox_IW66GUw$lambda$2, f, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, g3.u.e(aVar, false, (Function1) objN3), mVar, 0, 96);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(12)), mVar, 6);
            j3.g3 g3VarC = j3.g3.c(TypeKt.getVistaTypography().c(), CheckInCheckBox_IW66GUw$lambda$4(v4Var4), 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null);
            Object objN4 = mVar.N();
            if (objN4 == aVar3.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.m0
                    public final Object invoke(Object obj) {
                        return CheckInCheckBoxKt.CheckInCheckBox_IW66GUw$lambda$5$1$2$1$0((g3.g0) obj);
                    }
                };
                mVar.G(objN4);
            }
            jg.j(str, g3.u.e(aVar, false, (Function1) objN4), 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, j, 0, false, 0, 0, (Function1) null, g3VarC, mVar, 0, 0, 129020);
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
    public static final Unit CheckInCheckBox_IW66GUw$lambda$5$1$0$0(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCheckBox_IW66GUw$lambda$5$1$1$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        g3.d0.q0(g0Var, g3.j.b.c());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCheckBox_IW66GUw$lambda$5$1$2$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.v(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCheckBox_IW66GUw$lambda$5$1$2$1$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.v(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCheckBox_IW66GUw$lambda$6(String str, boolean z, Function1 function1, float f, float f2, long j, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        m302CheckInCheckBoxIW66GUw(str, z, function1, f, f2, j, eVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CustomCheckbox-gdAXFTI, reason: not valid java name */
    private static final void m303CustomCheckboxgdAXFTI(final boolean z, final long j, final long j2, final long j3, final float f, float f2, float f3, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        int i3;
        float f4;
        final float f5;
        final float f6;
        final androidx.compose.ui.e eVar2;
        n1.m mVarA = mVar.A(613353862);
        if ((i & 6) == 0) {
            i3 = (mVarA.t(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.x(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.x(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.x(j3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.u(f) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        int i4 = i2 & 32;
        if (i4 != 0) {
            i3 |= 196608;
            f4 = f2;
        } else {
            f4 = f2;
            if ((i & 196608) == 0) {
                i3 |= mVarA.u(f4) ? 131072 : 65536;
            }
        }
        int i5 = i2 & 64;
        if (i5 != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i3 |= mVarA.u(f3) ? 1048576 : 524288;
        }
        int i6 = i2 & 128;
        if (i6 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i3 |= mVarA.changed(eVar) ? 8388608 : 4194304;
        }
        if (mVarA.e((i3 & 4793491) != 4793490, i3 & 1)) {
            int i7 = i3;
            final float fH = i4 != 0 ? x3.h.h((float) 1.25d) : f4;
            final float fH2 = i5 != 0 ? x3.h.h(4) : f3;
            androidx.compose.ui.e eVar3 = i6 != 0 ? androidx.compose.ui.e.a : eVar;
            if (n1.w.P()) {
                n1.w.Y(613353862, i7, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CustomCheckbox (CheckInCheckBox.kt:134)");
            }
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.i3.r(eVar3, f);
            boolean z2 = ((3670016 & i7) == 1048576) | ((458752 & i7) == 131072) | ((i7 & 7168) == 2048) | ((i7 & 112) == 32) | ((i7 & 14) == 4) | ((i7 & 896) == 256);
            Object objN = mVarA.N();
            if (z2 || objN == n1.m.a.a()) {
                Function1 function1 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.b0
                    public final Object invoke(Object obj) {
                        return CheckInCheckBoxKt.CustomCheckbox_gdAXFTI$lambda$0$0(fH, fH2, j3, j, z, j2, (j2.f) obj);
                    }
                };
                mVarA.G(function1);
                objN = function1;
            }
            androidx.compose.foundation.w.b(eVarR, (Function1) objN, mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar3;
            f6 = fH;
            f5 = fH2;
        } else {
            mVarA.n();
            f5 = f3;
            f6 = f4;
            eVar2 = eVar;
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCheckBoxKt.CustomCheckbox_gdAXFTI$lambda$1(z, j, j2, j3, f, f6, f5, eVar2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomCheckbox_gdAXFTI$lambda$0$0(float f, float f2, long j, long j2, boolean z, long j3, j2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        float fT1 = fVar.T1(f);
        float fT2 = fVar.T1(f2);
        long jB = h2.a.b((((long) Float.floatToRawIntBits(fT2)) << 32) | (((long) Float.floatToRawIntBits(fT2)) & 4294967295L));
        float f3 = fT1 / 2;
        long jE = h2.e.e((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32)) - fT1;
        j2.f.T(fVar, j, jE, h2.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) - fT1)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), jB, (j2.g) null, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.ui.graphics.j0) null, 0, 240, (Object) null);
        long jE2 = h2.e.e((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.b() >> 32)) - fT1;
        j2.f.T(fVar, j2, jE2, h2.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) - fT1)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32)), jB, new j2.k(fT1, ResortKeyFragment.ALPHA_INVISIBLE, 0, 0, (androidx.compose.ui.graphics.l1) null, 30, (DefaultConstructorMarker) null), ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.ui.graphics.j0) null, 0, 224, (Object) null);
        if (z) {
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (fVar.b() >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (fVar.b() & 4294967295L));
            long jE3 = h2.e.e((((long) Float.floatToRawIntBits(0.5f * fIntBitsToFloat4)) & 4294967295L) | (Float.floatToRawIntBits(0.18f * fIntBitsToFloat3) << 32));
            float f4 = fIntBitsToFloat3 * 0.4f;
            float f5 = fIntBitsToFloat4 * 0.72f;
            long jE4 = h2.e.e((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L));
            float f6 = fT1 * 1.5f;
            androidx.compose.ui.graphics.z1.a aVar = androidx.compose.ui.graphics.z1.a;
            j2.f.g2(fVar, j3, jE3, jE4, f6, aVar.b(), (androidx.compose.ui.graphics.l1) null, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.ui.graphics.j0) null, 0, 480, (Object) null);
            j2.f.g2(fVar, j3, h2.e.e((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L)), h2.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat3 * 0.82f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4 * 0.28f)) & 4294967295L)), f6, aVar.b(), (androidx.compose.ui.graphics.l1) null, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.ui.graphics.j0) null, 0, 480, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomCheckbox_gdAXFTI$lambda$1(boolean z, long j, long j2, long j3, float f, float f2, float f3, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        m303CustomCheckboxgdAXFTI(z, j, j2, j3, f, f2, f3, eVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
