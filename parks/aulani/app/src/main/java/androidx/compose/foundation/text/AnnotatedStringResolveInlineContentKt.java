package androidx.compose.foundation.text;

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
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnnotatedStringResolveInlineContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a_\u0010\b\u001a?\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`\u000b0\n\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00070\u0001j\u0002`\f0\n0\t*\u00020\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0000\u001a\f\u0010\u0011\u001a\u00020\u0012*\u00020\rH\u0000\u001a>\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\r2'\u0010\u0015\u001a#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00070\u0001j\u0002`\f0\nH\u0001¢\u0006\u0002\u0010\u0016\"K\u0010\u0017\u001a?\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`\u000b0\n\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00070\u0001j\u0002`\f0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000*\u0018\b\u0000\u0010\u0000\"\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001*:\b\u0000\u0010\u0003\"\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00070\u00012\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00070\u0001¨\u0006\u0018"}, d2 = {"PlaceholderRange", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "InlineContentRange", "Lkotlin/Function1;", "", "", "Landroidx/compose/runtime/Composable;", "resolveInlineContent", "Lkotlin/Pair;", "", "Landroidx/compose/foundation/text/PlaceholderRange;", "Landroidx/compose/foundation/text/InlineContentRange;", "Landroidx/compose/ui/text/AnnotatedString;", "inlineContent", "", "Landroidx/compose/foundation/text/InlineTextContent;", "hasInlineContent", "", "InlineChildren", "text", "inlineContents", "(Landroidx/compose/ui/text/AnnotatedString;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "EmptyInlineContent", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AnnotatedStringResolveInlineContentKt {
    private static final Pair<List<AnnotatedString.Range<Placeholder>>, List<AnnotatedString.Range<Function3<String, Composer, Integer, Unit>>>> EmptyInlineContent = null;

    public static /* synthetic */ Unit $r8$lambda$XC9TX5OaMCXdV0wFFnZGKy3b2Ng(AnnotatedString r0, List r1, int r2, Composer r3, int r4) {
        return InlineChildren$lambda$5(r0, r1, r2, r3, r4);
    }

    private static final Unit InlineChildren$lambda$5(AnnotatedString r0, List r1, int r2, Composer r3, int r4) {
        InlineChildren(r0, r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    public static final Pair<List<AnnotatedString.Range<Placeholder>>, List<AnnotatedString.Range<Function3<String, Composer, Integer, Unit>>>> resolveInlineContent(AnnotatedString r10, Map<String, InlineTextContent> r11) {
        if (r11 == null) goto L15;
        if (r11.isEmpty() == true) goto L15;
        int r2 = 0;
        List r12 = r10.getStringAnnotations(InlineTextContentKt.INLINE_CONTENT_TAG, 0, r10.getText().length());
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        int r3 = r12.size();
    L7:
        if (r2 >= r3) goto L13;
        AnnotatedString.Range r4 = (AnnotatedString.Range) r12.get(r2);
        InlineTextContent r5 = r11.get(r4.getItem());
        if (r5 == null) goto L11;
        r0.add(new AnnotatedString.Range(r5.getPlaceholder(), r4.getStart(), r4.getEnd()));
        r1.add(new AnnotatedString.Range(r5.getChildren(), r4.getStart(), r4.getEnd()));
    L11:
        r2 = r2 + 1;
        goto L7
    L13:
        return new Pair(r0, r1);
    L15:
        return EmptyInlineContent;
    }

    public static final boolean hasInlineContent(AnnotatedString r3) {
        return r3.hasStringAnnotations(InlineTextContentKt.INLINE_CONTENT_TAG, 0, r3.getText().length());
    }

    public static final void InlineChildren(final AnnotatedString r16, final List<AnnotatedString.Range<Function3<String, Composer, Integer, Unit>>> r17, Composer r18, final int r19) {
        Composer r4 = r18.startRestartGroup(-1794596951);
        ComposerKt.sourceInformation(r4, "C(InlineChildren)N(text,inlineContents)*69@2714L269,69@2649L334:AnnotatedStringResolveInlineContent.kt#423gt5");
        if ((r19 & 6) == 0) goto L5;
        int r5 = r19;
    L11:
        if ((r19 & 48) == 0) goto L13;
    L17:
        int r8 = 0;
        if ((r5 & 19) == 18) goto L20;
        boolean r6 = true;
    L22:
        if (r4.shouldExecute(r6, r5 & 1) == true) goto L24;
        r4.skipToGroupEnd();
    L48:
        ScopeUpdateScope r3 = r4.endRestartGroup();
        if (r3 == null) goto L55;
        r3.updateScope(new AnnotatedStringResolveInlineContentKt$$ExternalSyntheticLambda0(r16, r17, r19));
        return;
    L55:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventStart(-1794596951, r5, -1, "androidx.compose.foundation.text.InlineChildren (AnnotatedStringResolveInlineContent.kt:67)");
    L26:
        int r7 = r17.size();
        int r9 = 0;
    L27:
        if (r9 >= r7) goto L45;
        AnnotatedString.Range<Function3<String, Composer, Integer, Unit>> r10 = r17.get(r9);
        Function3 r11 = (Function3) r10.component1();
        int r12 = r10.component2();
        int r13 = r10.component3();
        ComposerKt.sourceInformationMarkerStart(r4, -557969248, "CC(remember):AnnotatedStringResolveInlineContent.kt#9igjgp");
        AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1 r14 = r4.rememberedValue();
        if (r14 != Composer.Companion.getEmpty()) goto L31;
        r14 = AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1.INSTANCE;
        r4.updateRememberedValue(r14);
    L31:
        MeasurePolicy r15 = (MeasurePolicy) r14;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        Modifier r110 = Modifier.Companion;
        int r111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r4, r8));
        CompositionLocalMap r112 = r4.getCurrentCompositionLocalMap();
        Modifier r113 = ComposedModifierKt.materializeModifier(r4, r110);
        Function0 r114 = ComposeUiNode.Companion.getConstructor();
        int r115 = r8;
        ComposerKt.sourceInformationMarkerStart(r4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L34;
        ComposablesKt.invalidApplier();
    L34:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L37;
        r4.createNode(r114);
    L38:
        Composer r20 = Updater.constructor-impl(r4);
        Updater.set-impl(r20, r15, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r20, r112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r20.getInserting() == false) goto L41;
    L42:
        r20.updateRememberedValue(Integer.valueOf(r111));
        r20.apply(Integer.valueOf(r111), r116);
    L43:
        Updater.set-impl(r20, r113, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, 374106383, "C69@2668L42:AnnotatedStringResolveInlineContent.kt#423gt5");
        r11.invoke(r16.subSequence(r12, r13).getText(), r4, Integer.valueOf(r115));
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r9 = r9 + 1;
        r8 = r115;
        goto L27
    L41:
        if (Intrinsics.areEqual(r20.rememberedValue(), Integer.valueOf(r111)) == true) goto L43;
    L37:
        r4.useNode();
        goto L38
    L45:
        if (ComposerKt.isTraceInProgress() == false) goto L48;
        ComposerKt.traceEventEnd();
        goto L48
    L20:
        r6 = false;
        goto L22
    L13:
        if (r4.changedInstance(r17) == false) goto L15;
        int r21 = 32;
    L16:
        r5 = r5 | r21;
        goto L17
    L15:
        r21 = 16;
        goto L16
    L5:
        if (r4.changed(r16) == false) goto L7;
        int r22 = 4;
    L8:
        r5 = r22 | r19;
        goto L11
    L7:
        r22 = 2;
        goto L8
    }

    static {
        EmptyInlineContent = new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }
}
