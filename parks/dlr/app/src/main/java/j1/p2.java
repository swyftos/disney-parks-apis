package j1;

import a0.q3;
import androidx.compose.foundation.BorderStroke;
import j3.TextStyle;
import j3.h3;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004i1.Typography;
import p004i1.ca;
import p004i1.nf;
import p004i1.s9;
import p004i1.uf;
import p004i1.vf;
import p004i1.w7;
import p004i1.wf;
import p004i1.z7;
import p008n1.b3;
import p008n1.j4;
import p008n1.q4;
import p008n1.v4;
import p008n1.w3;
import p008n1.z4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\b\u001aî\u0001\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0019\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\u0002\b\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010%\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b%\u0010&\u001a%\u0010'\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b'\u0010(\u001a#\u0010,\u001a\u00020)*\u00020)2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\b,\u0010-\u001a#\u00102\u001a\u00020)*\u00020)2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b2\u00103\u001a!\u00106\u001a\u00020)*\u00020)2\f\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0004H\u0000¢\u0006\u0004\b6\u00107\u001aE\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00109\u001a\u0002042\u0006\u0010:\u001a\u000204H\u0001¢\u0006\u0004\b=\u0010>\u001a\u000f\u0010?\u001a\u000204H\u0001¢\u0006\u0004\b?\u0010@\u001a\u000f\u0010A\u001a\u000204H\u0001¢\u0006\u0004\bA\u0010@\"\u001a\u0010F\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u001a\u0010I\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bH\u0010E\"\u001a\u0010L\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010C\u001a\u0004\bK\u0010E\"\u001a\u0010O\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bM\u0010C\u001a\u0004\bN\u0010E\"\u001a\u0010R\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010C\u001a\u0004\bQ\u0010E\"\u001a\u0010U\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u0010C\u001a\u0004\bT\u0010E\"\u001a\u0010X\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bV\u0010C\u001a\u0004\bW\u0010E\"\u001a\u0010Z\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bY\u0010C\u001a\u0004\bC\u0010E\"\u0018\u0010]\u001a\u00020\u0013*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\\"\u0018\u0010a\u001a\u00020^*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`\"\u0018\u0010c\u001a\u00020^*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010`¨\u0006f²\u0006\f\u0010d\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010e\u001a\u00020\u00138\nX\u008a\u0084\u0002"}, d2 = {"Lj1/y2;", "type", "", "visualText", "Lkotlin/Function0;", "", "innerTextField", "Li1/vf;", "labelPosition", "Lkotlin/Function1;", "Li1/wf;", "Lkotlin/ExtensionFunctionType;", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "", "singleLine", "enabled", "isError", "Lf0/k;", "interactionSource", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Li1/nf;", "colors", "container", "l", "(Lj1/y2;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function2;Li1/vf;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLf0/k;Landroidx/compose/foundation/layout/s2;Li1/nf;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Landroidx/compose/ui/graphics/i0;", "contentColor", "Lj3/g3;", "textStyle", "content", "s", "(JLj3/g3;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "t", "(JLkotlin/jvm/functions/Function2;Ln1/m;I)V", "Landroidx/compose/ui/e;", "", "defaultErrorMessage", "z", "(Landroidx/compose/ui/e;ZLjava/lang/String;)Landroidx/compose/ui/e;", "Landroidx/compose/ui/graphics/l0;", "color", "Landroidx/compose/ui/graphics/x1;", "shape", "N", "(Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/l0;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/e;", "Lx3/h;", "minHeight", "R", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "focused", "focusedBorderThickness", "unfocusedBorderThickness", "Ln1/v4;", "Landroidx/compose/foundation/t;", "y", "(ZZZLi1/nf;FFLn1/m;I)Ln1/v4;", "Q", "(Ln1/m;I)F", "M", "a", "F", "L", "()F", "TextFieldPadding", "b", "C", "AboveLabelHorizontalPadding", "c", "B", "AboveLabelBottomPadding", "d", "K", "SupportingTopPadding", "e", "I", "PrefixSuffixTextPadding", "f", "G", "MinTextLineHeight", "g", "E", "MinFocusedLabelLineHeight", "h", "MinSupportingTextLineHeight", "J", "(Li1/vf;)Z", "showExpandedLabel", "Lb2/e$b;", "H", "(Li1/vf;)Lb2/e$b;", "minimizedAlignment", "D", "expandedAlignment", "showPlaceholder", "showPrefixSuffix", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,543:1\n382#1,10:548\n392#1,4:562\n390#1,14:570\n417#1,4:587\n401#1:595\n425#1,2:596\n429#1,4:601\n424#1:609\n436#1,5:610\n442#1,3:617\n437#1:635\n450#1,4:636\n448#1,14:643\n463#1:687\n646#2:544\n635#2:545\n646#2:546\n635#2:547\n1925#3:558\n1832#3,3:559\n1835#3,4:566\n1832#3,3:584\n1835#3,4:591\n1832#3,3:598\n1835#3,4:605\n1832#3,7:628\n1925#3:688\n1832#3,7:689\n1925#3:696\n1832#3,7:697\n1925#3:704\n1832#3,7:705\n1832#3,7:722\n1832#3,7:739\n67#4,2:615\n69#4:620\n71#4:627\n69#4,3:640\n67#4,3:712\n71#4:721\n67#4,3:729\n71#4:738\n1247#5,6:621\n1282#5,6:657\n1282#5,6:663\n1282#5,6:669\n1282#5,6:675\n1282#5,6:681\n1247#5,6:715\n1247#5,6:732\n75#6:746\n75#6:760\n102#7:747\n113#7:748\n113#7:758\n152#7:759\n113#7:781\n113#7:782\n113#7:783\n113#7:784\n113#7:785\n113#7:786\n113#7:787\n113#7:788\n52#8,9:749\n60#8:762\n1#9:761\n85#10:763\n85#10:764\n57#11:765\n61#11:768\n57#11:771\n61#11:774\n60#12:766\n70#12:769\n60#12:772\n70#12:775\n53#12,3:778\n22#13:767\n22#13:770\n22#13:773\n22#13:776\n33#14:777\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt\n*L\n117#1:548,10\n117#1:562,4\n117#1:570,14\n117#1:587,4\n117#1:595\n117#1:596,2\n117#1:601,4\n117#1:609\n117#1:610,5\n117#1:617,3\n117#1:635\n117#1:636,4\n117#1:643,14\n117#1:687\n121#1:544\n121#1:545\n125#1:546\n125#1:547\n117#1:558\n117#1:559,3\n117#1:566,4\n117#1:584,3\n117#1:591,4\n117#1:598,3\n117#1:605,4\n117#1:628,7\n391#1:688\n391#1:689,7\n402#1:696\n402#1:697,7\n425#1:704\n425#1:705,7\n438#1:722,7\n450#1:739,7\n117#1:615,2\n117#1:620\n117#1:627\n117#1:640,3\n438#1:712,3\n438#1:721\n450#1:729,3\n450#1:738\n117#1:621,6\n131#1:657,6\n156#1:663,6\n173#1:669,6\n254#1:675,6\n280#1:681,6\n438#1:715,6\n450#1:732,6\n522#1:746\n532#1:760\n523#1:747\n523#1:748\n524#1:758\n524#1:759\n535#1:781\n536#1:782\n537#1:783\n538#1:784\n539#1:785\n540#1:786\n541#1:787\n542#1:788\n524#1:749,9\n532#1:762\n156#1:763\n173#1:764\n285#1:765\n286#1:768\n288#1:771\n289#1:774\n285#1:766\n286#1:769\n288#1:772\n289#1:775\n291#1:778,3\n285#1:767\n286#1:770\n288#1:773\n289#1:776\n291#1:777\n*E\n"})
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f16694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f16696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f16697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f16698e = x3.h.h(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f16699f = x3.h.h(24);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f16700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f16701h;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n70#2:544\n67#2,9:545\n77#2:584\n79#3,6:554\n86#3,3:569\n89#3,2:578\n93#3:583\n347#4,9:560\n356#4,3:580\n4206#5,6:572\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1\n*L\n256#1:544\n256#1:545,9\n256#1:584\n256#1:554,6\n256#1:569,3\n256#1:578,2\n256#1:583\n256#1:560,9\n256#1:580,3\n256#1:572,6\n*E\n"})
    static final class c implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p008n1.b2<h2.k> f16702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ vf f16703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.s2 f16704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f16705d;

        /* JADX WARN: Multi-variable type inference failed */
        c(p008n1.b2<h2.k> b2Var, vf vfVar, androidx.compose.foundation.layout.s2 s2Var, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.f16702a = b2Var;
            this.f16703b = vfVar;
            this.f16704c = s2Var;
            this.f16705d = function2;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(528115858, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:255)");
            }
            androidx.compose.ui.e eVarM = ca.m(androidx.compose.ui.layout.i.b(androidx.compose.ui.e.INSTANCE, "Container"), new MutablePropertyReference0Impl(this.f16702a) { // from class: j1.p2.c.a
                public Object get() {
                    return ((p008n1.b2) ((CallableReference) this).receiver).getValue();
                }

                public void set(Object obj) {
                    ((p008n1.b2) ((CallableReference) this).receiver).setValue(obj);
                }
            }, p2.H(this.f16703b), this.f16704c);
            Function2<p008n1.m, Integer, Unit> function2 = this.f16705d;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
            int iA = p008n1.h.a(mVar, 0);
            p008n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarM);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$containerWithId$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n70#2:544\n67#2,9:545\n77#2:584\n79#3,6:554\n86#3,3:569\n89#3,2:578\n93#3:583\n347#4,9:560\n356#4,3:580\n4206#5,6:572\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$containerWithId$1\n*L\n230#1:544\n230#1:545,9\n230#1:584\n230#1:554,6\n230#1:569,3\n230#1:578,2\n230#1:583\n230#1:560,9\n230#1:580,3\n230#1:572,6\n*E\n"})
    static final class d implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f16706a;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.f16706a = function2;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1729858187, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:229)");
            }
            androidx.compose.ui.e eVarB = androidx.compose.ui.layout.i.b(androidx.compose.ui.e.INSTANCE, "Container");
            Function2<p008n1.m, Integer, Unit> function2 = this.f16706a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
            int iA = p008n1.h.a(mVar, 0);
            p008n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarB);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextStyle f16707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextStyle f16708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v4<Float> f16709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v4<androidx.compose.ui.graphics.i0> f16710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f16711e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ v4<androidx.compose.ui.graphics.i0> f16712f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<wf, p008n1.m, Integer, Unit> f16713g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ l f16714h;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<wf, p008n1.m, Integer, Unit> f16715a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f16716b;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super wf, ? super p008n1.m, ? super Integer, Unit> function3, l lVar) {
                this.f16715a = function3;
                this.f16716b = lVar;
            }

            public final void a(p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1157484991, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:147)");
                }
                this.f16715a.invoke(this.f16716b, mVar, 6);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((p008n1.m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        e(TextStyle textStyle, TextStyle textStyle2, v4<Float> v4Var, v4<androidx.compose.ui.graphics.i0> v4Var2, boolean z5, v4<androidx.compose.ui.graphics.i0> v4Var3, Function3<? super wf, ? super p008n1.m, ? super Integer, Unit> function3, l lVar) {
            this.f16707a = textStyle;
            this.f16708b = textStyle2;
            this.f16709c = v4Var;
            this.f16710d = v4Var2;
            this.f16711e = z5;
            this.f16712f = v4Var3;
            this.f16713g = function3;
            this.f16714h = lVar;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1076580032, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)");
            }
            TextStyle textStyleC = h3.c(this.f16707a, this.f16708b, this.f16709c.getValue().floatValue());
            boolean z5 = this.f16711e;
            v4<androidx.compose.ui.graphics.i0> v4Var = this.f16712f;
            if (z5) {
                textStyleC = TextStyle.c(textStyleC, v4Var.getValue().getValue(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            }
            p2.s(this.f16710d.getValue().getValue(), textStyleC, v1.v.e(1157484991, true, new a(this.f16713g, this.f16714h), mVar, 54), mVar, 384);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f16717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f16718b;

        /* JADX WARN: Multi-variable type inference failed */
        f(long j6, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.f16717a = j6;
            this.f16718b = function2;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1736293487, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:205)");
            }
            p2.t(this.f16717a, this.f16718b, mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n1282#2,6:544\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1\n*L\n162#1:544,6\n162#1:550\n162#1:551,9\n162#1:590\n162#1:560,6\n162#1:575,3\n162#1:584,2\n162#1:589\n162#1:566,9\n162#1:586,3\n162#1:578,6\n*E\n"})
    static final class g implements Function3<androidx.compose.ui.e, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v4<Float> f16719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f16720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f16721c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f16722d;

        /* JADX WARN: Multi-variable type inference failed */
        g(v4<Float> v4Var, long j6, TextStyle textStyle, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.f16719a = v4Var;
            this.f16720b = j6;
            this.f16721c = textStyle;
            this.f16722d = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(v4 v4Var, androidx.compose.ui.graphics.x0 x0Var) {
            x0Var.c(((Number) v4Var.getValue()).floatValue());
            return Unit.INSTANCE;
        }

        public final void b(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= mVar.changed(eVar) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1405547205, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:161)");
            }
            boolean zChanged = mVar.changed(this.f16719a);
            final v4<Float> v4Var = this.f16719a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: j1.q2
                    public final Object invoke(Object obj) {
                        return p2.g.c(v4Var, (androidx.compose.ui.graphics.x0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarA = androidx.compose.ui.graphics.w0.a(eVar, (Function1) objN);
            long j6 = this.f16720b;
            TextStyle textStyle = this.f16721c;
            Function2<p008n1.m, Integer, Unit> function2 = this.f16722d;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            p008n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarA);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            p2.s(j6, textStyle, function2, mVar, 0);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            b((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPrefix$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n1282#2,6:544\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPrefix$1\n*L\n179#1:544,6\n179#1:550\n179#1:551,9\n179#1:590\n179#1:560,6\n179#1:575,3\n179#1:584,2\n179#1:589\n179#1:566,9\n179#1:586,3\n179#1:578,6\n*E\n"})
    static final class h implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v4<Float> f16723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f16724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f16725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f16726d;

        /* JADX WARN: Multi-variable type inference failed */
        h(v4<Float> v4Var, long j6, TextStyle textStyle, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.f16723a = v4Var;
            this.f16724b = j6;
            this.f16725c = textStyle;
            this.f16726d = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(v4 v4Var, androidx.compose.ui.graphics.x0 x0Var) {
            x0Var.c(((Number) v4Var.getValue()).floatValue());
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(606594655, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:178)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            boolean zChanged = mVar.changed(this.f16723a);
            final v4<Float> v4Var = this.f16723a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: j1.r2
                    public final Object invoke(Object obj) {
                        return p2.h.c(v4Var, (androidx.compose.ui.graphics.x0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarA = androidx.compose.ui.graphics.w0.a(companion, (Function1) objN);
            long j6 = this.f16724b;
            TextStyle textStyle = this.f16725c;
            Function2<p008n1.m, Integer, Unit> function2 = this.f16726d;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            p008n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarA);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            p2.s(j6, textStyle, function2, mVar, 0);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedSuffix$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n1282#2,6:544\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedSuffix$1\n*L\n193#1:544,6\n193#1:550\n193#1:551,9\n193#1:590\n193#1:560,6\n193#1:575,3\n193#1:584,2\n193#1:589\n193#1:566,9\n193#1:586,3\n193#1:578,6\n*E\n"})
    static final class i implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v4<Float> f16727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f16728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f16729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f16730d;

        /* JADX WARN: Multi-variable type inference failed */
        i(v4<Float> v4Var, long j6, TextStyle textStyle, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.f16727a = v4Var;
            this.f16728b = j6;
            this.f16729c = textStyle;
            this.f16730d = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(v4 v4Var, androidx.compose.ui.graphics.x0 x0Var) {
            x0Var.c(((Number) v4Var.getValue()).floatValue());
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-45078754, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:192)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            boolean zChanged = mVar.changed(this.f16727a);
            final v4<Float> v4Var = this.f16727a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: j1.s2
                    public final Object invoke(Object obj) {
                        return p2.i.c(v4Var, (androidx.compose.ui.graphics.x0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarA = androidx.compose.ui.graphics.w0.a(companion, (Function1) objN);
            long j6 = this.f16728b;
            TextStyle textStyle = this.f16729c;
            Function2<p008n1.m, Integer, Unit> function2 = this.f16730d;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            p008n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarA);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            p2.s(j6, textStyle, function2, mVar, 0);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f16731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextStyle f16732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f16733c;

        /* JADX WARN: Multi-variable type inference failed */
        j(long j6, TextStyle textStyle, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.f16731a = j6;
            this.f16732b = textStyle;
            this.f16733c = function2;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(837168720, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:218)");
            }
            p2.s(this.f16731a, this.f16732b, this.f16733c, mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class k implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f16734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f16735b;

        /* JADX WARN: Multi-variable type inference failed */
        k(long j6, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.f16734a = j6;
            this.f16735b = function2;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1334518521, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:211)");
            }
            p2.t(this.f16734a, this.f16735b, mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"j1/p2$l", "Li1/wf;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class l implements wf {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v4<Float> f16736a;

        l(v4<Float> v4Var) {
            this.f16736a = v4Var;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f16738b;

        static {
            int[] iArr = new int[y2.values().length];
            try {
                iArr[y2.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y2.Outlined.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16737a = iArr;
            int[] iArr2 = new int[n1.values().length];
            try {
                iArr2[n1.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[n1.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[n1.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f16738b = iArr2;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class n implements k1, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function0 f16739a;

        n(Function0 function0) {
            this.f16739a = function0;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof k1) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.f16739a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // j1.k1
        public final /* synthetic */ float invoke() {
            return ((Number) this.f16739a.invoke()).floatValue();
        }
    }

    static {
        float f6 = 16;
        f16694a = x3.h.h(f6);
        float f7 = 4;
        f16695b = x3.h.h(f7);
        f16696c = x3.h.h(f7);
        f16697d = x3.h.h(f7);
        f16700g = x3.h.h(f6);
        f16701h = x3.h.h(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(String str, p002g3.g0 g0Var) {
        p002g3.d0.n(g0Var, str);
        return Unit.INSTANCE;
    }

    public static final float B() {
        return f16696c;
    }

    public static final float C() {
        return f16695b;
    }

    @NotNull
    public static final b2.e.b D(@NotNull vf vfVar) {
        if (vfVar instanceof vf.a) {
            return ((vf.a) vfVar).a();
        }
        if (vfVar instanceof vf.Attached) {
            return ((vf.Attached) vfVar).getExpandedAlignment();
        }
        throw new IllegalArgumentException("Unknown position: " + vfVar);
    }

    public static final float E() {
        return f16700g;
    }

    public static final float F() {
        return f16701h;
    }

    public static final float G() {
        return f16699f;
    }

    @NotNull
    public static final b2.e.b H(@NotNull vf vfVar) {
        if (vfVar instanceof vf.a) {
            return ((vf.a) vfVar).a();
        }
        if (vfVar instanceof vf.Attached) {
            return ((vf.Attached) vfVar).getMinimizedAlignment();
        }
        throw new IllegalArgumentException("Unknown position: " + vfVar);
    }

    public static final float I() {
        return f16698e;
    }

    private static final boolean J(vf vfVar) {
        return (vfVar instanceof vf.Attached) && !((vf.Attached) vfVar).getAlwaysMinimize();
    }

    public static final float K() {
        return f16697d;
    }

    public static final float L() {
        return f16694a;
    }

    public static final float M(@Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(1251545215, i6, -1, "androidx.compose.material3.internal.minimizedLabelHalfHeight (TextFieldImpl.kt:527)");
        }
        long jS = z7.f15925a.e(mVar, 6).getBodySmall().s();
        long jA = m1.y0.f19006a.A();
        if (!x3.v.j(jS)) {
            jS = jA;
        }
        float fH = x3.h.h(((x3.d) mVar.l(androidx.compose.ui.platform.g1.f())).P(jS) / 2);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return fH;
    }

    @NotNull
    public static final androidx.compose.ui.e N(@NotNull androidx.compose.ui.e eVar, @NotNull final androidx.compose.ui.graphics.l0 l0Var, @NotNull final androidx.compose.ui.graphics.x1 x1Var) {
        return androidx.compose.ui.draw.b.c(eVar, new Function1() { // from class: j1.k2
            public final Object invoke(Object obj) {
                return p2.O(x1Var, l0Var, (f2.d) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f2.i O(androidx.compose.ui.graphics.x1 x1Var, final androidx.compose.ui.graphics.l0 l0Var, f2.d dVar) {
        final androidx.compose.ui.graphics.g1 g1VarA = x1Var.a(dVar.b(), dVar.getLayoutDirection(), dVar);
        return dVar.j(new Function1() { // from class: j1.o2
            public final Object invoke(Object obj) {
                return p2.P(g1VarA, l0Var, (j2.f) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit P(androidx.compose.ui.graphics.g1 g1Var, androidx.compose.ui.graphics.l0 l0Var, j2.f fVar) throws NoWhenBranchMatchedException {
        androidx.compose.ui.graphics.h1.e(fVar, g1Var, l0Var.a(), 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    public static final float Q(@Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(1986450462, i6, -1, "androidx.compose.material3.internal.textFieldHorizontalIconPadding (TextFieldImpl.kt:520)");
        }
        float value = ((x3.h) mVar.l(w7.e())).getValue();
        if (Float.isNaN(value)) {
            value = x3.h.h(0);
        }
        float fH = x3.h.h(RangesKt.coerceAtLeast(x3.h.h(x3.h.h(value - m1.q0.f18662a.d()) / 2), x3.h.h(0)));
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return fH;
    }

    @NotNull
    public static final androidx.compose.ui.e R(@NotNull androidx.compose.ui.e eVar, @NotNull final Function0<x3.h> function0) {
        return androidx.compose.ui.layout.j.a(eVar, new Function3() { // from class: j1.n2
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return p2.S(function0, (androidx.compose.ui.layout.m) obj, (x2.c0) obj2, (x3.b) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x2.e0 S(Function0 function0, androidx.compose.ui.layout.m mVar, x2.c0 c0Var, x3.b bVar) {
        float value = ((x3.h) function0.invoke()).getValue();
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(x3.b.d(bVar.getValue(), 0, 0, x3.c.f(bVar.getValue(), !x3.h.j(value, x3.h.INSTANCE.c()) ? mVar.r1(value) : 0), 0, 11, null));
        return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: j1.f2
            public final Object invoke(Object obj) {
                return p2.T(vVarU0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.K(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:222:0x0388  */
    /* JADX WARN: Code duplicated, block: B:240:0x03ca  */
    public static final void l(@NotNull final y2 y2Var, @NotNull final CharSequence charSequence, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @NotNull final vf vfVar, @Nullable final Function3<? super wf, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function4, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function5, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function6, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function7, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function8, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function9, final boolean z5, final boolean z6, final boolean z7, @NotNull final f0.k kVar, @NotNull final androidx.compose.foundation.layout.s2 s2Var, @NotNull final nf nfVar, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function10, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        int i9;
        int i10;
        nf nfVar2;
        p008n1.m mVar2;
        n1 n1Var;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        boolean z8;
        p008n1.m mVar3;
        int i11;
        TextStyle textStyle;
        TextStyle textStyle2;
        final v4 v4Var;
        v1.b bVar;
        final v4 v4Var2;
        v4 v4Var3;
        v1.b bVar2;
        v1.b bVarE;
        v1.b bVarE2;
        v1.b bVar3;
        int i12;
        v1.b bVarE3;
        p008n1.m mVarA = mVar.A(546805032);
        if ((i6 & 6) == 0) {
            i8 = (mVarA.w(y2Var.ordinal()) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i9 = i8 | (mVarA.P(charSequence) ? 32 : 16);
        } else {
            i9 = i8;
        }
        if ((i6 & 384) == 0) {
            i9 |= mVarA.P(function2) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i9 |= mVarA.changed(vfVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i9 |= mVarA.P(function3) ? 16384 : 8192;
        }
        if ((i6 & 196608) == 0) {
            i9 |= mVarA.P(function4) ? 131072 : 65536;
        }
        if ((i6 & 1572864) == 0) {
            i9 |= mVarA.P(function5) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i9 |= mVarA.P(function6) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i9 |= mVarA.P(function7) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i9 |= mVarA.P(function8) ? 536870912 : 268435456;
        }
        int i13 = i9;
        if ((i7 & 6) == 0) {
            i10 = i7 | (mVarA.P(function9) ? 4 : 2);
        } else {
            i10 = i7;
        }
        if ((i7 & 48) == 0) {
            i10 |= mVarA.t(z5) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i10 |= mVarA.t(z6) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i10 |= mVarA.t(z7) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i10 |= mVarA.changed(kVar) ? 16384 : 8192;
        }
        if ((i7 & 196608) == 0) {
            i10 |= mVarA.changed(s2Var) ? 131072 : 65536;
        }
        if ((i7 & 1572864) == 0) {
            nfVar2 = nfVar;
            i10 |= mVarA.changed(nfVar2) ? 1048576 : 524288;
        } else {
            nfVar2 = nfVar;
        }
        if ((i7 & 12582912) == 0) {
            i10 |= mVarA.P(function10) ? 8388608 : 4194304;
        }
        int i14 = i10;
        if (mVarA.e(((i13 & 306783379) == 306783378 && (4793491 & i14) == 4793490) ? false : true, i13 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(546805032, i13, i14, "androidx.compose.material3.internal.CommonDecorationBox (TextFieldImpl.kt:98)");
            }
            boolean zBooleanValue = f0.f.a(kVar, mVarA, (i14 >> 12) & 14).getValue().booleanValue();
            if (zBooleanValue) {
                n1Var = n1.Focused;
            } else {
                n1Var = charSequence.length() == 0 ? n1.UnfocusedEmpty : n1.UnfocusedNotEmpty;
            }
            long jI = nfVar2.i(z6, z7, zBooleanValue);
            Typography typographyE = z7.f15925a.e(mVarA, 6);
            TextStyle bodyLarge = typographyE.getBodyLarge();
            TextStyle bodySmall = typographyE.getBodySmall();
            long jH = bodyLarge.h();
            androidx.compose.ui.graphics.i0.Companion companion = androidx.compose.ui.graphics.i0.INSTANCE;
            boolean z9 = (androidx.compose.ui.graphics.i0.s(jH, companion.j()) && !androidx.compose.ui.graphics.i0.s(bodySmall.h(), companion.j())) || (!androidx.compose.ui.graphics.i0.s(bodyLarge.h(), companion.j()) && androidx.compose.ui.graphics.i0.s(bodySmall.h(), companion.j()));
            long jH2 = bodySmall.h();
            if (z9 && jH2 == 16) {
                jH2 = jI;
            }
            long jH3 = bodyLarge.h();
            long j6 = (z9 && jH3 == 16) ? jI : jH3;
            boolean z10 = function3 != null && J(vfVar);
            boolean z11 = z9;
            long j7 = jH2;
            a0.i2 i2VarZ = a0.t2.z(n1Var, "TextFieldInputState", mVarA, 48, 0);
            u2 u2Var = new u2(s9.b(m1.b0.FastSpatial, mVarA, 6));
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            a0.w2<Float, a0.o> w2VarO = q3.O(floatCompanionObject);
            n1 n1Var2 = (n1) i2VarZ.p();
            mVarA.s(-1436405362);
            boolean z12 = z10;
            if (p008n1.w.P()) {
                p008n1.w.Y(-1436405362, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:391)");
            }
            int[] iArr = m.f16738b;
            int i15 = iArr[n1Var2.ordinal()];
            float f11 = 1.0f;
            if (i15 == 1) {
                f6 = 1.0f;
            } else {
                if (i15 != 2) {
                    if (i15 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z12) {
                    f6 = 0.0f;
                }
                f6 = 1.0f;
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            Float fValueOf = Float.valueOf(f6);
            n1 n1Var3 = (n1) i2VarZ.w();
            mVarA.s(-1436405362);
            if (p008n1.w.P()) {
                p008n1.w.Y(-1436405362, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:391)");
            }
            int i16 = iArr[n1Var3.ordinal()];
            if (i16 == 1) {
                f7 = 1.0f;
            } else {
                if (i16 != 2) {
                    if (i16 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z12) {
                    f7 = 0.0f;
                }
                f7 = 1.0f;
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            v4 v4VarT = a0.t2.t(i2VarZ, fValueOf, Float.valueOf(f7), (a0.h0) u2Var.invoke(i2VarZ.u(), mVarA, 0), w2VarO, "LabelProgress", mVarA, 196608);
            m1.b0 b0Var = m1.b0.FastEffects;
            a0.h0 h0VarB = s9.b(b0Var, mVarA, 6);
            w2 w2Var = new w2(h0VarB, s9.b(m1.b0.SlowEffects, mVarA, 6));
            a0.w2<Float, a0.o> w2VarO2 = q3.O(floatCompanionObject);
            n1 n1Var4 = (n1) i2VarZ.p();
            mVarA.s(-1093194547);
            if (p008n1.w.P()) {
                p008n1.w.Y(-1093194547, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:416)");
            }
            int i17 = iArr[n1Var4.ordinal()];
            if (i17 == 1) {
                f8 = 1.0f;
            } else {
                if (i17 != 2) {
                    if (i17 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z12) {
                    f8 = 1.0f;
                }
                f8 = 0.0f;
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            Float fValueOf2 = Float.valueOf(f8);
            n1 n1Var5 = (n1) i2VarZ.w();
            mVarA.s(-1093194547);
            if (p008n1.w.P()) {
                p008n1.w.Y(-1093194547, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:416)");
            }
            int i18 = iArr[n1Var5.ordinal()];
            if (i18 == 1) {
                f9 = 1.0f;
            } else {
                if (i18 != 2) {
                    if (i18 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z12) {
                    f9 = 1.0f;
                }
                f9 = 0.0f;
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            final v4 v4VarT2 = a0.t2.t(i2VarZ, fValueOf2, Float.valueOf(f9), (a0.h0) w2Var.invoke(i2VarZ.u(), mVarA, 0), w2VarO2, "PlaceholderOpacity", mVarA, 196608);
            x2 x2Var = new x2(h0VarB);
            a0.w2<Float, a0.o> w2VarO3 = q3.O(floatCompanionObject);
            n1 n1Var6 = (n1) i2VarZ.p();
            mVarA.s(-1258455321);
            if (p008n1.w.P()) {
                p008n1.w.Y(-1258455321, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:428)");
            }
            int i19 = iArr[n1Var6.ordinal()];
            if (i19 == 1) {
                f10 = 1.0f;
            } else {
                if (i19 != 2) {
                    if (i19 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z12) {
                    f10 = 0.0f;
                }
                f10 = 1.0f;
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            Float fValueOf3 = Float.valueOf(f10);
            n1 n1Var7 = (n1) i2VarZ.w();
            mVarA.s(-1258455321);
            if (p008n1.w.P()) {
                p008n1.w.Y(-1258455321, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:428)");
            }
            int i20 = iArr[n1Var7.ordinal()];
            if (i20 != 1) {
                if (i20 != 2) {
                    if (i20 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z12) {
                    f11 = 0.0f;
                }
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            v4 v4VarT3 = a0.t2.t(i2VarZ, fValueOf3, Float.valueOf(f11), (a0.h0) x2Var.invoke(i2VarZ.u(), mVarA, 0), w2VarO3, "PrefixSuffixOpacity", mVarA, 196608);
            a0.h0 h0VarB2 = s9.b(b0Var, mVarA, 6);
            v2 v2Var = new v2(h0VarB2);
            n1 n1Var8 = (n1) i2VarZ.w();
            mVarA.s(-12973394);
            if (p008n1.w.P()) {
                p008n1.w.Y(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
            }
            long j8 = iArr[n1Var8.ordinal()] == 1 ? j7 : j6;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            i2.c cVarV = androidx.compose.ui.graphics.i0.v(j8);
            boolean zChanged = mVarA.changed(cVarV);
            Object objN = mVarA.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = (a0.w2) p010z.Function1.a(companion).invoke(cVarV);
                mVarA.G(objN);
            }
            a0.w2 w2Var2 = (a0.w2) objN;
            n1 n1Var9 = (n1) i2VarZ.p();
            mVarA.s(-12973394);
            if (p008n1.w.P()) {
                p008n1.w.Y(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
            }
            long j9 = iArr[n1Var9.ordinal()] == 1 ? j7 : j6;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            androidx.compose.ui.graphics.i0 i0VarM = androidx.compose.ui.graphics.i0.m(j9);
            n1 n1Var10 = (n1) i2VarZ.w();
            mVarA.s(-12973394);
            if (p008n1.w.P()) {
                p008n1.w.Y(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
            }
            if (iArr[n1Var10.ordinal()] == 1) {
                j6 = j7;
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            v4 v4VarT4 = a0.t2.t(i2VarZ, i0VarM, androidx.compose.ui.graphics.i0.m(j6), (a0.h0) v2Var.invoke(i2VarZ.u(), mVarA, 0), w2Var2, "LabelTextStyleColor", mVarA, 196608);
            t2 t2Var = new t2(h0VarB2);
            mVarA.s(-464752477);
            if (p008n1.w.P()) {
                p008n1.w.Y(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            i2.c cVarV2 = androidx.compose.ui.graphics.i0.v(jI);
            boolean zChanged2 = mVarA.changed(cVarV2);
            Object objN2 = mVarA.N();
            if (zChanged2 || objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = (a0.w2) p010z.Function1.a(companion).invoke(cVarV2);
                mVarA.G(objN2);
            }
            a0.w2 w2Var3 = (a0.w2) objN2;
            mVarA.s(-464752477);
            if (p008n1.w.P()) {
                p008n1.w.Y(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            androidx.compose.ui.graphics.i0 i0VarM2 = androidx.compose.ui.graphics.i0.m(jI);
            mVarA.s(-464752477);
            if (p008n1.w.P()) {
                z8 = false;
                p008n1.w.Y(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
            } else {
                z8 = false;
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            v4 v4VarT5 = a0.t2.t(i2VarZ, i0VarM2, androidx.compose.ui.graphics.i0.m(jI), (a0.h0) t2Var.invoke(i2VarZ.u(), mVarA, 0), w2Var3, "LabelContentColor", mVarA, 196608);
            Object objN3 = mVarA.N();
            p008n1.m.Companion companion2 = p008n1.m.INSTANCE;
            if (objN3 == companion2.a()) {
                objN3 = new l(v4VarT);
                mVarA.G(objN3);
            }
            l lVar = (l) objN3;
            v1.b bVarE4 = null;
            if (function3 == null) {
                mVarA.s(-1891724857);
                mVarA.q();
                v4Var = v4VarT;
                mVar3 = mVarA;
                textStyle2 = bodySmall;
                textStyle = bodyLarge;
                i11 = 54;
            } else {
                mVarA.s(-1891724856);
                mVar3 = mVarA;
                i11 = 54;
                e eVar = new e(bodyLarge, bodySmall, v4VarT, v4VarT5, z11, v4VarT4, function3, lVar);
                textStyle = bodyLarge;
                textStyle2 = bodySmall;
                v4Var = v4VarT;
                bVarE4 = v1.v.e(-1076580032, true, eVar, mVar3, 54);
                mVar3.q();
            }
            v1.b bVar4 = bVarE4;
            long jK = nfVar.k(z6, z7, r45);
            Object objN4 = mVar3.N();
            if (objN4 == companion2.a()) {
                objN4 = j4.e(j4.q(), new Function0() { // from class: j1.g2
                    public final Object invoke() {
                        return Boolean.valueOf(p2.p(v4VarT2));
                    }
                });
                mVar3.G(objN4);
            }
            v4 v4Var4 = (v4) objN4;
            if (function4 != null && charSequence.length() == 0 && q(v4Var4)) {
                mVar3.s(-1890614312);
                v1.b bVarE5 = v1.v.e(1405547205, true, new g(v4VarT2, jK, textStyle, function4), mVar3, i11);
                mVar3.q();
                bVar = bVarE5;
            } else {
                mVar3.s(-1890217110);
                mVar3.q();
                bVar = null;
            }
            long jL = nfVar.l(z6, z7, r45);
            Object objN5 = mVar3.N();
            if (objN5 == companion2.a()) {
                v4Var2 = v4VarT3;
                objN5 = j4.e(j4.q(), new Function0() { // from class: j1.h2
                    public final Object invoke() {
                        return Boolean.valueOf(p2.m(v4Var2));
                    }
                });
                mVar3.G(objN5);
            } else {
                v4Var2 = v4VarT3;
            }
            v4 v4Var5 = (v4) objN5;
            if (function7 == null || !n(v4Var5)) {
                v4Var3 = v4Var2;
                mVar3.s(-1889500886);
                mVar3.q();
                bVar2 = null;
            } else {
                mVar3.s(-1889877907);
                v4Var3 = v4Var2;
                v1.b bVarE6 = v1.v.e(606594655, true, new h(v4Var3, jL, textStyle, function7), mVar3, i11);
                mVar3.q();
                bVar2 = bVarE6;
            }
            long jM = nfVar.m(z6, z7, r45);
            if (function8 == null || !n(v4Var5)) {
                mVar3.s(-1888924534);
                mVar3.q();
                bVarE = null;
            } else {
                mVar3.s(-1889301555);
                bVarE = v1.v.e(-45078754, true, new i(v4Var3, jM, textStyle, function8), mVar3, i11);
                mVar3.q();
            }
            long j10 = nfVar.j(z6, z7, r45);
            if (function5 == null) {
                mVar3.s(-1888749663);
                mVar3.q();
                bVarE2 = null;
            } else {
                mVar3.s(-1888749662);
                bVarE2 = v1.v.e(-1736293487, true, new f(j10, function5), mVar3, i11);
                mVar3.q();
            }
            long jQ = nfVar.q(z6, z7, r45);
            if (function6 == null) {
                mVar3.s(-1888469888);
                mVar3.q();
                bVar3 = null;
            } else {
                mVar3.s(-1888469887);
                v1.b bVarE7 = v1.v.e(1334518521, true, new k(jQ, function6), mVar3, 54);
                mVar3.q();
                bVar3 = bVarE7;
            }
            long jN = nfVar.n(z6, z7, zBooleanValue);
            if (function9 == null) {
                mVar3.s(-1888176380);
                mVar3.q();
                bVarE3 = null;
                i12 = 1;
            } else {
                mVar3.s(-1888176379);
                j jVar = new j(jN, textStyle2, function9);
                i12 = 1;
                bVarE3 = v1.v.e(837168720, true, jVar, mVar3, 54);
                mVar3.q();
            }
            int i21 = m.f16737a[y2Var.ordinal()];
            if (i21 == i12) {
                p008n1.m mVar4 = mVar3;
                mVar4.s(-1887830698);
                uf.f(androidx.compose.ui.e.INSTANCE, function2, bVar4, bVar, bVarE2, bVar3, bVar2, bVarE, z5, vfVar, new n(new PropertyReference0Impl(v4Var) { // from class: j1.p2.a
                    public Object get() {
                        return ((v4) ((CallableReference) this).receiver).getValue();
                    }
                }), v1.v.e(-1729858187, true, new d(function10), mVar4, 54), bVarE3, s2Var, mVar4, ((i13 >> 3) & 112) | 6 | ((i14 << 21) & 234881024) | ((i13 << 18) & 1879048192), ((i14 >> 6) & 7168) | 48);
                mVar2 = mVar4;
                mVar2.q();
                Unit unit = Unit.INSTANCE;
            } else {
                if (i21 != 2) {
                    p008n1.m mVar5 = mVar3;
                    mVar5.s(493292232);
                    mVar5.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar3.s(-1886778186);
                Object objN6 = mVar3.N();
                if (objN6 == companion2.a()) {
                    objN6 = q4.d(h2.k.c(h2.k.INSTANCE.b()), null, 2, null);
                    mVar3.G(objN6);
                }
                final p008n1.b2 b2Var = (p008n1.b2) objN6;
                v1.b bVar5 = bVarE3;
                v1.b bVar6 = bVar;
                v1.b bVar7 = bVarE;
                v1.b bVarE8 = v1.v.e(528115858, true, new c(b2Var, vfVar, s2Var, function10), mVar3, 54);
                androidx.compose.ui.e.Companion companion3 = androidx.compose.ui.e.INSTANCE;
                n nVar = new n(new PropertyReference0Impl(v4Var) { // from class: j1.p2.b
                    public Object get() {
                        return ((v4) ((CallableReference) this).receiver).getValue();
                    }
                });
                boolean zChanged3 = ((i13 & 7168) == 2048 ? true : z8) | mVar3.changed(v4Var);
                Object objN7 = mVar3.N();
                if (zChanged3 || objN7 == companion2.a()) {
                    objN7 = new Function1() { // from class: j1.i2
                        public final Object invoke(Object obj) {
                            return p2.o(vfVar, v4Var, b2Var, (h2.k) obj);
                        }
                    };
                    mVar3.G(objN7);
                }
                p008n1.m mVar6 = mVar3;
                ca.j(companion3, function2, bVar6, bVar4, bVarE2, bVar3, bVar2, bVar7, z5, vfVar, nVar, (Function1) objN7, bVarE8, bVar5, s2Var, mVar6, ((i13 >> 3) & 112) | 6 | ((i14 << 21) & 234881024) | ((i13 << 18) & 1879048192), (57344 & (i14 >> 3)) | 384);
                mVar2 = mVar6;
                mVar2.q();
                Unit unit2 = Unit.INSTANCE;
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j1.j2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.r(y2Var, charSequence, function2, vfVar, function3, function4, function5, function6, function7, function8, function9, z5, z6, z7, kVar, s2Var, nfVar, function10, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(v4 v4Var) {
        return ((Number) v4Var.getValue()).floatValue() > 0.0f;
    }

    private static final boolean n(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(vf vfVar, v4 v4Var, p008n1.b2 b2Var, h2.k kVar) {
        if (vfVar instanceof vf.a) {
            return Unit.INSTANCE;
        }
        float fFloatValue = ((Number) v4Var.getValue()).floatValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (kVar.getPackedValue() >> 32)) * fFloatValue;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (kVar.getPackedValue() & 4294967295L)) * fFloatValue;
        if (Float.intBitsToFloat((int) (((h2.k) b2Var.getValue()).getPackedValue() >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((h2.k) b2Var.getValue()).getPackedValue() & 4294967295L)) != fIntBitsToFloat2) {
            b2Var.setValue(h2.k.c(h2.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L))));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(v4 v4Var) {
        return ((Number) v4Var.getValue()).floatValue() > 0.0f;
    }

    private static final boolean q(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(y2 y2Var, CharSequence charSequence, Function2 function2, vf vfVar, Function3 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, boolean z5, boolean z6, boolean z7, f0.k kVar, androidx.compose.foundation.layout.s2 s2Var, nf nfVar, Function2 function10, int i6, int i7, p008n1.m mVar, int i8) {
        l(y2Var, charSequence, function2, vfVar, function3, function4, function5, function6, function7, function8, function9, z5, z6, z7, kVar, s2Var, nfVar, function10, mVar, b3.a(i6 | 1), b3.a(i7));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(long j6, TextStyle textStyle, Function2<? super p008n1.m, ? super Integer, Unit> function2, p008n1.m mVar, final int i6) {
        int i7;
        final Function2<? super p008n1.m, ? super Integer, Unit> function3;
        final TextStyle textStyle2;
        final long j7;
        p008n1.m mVarA = mVar.A(396611577);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.x(j6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(textStyle) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function2) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(396611577, i7, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:325)");
            }
            z1.b(j6, textStyle, function2, mVarA, i7 & 1022);
            j7 = j6;
            textStyle2 = textStyle;
            function3 = function2;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            function3 = function2;
            textStyle2 = textStyle;
            j7 = j6;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j1.l2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.u(j7, textStyle2, function3, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(final long j6, final Function2<? super p008n1.m, ? super Integer, Unit> function2, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(590397809);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.x(j6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(590397809, i7, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:330)");
            }
            p008n1.h0.c(p004i1.r2.a().d(androidx.compose.ui.graphics.i0.m(j6)), function2, mVarA, (i7 & 112) | p008n1.x2.f19849i);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j1.m2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.v(j6, function2, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(long j6, TextStyle textStyle, Function2 function2, int i6, p008n1.m mVar, int i7) {
        s(j6, textStyle, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(long j6, Function2 function2, int i6, p008n1.m mVar, int i7) {
        t(j6, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final v4<BorderStroke> y(boolean z5, boolean z6, boolean z7, @NotNull nf nfVar, float f6, float f7, @Nullable p008n1.m mVar, int i6) {
        v4<androidx.compose.ui.graphics.i0> v4VarO;
        v4<x3.h> v4VarO2;
        p008n1.m mVar2 = mVar;
        if (p008n1.w.P()) {
            p008n1.w.Y(2047013045, i6, -1, "androidx.compose.material3.internal.animateBorderStrokeAsState (TextFieldImpl.kt:472)");
        }
        long jH = nfVar.h(z5, z6, z7);
        a0.h0 h0VarB = s9.b(m1.b0.FastEffects, mVar2, 6);
        if (z5) {
            mVar2.s(-1674507999);
            v4VarO = p010z.t.b(jH, h0VarB, null, null, mVar, 0, 12);
            mVar2 = mVar;
            mVar2.q();
        } else {
            mVar2.s(-1674427244);
            v4VarO = j4.o(androidx.compose.ui.graphics.i0.m(jH), mVar2, 0);
            mVar2.q();
        }
        v4<androidx.compose.ui.graphics.i0> v4Var = v4VarO;
        a0.h0 h0VarB2 = s9.b(m1.b0.FastSpatial, mVar2, 6);
        if (z5) {
            mVar2.s(-1674245832);
            v4VarO2 = a0.e.d(z7 ? f6 : f7, h0VarB2, null, null, mVar2, 0, 12);
            mVar2.q();
        } else {
            mVar2.s(-1674063769);
            v4VarO2 = j4.o(x3.h.e(f7), mVar2, (i6 >> 15) & 14);
            mVar2.q();
        }
        v4<BorderStroke> v4VarO3 = j4.o(androidx.compose.foundation.u.a(v4VarO2.getValue().getValue(), v4Var.getValue().getValue()), mVar2, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return v4VarO3;
    }

    @NotNull
    public static final androidx.compose.ui.e z(@NotNull androidx.compose.ui.e eVar, boolean z5, @NotNull final String str) {
        return z5 ? p002g3.u.f(eVar, false, new Function1() { // from class: j1.e2
            public final Object invoke(Object obj) {
                return p2.A(str, (p002g3.g0) obj);
            }
        }, 1, null) : eVar;
    }
}
