package androidx.compose.material;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterModifierKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Icon.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000e\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u0011\u001a\u0014\u0010\u0012\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001a\u0013\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\"\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Icon", "", "imageVector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "contentDescription", "", "modifier", "Landroidx/compose/ui/Modifier;", "tint", "Landroidx/compose/ui/graphics/Color;", "Icon-ww6aTOc", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "bitmap", "Landroidx/compose/ui/graphics/ImageBitmap;", "(Landroidx/compose/ui/graphics/ImageBitmap;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "painter", "Landroidx/compose/ui/graphics/painter/Painter;", "(Landroidx/compose/ui/graphics/painter/Painter;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "defaultSizeFor", "isInfinite", "", "Landroidx/compose/ui/geometry/Size;", "isInfinite-uvyYCjk", "(J)Z", "DefaultIconSizeModifier", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class IconKt {
    private static final Modifier DefaultIconSizeModifier = null;

    public static /* synthetic */ Unit $r8$lambda$I3VuZlOEhdE1HSMWWmHGc8C6YcY(Painter r0, String r1, Modifier r2, long r3, int r5, int r6, Composer r7, int r8) {
        return Icon_ww6aTOc$lambda$4(r0, r1, r2, r3, r5, r6, r7, r8);
    }

    public static /* synthetic */ Unit $r8$lambda$cJNrQj4qV2iKd9EvwkQLRIjU1ic(String r0, SemanticsPropertyReceiver r1) {
        return Icon_ww6aTOc$lambda$3$lambda$2(r0, r1);
    }

    private static final Unit Icon_ww6aTOc$lambda$4(Painter r8, String r9, Modifier r10, long r11, int r13, int r14, Composer r15, int r16) {
        m2377Iconww6aTOc(r8, r9, r10, r11, r15, RecomposeScopeImplKt.updateChangedFlags(r13 | 1), r14);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Icon-ww6aTOc, reason: not valid java name */
    public static final void m2378Iconww6aTOc(ImageVector r15, String r16, Modifier r17, long r18, Composer r20, int r21, int r22) {
        ComposerKt.sourceInformationMarkerStart(r20, -800853103, "C(Icon)N(imageVector,contentDescription,modifier,tint:c#ui.graphics.Color)65@3157L7,65@3196L7,68@3238L34,67@3214L164:Icon.kt#jmzs0o");
        if ((r22 & 4) == 0) goto L5;
        Modifier r1 = (Modifier) Modifier.Companion;
    L7:
        if ((r22 & 8) == 0) goto L9;
        CompositionLocal r3 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r20, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r4 = r20.consume(r3);
        ComposerKt.sourceInformationMarkerEnd(r20);
        long r7 = ((Color) r4).unbox-impl();
        CompositionLocal r5 = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(r20, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r6 = r20.consume(r5);
        ComposerKt.sourceInformationMarkerEnd(r20);
        long r8 = Color.copy-wmQWz5c$default(r7, ((Number) r6).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if (ComposerKt.isTraceInProgress() == false) goto L13;
        ComposerKt.traceEventStart(-800853103, r21, -1, "androidx.compose.material.Icon (Icon.kt:66)");
    L13:
        Painter r19 = VectorPainterKt.rememberVectorPainter(r15, r20, r21 & 14);
        int r9 = ((VectorPainter.$stable | (r21 & 112)) | (r21 & 896)) | (r21 & 7168);
        m2377Iconww6aTOc(r19, r16, r1, r8, r20, r9, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L16;
        ComposerKt.traceEventEnd();
    L16:
        ComposerKt.sourceInformationMarkerEnd(r20);
        return;
    L9:
        r8 = r18;
        goto L11
    L5:
        r1 = r17;
        goto L7
    }

    /* JADX INFO: renamed from: Icon-ww6aTOc, reason: not valid java name */
    public static final void m2376Iconww6aTOc(ImageBitmap r15, String r16, Modifier r17, long r18, Composer r20, int r21, int r22) {
        ComposerKt.sourceInformationMarkerStart(r20, -554892675, "C(Icon)N(bitmap,contentDescription,modifier,tint:c#ui.graphics.Color)99@4818L7,99@4857L7,101@4889L42,102@4936L137:Icon.kt#jmzs0o");
        if ((r22 & 4) == 0) goto L5;
        Modifier r1 = (Modifier) Modifier.Companion;
    L7:
        if ((r22 & 8) == 0) goto L9;
        CompositionLocal r3 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r20, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r4 = r20.consume(r3);
        ComposerKt.sourceInformationMarkerEnd(r20);
        long r7 = ((Color) r4).unbox-impl();
        CompositionLocal r5 = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(r20, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r6 = r20.consume(r5);
        ComposerKt.sourceInformationMarkerEnd(r20);
        long r8 = Color.copy-wmQWz5c$default(r7, ((Number) r6).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if (ComposerKt.isTraceInProgress() == false) goto L13;
        ComposerKt.traceEventStart(-554892675, r21, -1, "androidx.compose.material.Icon (Icon.kt:100)");
    L13:
        ComposerKt.sourceInformationMarkerStart(r20, -675907993, "CC(remember):Icon.kt#9igjgp");
        boolean r2 = r20.changed(r15);
        Object r9 = r20.rememberedValue();
        if (r2 == false) goto L16;
    L17:
        BitmapPainter r10 = new BitmapPainter(r15, 0, 0, 6, null);
        r20.updateRememberedValue(r10);
        r9 = r10;
    L18:
        ComposerKt.sourceInformationMarkerEnd(r20);
        Modifier r11 = r1;
        m2377Iconww6aTOc((BitmapPainter) r9, r16, r11, r8, r20, r21 & 8176, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L21;
        ComposerKt.traceEventEnd();
    L21:
        ComposerKt.sourceInformationMarkerEnd(r20);
        return;
    L16:
        if (r9 != Composer.Companion.getEmpty()) goto L18;
    L9:
        r8 = r18;
        goto L11
    L5:
        r1 = r17;
        goto L7
    }

    /* JADX INFO: renamed from: Icon-ww6aTOc, reason: not valid java name */
    public static final void m2377Iconww6aTOc(final Painter r26, final String r27, Modifier r28, long r29, Composer r31, final int r32, final int r33) {
        Composer r11 = r31.startRestartGroup(-1142959010);
        ComposerKt.sourceInformation(r11, "C(Icon)N(painter,contentDescription,modifier,tint:c#ui.graphics.Color)136@6567L82,146@6911L217:Icon.kt#jmzs0o");
        if ((r33 & 1) == 0) goto L6;
        int r2 = r32 | 6;
    L14:
        if ((r33 & 2) == 0) goto L17;
        r2 = r2 | 48;
    L23:
        int r3 = r33 & 4;
        if (r3 == 0) goto L27;
        r2 = r2 | 384;
    L33:
        Modifier r5 = r28;
    L35:
        if ((r32 & 3072) != 0) goto L43;
        long r12 = r29;
        if ((r33 & 8) == 0) goto L39;
    L41:
        int r6 = 1024;
    L42:
        r2 = r2 | r6;
    L45:
        if ((r2 & 1171) == 1170) goto L47;
        boolean r7 = true;
    L49:
        if (r11.shouldExecute(r7, r2 & 1) == false) goto L106;
        r11.startDefaults();
        ComposerKt.sourceInformation(r11, "133@6484L7,133@6523L7");
        if ((r32 & 1) != 0) goto L53;
    L59:
        if (r3 == 0) goto L61;
        Modifier r4 = (Modifier) Modifier.Companion;
    L63:
        if ((r33 & 8) == 0) goto L65;
        CompositionLocal r8 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r11, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r9 = r11.consume(r8);
        ComposerKt.sourceInformationMarkerEnd(r11);
        long r16 = ((Color) r9).unbox-impl();
        CompositionLocal r10 = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(r11, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r13 = r11.consume(r10);
        ComposerKt.sourceInformationMarkerEnd(r11);
        long r14 = Color.copy-wmQWz5c$default(r16, ((Number) r13).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
        r2 = r2 & (-7169);
    L66:
        Modifier r15 = r4;
    L67:
        r11.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L70;
        ComposerKt.traceEventStart(-1142959010, r2, -1, "androidx.compose.material.Icon (Icon.kt:134)");
    L70:
        ComposerKt.sourceInformationMarkerStart(r11, 1128026640, "CC(remember):Icon.kt#9igjgp");
        if (((r2 & 7168) ^ 3072) <= 2048) goto L75;
        if (r11.changed(r14) == false) goto L75;
    L76:
        boolean r0 = true;
    L78:
        Object r17 = r11.rememberedValue();
        if (r0 == true) goto L85;
        if (r17 == Composer.Companion.getEmpty()) goto L85;
        long r18 = r14;
        Object r1 = r17;
    L89:
        ColorFilter r19 = (ColorFilter) r1;
        ComposerKt.sourceInformationMarkerEnd(r11);
        if (r27 == null) goto L101;
        r11.startReplaceGroup(609231686);
        ComposerKt.sourceInformation(r11, "139@6743L115");
        Modifier r20 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r11, 1128032305, "CC(remember):Icon.kt#9igjgp");
        if ((r2 & 112) != 32) goto L94;
        boolean r21 = true;
    L95:
        Object r22 = r11.rememberedValue();
        if (r21 == false) goto L98;
    L99:
        r22 = new IconKt$$ExternalSyntheticLambda0(r27);
        r11.updateRememberedValue(r22);
    L100:
        ComposerKt.sourceInformationMarkerEnd(r11);
        Modifier r23 = SemanticsModifierKt.semantics$default(r20, false, (Function1) r22, 1, null);
        r11.endReplaceGroup();
    L102:
        BoxKt.Box(PainterModifierKt.paint$default(defaultSizeFor(GraphicsLayerModifierKt.toolingGraphicsLayer(r15), r26), r26, false, null, ContentScale.Companion.getFit(), 0.0f, r19, 22, null).then(r23), r11, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L105;
        ComposerKt.traceEventEnd();
    L105:
        final Modifier r24 = r15;
        final long r25 = r18;
    L107:
        ScopeUpdateScope r30 = r11.endRestartGroup();
        if (r30 == null) goto L111;
        r30.updateScope(new IconKt$$ExternalSyntheticLambda1(r26, r27, r24, r25, r32, r33));
        return;
    L111:
        return;
    L98:
        if (r22 != Composer.Companion.getEmpty()) goto L100;
    L94:
        r21 = false;
        goto L95
    L101:
        r11.startReplaceGroup(609390468);
        r11.endReplaceGroup();
        r23 = Modifier.Companion;
    L85:
        if (Color.equals-impl0(r14, Color.Companion.getUnspecified-0d7_KjU()) == false) goto L87;
        r18 = r14;
        r1 = null;
    L88:
        r11.updateRememberedValue(r1);
        goto L89
    L87:
        r18 = r14;
        r1 = ColorFilter.Companion.tint-xETnrds$default(ColorFilter.Companion, r18, 0, 2, null);
    L75:
        if ((r2 & 3072) == 2048) goto L76;
        r0 = false;
        goto L78
    L65:
        r14 = r12;
        goto L66
    L61:
        r4 = r5;
        goto L63
    L53:
        if (r11.getDefaultsInvalid() == true) goto L59;
        r11.skipToGroupEnd();
        if ((r33 & 8) == 0) goto L58;
        r2 = r2 & (-7169);
    L58:
        long r210 = r12;
        r15 = r5;
        r14 = r210;
        goto L67
    L106:
        r11.skipToGroupEnd();
        r24 = r5;
        r25 = r12;
        goto L107
    L47:
        r7 = false;
        goto L49
    L39:
        if (r11.changed(r12) == false) goto L41;
        r6 = 2048;
        goto L42
    L43:
        r12 = r29;
        goto L45
    L27:
        if ((r32 & 384) != 0) goto L33;
        r5 = r28;
        if (r11.changed(r5) == false) goto L31;
        int r34 = 256;
    L32:
        r2 = r2 | r34;
        goto L35
    L31:
        r34 = 128;
        goto L32
    L17:
        if ((r32 & 48) != 0) goto L23;
        if (r11.changed(r27) == false) goto L21;
        int r35 = 32;
    L22:
        r2 = r2 | r35;
        goto L23
    L21:
        r35 = 16;
        goto L22
    L6:
        if ((r32 & 6) == 0) goto L8;
        r2 = r32;
        goto L14
    L8:
        if (r11.changedInstance(r26) == false) goto L10;
        int r36 = 4;
    L11:
        r2 = r36 | r32;
        goto L14
    L10:
        r36 = 2;
        goto L11
    }

    private static final Unit Icon_ww6aTOc$lambda$3$lambda$2(String r0, SemanticsPropertyReceiver r1) {
        SemanticsPropertiesKt.setContentDescription(r1, r0);
        SemanticsPropertiesKt.setRole-kuIjeqM(r1, Role.Companion.getImage-o7Vup1c());
        return Unit.INSTANCE;
    }

    private static final Modifier defaultSizeFor(Modifier r4, Painter r5) {
        if (Size.equals-impl0(r5.getIntrinsicSize-NH-jbRc(), Size.Companion.getUnspecified-NH-jbRc()) == false) goto L5;
    L8:
        Modifier r6 = DefaultIconSizeModifier;
    L10:
        return r4.then(r6);
    L5:
        if (m2379isInfiniteuvyYCjk(r5.getIntrinsicSize-NH-jbRc()) == true) goto L8;
        r6 = (Modifier) Modifier.Companion;
        goto L10
    }

    static {
        DefaultIconSizeModifier = SizeKt.m1083size3ABfNKs(Modifier.Companion, Dp.constructor-impl(24));
    }

    /* JADX INFO: renamed from: isInfinite-uvyYCjk, reason: not valid java name */
    private static final boolean m2379isInfiniteuvyYCjk(long r2) {
        if (Float.isInfinite(Float.intBitsToFloat((int) (r2 >> 32))) == true) goto L5;
        return false;
    L5:
        if (Float.isInfinite(Float.intBitsToFloat((int) (r2 & 4294967295L))) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
