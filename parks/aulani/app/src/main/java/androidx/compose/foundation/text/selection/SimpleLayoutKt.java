package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimpleLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"SimpleLayout", "", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SimpleLayoutKt {
    public static /* synthetic */ Unit $r8$lambda$vPsSMY129t2ZmaxS5ckgfdd8LC8(Modifier r0, Function2 r1, int r2, int r3, Composer r4, int r5) {
        return SimpleLayout$lambda$1(r0, r1, r2, r3, r4, r5);
    }

    private static final Unit SimpleLayout$lambda$1(Modifier r0, Function2 r1, int r2, int r3, Composer r4, int r5) {
        SimpleLayout(r0, r1, r4, RecomposeScopeImplKt.updateChangedFlags(r2 | 1), r3);
        return Unit.INSTANCE;
    }

    public static final void SimpleLayout(final Modifier r8, final Function2<? super Composer, ? super Integer, Unit> r9, Composer r10, final int r11, final int r12) {
        Composer r13 = r10.startRestartGroup(-1854833411);
        ComposerKt.sourceInformation(r13, "C(SimpleLayout)N(modifier,content)31@1175L460,31@1128L507:SimpleLayout.kt#eksfi3");
        int r1 = r12 & 1;
        if (r1 == 0) goto L6;
        int r2 = r11 | 6;
    L14:
        if ((r12 & 2) == 0) goto L17;
        r2 = r2 | 48;
    L24:
        if ((r2 & 19) == 18) goto L26;
        boolean r3 = true;
    L28:
        if (r13.shouldExecute(r3, r2 & 1) == false) goto L52;
        if (r1 == 0) goto L32;
        r8 = (Modifier) Modifier.Companion;
    L32:
        if (ComposerKt.isTraceInProgress() == false) goto L34;
        ComposerKt.traceEventStart(-1854833411, r2, -1, "androidx.compose.foundation.text.selection.SimpleLayout (SimpleLayout.kt:30)");
    L34:
        ComposerKt.sourceInformationMarkerStart(r13, -83474711, "CC(remember):SimpleLayout.kt#9igjgp");
        SimpleLayoutKt$SimpleLayout$1$1 r0 = r13.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L37;
        r0 = SimpleLayoutKt$SimpleLayout$1$1.INSTANCE;
        r13.updateRememberedValue(r0);
    L37:
        MeasurePolicy r4 = (MeasurePolicy) r0;
        ComposerKt.sourceInformationMarkerEnd(r13);
        int r5 = (((r2 >> 3) & 14) | 384) | ((r2 << 3) & 112);
        ComposerKt.sourceInformationMarkerStart(r13, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r13, 0));
        CompositionLocalMap r7 = r13.getCurrentCompositionLocalMap();
        Modifier r14 = ComposedModifierKt.materializeModifier(r13, r8);
        Function0 r15 = ComposeUiNode.Companion.getConstructor();
        int r16 = ((r5 << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart(r13, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r13.getApplier() instanceof Applier) == true) goto L40;
        ComposablesKt.invalidApplier();
    L40:
        r13.startReusableNode();
        if (r13.getInserting() == false) goto L43;
        r13.createNode(r15);
    L44:
        Composer r17 = Updater.constructor-impl(r13);
        Updater.set-impl(r17, r4, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r17, r7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r17.getInserting() == false) goto L47;
    L48:
        r17.updateRememberedValue(Integer.valueOf(r6));
        r17.apply(Integer.valueOf(r6), r18);
    L49:
        Updater.set-impl(r17, r14, ComposeUiNode.Companion.getSetModifier());
        r9.invoke(r13, Integer.valueOf((r16 >> 6) & 14));
        r13.endNode();
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        if (ComposerKt.isTraceInProgress() == false) goto L53;
        ComposerKt.traceEventEnd();
    L53:
        ScopeUpdateScope r19 = r13.endRestartGroup();
        if (r19 == null) goto L57;
        r19.updateScope(new SimpleLayoutKt$$ExternalSyntheticLambda0(r8, r9, r11, r12));
        return;
    L57:
        return;
    L47:
        if (Intrinsics.areEqual(r17.rememberedValue(), Integer.valueOf(r6)) == true) goto L49;
    L43:
        r13.useNode();
        goto L44
    L52:
        r13.skipToGroupEnd();
        goto L53
    L26:
        r3 = false;
        goto L28
    L17:
        if ((r11 & 48) != 0) goto L24;
        if (r13.changedInstance(r9) == false) goto L21;
        int r20 = 32;
    L22:
        r2 = r2 | r20;
        goto L24
    L21:
        r20 = 16;
        goto L22
    L6:
        if ((r11 & 6) == 0) goto L8;
        r2 = r11;
        goto L14
    L8:
        if (r13.changed(r8) == false) goto L10;
        int r21 = 4;
    L11:
        r2 = r21 | r11;
        goto L14
    L10:
        r21 = 2;
        goto L11
    }
}
