package h1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import g3.TextStyle;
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
import p005g1.Typography;
import p005g1.he;
import p005g1.n9;
import p005g1.oe;
import p005g1.pe;
import p005g1.qe;
import p005g1.r7;
import p005g1.u7;
import p005g1.x9;
import p008k1.d3;
import p008k1.n3;
import p008k1.q3;
import z.p3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\b\u001aî\u0001\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0019\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\u0002\b\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010%\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b%\u0010&\u001a%\u0010'\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b'\u0010(\u001a#\u0010,\u001a\u00020)*\u00020)2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\b,\u0010-\u001a#\u00102\u001a\u00020)*\u00020)2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b2\u00103\u001a!\u00106\u001a\u00020)*\u00020)2\f\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0004H\u0000¢\u0006\u0004\b6\u00107\u001aE\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00109\u001a\u0002042\u0006\u0010:\u001a\u000204H\u0001¢\u0006\u0004\b=\u0010>\u001a\u000f\u0010?\u001a\u000204H\u0001¢\u0006\u0004\b?\u0010@\u001a\u000f\u0010A\u001a\u000204H\u0001¢\u0006\u0004\bA\u0010@\"\u001a\u0010F\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u001a\u0010I\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bH\u0010E\"\u001a\u0010L\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010C\u001a\u0004\bK\u0010E\"\u001a\u0010O\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bM\u0010C\u001a\u0004\bN\u0010E\"\u001a\u0010R\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010C\u001a\u0004\bQ\u0010E\"\u001a\u0010U\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u0010C\u001a\u0004\bT\u0010E\"\u001a\u0010X\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bV\u0010C\u001a\u0004\bW\u0010E\"\u001a\u0010Z\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bY\u0010C\u001a\u0004\bC\u0010E\"\u0018\u0010]\u001a\u00020\u0013*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\\"\u0018\u0010a\u001a\u00020^*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`\"\u0018\u0010c\u001a\u00020^*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010`¨\u0006f²\u0006\f\u0010d\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010e\u001a\u00020\u00138\nX\u008a\u0084\u0002"}, d2 = {"Lh1/y2;", "type", "", "visualText", "Lkotlin/Function0;", "", "innerTextField", "Lg1/pe;", "labelPosition", "Lkotlin/Function1;", "Lg1/qe;", "Lkotlin/ExtensionFunctionType;", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "", "singleLine", "enabled", "isError", "Le0/k;", "interactionSource", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "Lg1/he;", "colors", "container", "l", "(Lh1/y2;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function2;Lg1/pe;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLe0/k;Landroidx/compose/foundation/layout/r2;Lg1/he;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/i0;", "contentColor", "Lg3/z2;", "textStyle", "content", "s", "(JLg3/z2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "t", "(JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "", "defaultErrorMessage", "z", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/l0;", "color", "Landroidx/compose/ui/graphics/x1;", "shape", "N", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/l0;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/Modifier;", "Lu3/h;", "minHeight", "R", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "focused", "focusedBorderThickness", "unfocusedBorderThickness", "Lk1/n3;", "Landroidx/compose/foundation/t;", "y", "(ZZZLg1/he;FFLandroidx/compose/runtime/Composer;I)Lk1/n3;", "Q", "(Landroidx/compose/runtime/Composer;I)F", "M", "a", "F", "L", "()F", "TextFieldPadding", "b", "C", "AboveLabelHorizontalPadding", "c", "B", "AboveLabelBottomPadding", "d", "K", "SupportingTopPadding", "e", "I", "PrefixSuffixTextPadding", "f", "G", "MinTextLineHeight", "g", "E", "MinFocusedLabelLineHeight", "h", "MinSupportingTextLineHeight", "J", "(Lg1/pe;)Z", "showExpandedLabel", "Ly1/e$b;", "H", "(Lg1/pe;)Ly1/e$b;", "minimizedAlignment", "D", "expandedAlignment", "showPlaceholder", "showPrefixSuffix", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,543:1\n382#1,10:548\n392#1,4:562\n390#1,14:570\n417#1,4:587\n401#1:595\n425#1,2:596\n429#1,4:601\n424#1:609\n436#1,5:610\n442#1,3:617\n437#1:635\n450#1,4:636\n448#1,14:643\n463#1:687\n646#2:544\n635#2:545\n646#2:546\n635#2:547\n1925#3:558\n1832#3,3:559\n1835#3,4:566\n1832#3,3:584\n1835#3,4:591\n1832#3,3:598\n1835#3,4:605\n1832#3,7:628\n1925#3:688\n1832#3,7:689\n1925#3:696\n1832#3,7:697\n1925#3:704\n1832#3,7:705\n1832#3,7:722\n1832#3,7:739\n67#4,2:615\n69#4:620\n71#4:627\n69#4,3:640\n67#4,3:712\n71#4:721\n67#4,3:729\n71#4:738\n1247#5,6:621\n1282#5,6:657\n1282#5,6:663\n1282#5,6:669\n1282#5,6:675\n1282#5,6:681\n1247#5,6:715\n1247#5,6:732\n75#6:746\n75#6:760\n102#7:747\n113#7:748\n113#7:758\n152#7:759\n113#7:781\n113#7:782\n113#7:783\n113#7:784\n113#7:785\n113#7:786\n113#7:787\n113#7:788\n52#8,9:749\n60#8:762\n1#9:761\n85#10:763\n85#10:764\n57#11:765\n61#11:768\n57#11:771\n61#11:774\n60#12:766\n70#12:769\n60#12:772\n70#12:775\n53#12,3:778\n22#13:767\n22#13:770\n22#13:773\n22#13:776\n33#14:777\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt\n*L\n117#1:548,10\n117#1:562,4\n117#1:570,14\n117#1:587,4\n117#1:595\n117#1:596,2\n117#1:601,4\n117#1:609\n117#1:610,5\n117#1:617,3\n117#1:635\n117#1:636,4\n117#1:643,14\n117#1:687\n121#1:544\n121#1:545\n125#1:546\n125#1:547\n117#1:558\n117#1:559,3\n117#1:566,4\n117#1:584,3\n117#1:591,4\n117#1:598,3\n117#1:605,4\n117#1:628,7\n391#1:688\n391#1:689,7\n402#1:696\n402#1:697,7\n425#1:704\n425#1:705,7\n438#1:722,7\n450#1:739,7\n117#1:615,2\n117#1:620\n117#1:627\n117#1:640,3\n438#1:712,3\n438#1:721\n450#1:729,3\n450#1:738\n117#1:621,6\n131#1:657,6\n156#1:663,6\n173#1:669,6\n254#1:675,6\n280#1:681,6\n438#1:715,6\n450#1:732,6\n522#1:746\n532#1:760\n523#1:747\n523#1:748\n524#1:758\n524#1:759\n535#1:781\n536#1:782\n537#1:783\n538#1:784\n539#1:785\n540#1:786\n541#1:787\n542#1:788\n524#1:749,9\n532#1:762\n156#1:763\n173#1:764\n285#1:765\n286#1:768\n288#1:771\n289#1:774\n285#1:766\n286#1:769\n288#1:772\n289#1:775\n291#1:778,3\n285#1:767\n286#1:770\n288#1:773\n289#1:776\n291#1:777\n*E\n"})
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f16333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f16335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f16336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f16337e = u3.h.h(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f16338f = u3.h.h(24);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f16339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f16340h;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n70#2:544\n67#2,9:545\n77#2:584\n79#3,6:554\n86#3,3:569\n89#3,2:578\n93#3:583\n347#4,9:560\n356#4,3:580\n4206#5,6:572\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1\n*L\n256#1:544\n256#1:545,9\n256#1:584\n256#1:554,6\n256#1:569,3\n256#1:578,2\n256#1:583\n256#1:560,9\n256#1:580,3\n256#1:572,6\n*E\n"})
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p008k1.o1<e2.k> f16341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ pe f16342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.r2 f16343c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f16344d;

        /* JADX WARN: Multi-variable type inference failed */
        c(p008k1.o1<e2.k> o1Var, pe peVar, androidx.compose.foundation.layout.r2 r2Var, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f16341a = o1Var;
            this.f16342b = peVar;
            this.f16343c = r2Var;
            this.f16344d = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(528115858, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:255)");
            }
            Modifier modifierM = x9.m(androidx.compose.ui.layout.i.b(Modifier.INSTANCE, "Container"), new MutablePropertyReference0Impl(this.f16341a) { // from class: h1.p2.c.a
                public Object get() {
                    return ((p008k1.o1) ((CallableReference) this).receiver).getValue();
                }

                public void set(Object obj) {
                    ((p008k1.o1) ((CallableReference) this).receiver).setValue(obj);
                }
            }, p2.H(this.f16342b), this.f16343c);
            Function2<Composer, Integer, Unit> function2 = this.f16344d;
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
            int iA = p008k1.g.a(composer, 0);
            p008k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierM);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$containerWithId$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n70#2:544\n67#2,9:545\n77#2:584\n79#3,6:554\n86#3,3:569\n89#3,2:578\n93#3:583\n347#4,9:560\n356#4,3:580\n4206#5,6:572\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$containerWithId$1\n*L\n230#1:544\n230#1:545,9\n230#1:584\n230#1:554,6\n230#1:569,3\n230#1:578,2\n230#1:583\n230#1:560,9\n230#1:580,3\n230#1:572,6\n*E\n"})
    static final class d implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f16345a;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f16345a = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1729858187, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:229)");
            }
            Modifier modifierB = androidx.compose.ui.layout.i.b(Modifier.INSTANCE, "Container");
            Function2<Composer, Integer, Unit> function2 = this.f16345a;
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
            int iA = p008k1.g.a(composer, 0);
            p008k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierB);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextStyle f16346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextStyle f16347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n3<Float> f16348c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n3<androidx.compose.ui.graphics.i0> f16349d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f16350e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ n3<androidx.compose.ui.graphics.i0> f16351f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<qe, Composer, Integer, Unit> f16352g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ l f16353h;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<qe, Composer, Integer, Unit> f16354a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f16355b;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super qe, ? super Composer, ? super Integer, Unit> function3, l lVar) {
                this.f16354a = function3;
                this.f16355b = lVar;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1157484991, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:147)");
                }
                this.f16354a.invoke(this.f16355b, composer, 6);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        e(TextStyle textStyle, TextStyle textStyle2, n3<Float> n3Var, n3<androidx.compose.ui.graphics.i0> n3Var2, boolean z6, n3<androidx.compose.ui.graphics.i0> n3Var3, Function3<? super qe, ? super Composer, ? super Integer, Unit> function3, l lVar) {
            this.f16346a = textStyle;
            this.f16347b = textStyle2;
            this.f16348c = n3Var;
            this.f16349d = n3Var2;
            this.f16350e = z6;
            this.f16351f = n3Var3;
            this.f16352g = function3;
            this.f16353h = lVar;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1076580032, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)");
            }
            TextStyle textStyleC = g3.a3.c(this.f16346a, this.f16347b, this.f16348c.getValue().floatValue());
            boolean z6 = this.f16350e;
            n3<androidx.compose.ui.graphics.i0> n3Var = this.f16351f;
            if (z6) {
                textStyleC = TextStyle.c(textStyleC, n3Var.getValue().getValue(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            }
            p2.s(this.f16349d.getValue().getValue(), textStyleC, s1.v.e(1157484991, true, new a(this.f16352g, this.f16353h), composer, 54), composer, 384);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f16356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f16357b;

        /* JADX WARN: Multi-variable type inference failed */
        f(long j6, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f16356a = j6;
            this.f16357b = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1736293487, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:205)");
            }
            p2.t(this.f16356a, this.f16357b, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n1282#2,6:544\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1\n*L\n162#1:544,6\n162#1:550\n162#1:551,9\n162#1:590\n162#1:560,6\n162#1:575,3\n162#1:584,2\n162#1:589\n162#1:566,9\n162#1:586,3\n162#1:578,6\n*E\n"})
    static final class g implements Function3<Modifier, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3<Float> f16358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f16359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f16360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f16361d;

        /* JADX WARN: Multi-variable type inference failed */
        g(n3<Float> n3Var, long j6, TextStyle textStyle, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f16358a = n3Var;
            this.f16359b = j6;
            this.f16360c = textStyle;
            this.f16361d = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(n3 n3Var, androidx.compose.ui.graphics.x0 x0Var) {
            x0Var.c(((Number) n3Var.getValue()).floatValue());
            return Unit.INSTANCE;
        }

        public final void b(Modifier modifier, Composer composer, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= composer.changed(modifier) ? 4 : 2;
            }
            if (!composer.g((i6 & 19) != 18, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1405547205, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:161)");
            }
            boolean zChanged = composer.changed(this.f16358a);
            final n3<Float> n3Var = this.f16358a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: h1.q2
                    public final Object invoke(Object obj) {
                        return p2.g.c(n3Var, (androidx.compose.ui.graphics.x0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierA = androidx.compose.ui.graphics.w0.a(modifier, (Function1) objO);
            long j6 = this.f16359b;
            TextStyle textStyle = this.f16360c;
            Function2<Composer, Integer, Unit> function2 = this.f16361d;
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            p008k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierA);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            p2.s(j6, textStyle, function2, composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPrefix$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n1282#2,6:544\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPrefix$1\n*L\n179#1:544,6\n179#1:550\n179#1:551,9\n179#1:590\n179#1:560,6\n179#1:575,3\n179#1:584,2\n179#1:589\n179#1:566,9\n179#1:586,3\n179#1:578,6\n*E\n"})
    static final class h implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3<Float> f16362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f16363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f16364c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f16365d;

        /* JADX WARN: Multi-variable type inference failed */
        h(n3<Float> n3Var, long j6, TextStyle textStyle, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f16362a = n3Var;
            this.f16363b = j6;
            this.f16364c = textStyle;
            this.f16365d = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(n3 n3Var, androidx.compose.ui.graphics.x0 x0Var) {
            x0Var.c(((Number) n3Var.getValue()).floatValue());
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(606594655, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:178)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zChanged = composer.changed(this.f16362a);
            final n3<Float> n3Var = this.f16362a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: h1.r2
                    public final Object invoke(Object obj) {
                        return p2.h.c(n3Var, (androidx.compose.ui.graphics.x0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierA = androidx.compose.ui.graphics.w0.a(companion, (Function1) objO);
            long j6 = this.f16363b;
            TextStyle textStyle = this.f16364c;
            Function2<Composer, Integer, Unit> function2 = this.f16365d;
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            p008k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierA);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            p2.s(j6, textStyle, function2, composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedSuffix$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n1282#2,6:544\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedSuffix$1\n*L\n193#1:544,6\n193#1:550\n193#1:551,9\n193#1:590\n193#1:560,6\n193#1:575,3\n193#1:584,2\n193#1:589\n193#1:566,9\n193#1:586,3\n193#1:578,6\n*E\n"})
    static final class i implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3<Float> f16366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f16367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f16368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f16369d;

        /* JADX WARN: Multi-variable type inference failed */
        i(n3<Float> n3Var, long j6, TextStyle textStyle, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f16366a = n3Var;
            this.f16367b = j6;
            this.f16368c = textStyle;
            this.f16369d = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(n3 n3Var, androidx.compose.ui.graphics.x0 x0Var) {
            x0Var.c(((Number) n3Var.getValue()).floatValue());
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-45078754, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:192)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zChanged = composer.changed(this.f16366a);
            final n3<Float> n3Var = this.f16366a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: h1.s2
                    public final Object invoke(Object obj) {
                        return p2.i.c(n3Var, (androidx.compose.ui.graphics.x0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierA = androidx.compose.ui.graphics.w0.a(companion, (Function1) objO);
            long j6 = this.f16367b;
            TextStyle textStyle = this.f16368c;
            Function2<Composer, Integer, Unit> function2 = this.f16369d;
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            p008k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierA);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            p2.s(j6, textStyle, function2, composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f16370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextStyle f16371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f16372c;

        /* JADX WARN: Multi-variable type inference failed */
        j(long j6, TextStyle textStyle, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f16370a = j6;
            this.f16371b = textStyle;
            this.f16372c = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(837168720, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:218)");
            }
            p2.s(this.f16370a, this.f16371b, this.f16372c, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class k implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f16373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f16374b;

        /* JADX WARN: Multi-variable type inference failed */
        k(long j6, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f16373a = j6;
            this.f16374b = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1334518521, i6, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:211)");
            }
            p2.t(this.f16373a, this.f16374b, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"h1/p2$l", "Lg1/qe;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class l implements qe {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3<Float> f16375a;

        l(n3<Float> n3Var) {
            this.f16375a = n3Var;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f16377b;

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
            f16376a = iArr;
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
            f16377b = iArr2;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class n implements k1, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function0 f16378a;

        n(Function0 function0) {
            this.f16378a = function0;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof k1) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.f16378a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // h1.k1
        public final /* synthetic */ float invoke() {
            return ((Number) this.f16378a.invoke()).floatValue();
        }
    }

    static {
        float f6 = 16;
        f16333a = u3.h.h(f6);
        float f7 = 4;
        f16334b = u3.h.h(f7);
        f16335c = u3.h.h(f7);
        f16336d = u3.h.h(f7);
        f16339g = u3.h.h(f6);
        f16340h = u3.h.h(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(String str, p004d3.f0 f0Var) {
        p004d3.d0.m(f0Var, str);
        return Unit.INSTANCE;
    }

    public static final float B() {
        return f16335c;
    }

    public static final float C() {
        return f16334b;
    }

    public static final y1.e.b D(pe peVar) {
        if (peVar instanceof pe.a) {
            return ((pe.a) peVar).a();
        }
        if (peVar instanceof pe.Attached) {
            return ((pe.Attached) peVar).getExpandedAlignment();
        }
        throw new IllegalArgumentException("Unknown position: " + peVar);
    }

    public static final float E() {
        return f16339g;
    }

    public static final float F() {
        return f16340h;
    }

    public static final float G() {
        return f16338f;
    }

    public static final y1.e.b H(pe peVar) {
        if (peVar instanceof pe.a) {
            return ((pe.a) peVar).a();
        }
        if (peVar instanceof pe.Attached) {
            return ((pe.Attached) peVar).getMinimizedAlignment();
        }
        throw new IllegalArgumentException("Unknown position: " + peVar);
    }

    public static final float I() {
        return f16337e;
    }

    private static final boolean J(pe peVar) {
        return (peVar instanceof pe.Attached) && !((pe.Attached) peVar).getAlwaysMinimize();
    }

    public static final float K() {
        return f16336d;
    }

    public static final float L() {
        return f16333a;
    }

    public static final float M(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1251545215, i6, -1, "androidx.compose.material3.internal.minimizedLabelHalfHeight (TextFieldImpl.kt:527)");
        }
        long jS = u7.f14993a.e(composer, 6).getBodySmall().s();
        long jA = j1.w0.f18288a.A();
        if (!u3.v.j(jS)) {
            jS = jA;
        }
        float fH = u3.h.h(((u3.d) composer.p(androidx.compose.ui.platform.g1.f())).M(jS) / 2);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return fH;
    }

    public static final Modifier N(Modifier modifier, final androidx.compose.ui.graphics.l0 l0Var, final androidx.compose.ui.graphics.x1 x1Var) {
        return androidx.compose.ui.draw.b.c(modifier, new Function1() { // from class: h1.k2
            public final Object invoke(Object obj) {
                return p2.O(x1Var, l0Var, (c2.d) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c2.i O(androidx.compose.ui.graphics.x1 x1Var, final androidx.compose.ui.graphics.l0 l0Var, c2.d dVar) {
        final androidx.compose.ui.graphics.g1 g1VarA = x1Var.a(dVar.b(), dVar.getLayoutDirection(), dVar);
        return dVar.j(new Function1() { // from class: h1.o2
            public final Object invoke(Object obj) {
                return p2.P(g1VarA, l0Var, (g2.f) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit P(androidx.compose.ui.graphics.g1 g1Var, androidx.compose.ui.graphics.l0 l0Var, g2.f fVar) throws NoWhenBranchMatchedException {
        androidx.compose.ui.graphics.h1.f(fVar, g1Var, l0Var.a(), 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    public static final float Q(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1986450462, i6, -1, "androidx.compose.material3.internal.textFieldHorizontalIconPadding (TextFieldImpl.kt:520)");
        }
        float value = ((u3.h) composer.p(r7.e())).getValue();
        if (Float.isNaN(value)) {
            value = u3.h.h(0);
        }
        float fH = u3.h.h(RangesKt.coerceAtLeast(u3.h.h(u3.h.h(value - j1.p0.f18027a.d()) / 2), u3.h.h(0)));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return fH;
    }

    public static final Modifier R(Modifier modifier, final Function0<u3.h> function0) {
        return androidx.compose.ui.layout.j.a(modifier, new Function3() { // from class: h1.n2
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return p2.S(function0, (androidx.compose.ui.layout.m) obj, (u2.c0) obj2, (u3.b) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u2.e0 S(Function0 function0, androidx.compose.ui.layout.m mVar, u2.c0 c0Var, u3.b bVar) {
        float value = ((u3.h) function0.invoke()).getValue();
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(u3.b.d(bVar.getValue(), 0, 0, u3.c.f(bVar.getValue(), !u3.h.l(value, u3.h.INSTANCE.c()) ? mVar.o1(value) : 0), 0, 11, null));
        return androidx.compose.ui.layout.m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new Function1() { // from class: h1.f2
            public final Object invoke(Object obj) {
                return p2.T(vVarN0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.J(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:222:0x0388  */
    /* JADX WARN: Code duplicated, block: B:240:0x03ca  */
    public static final void l(final y2 y2Var, final CharSequence charSequence, final Function2<? super Composer, ? super Integer, Unit> function2, final pe peVar, final Function3<? super qe, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final Function2<? super Composer, ? super Integer, Unit> function5, final Function2<? super Composer, ? super Integer, Unit> function6, final Function2<? super Composer, ? super Integer, Unit> function7, final Function2<? super Composer, ? super Integer, Unit> function8, final Function2<? super Composer, ? super Integer, Unit> function9, final boolean z6, final boolean z7, final boolean z8, final e0.k kVar, final androidx.compose.foundation.layout.r2 r2Var, final he heVar, final Function2<? super Composer, ? super Integer, Unit> function10, Composer composer, final int i6, final int i7) {
        int i8;
        int i9;
        int i10;
        he heVar2;
        Composer composer2;
        n1 n1Var;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        boolean z9;
        Composer composer3;
        int i11;
        TextStyle textStyle;
        TextStyle textStyle2;
        final n3 n3Var;
        s1.b bVar;
        final n3 n3Var2;
        n3 n3Var3;
        s1.b bVar2;
        s1.b bVarE;
        s1.b bVarE2;
        s1.b bVar3;
        int i12;
        s1.b bVarE3;
        Composer composerD = composer.D(546805032);
        if ((i6 & 6) == 0) {
            i8 = (composerD.z(y2Var.ordinal()) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i9 = i8 | (composerD.R(charSequence) ? 32 : 16);
        } else {
            i9 = i8;
        }
        if ((i6 & 384) == 0) {
            i9 |= composerD.R(function2) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i9 |= composerD.changed(peVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i9 |= composerD.R(function3) ? 16384 : 8192;
        }
        if ((i6 & 196608) == 0) {
            i9 |= composerD.R(function4) ? 131072 : 65536;
        }
        if ((i6 & 1572864) == 0) {
            i9 |= composerD.R(function5) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i9 |= composerD.R(function6) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i9 |= composerD.R(function7) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i9 |= composerD.R(function8) ? 536870912 : 268435456;
        }
        int i13 = i9;
        if ((i7 & 6) == 0) {
            i10 = i7 | (composerD.R(function9) ? 4 : 2);
        } else {
            i10 = i7;
        }
        if ((i7 & 48) == 0) {
            i10 |= composerD.w(z6) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i10 |= composerD.w(z7) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i10 |= composerD.w(z8) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i10 |= composerD.changed(kVar) ? 16384 : 8192;
        }
        if ((i7 & 196608) == 0) {
            i10 |= composerD.changed(r2Var) ? 131072 : 65536;
        }
        if ((i7 & 1572864) == 0) {
            heVar2 = heVar;
            i10 |= composerD.changed(heVar2) ? 1048576 : 524288;
        } else {
            heVar2 = heVar;
        }
        if ((i7 & 12582912) == 0) {
            i10 |= composerD.R(function10) ? 8388608 : 4194304;
        }
        int i14 = i10;
        if (composerD.g(((i13 & 306783379) == 306783378 && (4793491 & i14) == 4793490) ? false : true, i13 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(546805032, i13, i14, "androidx.compose.material3.internal.CommonDecorationBox (TextFieldImpl.kt:98)");
            }
            boolean zBooleanValue = e0.f.a(kVar, composerD, (i14 >> 12) & 14).getValue().booleanValue();
            if (zBooleanValue) {
                n1Var = n1.Focused;
            } else {
                n1Var = charSequence.length() == 0 ? n1.UnfocusedEmpty : n1.UnfocusedNotEmpty;
            }
            long jI = heVar2.i(z7, z8, zBooleanValue);
            Typography typographyE = u7.f14993a.e(composerD, 6);
            TextStyle bodyLarge = typographyE.getBodyLarge();
            TextStyle bodySmall = typographyE.getBodySmall();
            long jH = bodyLarge.h();
            androidx.compose.ui.graphics.i0.Companion companion = androidx.compose.ui.graphics.i0.INSTANCE;
            boolean z10 = (androidx.compose.ui.graphics.i0.r(jH, companion.i()) && !androidx.compose.ui.graphics.i0.r(bodySmall.h(), companion.i())) || (!androidx.compose.ui.graphics.i0.r(bodyLarge.h(), companion.i()) && androidx.compose.ui.graphics.i0.r(bodySmall.h(), companion.i()));
            long jH2 = bodySmall.h();
            if (z10 && jH2 == 16) {
                jH2 = jI;
            }
            long jH3 = bodyLarge.h();
            long j6 = (z10 && jH3 == 16) ? jI : jH3;
            boolean z11 = function3 != null && J(peVar);
            boolean z12 = z10;
            long j7 = jH2;
            z.h2 h2VarY = z.s2.y(n1Var, "TextFieldInputState", composerD, 48, 0);
            u2 u2Var = new u2(n9.b(j1.a0.FastSpatial, composerD, 6));
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            z.v2<Float, z.o> v2VarO = p3.O(floatCompanionObject);
            n1 n1Var2 = (n1) h2VarY.p();
            composerD.v(-1436405362);
            boolean z13 = z11;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1436405362, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:391)");
            }
            int[] iArr = m.f16377b;
            int i15 = iArr[n1Var2.ordinal()];
            float f11 = 1.0f;
            if (i15 == 1) {
                f6 = 1.0f;
            } else {
                if (i15 != 2) {
                    if (i15 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z13) {
                    f6 = 0.0f;
                }
                f6 = 1.0f;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            Float fValueOf = Float.valueOf(f6);
            n1 n1Var3 = (n1) h2VarY.w();
            composerD.v(-1436405362);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1436405362, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:391)");
            }
            int i16 = iArr[n1Var3.ordinal()];
            if (i16 == 1) {
                f7 = 1.0f;
            } else {
                if (i16 != 2) {
                    if (i16 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z13) {
                    f7 = 0.0f;
                }
                f7 = 1.0f;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            n3 n3VarT = z.s2.t(h2VarY, fValueOf, Float.valueOf(f7), (z.h0) u2Var.invoke(h2VarY.u(), composerD, 0), v2VarO, "LabelProgress", composerD, 196608);
            j1.a0 a0Var = j1.a0.FastEffects;
            z.h0 h0VarB = n9.b(a0Var, composerD, 6);
            w2 w2Var = new w2(h0VarB, n9.b(j1.a0.SlowEffects, composerD, 6));
            z.v2<Float, z.o> v2VarO2 = p3.O(floatCompanionObject);
            n1 n1Var4 = (n1) h2VarY.p();
            composerD.v(-1093194547);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1093194547, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:416)");
            }
            int i17 = iArr[n1Var4.ordinal()];
            if (i17 == 1) {
                f8 = 1.0f;
            } else {
                if (i17 != 2) {
                    if (i17 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z13) {
                    f8 = 1.0f;
                }
                f8 = 0.0f;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            Float fValueOf2 = Float.valueOf(f8);
            n1 n1Var5 = (n1) h2VarY.w();
            composerD.v(-1093194547);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1093194547, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:416)");
            }
            int i18 = iArr[n1Var5.ordinal()];
            if (i18 == 1) {
                f9 = 1.0f;
            } else {
                if (i18 != 2) {
                    if (i18 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z13) {
                    f9 = 1.0f;
                }
                f9 = 0.0f;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            final n3 n3VarT2 = z.s2.t(h2VarY, fValueOf2, Float.valueOf(f9), (z.h0) w2Var.invoke(h2VarY.u(), composerD, 0), v2VarO2, "PlaceholderOpacity", composerD, 196608);
            x2 x2Var = new x2(h0VarB);
            z.v2<Float, z.o> v2VarO3 = p3.O(floatCompanionObject);
            n1 n1Var6 = (n1) h2VarY.p();
            composerD.v(-1258455321);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1258455321, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:428)");
            }
            int i19 = iArr[n1Var6.ordinal()];
            if (i19 == 1) {
                f10 = 1.0f;
            } else {
                if (i19 != 2) {
                    if (i19 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z13) {
                    f10 = 0.0f;
                }
                f10 = 1.0f;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            Float fValueOf3 = Float.valueOf(f10);
            n1 n1Var7 = (n1) h2VarY.w();
            composerD.v(-1258455321);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1258455321, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:428)");
            }
            int i20 = iArr[n1Var7.ordinal()];
            if (i20 != 1) {
                if (i20 != 2) {
                    if (i20 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z13) {
                    f11 = 0.0f;
                }
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            n3 n3VarT3 = z.s2.t(h2VarY, fValueOf3, Float.valueOf(f11), (z.h0) x2Var.invoke(h2VarY.u(), composerD, 0), v2VarO3, "PrefixSuffixOpacity", composerD, 196608);
            z.h0 h0VarB2 = n9.b(a0Var, composerD, 6);
            v2 v2Var = new v2(h0VarB2);
            n1 n1Var8 = (n1) h2VarY.w();
            composerD.v(-12973394);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
            }
            long j8 = iArr[n1Var8.ordinal()] == 1 ? j7 : j6;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            f2.c cVarU = androidx.compose.ui.graphics.i0.u(j8);
            boolean zChanged = composerD.changed(cVarU);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = (z.v2) p010y.Function1.a(companion).invoke(cVarU);
                composerD.I(objO);
            }
            z.v2 v2Var2 = (z.v2) objO;
            n1 n1Var9 = (n1) h2VarY.p();
            composerD.v(-12973394);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
            }
            long j9 = iArr[n1Var9.ordinal()] == 1 ? j7 : j6;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            androidx.compose.ui.graphics.i0 i0VarL = androidx.compose.ui.graphics.i0.l(j9);
            n1 n1Var10 = (n1) h2VarY.w();
            composerD.v(-12973394);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
            }
            if (iArr[n1Var10.ordinal()] == 1) {
                j6 = j7;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            n3 n3VarT4 = z.s2.t(h2VarY, i0VarL, androidx.compose.ui.graphics.i0.l(j6), (z.h0) v2Var.invoke(h2VarY.u(), composerD, 0), v2Var2, "LabelTextStyleColor", composerD, 196608);
            t2 t2Var = new t2(h0VarB2);
            composerD.v(-464752477);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            f2.c cVarU2 = androidx.compose.ui.graphics.i0.u(jI);
            boolean zChanged2 = composerD.changed(cVarU2);
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.INSTANCE.a()) {
                objO2 = (z.v2) p010y.Function1.a(companion).invoke(cVarU2);
                composerD.I(objO2);
            }
            z.v2 v2Var3 = (z.v2) objO2;
            composerD.v(-464752477);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            androidx.compose.ui.graphics.i0 i0VarL2 = androidx.compose.ui.graphics.i0.l(jI);
            composerD.v(-464752477);
            if (androidx.compose.runtime.d.P()) {
                z9 = false;
                androidx.compose.runtime.d.Y(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
            } else {
                z9 = false;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            n3 n3VarT5 = z.s2.t(h2VarY, i0VarL2, androidx.compose.ui.graphics.i0.l(jI), (z.h0) t2Var.invoke(h2VarY.u(), composerD, 0), v2Var3, "LabelContentColor", composerD, 196608);
            Object objO3 = composerD.O();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objO3 == companion2.a()) {
                objO3 = new l(n3VarT);
                composerD.I(objO3);
            }
            l lVar = (l) objO3;
            s1.b bVarE4 = null;
            if (function3 == null) {
                composerD.v(-1891724857);
                composerD.t();
                n3Var = n3VarT;
                composer3 = composerD;
                textStyle2 = bodySmall;
                textStyle = bodyLarge;
                i11 = 54;
            } else {
                composerD.v(-1891724856);
                composer3 = composerD;
                i11 = 54;
                e eVar = new e(bodyLarge, bodySmall, n3VarT, n3VarT5, z12, n3VarT4, function3, lVar);
                textStyle = bodyLarge;
                textStyle2 = bodySmall;
                n3Var = n3VarT;
                bVarE4 = s1.v.e(-1076580032, true, eVar, composer3, 54);
                composer3.t();
            }
            s1.b bVar4 = bVarE4;
            long jK = heVar.k(z7, z8, r45);
            Object objO4 = composer3.O();
            if (objO4 == companion2.a()) {
                objO4 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: h1.g2
                    public final Object invoke() {
                        return Boolean.valueOf(p2.p(n3VarT2));
                    }
                });
                composer3.I(objO4);
            }
            n3 n3Var4 = (n3) objO4;
            if (function4 != null && charSequence.length() == 0 && q(n3Var4)) {
                composer3.v(-1890614312);
                s1.b bVarE5 = s1.v.e(1405547205, true, new g(n3VarT2, jK, textStyle, function4), composer3, i11);
                composer3.t();
                bVar = bVarE5;
            } else {
                composer3.v(-1890217110);
                composer3.t();
                bVar = null;
            }
            long jL = heVar.l(z7, z8, r45);
            Object objO5 = composer3.O();
            if (objO5 == companion2.a()) {
                n3Var2 = n3VarT3;
                objO5 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: h1.h2
                    public final Object invoke() {
                        return Boolean.valueOf(p2.m(n3Var2));
                    }
                });
                composer3.I(objO5);
            } else {
                n3Var2 = n3VarT3;
            }
            n3 n3Var5 = (n3) objO5;
            if (function7 == null || !n(n3Var5)) {
                n3Var3 = n3Var2;
                composer3.v(-1889500886);
                composer3.t();
                bVar2 = null;
            } else {
                composer3.v(-1889877907);
                n3Var3 = n3Var2;
                s1.b bVarE6 = s1.v.e(606594655, true, new h(n3Var3, jL, textStyle, function7), composer3, i11);
                composer3.t();
                bVar2 = bVarE6;
            }
            long jM = heVar.m(z7, z8, r45);
            if (function8 == null || !n(n3Var5)) {
                composer3.v(-1888924534);
                composer3.t();
                bVarE = null;
            } else {
                composer3.v(-1889301555);
                bVarE = s1.v.e(-45078754, true, new i(n3Var3, jM, textStyle, function8), composer3, i11);
                composer3.t();
            }
            long j10 = heVar.j(z7, z8, r45);
            if (function5 == null) {
                composer3.v(-1888749663);
                composer3.t();
                bVarE2 = null;
            } else {
                composer3.v(-1888749662);
                bVarE2 = s1.v.e(-1736293487, true, new f(j10, function5), composer3, i11);
                composer3.t();
            }
            long jQ = heVar.q(z7, z8, r45);
            if (function6 == null) {
                composer3.v(-1888469888);
                composer3.t();
                bVar3 = null;
            } else {
                composer3.v(-1888469887);
                s1.b bVarE7 = s1.v.e(1334518521, true, new k(jQ, function6), composer3, 54);
                composer3.t();
                bVar3 = bVarE7;
            }
            long jN = heVar.n(z7, z8, zBooleanValue);
            if (function9 == null) {
                composer3.v(-1888176380);
                composer3.t();
                bVarE3 = null;
                i12 = 1;
            } else {
                composer3.v(-1888176379);
                j jVar = new j(jN, textStyle2, function9);
                i12 = 1;
                bVarE3 = s1.v.e(837168720, true, jVar, composer3, 54);
                composer3.t();
            }
            int i21 = m.f16376a[y2Var.ordinal()];
            if (i21 == i12) {
                Composer composer4 = composer3;
                composer4.v(-1887830698);
                oe.f(Modifier.INSTANCE, function2, bVar4, bVar, bVarE2, bVar3, bVar2, bVarE, z6, peVar, new n(new PropertyReference0Impl(n3Var) { // from class: h1.p2.a
                    public Object get() {
                        return ((n3) ((CallableReference) this).receiver).getValue();
                    }
                }), s1.v.e(-1729858187, true, new d(function10), composer4, 54), bVarE3, r2Var, composer4, ((i13 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6 | ((i14 << 21) & 234881024) | ((i13 << 18) & 1879048192), ((i14 >> 6) & 7168) | 48);
                composer2 = composer4;
                composer2.t();
                Unit unit = Unit.INSTANCE;
            } else {
                if (i21 != 2) {
                    Composer composer5 = composer3;
                    composer5.v(493292232);
                    composer5.t();
                    throw new NoWhenBranchMatchedException();
                }
                composer3.v(-1886778186);
                Object objO6 = composer3.O();
                if (objO6 == companion2.a()) {
                    objO6 = androidx.compose.runtime.k0.d(e2.k.c(e2.k.INSTANCE.b()), null, 2, null);
                    composer3.I(objO6);
                }
                final p008k1.o1 o1Var = (p008k1.o1) objO6;
                s1.b bVar5 = bVarE3;
                s1.b bVar6 = bVar;
                s1.b bVar7 = bVarE;
                s1.b bVarE8 = s1.v.e(528115858, true, new c(o1Var, peVar, r2Var, function10), composer3, 54);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                n nVar = new n(new PropertyReference0Impl(n3Var) { // from class: h1.p2.b
                    public Object get() {
                        return ((n3) ((CallableReference) this).receiver).getValue();
                    }
                });
                boolean zChanged3 = ((i13 & 7168) == 2048 ? true : z9) | composer3.changed(n3Var);
                Object objO7 = composer3.O();
                if (zChanged3 || objO7 == companion2.a()) {
                    objO7 = new Function1() { // from class: h1.i2
                        public final Object invoke(Object obj) {
                            return p2.o(peVar, n3Var, o1Var, (e2.k) obj);
                        }
                    };
                    composer3.I(objO7);
                }
                Composer composer6 = composer3;
                x9.j(companion3, function2, bVar6, bVar4, bVarE2, bVar3, bVar2, bVar7, z6, peVar, nVar, (Function1) objO7, bVarE8, bVar5, r2Var, composer6, ((i13 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6 | ((i14 << 21) & 234881024) | ((i13 << 18) & 1879048192), (57344 & (i14 >> 3)) | 384);
                composer2 = composer6;
                composer2.t();
                Unit unit2 = Unit.INSTANCE;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: h1.j2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.r(y2Var, charSequence, function2, peVar, function3, function4, function5, function6, function7, function8, function9, z6, z7, z8, kVar, r2Var, heVar, function10, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(n3 n3Var) {
        return ((Number) n3Var.getValue()).floatValue() > 0.0f;
    }

    private static final boolean n(n3<Boolean> n3Var) {
        return n3Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(pe peVar, n3 n3Var, p008k1.o1 o1Var, e2.k kVar) {
        if (peVar instanceof pe.a) {
            return Unit.INSTANCE;
        }
        float fFloatValue = ((Number) n3Var.getValue()).floatValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (kVar.getPackedValue() >> 32)) * fFloatValue;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (kVar.getPackedValue() & 4294967295L)) * fFloatValue;
        if (Float.intBitsToFloat((int) (((e2.k) o1Var.getValue()).getPackedValue() >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((e2.k) o1Var.getValue()).getPackedValue() & 4294967295L)) != fIntBitsToFloat2) {
            o1Var.setValue(e2.k.c(e2.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L))));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(n3 n3Var) {
        return ((Number) n3Var.getValue()).floatValue() > 0.0f;
    }

    private static final boolean q(n3<Boolean> n3Var) {
        return n3Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(y2 y2Var, CharSequence charSequence, Function2 function2, pe peVar, Function3 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, boolean z6, boolean z7, boolean z8, e0.k kVar, androidx.compose.foundation.layout.r2 r2Var, he heVar, Function2 function10, int i6, int i7, Composer composer, int i8) {
        l(y2Var, charSequence, function2, peVar, function3, function4, function5, function6, function7, function8, function9, z6, z7, z8, kVar, r2Var, heVar, function10, composer, p008k1.k2.a(i6 | 1), p008k1.k2.a(i7));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(long j6, TextStyle textStyle, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        final Function2<? super Composer, ? super Integer, Unit> function3;
        final TextStyle textStyle2;
        final long j7;
        Composer composerD = composer.D(396611577);
        if ((i6 & 6) == 0) {
            i7 = (composerD.A(j6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(textStyle) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function2) ? 256 : 128;
        }
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(396611577, i7, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:325)");
            }
            z1.b(j6, textStyle, function2, composerD, i7 & 1022);
            j7 = j6;
            textStyle2 = textStyle;
            function3 = function2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            function3 = function2;
            textStyle2 = textStyle;
            j7 = j6;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: h1.l2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.u(j7, textStyle2, function3, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(final long j6, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(590397809);
        if ((i6 & 6) == 0) {
            i7 = (composerD.A(j6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(590397809, i7, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:330)");
            }
            p008k1.b0.c(p005g1.n2.a().d(androidx.compose.ui.graphics.i0.l(j6)), function2, composerD, (i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | p008k1.h2.f19058i);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: h1.m2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.v(j6, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(long j6, TextStyle textStyle, Function2 function2, int i6, Composer composer, int i7) {
        s(j6, textStyle, function2, composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(long j6, Function2 function2, int i6, Composer composer, int i7) {
        t(j6, function2, composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final n3<BorderStroke> y(boolean z6, boolean z7, boolean z8, he heVar, float f6, float f7, Composer composer, int i6) {
        n3<androidx.compose.ui.graphics.i0> n3VarO;
        n3<u3.h> n3VarO2;
        Composer composer2 = composer;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(2047013045, i6, -1, "androidx.compose.material3.internal.animateBorderStrokeAsState (TextFieldImpl.kt:472)");
        }
        long jH = heVar.h(z6, z7, z8);
        z.h0 h0VarB = n9.b(j1.a0.FastEffects, composer2, 6);
        if (z6) {
            composer2.v(-1674507999);
            n3VarO = p010y.t.b(jH, h0VarB, null, null, composer, 0, 12);
            composer2 = composer;
            composer2.t();
        } else {
            composer2.v(-1674427244);
            n3VarO = androidx.compose.runtime.d0.o(androidx.compose.ui.graphics.i0.l(jH), composer2, 0);
            composer2.t();
        }
        n3<androidx.compose.ui.graphics.i0> n3Var = n3VarO;
        z.h0 h0VarB2 = n9.b(j1.a0.FastSpatial, composer2, 6);
        if (z6) {
            composer2.v(-1674245832);
            n3VarO2 = z.e.d(z8 ? f6 : f7, h0VarB2, null, null, composer2, 0, 12);
            composer2.t();
        } else {
            composer2.v(-1674063769);
            n3VarO2 = androidx.compose.runtime.d0.o(u3.h.e(f7), composer2, (i6 >> 15) & 14);
            composer2.t();
        }
        n3<BorderStroke> n3VarO3 = androidx.compose.runtime.d0.o(androidx.compose.foundation.u.a(n3VarO2.getValue().getValue(), n3Var.getValue().getValue()), composer2, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarO3;
    }

    public static final Modifier z(Modifier modifier, boolean z6, final String str) {
        return z6 ? p004d3.u.f(modifier, false, new Function1() { // from class: h1.e2
            public final Object invoke(Object obj) {
                return p2.A(str, (p004d3.f0) obj);
            }
        }, 1, null) : modifier;
    }
}
