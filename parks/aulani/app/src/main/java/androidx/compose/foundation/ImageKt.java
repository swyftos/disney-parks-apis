package androidx.compose.foundation;

import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.PainterModifierKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.painter.BitmapPainterKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Image.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a_\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0017\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u001a¨\u0006\u001b"}, d2 = {"Image", "", "bitmap", "Landroidx/compose/ui/graphics/ImageBitmap;", "contentDescription", "", "modifier", "Landroidx/compose/ui/Modifier;", "alignment", "Landroidx/compose/ui/Alignment;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "(Landroidx/compose/ui/graphics/ImageBitmap;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;Landroidx/compose/runtime/Composer;II)V", "filterQuality", "Landroidx/compose/ui/graphics/FilterQuality;", "Image-5h-nEew", "(Landroidx/compose/ui/graphics/ImageBitmap;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;ILandroidx/compose/runtime/Composer;II)V", "imageVector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;Landroidx/compose/runtime/Composer;II)V", "painter", "Landroidx/compose/ui/graphics/painter/Painter;", "(Landroidx/compose/ui/graphics/painter/Painter;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ImageKt {
    /* JADX INFO: renamed from: $r8$lambda$FSm9a_aCw4xkjpr4gfsTb-pT0hk, reason: not valid java name */
    public static /* synthetic */ Unit m424$r8$lambda$FSm9a_aCw4xkjpr4gfsTbpT0hk(String r0, SemanticsPropertyReceiver r1) {
        return Image$lambda$2$lambda$1(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$IhhRzgo1eQY1EFUhaqLo9RdqXA0(Painter r0, String r1, Modifier r2, Alignment r3, ContentScale r4, float r5, ColorFilter r6, int r7, int r8, Composer r9, int r10) {
        return Image$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    private static final Unit Image$lambda$4(Painter r11, String r12, Modifier r13, Alignment r14, ContentScale r15, float r16, ColorFilter r17, int r18, int r19, Composer r20, int r21) {
        Image(r11, r12, r13, r14, r15, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Consider usage of the Image composable that consumes an optional FilterQuality parameter", replaceWith = @ReplaceWith(expression = "Image(bitmap, contentDescription, modifier, alignment, contentScale, alpha, colorFilter, DefaultFilterQuality)", imports = {"androidx.compose.foundation", "androidx.compose.ui.graphics.DefaultAlpha", "androidx.compose.ui.Alignment", "androidx.compose.ui.graphics.drawscope.DrawScope.Companion.DefaultFilterQuality", "androidx.compose.ui.layout.ContentScale.Fit"}))
    public static final /* synthetic */ void Image(ImageBitmap r14, String r15, Modifier r16, Alignment r17, ContentScale r18, float r19, ColorFilter r20, Composer r21, int r22, int r23) {
        ComposerKt.sourceInformationMarkerStart(r21, -2123228673, "C(Image)N(bitmap,contentDescription,modifier,alignment,contentScale,alpha,colorFilter)99@4665L178:Image.kt#71ulvw");
        if ((r23 & 4) == 0) goto L5;
        Modifier r5 = (Modifier) Modifier.Companion;
    L7:
        if ((r23 & 8) == 0) goto L9;
        Alignment r6 = Alignment.Companion.getCenter();
    L11:
        if ((r23 & 16) == 0) goto L13;
        ContentScale r7 = ContentScale.Companion.getFit();
    L15:
        if ((r23 & 32) == 0) goto L17;
        float r8 = 1.0f;
    L19:
        if ((r23 & 64) == 0) goto L21;
        ColorFilter r9 = null;
    L23:
        if (ComposerKt.isTraceInProgress() == false) goto L25;
        ComposerKt.traceEventStart(-2123228673, r22, -1, "androidx.compose.foundation.Image (Image.kt:98)");
    L25:
        m425Image5hnEew(r14, r15, r5, r6, r7, r8, r9, FilterQuality.Companion.getLow-f-v9h1I(), r21, r22 & 4194302, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L28;
        ComposerKt.traceEventEnd();
    L28:
        ComposerKt.sourceInformationMarkerEnd(r21);
        return;
    L21:
        r9 = r20;
        goto L23
    L17:
        r8 = r19;
        goto L19
    L13:
        r7 = r18;
        goto L15
    L9:
        r6 = r17;
        goto L11
    L5:
        r5 = r16;
        goto L7
    }

    /* JADX INFO: renamed from: Image-5h-nEew, reason: not valid java name */
    public static final void m425Image5hnEew(ImageBitmap r17, String r18, Modifier r19, Alignment r20, ContentScale r21, float r22, ColorFilter r23, int r24, Composer r25, int r26, int r27) {
        ComposerKt.sourceInformationMarkerStart(r25, -1396260732, "C(Image)N(bitmap,contentDescription,modifier,alignment,contentScale,alpha,colorFilter,filterQuality:c#ui.graphics.FilterQuality)157@7327L73,158@7405L249:Image.kt#71ulvw");
        if ((r27 & 4) == 0) goto L5;
        Modifier r2 = (Modifier) Modifier.Companion;
    L7:
        if ((r27 & 8) == 0) goto L9;
        Alignment r4 = Alignment.Companion.getCenter();
    L11:
        if ((r27 & 16) == 0) goto L13;
        ContentScale r5 = ContentScale.Companion.getFit();
    L15:
        if ((r27 & 32) == 0) goto L17;
        float r6 = 1.0f;
    L19:
        if ((r27 & 64) == 0) goto L21;
        ColorFilter r8 = null;
    L23:
        if ((r27 & 128) == 0) goto L25;
        int r14 = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
    L27:
        if (ComposerKt.isTraceInProgress() == false) goto L29;
        ComposerKt.traceEventStart(-1396260732, r26, -1, "androidx.compose.foundation.Image (Image.kt:156)");
    L29:
        ComposerKt.sourceInformationMarkerStart(r25, -1776754419, "CC(remember):Image.kt#9igjgp");
        boolean r1 = r25.changed(r17);
        Object r3 = r25.rememberedValue();
        if (r1 == false) goto L32;
    L33:
        r3 = BitmapPainterKt.BitmapPainter-QZhYCtY$default(r17, 0, 0, r14, 6, null);
        r25.updateRememberedValue(r3);
    L34:
        ComposerKt.sourceInformationMarkerEnd(r25);
        ColorFilter r7 = r8;
        Alignment r9 = r4;
        ContentScale r10 = r5;
        float r11 = r6;
        Image((BitmapPainter) r3, r18, r2, r9, r10, r11, r7, r25, r26 & 4194288, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L37;
        ComposerKt.traceEventEnd();
    L37:
        ComposerKt.sourceInformationMarkerEnd(r25);
        return;
    L32:
        if (r3 != Composer.Companion.getEmpty()) goto L34;
    L25:
        r14 = r24;
        goto L27
    L21:
        r8 = r23;
        goto L23
    L17:
        r6 = r22;
        goto L19
    L13:
        r5 = r21;
        goto L15
    L9:
        r4 = r20;
        goto L11
    L5:
        r2 = r19;
        goto L7
    }

    public static final void Image(ImageVector r10, String r11, Modifier r12, Alignment r13, ContentScale r14, float r15, ColorFilter r16, Composer r17, int r18, int r19) {
        ComposerKt.sourceInformationMarkerStart(r17, 1595907091, "C(Image)N(imageVector,contentDescription,modifier,alignment,contentScale,alpha,colorFilter)203@9457L34,202@9432L270:Image.kt#71ulvw");
        if ((r19 & 4) == 0) goto L6;
        r12 = (Modifier) Modifier.Companion;
    L6:
        if ((r19 & 8) == 0) goto L8;
        r13 = Alignment.Companion.getCenter();
    L8:
        Alignment r3 = r13;
        if ((r19 & 16) == 0) goto L11;
        r14 = ContentScale.Companion.getFit();
    L11:
        ContentScale r4 = r14;
        if ((r19 & 32) == 0) goto L14;
        r15 = 1.0f;
    L14:
        float r5 = r15;
        if ((r19 & 64) == 0) goto L17;
        ColorFilter r6 = null;
    L19:
        if (ComposerKt.isTraceInProgress() == false) goto L21;
        ComposerKt.traceEventStart(1595907091, r18, -1, "androidx.compose.foundation.Image (Image.kt:202)");
    L21:
        Image(VectorPainterKt.rememberVectorPainter(r10, r17, r18 & 14), r11, r12, r3, r4, r5, r6, r17, (((((VectorPainter.$stable | (r18 & 112)) | (r18 & 896)) | (r18 & 7168)) | (57344 & r18)) | (458752 & r18)) | (3670016 & r18), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L24;
        ComposerKt.traceEventEnd();
    L24:
        ComposerKt.sourceInformationMarkerEnd(r17);
        return;
    L17:
        r6 = r16;
        goto L19
    }

    public static final void Image(final Painter r20, final String r21, Modifier r22, Alignment r23, ContentScale r24, float r25, ColorFilter r26, Composer r27, final int r28, final int r29) {
        Composer r1 = r27.startRestartGroup(1142754848);
        ComposerKt.sourceInformation(r1, "C(Image)N(painter,contentDescription,modifier,alignment,contentScale,alpha,colorFilter)271@12440L88,260@12135L393:Image.kt#71ulvw");
        if ((r29 & 1) == 0) goto L5;
        int r3 = r28 | 6;
        Painter r10 = r20;
    L14:
        if ((r29 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L23:
        int r4 = r29 & 4;
        if (r4 == 0) goto L27;
        r3 = r3 | 384;
    L33:
        Modifier r6 = r22;
    L34:
        int r7 = r29 & 8;
        if (r7 == 0) goto L38;
        r3 = r3 | 3072;
    L44:
        Alignment r9 = r23;
    L45:
        int r11 = r29 & 16;
        if (r11 == 0) goto L49;
        r3 = r3 | 24576;
    L56:
        int r13 = r29 & 32;
        if (r13 == 0) goto L60;
        r3 = r3 | 196608;
    L66:
        float r14 = r25;
    L67:
        int r15 = r29 & 64;
        if (r15 == 0) goto L70;
        r3 = r3 | 1572864;
        ColorFilter r5 = r26;
    L78:
        if ((r3 & 599187) == 599186) goto L80;
        boolean r0 = true;
    L82:
        if (r1.shouldExecute(r0, r3 & 1) == false) goto L132;
        if (r4 == 0) goto L85;
        r6 = (Modifier) Modifier.Companion;
    L85:
        if (r7 == 0) goto L87;
        Alignment r12 = Alignment.Companion.getCenter();
    L88:
        if (r11 == 0) goto L90;
        ContentScale r16 = ContentScale.Companion.getFit();
        int r2 = r13;
    L91:
        if (r2 == 0) goto L94;
        r14 = 1.0f;
    L94:
        if (r15 == 0) goto L96;
        ColorFilter r17 = null;
    L98:
        if (ComposerKt.isTraceInProgress() == false) goto L101;
        ComposerKt.traceEventStart(1142754848, r3, -1, "androidx.compose.foundation.Image (Image.kt:247)");
    L101:
        if (r21 == null) goto L112;
        r1.startReplaceGroup(1899234820);
        ComposerKt.sourceInformation(r1, "250@11847L115");
        Modifier r8 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r1, -1324206669, "CC(remember):Image.kt#9igjgp");
        if ((r3 & 112) != 32) goto L105;
        boolean r18 = true;
    L106:
        Object r19 = r1.rememberedValue();
        if (r18 == false) goto L109;
    L110:
        r19 = new ImageKt$$ExternalSyntheticLambda0(r21);
        r1.updateRememberedValue(r19);
    L111:
        ComposerKt.sourceInformationMarkerEnd(r1);
        int r30 = 0;
        Modifier r31 = SemanticsModifierKt.semantics$default(r8, false, (Function1) r19, 1, null);
        r1.endReplaceGroup();
    L113:
        Modifier r32 = PainterModifierKt.paint$default(ClipKt.clipToBounds(r6.then(r31)), r10, false, r12, r16, r14, r17, 2, null);
        ComposerKt.sourceInformationMarkerStart(r1, -1324187720, "CC(remember):Image.kt#9igjgp");
        ImageKt$Image$1$1 r33 = r1.rememberedValue();
        if (r33 != Composer.Companion.getEmpty()) goto L116;
        r33 = ImageKt$Image$1$1.INSTANCE;
        r1.updateRememberedValue(r33);
    L116:
        MeasurePolicy r34 = (MeasurePolicy) r33;
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerStart(r1, 544976794, "CC(Layout)P(1)122@4875L27,125@5041L333:Layout.kt#80mrfh");
        int r35 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r1, r30));
        Modifier r36 = ComposedModifierKt.materializeModifier(r1, r32);
        CompositionLocalMap r37 = r1.getCurrentCompositionLocalMap();
        Function0 r38 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r1, 1405779621, "CC(ReusableComposeNode)N(factory,update):Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L119;
        ComposablesKt.invalidApplier();
    L119:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L122;
        r1.createNode(r38);
    L123:
        Composer r39 = Updater.constructor-impl(r1);
        Updater.set-impl(r39, r34, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r39, r37, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Updater.set-impl(r39, r36, ComposeUiNode.Companion.getSetModifier());
        Function2 r40 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r39.getInserting() == false) goto L126;
    L127:
        r39.updateRememberedValue(Integer.valueOf(r35));
        r39.apply(Integer.valueOf(r35), r40);
    L128:
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        if (ComposerKt.isTraceInProgress() == false) goto L131;
        ComposerKt.traceEventEnd();
    L131:
        final Alignment r41 = r12;
        final ContentScale r42 = r16;
        final ColorFilter r43 = r17;
    L133:
        final Modifier r44 = r6;
        final float r45 = r14;
        ScopeUpdateScope r110 = r1.endRestartGroup();
        if (r110 == null) goto L137;
        r110.updateScope(new ImageKt$$ExternalSyntheticLambda1(r20, r21, r44, r41, r42, r45, r43, r28, r29));
        return;
    L137:
        return;
    L126:
        if (Intrinsics.areEqual(r39.rememberedValue(), Integer.valueOf(r35)) == true) goto L128;
    L122:
        r1.useNode();
        goto L123
    L109:
        if (r19 != Composer.Companion.getEmpty()) goto L111;
    L105:
        r18 = false;
        goto L106
    L112:
        r30 = 0;
        r1.startReplaceGroup(1899393602);
        r1.endReplaceGroup();
        r31 = Modifier.Companion;
        goto L113
    L96:
        r17 = r5;
        goto L98
    L90:
        r2 = r13;
        r16 = r24;
        goto L91
    L87:
        r12 = r9;
        goto L88
    L132:
        r1.skipToGroupEnd();
        r43 = r5;
        r41 = r9;
        r42 = r24;
        goto L133
    L80:
        r0 = false;
        goto L82
    L70:
        r5 = r26;
        if ((r28 & 1572864) != 0) goto L78;
        if (r1.changed(r5) == false) goto L75;
        int r111 = 1048576;
    L76:
        r3 = r3 | r111;
        goto L78
    L75:
        r111 = 524288;
        goto L76
    L60:
        if ((196608 & r28) != 0) goto L66;
        r14 = r25;
        if (r1.changed(r14) == false) goto L64;
        int r112 = 131072;
    L65:
        r3 = r3 | r112;
        goto L67
    L64:
        r112 = 65536;
        goto L65
    L49:
        if ((r28 & 24576) != 0) goto L56;
        if (r1.changed(r24) == false) goto L53;
        int r113 = 16384;
    L54:
        r3 = r3 | r113;
        goto L56
    L53:
        r113 = 8192;
        goto L54
    L38:
        if ((r28 & 3072) != 0) goto L44;
        r9 = r23;
        if (r1.changed(r9) == false) goto L42;
        int r114 = 2048;
    L43:
        r3 = r3 | r114;
        goto L45
    L42:
        r114 = 1024;
        goto L43
    L27:
        if ((r28 & 384) != 0) goto L33;
        r6 = r22;
        if (r1.changed(r6) == false) goto L31;
        int r46 = 256;
    L32:
        r3 = r3 | r46;
        goto L34
    L31:
        r46 = 128;
        goto L32
    L17:
        if ((r28 & 48) != 0) goto L23;
        if (r1.changed(r21) == false) goto L21;
        int r47 = 32;
    L22:
        r3 = r3 | r47;
        goto L23
    L21:
        r47 = 16;
        goto L22
    L5:
        r10 = r20;
        if ((r28 & 6) == 0) goto L8;
        r3 = r28;
        goto L14
    L8:
        if (r1.changedInstance(r10) == false) goto L10;
        int r48 = 4;
    L11:
        r3 = r48 | r28;
        goto L14
    L10:
        r48 = 2;
        goto L11
    }

    private static final Unit Image$lambda$2$lambda$1(String r0, SemanticsPropertyReceiver r1) {
        SemanticsPropertiesKt.setContentDescription(r1, r0);
        SemanticsPropertiesKt.setRole-kuIjeqM(r1, Role.Companion.getImage-o7Vup1c());
        return Unit.INSTANCE;
    }
}
