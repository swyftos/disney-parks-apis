package androidx.compose.foundation.contextmenu;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.compose.ui.window.PopupProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextMenuUi.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aF\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\rH\u0001¢\u0006\u0002\u0010\u000e\u001aN\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\rH\u0001¢\u0006\u0002\u0010\u0011\u001a:\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\rH\u0001¢\u0006\u0002\u0010\u0013\u001a=\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\b\u001a\u00020\t2\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\u0017¢\u0006\u0002\b\rH\u0001¢\u0006\u0002\u0010\u0018\u001ai\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\b\u001a\u00020\t2*\b\u0002\u0010\u001e\u001a$\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\u0002\b\u00172\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0001¢\u0006\u0002\u0010$\u001a!\u0010,\u001a\u00020\u00102\b\b\u0003\u0010-\u001a\u00020.2\b\b\u0003\u0010/\u001a\u00020.H\u0001¢\u0006\u0002\u00100\u001a/\u00101\u001a\u00020\u001f*\u0002022\b\b\u0001\u00103\u001a\u00020.2\b\b\u0001\u00104\u001a\u00020.2\u0006\u00105\u001a\u00020\u001fH\u0002¢\u0006\u0004\b6\u00107\u001a\"\u00108\u001a\u0004\u0018\u000109*\u0002022\b\b\u0001\u00103\u001a\u00020.2\b\b\u0001\u00104\u001a\u00020.H\u0002\u001a\u001d\u0010:\u001a\u00020\u001f*\u0004\u0018\u0001092\u0006\u00105\u001a\u00020\u001fH\u0002¢\u0006\u0004\b;\u0010<\u001a\u001d\u0010=\u001a\u00020\u001f*\u0004\u0018\u0001092\u0006\u00105\u001a\u00020\u001fH\u0002¢\u0006\u0004\b>\u0010<\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020&X\u0082T¢\u0006\u0002\n\u0000\"\u001c\u0010'\u001a\u00020\u00108\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006?"}, d2 = {"DefaultPopupProperties", "Landroidx/compose/ui/window/PopupProperties;", "ContextMenuPopup", "", "popupPositionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "contextMenuBuilderBlock", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/ContextMenuScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "colors", "Landroidx/compose/foundation/contextmenu/ContextMenuColors;", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/contextmenu/ContextMenuColors;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ContextMenuColumnBuilder", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/contextmenu/ContextMenuColors;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ContextMenuColumn", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/contextmenu/ContextMenuColors;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ContextMenuItem", "label", "", "enabled", "", "leadingIcon", "Landroidx/compose/ui/graphics/Color;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "iconColor", "onClick", "(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/ContextMenuColors;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisabledAlpha", "", "DefaultContextMenuColors", "getDefaultContextMenuColors$annotations", "()V", "getDefaultContextMenuColors", "()Landroidx/compose/foundation/contextmenu/ContextMenuColors;", "computeContextMenuColors", "backgroundStyleId", "", "foregroundStyleId", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/contextmenu/ContextMenuColors;", "resolveColor", "Landroid/content/Context;", "resId", "attrId", "defaultColor", "resolveColor-g2O1Hgs", "(Landroid/content/Context;IIJ)J", "resolveColorStateList", "Landroid/content/res/ColorStateList;", "enabledColor", "enabledColor-4WTKRHQ", "(Landroid/content/res/ColorStateList;J)J", "disabledColor", "disabledColor-4WTKRHQ", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextMenuUi_androidKt {
    private static final ContextMenuColors DefaultContextMenuColors = null;
    private static final PopupProperties DefaultPopupProperties = null;
    private static final float DisabledAlpha = 0.38f;

    /* JADX INFO: renamed from: $r8$lambda$1MjV51aZCy-nLJXqiI4FotzbUno, reason: not valid java name */
    public static /* synthetic */ Unit m514$r8$lambda$1MjV51aZCynLJXqiI4FotzbUno(String r0, boolean r1, ContextMenuColors r2, Modifier r3, Function3 r4, Function0 r5, int r6, int r7, Composer r8, int r9) {
        return ContextMenuItem$lambda$9(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    /* JADX INFO: renamed from: $r8$lambda$5Nq-ac3g3_2dh9ShTkqKy64LsLM, reason: not valid java name */
    public static /* synthetic */ Unit m515$r8$lambda$5Nqac3g3_2dh9ShTkqKy64LsLM(ContextMenuColors r0, Modifier r1, Function3 r2, int r3, int r4, Composer r5, int r6) {
        return ContextMenuColumn$lambda$3(r0, r1, r2, r3, r4, r5, r6);
    }

    /* JADX INFO: renamed from: $r8$lambda$Ix-t3YsFGzmwpwfPJtnlvO5lo1o, reason: not valid java name */
    public static /* synthetic */ Unit m516$r8$lambda$Ixt3YsFGzmwpwfPJtnlvO5lo1o(Modifier r0, ContextMenuColors r1, Function1 r2, int r3, int r4, Composer r5, int r6) {
        return ContextMenuColumnBuilder$lambda$2(r0, r1, r2, r3, r4, r5, r6);
    }

    /* JADX INFO: renamed from: $r8$lambda$JvTYoAzogHwZ9-n7hjQuNj9Rffc, reason: not valid java name */
    public static /* synthetic */ Unit m517$r8$lambda$JvTYoAzogHwZ9n7hjQuNj9Rffc(PopupPositionProvider r0, Function0 r1, Modifier r2, Function1 r3, int r4, int r5, Composer r6, int r7) {
        return ContextMenuPopup$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ Unit $r8$lambda$r3KXST3kUXxjzesojc9BzbGp91A(PopupPositionProvider r0, Function0 r1, Modifier r2, ContextMenuColors r3, Function1 r4, int r5, int r6, Composer r7, int r8) {
        return ContextMenuPopup$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ Unit $r8$lambda$spTG18FvRIEaguXVwa_frB_1eMA(boolean r0, Function0 r1) {
        return ContextMenuItem$lambda$5$lambda$4(r0, r1);
    }

    private static final Unit ContextMenuColumn$lambda$3(ContextMenuColors r6, Modifier r7, Function3 r8, int r9, int r10, Composer r11, int r12) {
        ContextMenuColumn(r6, r7, r8, r11, RecomposeScopeImplKt.updateChangedFlags(r9 | 1), r10);
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenuColumnBuilder$lambda$2(Modifier r6, ContextMenuColors r7, Function1 r8, int r9, int r10, Composer r11, int r12) {
        ContextMenuColumnBuilder(r6, r7, r8, r11, RecomposeScopeImplKt.updateChangedFlags(r9 | 1), r10);
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenuItem$lambda$9(String r10, boolean r11, ContextMenuColors r12, Modifier r13, Function3 r14, Function0 r15, int r16, int r17, Composer r18, int r19) {
        ContextMenuItem(r10, r11, r12, r13, r14, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenuPopup$lambda$0(PopupPositionProvider r7, Function0 r8, Modifier r9, Function1 r10, int r11, int r12, Composer r13, int r14) {
        ContextMenuPopup(r7, r8, r9, r10, r13, RecomposeScopeImplKt.updateChangedFlags(r11 | 1), r12);
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenuPopup$lambda$1(PopupPositionProvider r8, Function0 r9, Modifier r10, ContextMenuColors r11, Function1 r12, int r13, int r14, Composer r15, int r16) {
        ContextMenuPopup(r8, r9, r10, r11, r12, r15, RecomposeScopeImplKt.updateChangedFlags(r13 | 1), r14);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void getDefaultContextMenuColors$annotations() {
    }

    static {
        DefaultPopupProperties = new PopupProperties(true, false, false, false, 14, null);
        DefaultContextMenuColors = new ContextMenuColors(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    public static final void ContextMenuPopup(PopupPositionProvider r9, Function0<Unit> r10, Modifier r11, Function1<? super ContextMenuScope, Unit> r12, Composer r13, final int r14, final int r15) {
        Composer r6 = r13.startRestartGroup(712057293);
        ComposerKt.sourceInformation(r6, "C(ContextMenuPopup)N(popupPositionProvider,onDismiss,modifier,contextMenuBuilderBlock)113@4360L26,109@4210L242:ContextMenuUi.android.kt#3xeu6s");
        if ((r15 & 1) == 0) goto L6;
        int r16 = r14 | 6;
    L14:
        if ((r15 & 2) == 0) goto L17;
        r16 = r16 | 48;
    L23:
        int r1 = r15 & 4;
        if (r1 == 0) goto L27;
        r16 = r16 | 384;
    L34:
        if ((r15 & 8) == 0) goto L37;
        r16 = r16 | 3072;
    L44:
        if ((r16 & 1171) == 1170) goto L46;
        boolean r2 = true;
    L48:
        if (r6.shouldExecute(r2, r16 & 1) == false) goto L58;
        if (r1 == 0) goto L51;
        r11 = (Modifier) Modifier.Companion;
    L51:
        Modifier r3 = r11;
        if (ComposerKt.isTraceInProgress() == false) goto L54;
        ComposerKt.traceEventStart(712057293, r16, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:108)");
    L54:
        Function0<Unit> r4 = r10;
        ContextMenuPopup(r9, r4, r3, computeContextMenuColors(0, 0, r6, 0, 3), r12, r6, (r16 & 1022) | ((r16 << 3) & 57344), 0);
        final PopupPositionProvider r17 = r9;
        final Function1<? super ContextMenuScope, Unit> r18 = r12;
        if (ComposerKt.isTraceInProgress() == false) goto L57;
        ComposerKt.traceEventEnd();
    L57:
        final Modifier r19 = r3;
    L59:
        ScopeUpdateScope r0 = r6.endRestartGroup();
        if (r0 == null) goto L63;
        final Function0<Unit> r110 = r4;
        r0.updateScope(new ContextMenuUi_androidKt$$ExternalSyntheticLambda1(r17, r110, r19, r18, r14, r15));
        return;
    L63:
        return;
    L58:
        r4 = r10;
        r18 = r12;
        r17 = r9;
        r6.skipToGroupEnd();
        r19 = r11;
        goto L59
    L46:
        r2 = false;
        goto L48
    L37:
        if ((r14 & 3072) != 0) goto L44;
        if (r6.changedInstance(r12) == false) goto L41;
        int r5 = 2048;
    L42:
        r16 = r16 | r5;
        goto L44
    L41:
        r5 = 1024;
        goto L42
    L27:
        if ((r14 & 384) != 0) goto L34;
        if (r6.changed(r11) == false) goto L31;
        int r7 = 256;
    L32:
        r16 = r16 | r7;
        goto L34
    L31:
        r7 = 128;
        goto L32
    L17:
        if ((r14 & 48) != 0) goto L23;
        if (r6.changedInstance(r10) == false) goto L21;
        int r8 = 32;
    L22:
        r16 = r16 | r8;
        goto L23
    L21:
        r8 = 16;
        goto L22
    L6:
        if ((r14 & 6) == 0) goto L8;
        r16 = r14;
        goto L14
    L8:
        if (r6.changed(r9) == false) goto L10;
        int r111 = 4;
    L11:
        r16 = r111 | r14;
        goto L14
    L10:
        r111 = 2;
        goto L11
    }

    public static final void ContextMenuPopup(final PopupPositionProvider r14, final Function0<Unit> r15, Modifier r16, final ContextMenuColors r17, final Function1<? super ContextMenuScope, Unit> r18, Composer r19, final int r20, final int r21) {
        Composer r11 = r19.startRestartGroup(1447189339);
        ComposerKt.sourceInformation(r11, "C(ContextMenuPopup)N(popupPositionProvider,onDismiss,modifier,colors,contextMenuBuilderBlock)131@4878L83,127@4727L234:ContextMenuUi.android.kt#3xeu6s");
        if ((r21 & 1) == 0) goto L6;
        int r1 = r20 | 6;
    L14:
        if ((r21 & 2) == 0) goto L17;
        r1 = r1 | 48;
    L23:
        int r2 = r21 & 4;
        if (r2 == 0) goto L27;
        r1 = r1 | 384;
    L33:
        final Modifier r3 = r16;
    L35:
        if ((r21 & 8) == 0) goto L38;
        r1 = r1 | 3072;
    L45:
        if ((r21 & 16) == 0) goto L48;
        r1 = r1 | 24576;
    L55:
        if ((r1 & 9363) == 9362) goto L57;
        boolean r7 = true;
    L59:
        if (r11.shouldExecute(r7, r1 & 1) == false) goto L70;
        if (r2 == 0) goto L62;
        final Modifier r4 = (Modifier) Modifier.Companion;
    L64:
        if (ComposerKt.isTraceInProgress() == false) goto L66;
        ComposerKt.traceEventStart(1447189339, r1, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:126)");
    L66:
        AndroidPopup_androidKt.Popup(r14, r15, DefaultPopupProperties, ComposableLambdaKt.rememberComposableLambda(795909757, true, new AnonymousClass2(r4, r17, r18), r11, 54), r11, ((r1 & 14) | 3456) | (r1 & 112), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L69;
        ComposerKt.traceEventEnd();
    L69:
        r3 = r4;
    L71:
        ScopeUpdateScope r8 = r11.endRestartGroup();
        if (r8 == null) goto L75;
        r8.updateScope(new ContextMenuUi_androidKt$$ExternalSyntheticLambda2(r14, r15, r3, r17, r18, r20, r21));
        return;
    L75:
        return;
    L62:
        r4 = r3;
        goto L64
    L70:
        r11.skipToGroupEnd();
        goto L71
    L57:
        r7 = false;
        goto L59
    L48:
        if ((r20 & 24576) != 0) goto L55;
        if (r11.changedInstance(r18) == false) goto L52;
        int r9 = 16384;
    L53:
        r1 = r1 | r9;
        goto L55
    L52:
        r9 = 8192;
        goto L53
    L38:
        if ((r20 & 3072) != 0) goto L45;
        if (r11.changed(r17) == false) goto L42;
        int r10 = 2048;
    L43:
        r1 = r1 | r10;
        goto L45
    L42:
        r10 = 1024;
        goto L43
    L27:
        if ((r20 & 384) != 0) goto L33;
        r3 = r16;
        if (r11.changed(r3) == false) goto L31;
        int r12 = 256;
    L32:
        r1 = r1 | r12;
        goto L35
    L31:
        r12 = 128;
        goto L32
    L17:
        if ((r20 & 48) != 0) goto L23;
        if (r11.changedInstance(r15) == false) goto L21;
        int r5 = 32;
    L22:
        r1 = r1 | r5;
        goto L23
    L21:
        r5 = 16;
        goto L22
    L6:
        if ((r20 & 6) == 0) goto L8;
        r1 = r20;
        goto L14
    L8:
        if (r11.changed(r14) == false) goto L10;
        int r6 = 4;
    L11:
        r1 = r6 | r20;
        goto L14
    L10:
        r6 = 2;
        goto L11
    }

    public static final void ContextMenuColumnBuilder(Modifier r11, ContextMenuColors r12, final Function1<? super ContextMenuScope, Unit> r13, Composer r14, final int r15, final int r16) {
        Composer r8 = r14.startRestartGroup(-1430784946);
        ComposerKt.sourceInformation(r8, "C(ContextMenuColumnBuilder)N(modifier,colors,contextMenuBuilderBlock)142@5211L177,142@5175L213:ContextMenuUi.android.kt#3xeu6s");
        int r1 = r16 & 1;
        if (r1 == 0) goto L6;
        int r2 = r15 | 6;
    L13:
        int r3 = r16 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L24:
        if ((r16 & 4) == 0) goto L27;
        r2 = r2 | 384;
    L34:
        if ((r2 & 147) == 146) goto L36;
        boolean r5 = true;
    L38:
        if (r8.shouldExecute(r5, r2 & 1) == false) goto L51;
        if (r1 == 0) goto L41;
        r11 = (Modifier) Modifier.Companion;
    L41:
        Modifier r6 = r11;
        if (r3 == 0) goto L44;
        r12 = DefaultContextMenuColors;
    L44:
        final ContextMenuColors r7 = r12;
        if (ComposerKt.isTraceInProgress() == false) goto L47;
        ComposerKt.traceEventStart(-1430784946, r2, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder (ContextMenuUi.android.kt:141)");
    L47:
        ContextMenuColumn(r7, r6, ComposableLambdaKt.rememberComposableLambda(860259975, true, new AnonymousClass1(r13, r7), r8, 54), r8, (((r2 >> 3) & 14) | 384) | ((r2 << 3) & 112), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L50;
        ComposerKt.traceEventEnd();
    L50:
        final ContextMenuColors r4 = r7;
        final Modifier r9 = r6;
    L52:
        ScopeUpdateScope r17 = r8.endRestartGroup();
        if (r17 == null) goto L56;
        r17.updateScope(new ContextMenuUi_androidKt$$ExternalSyntheticLambda0(r9, r4, r13, r15, r16));
        return;
    L56:
        return;
    L51:
        r8.skipToGroupEnd();
        r9 = r11;
        r4 = r12;
        goto L52
    L36:
        r5 = false;
        goto L38
    L27:
        if ((r15 & 384) != 0) goto L34;
        if (r8.changedInstance(r13) == false) goto L31;
        int r10 = 256;
    L32:
        r2 = r2 | r10;
        goto L34
    L31:
        r10 = 128;
        goto L32
    L17:
        if ((r15 & 48) != 0) goto L24;
        if (r8.changed(r12) == false) goto L21;
        int r18 = 32;
    L22:
        r2 = r2 | r18;
        goto L24
    L21:
        r18 = 16;
        goto L22
    L6:
        if ((r15 & 6) == 0) goto L8;
        r2 = r15;
        goto L13
    L8:
        if (r8.changed(r11) == false) goto L10;
        int r19 = 4;
    L11:
        r2 = r19 | r15;
        goto L13
    L10:
        r19 = 2;
        goto L11
    }

    public static final void ContextMenuColumn(ContextMenuColors r28, Modifier r29, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r30, Composer r31, final int r32, final int r33) {
        Composer r1 = r31.startRestartGroup(621449936);
        ComposerKt.sourceInformation(r1, "C(ContextMenuColumn)N(colors,modifier,content)169@5994L21,159@5578L472:ContextMenuUi.android.kt#3xeu6s");
        if ((r33 & 1) == 0) goto L6;
        int r5 = r32 | 6;
        ContextMenuColors r2 = r28;
    L13:
        int r6 = r33 & 2;
        if (r6 == 0) goto L17;
        r5 = r5 | 48;
    L23:
        Modifier r7 = r29;
    L25:
        if ((r33 & 4) == 0) goto L28;
        r5 = r5 | 384;
    L35:
        if ((r5 & 147) == 146) goto L37;
        boolean r8 = true;
    L39:
        if (r1.shouldExecute(r8, r5 & 1) == false) goto L61;
        if (r6 == 0) goto L42;
        Modifier r12 = (Modifier) Modifier.Companion;
    L44:
        if (ComposerKt.isTraceInProgress() == false) goto L46;
        ComposerKt.traceEventStart(621449936, r5, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:158)");
    L46:
        Modifier r0 = ScrollKt.verticalScroll$default(PaddingKt.m1026paddingVpY3zN4$default(IntrinsicKt.width(BackgroundKt.m349backgroundbw27NRU$default(ShadowKt.shadow-s4CzXII$default(r12, ContextMenuSpec.INSTANCE.m510getMenuContainerElevationD9Ej5fM(), RoundedCornerShapeKt.m1452RoundedCornerShape0680j_4(ContextMenuSpec.INSTANCE.m500getCornerRadiusD9Ej5fM()), false, 0, 0, 28, null), r2.m491getBackgroundColor0d7_KjU(), null, 2, null), IntrinsicSize.Max), 0.0f, ContextMenuSpec.INSTANCE.m511getVerticalPaddingD9Ej5fM(), 1, null), ScrollKt.rememberScrollState(0, r1, 0, 1), false, null, false, 14, null);
        int r9 = (r5 << 3) & 7168;
        ComposerKt.sourceInformationMarkerStart(r1, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy r10 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), r1, 0);
        ComposerKt.sourceInformationMarkerStart(r1, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r1, 0));
        CompositionLocalMap r13 = r1.getCurrentCompositionLocalMap();
        Modifier r3 = ComposedModifierKt.materializeModifier(r1, r0);
        Function0 r14 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r1, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L49;
        ComposablesKt.invalidApplier();
    L49:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L52;
        r1.createNode(r14);
    L53:
        Composer r15 = Updater.constructor-impl(r1);
        Updater.set-impl(r15, r10, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r15, r13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r15.getInserting() == false) goto L56;
    L57:
        r15.updateRememberedValue(Integer.valueOf(r11));
        r15.apply(Integer.valueOf(r11), r16);
    L58:
        Updater.set-impl(r15, r3, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r1, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        r30.invoke(ColumnScopeInstance.INSTANCE, r1, Integer.valueOf(((r9 >> 6) & 112) | 6));
        ComposerKt.sourceInformationMarkerEnd(r1);
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        if (ComposerKt.isTraceInProgress() == false) goto L62;
        ComposerKt.traceEventEnd();
    L62:
        ScopeUpdateScope r17 = r1.endRestartGroup();
        if (r17 == null) goto L66;
        final ContextMenuColors r4 = r2;
        final Modifier r18 = r12;
        r17.updateScope(new ContextMenuUi_androidKt$$ExternalSyntheticLambda3(r4, r18, r30, r32, r33));
        return;
    L66:
        return;
    L56:
        if (Intrinsics.areEqual(r15.rememberedValue(), Integer.valueOf(r11)) == true) goto L58;
    L52:
        r1.useNode();
        goto L53
    L42:
        r12 = r7;
        goto L44
    L61:
        r1.skipToGroupEnd();
        r12 = r7;
        goto L62
    L37:
        r8 = false;
        goto L39
    L28:
        if ((r32 & 384) != 0) goto L35;
        if (r1.changedInstance(r30) == false) goto L32;
        int r19 = 256;
    L33:
        r5 = r5 | r19;
        goto L35
    L32:
        r19 = 128;
        goto L33
    L17:
        if ((r32 & 48) != 0) goto L23;
        r7 = r29;
        if (r1.changed(r7) == false) goto L21;
        int r20 = 32;
    L22:
        r5 = r5 | r20;
        goto L25
    L21:
        r20 = 16;
        goto L22
    L6:
        if ((r32 & 6) != 0) goto L12;
        r2 = r28;
        if (r1.changed(r2) == false) goto L10;
        int r21 = 4;
    L11:
        r5 = r21 | r32;
        goto L13
    L10:
        r21 = 2;
        goto L11
    L12:
        r2 = r28;
        r5 = r32;
        goto L13
    }

    public static final void ContextMenuItem(final String r26, final boolean r27, final ContextMenuColors r28, Modifier r29, Function3<? super Color, ? super Composer, ? super Integer, Unit> r30, final Function0<Unit> r31, Composer r32, final int r33, final int r34) {
        Composer r10 = r32.startRestartGroup(-1027365588);
        ComposerKt.sourceInformation(r10, "C(ContextMenuItem)N(label,enabled,colors,modifier,leadingIcon,onClick)202@7160L237,197@6886L1694:ContextMenuUi.android.kt#3xeu6s");
        if ((r34 & 1) == 0) goto L6;
        int r3 = r33 | 6;
        String r2 = r26;
    L14:
        if ((r34 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L24:
        if ((r34 & 4) == 0) goto L26;
        r3 = r3 | 384;
        ContextMenuColors r12 = r28;
    L33:
        int r4 = r34 & 8;
        if (r4 == 0) goto L37;
        r3 = r3 | 3072;
    L43:
        Modifier r6 = r29;
    L44:
        int r7 = r34 & 16;
        if (r7 == 0) goto L48;
        r3 = r3 | 24576;
    L54:
        Function3<? super Color, ? super Composer, ? super Integer, Unit> r13 = r30;
    L56:
        if ((r34 & 32) == 0) goto L59;
        r3 = r3 | 196608;
    L65:
        int r14 = r3;
        if ((74899 & r14) == 74898) goto L68;
        boolean r5 = true;
    L70:
        if (r10.shouldExecute(r5, r14 & 1) == false) goto L133;
        if (r4 == 0) goto L73;
        Modifier r8 = (Modifier) Modifier.Companion;
    L75:
        if (r7 == 0) goto L78;
        r13 = null;
    L78:
        if (ComposerKt.isTraceInProgress() == false) goto L80;
        ComposerKt.traceEventStart(-1027365588, r14, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:196)");
    L80:
        Alignment.Vertical r0 = ContextMenuSpec.INSTANCE.getLabelVerticalTextAlignment();
        Arrangement.HorizontalOrVertical r16 = Arrangement.INSTANCE.m853spacedBy0680j_4(ContextMenuSpec.INSTANCE.m504getHorizontalPaddingD9Ej5fM());
        ComposerKt.sourceInformationMarkerStart(r10, 544182169, "CC(remember):ContextMenuUi.android.kt#9igjgp");
        if ((r14 & 112) != 32) goto L83;
        boolean r9 = true;
    L85:
        if ((458752 & r14) != 131072) goto L87;
        boolean r11 = true;
    L88:
        boolean r15 = r9 | r11;
        Object r17 = r10.rememberedValue();
        if (r15 == false) goto L91;
    L92:
        r17 = new ContextMenuUi_androidKt$$ExternalSyntheticLambda4(r27, r31);
        r10.updateRememberedValue(r17);
    L93:
        ComposerKt.sourceInformationMarkerEnd(r10);
        Modifier r1 = r8;
        Modifier r18 = PaddingKt.m1026paddingVpY3zN4$default(SizeKt.m1086sizeInqDBjuR0(SizeKt.fillMaxWidth$default(ClickableKt.m392clickableoSLSa3U$default(r1, r27, r2, null, null, (Function0) r17, 12, null), 0.0f, 1, null), ContextMenuSpec.INSTANCE.m499getContainerWidthMinD9Ej5fM(), ContextMenuSpec.INSTANCE.m509getListItemHeightD9Ej5fM(), ContextMenuSpec.INSTANCE.m498getContainerWidthMaxD9Ej5fM(), ContextMenuSpec.INSTANCE.m509getListItemHeightD9Ej5fM()), ContextMenuSpec.INSTANCE.m504getHorizontalPaddingD9Ej5fM(), 0.0f, 2, null);
        ComposerKt.sourceInformationMarkerStart(r10, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy r19 = RowKt.rowMeasurePolicy(r16, r0, r10, 54);
        ComposerKt.sourceInformationMarkerStart(r10, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r20 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r10, 0));
        CompositionLocalMap r21 = r10.getCurrentCompositionLocalMap();
        Modifier r22 = ComposedModifierKt.materializeModifier(r10, r18);
        Function0 r110 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r10, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r10.getApplier() instanceof Applier) == true) goto L96;
        ComposablesKt.invalidApplier();
    L96:
        r10.startReusableNode();
        if (r10.getInserting() == false) goto L99;
        r10.createNode(r110);
    L100:
        Composer r111 = Updater.constructor-impl(r10);
        Updater.set-impl(r111, r19, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r111, r21, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r111.getInserting() == false) goto L103;
    L104:
        r111.updateRememberedValue(Integer.valueOf(r20));
        r111.apply(Integer.valueOf(r20), r23);
    L105:
        Updater.set-impl(r111, r22, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r10, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        RowScopeInstance r24 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r10, -1483502740, "C228@8275L299:ContextMenuUi.android.kt#3xeu6s");
        if (r13 != null) goto L108;
        r10.startReplaceGroup(-1483499797);
        r10.endReplaceGroup();
    L125:
        ContextMenuSpec r25 = ContextMenuSpec.INSTANCE;
        if (r27 == false) goto L128;
        long r35 = r12.m495getTextColor0d7_KjU();
    L129:
        TextStyle r36 = r25.m512textStyle8_81llA(r35);
        Function3<? super Color, ? super Composer, ? super Integer, Unit> r37 = r13;
        Composer r210 = r10;
        BasicTextKt.m1493BasicTextRWo7tUw(r26, r24.weight((Modifier) Modifier.Companion, 1.0f, true), r36, null, 0, false, 1, 0, null, null, r210, (r14 & 14) | 1572864, 952);
        ComposerKt.sourceInformationMarkerEnd(r210);
        ComposerKt.sourceInformationMarkerEnd(r210);
        r210.endNode();
        ComposerKt.sourceInformationMarkerEnd(r210);
        ComposerKt.sourceInformationMarkerEnd(r210);
        ComposerKt.sourceInformationMarkerEnd(r210);
        if (ComposerKt.isTraceInProgress() == false) goto L132;
        ComposerKt.traceEventEnd();
    L132:
        final Modifier r38 = r1;
        final Function3<? super Color, ? super Composer, ? super Integer, Unit> r39 = r37;
    L134:
        ScopeUpdateScope r112 = r210.endRestartGroup();
        if (r112 == null) goto L138;
        r112.updateScope(new ContextMenuUi_androidKt$$ExternalSyntheticLambda5(r26, r27, r28, r38, r39, r31, r33, r34));
        return;
    L138:
        return;
    L128:
        r35 = r12.m493getDisabledTextColor0d7_KjU();
        goto L129
    L108:
        r10.startReplaceGroup(-1483499796);
        ComposerKt.sourceInformation(r10, "*217@7862L394");
        Modifier r40 = SizeKt.m1079requiredSizeInqDBjuR0$default(Modifier.Companion, ContextMenuSpec.INSTANCE.m505getIconSizeD9Ej5fM(), 0.0f, ContextMenuSpec.INSTANCE.m505getIconSizeD9Ej5fM(), ContextMenuSpec.INSTANCE.m505getIconSizeD9Ej5fM(), 2, null);
        ComposerKt.sourceInformationMarkerStart(r10, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy r41 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r10, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r42 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r10, 0));
        CompositionLocalMap r43 = r10.getCurrentCompositionLocalMap();
        Modifier r44 = ComposedModifierKt.materializeModifier(r10, r40);
        Function0 r45 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r10, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r10.getApplier() instanceof Applier) == true) goto L111;
        ComposablesKt.invalidApplier();
    L111:
        r10.startReusableNode();
        if (r10.getInserting() == false) goto L114;
        r10.createNode(r45);
    L115:
        Composer r46 = Updater.constructor-impl(r10);
        Updater.set-impl(r46, r41, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r46, r43, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r47 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r46.getInserting() == false) goto L118;
    L119:
        r46.updateRememberedValue(Integer.valueOf(r42));
        r46.apply(Integer.valueOf(r42), r47);
    L120:
        Updater.set-impl(r46, r44, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r10, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance r48 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r10, 1062316871, "C225@8177L65:ContextMenuUi.android.kt#3xeu6s");
        if (r27 == false) goto L123;
        long r49 = r12.m494getIconColor0d7_KjU();
    L124:
        r13.invoke(Color.box-impl(r49), r10, 0);
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        r10.endNode();
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        Unit r50 = Unit.INSTANCE;
        r10.endReplaceGroup();
        Unit r51 = Unit.INSTANCE;
        goto L125
    L123:
        r49 = r12.m492getDisabledIconColor0d7_KjU();
        goto L124
    L118:
        if (Intrinsics.areEqual(r46.rememberedValue(), Integer.valueOf(r42)) == true) goto L120;
    L114:
        r10.useNode();
        goto L115
    L103:
        if (Intrinsics.areEqual(r111.rememberedValue(), Integer.valueOf(r20)) == true) goto L105;
    L99:
        r10.useNode();
        goto L100
    L91:
        if (r17 != Composer.Companion.getEmpty()) goto L93;
    L87:
        r11 = false;
        goto L88
    L83:
        r9 = false;
        goto L85
    L73:
        r8 = r6;
        goto L75
    L133:
        r210 = r10;
        r210.skipToGroupEnd();
        r38 = r6;
        r39 = r13;
        goto L134
    L68:
        r5 = false;
        goto L70
    L59:
        if ((r33 & 196608) != 0) goto L65;
        if (r10.changedInstance(r31) == false) goto L63;
        int r113 = 131072;
    L64:
        r3 = r3 | r113;
        goto L65
    L63:
        r113 = 65536;
        goto L64
    L48:
        if ((r33 & 24576) != 0) goto L54;
        r13 = r30;
        if (r10.changedInstance(r13) == false) goto L52;
        int r114 = 16384;
    L53:
        r3 = r3 | r114;
        goto L56
    L52:
        r114 = 8192;
        goto L53
    L37:
        if ((r33 & 3072) != 0) goto L43;
        r6 = r29;
        if (r10.changed(r6) == false) goto L41;
        int r52 = 2048;
    L42:
        r3 = r3 | r52;
        goto L44
    L41:
        r52 = 1024;
        goto L42
    L26:
        r12 = r28;
        if ((r33 & 384) != 0) goto L33;
        if (r10.changed(r12) == false) goto L31;
        int r53 = 256;
    L32:
        r3 = r3 | r53;
        goto L33
    L31:
        r53 = 128;
        goto L32
    L17:
        if ((r33 & 48) != 0) goto L24;
        if (r10.changed(r27) == false) goto L21;
        int r54 = 32;
    L22:
        r3 = r3 | r54;
        goto L24
    L21:
        r54 = 16;
        goto L22
    L6:
        if ((r33 & 6) != 0) goto L12;
        r2 = r26;
        if (r10.changed(r2) == false) goto L10;
        int r55 = 4;
    L11:
        r3 = r55 | r33;
        goto L14
    L10:
        r55 = 2;
        goto L11
    L12:
        r2 = r26;
        r3 = r33;
        goto L14
    }

    private static final Unit ContextMenuItem$lambda$5$lambda$4(boolean r0, Function0 r1) {
        if (r0 == false) goto L5;
        r1.invoke();
    L5:
        return Unit.INSTANCE;
    }

    public static final ContextMenuColors getDefaultContextMenuColors() {
        return DefaultContextMenuColors;
    }

    public static final ContextMenuColors computeContextMenuColors(int r20, int r21, Composer r22, int r23, int r24) {
        ComposerKt.sourceInformationMarkerStart(r22, 1689505294, "C(computeContextMenuColors)N(backgroundStyleId,foregroundStyleId)384@14138L7,385@14194L7,385@14157L851:ContextMenuUi.android.kt#3xeu6s");
        if ((r24 & 1) == 0) goto L5;
        int r1 = R.style.Widget.PopupMenu;
    L7:
        if ((r24 & 2) == 0) goto L9;
        int r3 = R.style.TextAppearance.Widget.PopupMenu.Large;
    L11:
        if (ComposerKt.isTraceInProgress() == false) goto L13;
        ComposerKt.traceEventStart(1689505294, r23, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:383)");
    L13:
        CompositionLocal r2 = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(r22, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r4 = r22.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r22);
        Context r5 = (Context) r4;
        CompositionLocal r6 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart(r22, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r7 = r22.consume(r6);
        ComposerKt.sourceInformationMarkerEnd(r22);
        ComposerKt.sourceInformationMarkerStart(r22, 116959905, "CC(remember):ContextMenuUi.android.kt#9igjgp");
        boolean r8 = r22.changed(r5);
        boolean r9 = r22.changed((Configuration) r7) | r8;
        Object r10 = r22.rememberedValue();
        if (r9 == false) goto L16;
    L17:
        ContextMenuColors r11 = DefaultContextMenuColors;
        long r12 = m520resolveColorg2O1Hgs(r5, r1, R.attr.colorBackground, r11.m491getBackgroundColor0d7_KjU());
        ColorStateList r13 = resolveColorStateList(r5, r3, R.attr.textColorPrimary);
        long r14 = m519enabledColor4WTKRHQ(r13, r11.m495getTextColor0d7_KjU());
        long r15 = m518disabledColor4WTKRHQ(r13, r11.m493getDisabledTextColor0d7_KjU());
        ContextMenuColors r16 = new ContextMenuColors(r12, r14, r14, r15, r15, null);
        r22.updateRememberedValue(r16);
        r10 = r16;
    L18:
        ContextMenuColors r17 = (ContextMenuColors) r10;
        ComposerKt.sourceInformationMarkerEnd(r22);
        if (ComposerKt.isTraceInProgress() == false) goto L21;
        ComposerKt.traceEventEnd();
    L21:
        ComposerKt.sourceInformationMarkerEnd(r22);
        return r17;
    L16:
        if (r10 != Composer.Companion.getEmpty()) goto L18;
    L9:
        r3 = r21;
        goto L11
    L5:
        r1 = r20;
        goto L7
    }

    /* JADX INFO: renamed from: resolveColor-g2O1Hgs, reason: not valid java name */
    private static final long m520resolveColorg2O1Hgs(Context r0, int r1, int r2, long r3) {
        TypedArray r4 = r0.obtainStyledAttributes(r1, new int[]{r2});
        int r5 = ColorKt.toArgb-8_81llA(r3);
        int r6 = r4.getColor(0, r5);
        r4.recycle();
        if (r6 != r5) goto L6;
        return r3;
    L6:
        return ColorKt.Color(r6);
    }

    private static final ColorStateList resolveColorStateList(Context r0, int r1, int r2) {
        TypedArray r3 = r0.obtainStyledAttributes(r1, new int[]{r2});
        ColorStateList r4 = r3.getColorStateList(0);
        r3.recycle();
        return r4;
    }

    /* JADX INFO: renamed from: enabledColor-4WTKRHQ, reason: not valid java name */
    private static final long m519enabledColor4WTKRHQ(ColorStateList r2, long r3) {
        int r0 = ColorKt.toArgb-8_81llA(r3);
        if (r2 == null) goto L5;
        Integer r4 = Integer.valueOf(r2.getColorForState(new int[]{R.attr.state_enabled}, r0));
    L6:
        if (r4 != null) goto L8;
    L12:
        return r3;
    L8:
        if (r4.intValue() == r0) goto L12;
        return ColorKt.Color(r4.intValue());
    L5:
        r4 = null;
        goto L6
    }

    /* JADX INFO: renamed from: disabledColor-4WTKRHQ, reason: not valid java name */
    private static final long m518disabledColor4WTKRHQ(ColorStateList r2, long r3) {
        int r0 = ColorKt.toArgb-8_81llA(r3);
        if (r2 == null) goto L5;
        Integer r4 = Integer.valueOf(r2.getColorForState(new int[]{-16842910}, r0));
    L6:
        if (r4 != null) goto L8;
    L12:
        return r3;
    L8:
        if (r4.intValue() == r0) goto L12;
        return ColorKt.Color(r4.intValue());
    L5:
        r4 = null;
        goto L6
    }
}
