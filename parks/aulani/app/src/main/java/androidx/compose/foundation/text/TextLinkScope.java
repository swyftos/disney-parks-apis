package androidx.compose.foundation.text;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.LinkInteractionListener;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextLinkStyles;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: TextLinkScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u001f\u001a\u00020 *\u00020 2\u0010\u0010!\u001a\f\u0012\u0004\u0012\u00020#0\"j\u0002`$H\u0002J\u001e\u0010%\u001a\u00020 *\u00020 2\u0010\u0010!\u001a\f\u0012\u0004\u0012\u00020#0\"j\u0002`$H\u0002J\u001c\u0010&\u001a\u0004\u0018\u00010'2\u0010\u0010!\u001a\f\u0012\u0004\u0012\u00020#0\"j\u0002`$H\u0002J\u001c\u0010(\u001a\u0004\u0018\u00010)2\u0010\u0010!\u001a\f\u0012\u0004\u0012\u00020#0\"j\u0002`$H\u0002J0\u0010*\u001a\u0010\u0012\u0004\u0012\u00020#\u0018\u00010\"j\u0004\u0018\u0001`$2\u0010\u0010!\u001a\f\u0012\u0004\u0012\u00020#0\"j\u0002`$2\u0006\u0010\n\u001a\u00020\tH\u0002J\r\u0010+\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010,J\u001a\u0010-\u001a\u0004\u0018\u00010.*\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002J\u0018\u00100\u001a\u00020\u00182\u0006\u0010!\u001a\u00020#2\u0006\u00101\u001a\u000202H\u0002J\r\u00103\u001a\u00020\u0003H\u0000¢\u0006\u0002\b4J>\u00105\u001a\u00020\u00182\u0016\u00106\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000107\"\u0004\u0018\u00010\u00012\u0017\u00108\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019H\u0003¢\u0006\u0002\u00109R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R/\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\u0005R%\u0010\u0014\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u00190\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006:"}, d2 = {"Landroidx/compose/foundation/text/TextLinkScope;", "", "initialText", "Landroidx/compose/ui/text/AnnotatedString;", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;)V", "getInitialText$foundation_release", "()Landroidx/compose/ui/text/AnnotatedString;", "<set-?>", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "getTextLayoutResult", "()Landroidx/compose/ui/text/TextLayoutResult;", "setTextLayoutResult", "(Landroidx/compose/ui/text/TextLayoutResult;)V", "textLayoutResult$delegate", "Landroidx/compose/runtime/MutableState;", "text", "getText$foundation_release", "setText$foundation_release", "annotators", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/TextAnnotatorScope;", "", "Lkotlin/ExtensionFunctionType;", "shouldMeasureLinks", "Lkotlin/Function0;", "", "getShouldMeasureLinks", "()Lkotlin/jvm/functions/Function0;", "textRange", "Landroidx/compose/ui/Modifier;", "link", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/LinkAnnotation;", "Landroidx/compose/foundation/text/LinkRange;", "clipLink", "shapeForRange", "Landroidx/compose/ui/graphics/Shape;", "pathForRangeInRangeCoordinates", "Landroidx/compose/ui/graphics/Path;", "calculateVisibleLinkRange", "LinksComposables", "(Landroidx/compose/runtime/Composer;I)V", "mergeOrUse", "Landroidx/compose/ui/text/SpanStyle;", "other", "handleLink", "uriHandler", "Landroidx/compose/ui/platform/UriHandler;", "applyAnnotators", "applyAnnotators$foundation_release", "StyleAnnotation", "keys", "", "block", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TextLinkScope {
    public static final int $stable = 8;
    private final SnapshotStateList<Function1<TextAnnotatorScope, Unit>> annotators;
    private final AnnotatedString initialText;
    private AnnotatedString text;
    private final MutableState textLayoutResult$delegate;

    public static /* synthetic */ Unit $r8$lambda$139CQEgFHJ4vW8quOc8FPPxz0CI(TextLinkScope r0, AnnotatedString.Range r1, UriHandler r2) {
        return LinksComposables$lambda$19$lambda$14$lambda$13(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$48tG8rn4Y6ZdI8ueQtBu30e5Nug(SemanticsPropertyReceiver r0) {
        return LinksComposables$lambda$19$lambda$12$lambda$11(r0);
    }

    public static /* synthetic */ TextRangeLayoutMeasureResult $r8$lambda$CePw0Dgb0Jz0re2QETVrwMTCPOo(TextLinkScope r0, AnnotatedString.Range r1, TextRangeLayoutMeasureScope r2) {
        return textRange$lambda$5(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$Hun6IpgfgE0lt--Mi-o3p1PEgmQ, reason: not valid java name */
    public static /* synthetic */ IntOffset m1650$r8$lambda$Hun6IpgfgE0ltMio3p1PEgmQ(IntRect r0) {
        return textRange$lambda$5$lambda$4(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$NQ6U7xfTdzdZC2Oevrrj2NFIFnU(TextLinkScope r0, AnnotatedString.Range r1, LinkStateInteractionSourceObserver r2, TextAnnotatorScope r3) {
        return LinksComposables$lambda$19$lambda$18$lambda$17(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$T_Gz4eWo-QbcLBZwPHJyzTNgDoQ, reason: not valid java name */
    public static /* synthetic */ Unit m1651$r8$lambda$T_Gz4eWoQbcLBZwPHJyzTNgDoQ(TextLinkScope r0, AnnotatedString.Range r1, GraphicsLayerScope r2) {
        return clipLink$lambda$7(r0, r1, r2);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$UEUNPsisZaxdzKQYxQFBLfTuv7I(TextLinkScope r0, Function1 r1, DisposableEffectScope r2) {
        return StyleAnnotation$lambda$24$lambda$23(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$XxeuyA7ljdVX8-yXVQaV21rTY-M, reason: not valid java name */
    public static /* synthetic */ Unit m1652$r8$lambda$XxeuyA7ljdVX8yXVQaV21rTYM(TextLinkScope r0, Object[] r1, Function1 r2, int r3, Composer r4, int r5) {
        return StyleAnnotation$lambda$25(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ IntOffset $r8$lambda$bFH0xsD5Cq_rqojeo9PQOrqydHQ() {
        return textRange$lambda$5$lambda$2();
    }

    public static /* synthetic */ IntOffset $r8$lambda$jN6Uz4rJsD3nrJQMLJazgmyUKPQ() {
        return textRange$lambda$5$lambda$3();
    }

    public static /* synthetic */ List $r8$lambda$nb3Lqw2aqBM1_hXIV6elWkR755g(AnnotatedString.Range r0) {
        return _init_$lambda$0(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$pC134CeiGs5oGt6GK5naD-fA1ak, reason: not valid java name */
    public static /* synthetic */ Unit m1653$r8$lambda$pC134CeiGs5oGt6GK5naDfA1ak(TextLinkScope r0, int r1, Composer r2, int r3) {
        return LinksComposables$lambda$20(r0, r1, r2, r3);
    }

    public static /* synthetic */ boolean $r8$lambda$xnHeAaN6lofupp3jUA_gVs3C97Q(TextLinkScope r0) {
        return _get_shouldMeasureLinks_$lambda$1(r0);
    }

    static {
    }

    private static final Unit LinksComposables$lambda$20(TextLinkScope r0, int r1, Composer r2, int r3) {
        r0.LinksComposables(r2, RecomposeScopeImplKt.updateChangedFlags(r1 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit StyleAnnotation$lambda$25(TextLinkScope r0, Object[] r1, Function1 r2, int r3, Composer r4, int r5) {
        r0.StyleAnnotation(r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    public TextLinkScope(AnnotatedString r3) {
        this.initialText = r3;
        this.textLayoutResult$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.text = r3.flatMapAnnotations(new TextLinkScope$$ExternalSyntheticLambda6());
        this.annotators = SnapshotStateKt.mutableStateListOf();
    }

    public static final /* synthetic */ SnapshotStateList access$getAnnotators$p(TextLinkScope r0) {
        return r0.annotators;
    }

    public final AnnotatedString getInitialText$foundation_release() {
        return this.initialText;
    }

    public final TextLayoutResult getTextLayoutResult() {
        return (TextLayoutResult) this.textLayoutResult$delegate.getValue();
    }

    public final void setTextLayoutResult(TextLayoutResult r1) {
        this.textLayoutResult$delegate.setValue(r1);
    }

    public final AnnotatedString getText$foundation_release() {
        return this.text;
    }

    public final void setText$foundation_release(AnnotatedString r1) {
        this.text = r1;
    }

    private static final List _init_$lambda$0(AnnotatedString.Range r27) {
        if ((r27.getItem() instanceof LinkAnnotation) == false) goto L12;
        Object r0 = r27.getItem();
        Intrinsics.checkNotNull(r0, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
        if (TextLinkScopeKt.access$isNullOrEmpty(((LinkAnnotation) r0).getStyles()) == true) goto L12;
        AnnotatedString.Range[] r1 = new AnnotatedString.Range[2];
        r1[0] = r27;
        Object r4 = r27.getItem();
        Intrinsics.checkNotNull(r4, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
        TextLinkStyles r3 = ((LinkAnnotation) r4).getStyles();
        if (r3 == null) goto L10;
        SpanStyle r5 = r3.getStyle();
        if (r5 == null) goto L10;
    L11:
        r1[1] = new AnnotatedString.Range(r5, r27.getStart(), r27.getEnd());
        ArrayList r2 = CollectionsKt.arrayListOf(r1);
    L14:
        return r2;
    L10:
        r5 = new SpanStyle(0, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, 65535, null);
    L12:
        r2 = CollectionsKt.arrayListOf(new AnnotatedString.Range[]{r27});
        goto L14
    }

    private static final boolean _get_shouldMeasureLinks_$lambda$1(TextLinkScope r1) {
        AnnotatedString r0 = r1.text;
        TextLayoutResult r2 = r1.getTextLayoutResult();
        if (r2 == null) goto L7;
        TextLayoutInput r3 = r2.getLayoutInput();
        if (r3 == null) goto L7;
        AnnotatedString r4 = r3.getText();
    L9:
        return Intrinsics.areEqual(r0, r4);
    L7:
        r4 = null;
        goto L9
    }

    public final Function0<Boolean> getShouldMeasureLinks() {
        return new TextLinkScope$$ExternalSyntheticLambda11(this);
    }

    private final Modifier textRange(Modifier r3, final AnnotatedString.Range<LinkAnnotation> r4) {
        return r3.then(new TextRangeLayoutModifier(new TextLinkScope$$ExternalSyntheticLambda12(this, r4)));
    }

    private static final TextRangeLayoutMeasureResult textRange$lambda$5(TextLinkScope r2, AnnotatedString.Range r3, TextRangeLayoutMeasureScope r4) {
        TextLayoutResult r0 = r2.getTextLayoutResult();
        if (r0 == null) goto L5;
        AnnotatedString.Range<LinkAnnotation> r5 = r2.calculateVisibleLinkRange(r3, r0);
        if (r5 == null) goto L9;
        final IntRect r6 = IntRectKt.roundToIntRect(r0.getPathForRange(r5.getStart(), r5.getEnd()).getBounds());
        return r4.layout(r6.getWidth(), r6.getHeight(), new TextLinkScope$$ExternalSyntheticLambda3(r6));
    L9:
        return r4.layout(0, 0, new TextLinkScope$$ExternalSyntheticLambda2());
    L5:
        return r4.layout(0, 0, new TextLinkScope$$ExternalSyntheticLambda1());
    }

    private static final IntOffset textRange$lambda$5$lambda$2() {
        return IntOffset.box-impl(IntOffset.Companion.getZero-nOcc-ac());
    }

    private static final IntOffset textRange$lambda$5$lambda$3() {
        return IntOffset.box-impl(IntOffset.Companion.getZero-nOcc-ac());
    }

    private static final IntOffset textRange$lambda$5$lambda$4(IntRect r2) {
        return IntOffset.box-impl(r2.getTopLeft-nOcc-ac());
    }

    private final Modifier clipLink(Modifier r2, final AnnotatedString.Range<LinkAnnotation> r3) {
        return GraphicsLayerModifierKt.graphicsLayer(r2, new TextLinkScope$$ExternalSyntheticLambda0(this, r3));
    }

    private static final Unit clipLink$lambda$7(TextLinkScope r0, AnnotatedString.Range r1, GraphicsLayerScope r2) {
        Shape r3 = r0.shapeForRange(r1);
        if (r3 == null) goto L6;
        r2.setShape(r3);
        r2.setClip(true);
    L6:
        return Unit.INSTANCE;
    }

    private final Shape shapeForRange(AnnotatedString.Range<LinkAnnotation> r1) {
        final Path r0 = pathForRangeInRangeCoordinates(r1);
        if (r0 == null) goto L5;
        Shape r2 = new TextLinkScope$shapeForRange$1$1(r0);
    L7:
        return r2;
    L5:
        r2 = null;
        goto L7
    }

    private final Path pathForRangeInRangeCoordinates(AnnotatedString.Range<LinkAnnotation> r8) {
        if (((Boolean) getShouldMeasureLinks().invoke()).booleanValue() == true) goto L5;
        return null;
    L5:
        TextLayoutResult r0 = getTextLayoutResult();
        if (r0 == null) goto L16;
        AnnotatedString.Range<LinkAnnotation> r7 = calculateVisibleLinkRange(r8, r0);
        if (r7 != null) goto L10;
        return null;
    L10:
        Path r9 = r0.getPathForRange(r7.getStart(), r7.getEnd());
        Rect r1 = r0.getBoundingBox(r7.getStart());
        Rect r2 = r0.getBoundingBox(r7.getEnd() - 1);
        if (r0.getLineForOffset(r7.getStart()) != r0.getLineForOffset(r7.getEnd() - 1)) goto L13;
        float r10 = Math.min(r2.getLeft(), r1.getLeft());
    L14:
        float r3 = r1.getTop();
        r9.translate-k-4lQ0M(Offset.constructor-impl(Offset.constructor-impl((Float.floatToRawIntBits(r10) << 32) | (Float.floatToRawIntBits(r3) & 4294967295L)) ^ (-9223372034707292160L)));
        return r9;
    L13:
        r10 = 0.0f;
        goto L14
    L16:
        return null;
    }

    private final AnnotatedString.Range<LinkAnnotation> calculateVisibleLinkRange(AnnotatedString.Range<LinkAnnotation> r8, TextLayoutResult r9) {
        int r7 = TextLayoutResult.getLineEnd$default(r9, r9.getLineCount() - 1, false, 2, null);
        if (r8.getStart() < r7) goto L5;
        return null;
    L5:
        return AnnotatedString.Range.copy$default(r8, null, 0, Math.min(r8.getEnd(), r7), null, 11, null);
    }

    public final void LinksComposables(Composer r29, final int r30) {
        Composer r3 = r29.startRestartGroup(1154651354);
        ComposerKt.sourceInformation(r3, "C(LinksComposables)215@9182L7:TextLinkScope.kt#423gt5");
        if ((r30 & 6) == 0) goto L5;
        int r4 = r30;
    L10:
        int r7 = 1;
        if ((r4 & 3) == 2) goto L13;
        boolean r6 = true;
    L15:
        if (r3.shouldExecute(r6, r4 & 1) == true) goto L17;
        r3.skipToGroupEnd();
    L71:
        ScopeUpdateScope r2 = r3.endRestartGroup();
        if (r2 == null) goto L78;
        r2.updateScope(new TextLinkScope$$ExternalSyntheticLambda10(this, r30));
        return;
    L78:
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(1154651354, r4, -1, "androidx.compose.foundation.text.TextLinkScope.LinksComposables (TextLinkScope.kt:214)");
    L19:
        CompositionLocal r5 = CompositionLocalsKt.getLocalUriHandler();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r8 = r3.consume(r5);
        ComposerKt.sourceInformationMarkerEnd(r3);
        final UriHandler r9 = (UriHandler) r8;
        AnnotatedString r10 = this.text;
        List r11 = r10.getLinkAnnotations(0, r10.length());
        int r12 = r11.size();
        int r13 = 0;
    L20:
        if (r13 >= r12) goto L68;
        final AnnotatedString.Range<LinkAnnotation> r14 = (AnnotatedString.Range) r11.get(r13);
        if (r14.getStart() == r14.getEnd()) goto L65;
        r3.startReplaceGroup(725478935);
        ComposerKt.sourceInformation(r3, "220@9372L39,224@9514L180,234@10047L38,222@9429L701");
        ComposerKt.sourceInformationMarkerStart(r3, 854684939, "CC(remember):TextLinkScope.kt#9igjgp");
        Object r15 = r3.rememberedValue();
        if (r15 != Composer.Companion.getEmpty()) goto L26;
        r15 = InteractionSourceKt.MutableInteractionSource();
        r3.updateRememberedValue(r15);
    L26:
        MutableInteractionSource r16 = (MutableInteractionSource) r15;
        ComposerKt.sourceInformationMarkerEnd(r3);
        Modifier r17 = clipLink((Modifier) Modifier.Companion, r14);
        ComposerKt.sourceInformationMarkerStart(r3, 854689624, "CC(remember):TextLinkScope.kt#9igjgp");
        Object r18 = r3.rememberedValue();
        if (r18 != Composer.Companion.getEmpty()) goto L29;
        r18 = new TextLinkScope$$ExternalSyntheticLambda7();
        r3.updateRememberedValue(r18);
    L29:
        ComposerKt.sourceInformationMarkerEnd(r3);
        SpanStyle r19 = null;
        Modifier r20 = PointerIconKt.pointerHoverIcon$default(HoverableKt.hoverable$default(textRange(SemanticsModifierKt.semantics$default(r17, false, (Function1) r18, r7, null), r14), r16, false, 2, null), PointerIcon.Companion.getHand(), false, 2, null);
        ComposerKt.sourceInformationMarkerStart(r3, 854706538, "CC(remember):TextLinkScope.kt#9igjgp");
        boolean r110 = (r3.changedInstance(this) | r3.changed(r14)) | r3.changedInstance(r9);
        Object r111 = r3.rememberedValue();
        if (r110 == false) goto L32;
    L33:
        r111 = new TextLinkScope$$ExternalSyntheticLambda8(this, r14, r9);
        r3.updateRememberedValue(r111);
    L34:
        ComposerKt.sourceInformationMarkerEnd(r3);
        BoxKt.Box(ClickableKt.m396combinedClickableauXiCPI$default(r20, r16, null, false, null, null, null, null, null, false, (Function0) r111, 508, null), r3, 0);
        if (TextLinkScopeKt.access$isNullOrEmpty(((LinkAnnotation) r14.getItem()).getStyles()) == true) goto L63;
        r3.startReplaceGroup(726303039);
        ComposerKt.sourceInformation(r3, "243@10493L110,246@10645L51,246@10624L72,256@11137L1144,248@10718L1563");
        ComposerKt.sourceInformationMarkerStart(r3, 854720882, "CC(remember):TextLinkScope.kt#9igjgp");
        Object r112 = r3.rememberedValue();
        if (r112 != Composer.Companion.getEmpty()) goto L39;
        r112 = new LinkStateInteractionSourceObserver(r16);
        r3.updateRememberedValue(r112);
    L39:
        final LinkStateInteractionSourceObserver r113 = (LinkStateInteractionSourceObserver) r112;
        ComposerKt.sourceInformationMarkerEnd(r3);
        Unit r114 = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r3, 854725687, "CC(remember):TextLinkScope.kt#9igjgp");
        TextLinkScope$LinksComposables$1$3$1 r115 = r3.rememberedValue();
        if (r115 != Composer.Companion.getEmpty()) goto L42;
        r115 = new TextLinkScope$LinksComposables$1$3$1(r113, null);
        r3.updateRememberedValue(r115);
    L42:
        ComposerKt.sourceInformationMarkerEnd(r3);
        EffectsKt.LaunchedEffect(r114, (Function2) r115, r3, 6);
        Boolean r116 = Boolean.valueOf(r113.isHovered());
        Boolean r117 = Boolean.valueOf(r113.isFocused());
        Boolean r21 = Boolean.valueOf(r113.isPressed());
        TextLinkStyles r118 = ((LinkAnnotation) r14.getItem()).getStyles();
        if (r118 == null) goto L45;
        SpanStyle r22 = r118.getStyle();
    L46:
        TextLinkStyles r119 = ((LinkAnnotation) r14.getItem()).getStyles();
        if (r119 == null) goto L49;
        SpanStyle r23 = r119.getFocusedStyle();
    L50:
        TextLinkStyles r120 = ((LinkAnnotation) r14.getItem()).getStyles();
        if (r120 == null) goto L53;
        SpanStyle r24 = r120.getHoveredStyle();
    L54:
        TextLinkStyles r121 = ((LinkAnnotation) r14.getItem()).getStyles();
        if (r121 == null) goto L57;
        r19 = r121.getPressedStyle();
    L57:
        Object[] r25 = {r116, r117, r21, r22, r23, r24, r19};
        ComposerKt.sourceInformationMarkerStart(r3, 854742524, "CC(remember):TextLinkScope.kt#9igjgp");
        boolean r122 = r3.changedInstance(this) | r3.changed(r14);
        Object r123 = r3.rememberedValue();
        if (r122 == false) goto L60;
    L61:
        r123 = new TextLinkScope$$ExternalSyntheticLambda9(this, r14, r113);
        r3.updateRememberedValue(r123);
    L62:
        ComposerKt.sourceInformationMarkerEnd(r3);
        StyleAnnotation(r25, (Function1) r123, r3, (r4 << 6) & 896);
        r3.endReplaceGroup();
    L64:
        r3.endReplaceGroup();
    L66:
        r13 = r13 + 1;
        r7 = 1;
        goto L20
    L60:
        if (r123 != Composer.Companion.getEmpty()) goto L62;
    L53:
        r24 = null;
        goto L54
    L49:
        r23 = null;
        goto L50
    L45:
        r22 = null;
        goto L46
    L63:
        r3.startReplaceGroup(728331710);
        r3.endReplaceGroup();
        goto L64
    L32:
        if (r111 != Composer.Companion.getEmpty()) goto L34;
    L65:
        r3.startReplaceGroup(728345598);
        r3.endReplaceGroup();
        goto L66
    L68:
        if (ComposerKt.isTraceInProgress() == false) goto L71;
        ComposerKt.traceEventEnd();
        goto L71
    L13:
        r6 = false;
        goto L15
    L5:
        if (r3.changedInstance(this) == false) goto L7;
        int r26 = 4;
    L8:
        r4 = r26 | r30;
        goto L10
    L7:
        r26 = 2;
        goto L8
    }

    private static final Unit LinksComposables$lambda$19$lambda$12$lambda$11(SemanticsPropertyReceiver r2) {
        r2.set(SemanticsProperties.INSTANCE.getLinkTestMarker(), Unit.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit LinksComposables$lambda$19$lambda$14$lambda$13(TextLinkScope r0, AnnotatedString.Range r1, UriHandler r2) {
        r0.handleLink((LinkAnnotation) r1.getItem(), r2);
        return Unit.INSTANCE;
    }

    private static final Unit LinksComposables$lambda$19$lambda$18$lambda$17(TextLinkScope r3, AnnotatedString.Range r4, LinkStateInteractionSourceObserver r5, TextAnnotatorScope r6) {
        TextLinkStyles r0 = ((LinkAnnotation) r4.getItem()).getStyles();
        SpanStyle r1 = null;
        if (r0 == null) goto L5;
        SpanStyle r2 = r0.getStyle();
    L7:
        if (r5.isFocused() == false) goto L11;
        TextLinkStyles r7 = ((LinkAnnotation) r4.getItem()).getStyles();
        if (r7 == null) goto L11;
        SpanStyle r8 = r7.getFocusedStyle();
    L12:
        SpanStyle r9 = r3.mergeOrUse(r2, r8);
        if (r5.isHovered() == false) goto L17;
        TextLinkStyles r10 = ((LinkAnnotation) r4.getItem()).getStyles();
        if (r10 == null) goto L17;
        SpanStyle r11 = r10.getHoveredStyle();
    L18:
        SpanStyle r12 = r3.mergeOrUse(r9, r11);
        if (r5.isPressed() == false) goto L23;
        TextLinkStyles r13 = ((LinkAnnotation) r4.getItem()).getStyles();
        if (r13 == null) goto L23;
        r1 = r13.getPressedStyle();
    L23:
        r6.replaceStyle(r4, r3.mergeOrUse(r12, r1));
        return Unit.INSTANCE;
    L17:
        r11 = null;
    L11:
        r8 = null;
        goto L12
    L5:
        r2 = null;
        goto L7
    }

    private final SpanStyle mergeOrUse(SpanStyle r1, SpanStyle r2) {
        if (r1 == null) goto L7;
        SpanStyle r0 = r1.merge(r2);
        if (r0 == null) goto L7;
        return r0;
    L7:
        return r2;
    }

    private final void handleLink(LinkAnnotation r1, UriHandler r2) {
        if ((r1 instanceof LinkAnnotation.Url) == false) goto L11;
        LinkInteractionListener r0 = ((LinkAnnotation.Url) r1).getLinkInteractionListener();
        if (r0 == null) goto L17;
        r0.onClick(r1);
        return;
    L17:
        r2.openUri(((LinkAnnotation.Url) r1).getUrl());     // Catch: IllegalArgumentException -> L16
        return;
    L21:
        return;
    L11:
        if ((r1 instanceof LinkAnnotation.Clickable) == false) goto L19;
        LinkInteractionListener r3 = ((LinkAnnotation.Clickable) r1).getLinkInteractionListener();
        if (r3 == null) goto L20;
        r3.onClick(r1);
        return;
    L20:
        return;
    }

    public final AnnotatedString applyAnnotators$foundation_release() {
        if (this.annotators.isEmpty() == false) goto L5;
        AnnotatedString r0 = this.text;
    L9:
        this.text = r0;
        return r0;
    L5:
        TextAnnotatorScope r1 = new TextAnnotatorScope(this.text);
        List r2 = this.annotators;
        int r3 = r2.size();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L8;
        ((Function1) r2.get(r4)).invoke(r1);
        r4 = r4 + 1;
        goto L6
    L8:
        r0 = r1.getStyledText();
        goto L9
    }

    private final void StyleAnnotation(final Object[] r9, final Function1<? super TextAnnotatorScope, Unit> r10, Composer r11, final int r12) {
        Composer r13 = r11.startRestartGroup(-2083052099);
        ComposerKt.sourceInformation(r13, "C(StyleAnnotation)N(keys,block)316@13856L89,316@13825L120:TextLinkScope.kt#423gt5");
        if ((r12 & 48) == 0) goto L5;
        int r1 = r12;
    L11:
        if ((r12 & 384) == 0) goto L13;
    L17:
        r13.startMovableGroup(-358305778, Integer.valueOf(r9.length));
        if (r13.changed(r9.length) == false) goto L20;
        int r3 = 4;
    L21:
        int r2 = r1 | r3;
        int r4 = r9.length;
        int r6 = 0;
    L22:
        if (r6 >= r4) goto L28;
        if (r13.changedInstance(r9[r6]) == false) goto L26;
        int r7 = 4;
    L27:
        r2 = r2 | r7;
        r6 = r6 + 1;
        goto L22
    L26:
        r7 = 0;
        goto L27
    L28:
        r13.endMovableGroup();
        if ((r2 & 14) != 0) goto L31;
        r2 = r2 | 2;
    L31:
        boolean r8 = true;
        if ((r2 & 147) == 146) goto L34;
        boolean r5 = true;
    L36:
        if (r13.shouldExecute(r5, r2 & 1) == true) goto L38;
        r13.skipToGroupEnd();
    L53:
        ScopeUpdateScope r14 = r13.endRestartGroup();
        if (r14 == null) goto L60;
        r14.updateScope(new TextLinkScope$$ExternalSyntheticLambda5(this, r9, r10, r12));
        return;
    L60:
        return;
    L38:
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventStart(-2083052099, r2, -1, "androidx.compose.foundation.text.TextLinkScope.StyleAnnotation (TextLinkScope.kt:315)");
    L40:
        SpreadBuilder r0 = new SpreadBuilder(2);
        r0.add(r10);
        r0.addSpread(r9);
        Object[] r15 = r0.toArray(new Object[r0.size()]);
        ComposerKt.sourceInformationMarkerStart(r13, -358302570, "CC(remember):TextLinkScope.kt#9igjgp");
        boolean r16 = r13.changedInstance(this);
        if ((r2 & 112) == 32) goto L44;
        r8 = false;
    L44:
        boolean r17 = r16 | r8;
        Object r18 = r13.rememberedValue();
        if (r17 == false) goto L47;
    L48:
        r18 = new TextLinkScope$$ExternalSyntheticLambda4(this, r10);
        r13.updateRememberedValue(r18);
    L49:
        ComposerKt.sourceInformationMarkerEnd(r13);
        EffectsKt.DisposableEffect(r15, (Function1) r18, r13, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L53;
        ComposerKt.traceEventEnd();
        goto L53
    L47:
        if (r18 != Composer.Companion.getEmpty()) goto L49;
    L34:
        r5 = false;
        goto L36
    L20:
        r3 = 0;
        goto L21
    L13:
        if (r13.changedInstance(this) == false) goto L15;
        int r19 = 256;
    L16:
        r1 = r1 | r19;
        goto L17
    L15:
        r19 = 128;
        goto L16
    L5:
        if (r13.changedInstance(r10) == false) goto L7;
        int r20 = 32;
    L8:
        r1 = r20 | r12;
        goto L11
    L7:
        r20 = 16;
        goto L8
    }

    private static final DisposableEffectResult StyleAnnotation$lambda$24$lambda$23(final TextLinkScope r0, final Function1 r1, DisposableEffectScope r2) {
        r0.annotators.add(r1);
        return new TextLinkScope$StyleAnnotation$lambda$24$lambda$23$$inlined$onDispose$1(r0, r1);
    }
}
