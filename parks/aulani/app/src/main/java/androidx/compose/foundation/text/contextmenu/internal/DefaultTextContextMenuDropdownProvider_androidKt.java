package androidx.compose.foundation.text.contextmenu.internal;

import android.content.Context;
import androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProvider;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.ContextMenuSpec;
import androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuComponent;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuItem;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSeparator;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuTextClassificationItem;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterModifierKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0002\u0010\u0005\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\u0010\u000b\u001a+\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003H\u0003¢\u0006\u0002\u0010\u0015\u001a\u001d\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0003¢\u0006\u0002\u0010\u0019\u001a!\u0010\u001a\u001a\u00020\u00012\b\b\u0001\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0003¢\u0006\u0004\b\u001f\u0010 \"\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002"}, d2 = {"ProvideDefaultTextContextMenuDropdown", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "defaultTextContextMenuDropdown", "Landroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider;", "DefaultPopupProperties", "Landroidx/compose/ui/window/PopupProperties;", "OpenContextMenu", "session", "Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuSession;", "dataProvider", "Landroidx/compose/foundation/text/contextmenu/provider/TextContextMenuDataProvider;", "anchorLayoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "(Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuSession;Landroidx/compose/foundation/text/contextmenu/provider/TextContextMenuDataProvider;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DefaultTextContextMenuDropdown", "data", "Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", "(Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuSession;Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;Landroidx/compose/runtime/Composer;I)V", "IconBox", "resId", "", "tint", "Landroidx/compose/ui/graphics/Color;", "IconBox-RPmYEkk", "(IJLandroidx/compose/runtime/Composer;I)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DefaultTextContextMenuDropdownProvider_androidKt {
    private static final PopupProperties DefaultPopupProperties = null;

    /* JADX INFO: renamed from: $r8$lambda$3ddmXUunK-mbB51PPY2Wnp821i0, reason: not valid java name */
    public static /* synthetic */ Unit m1666$r8$lambda$3ddmXUunKmbB51PPY2Wnp821i0(TextContextMenuSession r0) {
        return OpenContextMenu$lambda$5$lambda$4(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$9N2Q3gdtJA2gn7VpKODS2p5qIh0(TextContextMenuComponent r0, TextContextMenuSession r1) {
        return DefaultTextContextMenuDropdown$lambda$10$lambda$9$lambda$8$lambda$7(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$AvYGtthPTXMQeeIkYPPs1yE1890(TextContextMenuData r0, Context r1, TextContextMenuSession r2, ContextMenuScope r3) {
        return DefaultTextContextMenuDropdown$lambda$10$lambda$9(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$H7mv3QFDt7js7URSg8Pr4hbp-2o, reason: not valid java name */
    public static /* synthetic */ Unit m1667$r8$lambda$H7mv3QFDt7js7URSg8Pr4hbp2o(TextContextMenuSession r0, TextContextMenuDataProvider r1, Function0 r2, int r3, Composer r4, int r5) {
        return OpenContextMenu$lambda$6(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ Unit $r8$lambda$ZKul9nDFo4jV7ybaaftiFtx2Uac(Function2 r0, int r1, Composer r2, int r3) {
        return ProvideDefaultTextContextMenuDropdown$lambda$0(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$_YCKLTbWUe9bfQK9iJVyyrk6WkM(int r0, long r1, int r3, Composer r4, int r5) {
        return IconBox_RPmYEkk$lambda$13(r0, r1, r3, r4, r5);
    }

    public static /* synthetic */ Unit $r8$lambda$b0UlxWzRwrUNahDL14voWyLpPhE(TextContextMenuSession r0, TextContextMenuData r1, int r2, Composer r3, int r4) {
        return DefaultTextContextMenuDropdown$lambda$11(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$jZ4FzC0e27ughQTsU6oMmvMSBKY(int r0, long r1, int r3, Composer r4, int r5) {
        return IconBox_RPmYEkk$lambda$15(r0, r1, r3, r4, r5);
    }

    /* JADX INFO: renamed from: $r8$lambda$jm-LhKU1P6PhC4U-lxkdKefy-zA, reason: not valid java name */
    public static /* synthetic */ Unit m1668$r8$lambda$jmLhKU1P6PhC4UlxkdKefyzA(Modifier r0, Function2 r1, int r2, Composer r3, int r4) {
        return ProvideDefaultTextContextMenuDropdown$lambda$1(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ IntOffset $r8$lambda$uktqS7lB8xuk50HvZLBlCPsbXGE(TextContextMenuDataProvider r0, Function0 r1) {
        return OpenContextMenu$lambda$3$lambda$2(r0, r1);
    }

    private static final Unit DefaultTextContextMenuDropdown$lambda$11(TextContextMenuSession r0, TextContextMenuData r1, int r2, Composer r3, int r4) {
        DefaultTextContextMenuDropdown(r0, r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit IconBox_RPmYEkk$lambda$13(int r0, long r1, int r3, Composer r4, int r5) {
        m1669IconBoxRPmYEkk(r0, r1, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit IconBox_RPmYEkk$lambda$15(int r0, long r1, int r3, Composer r4, int r5) {
        m1669IconBoxRPmYEkk(r0, r1, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit OpenContextMenu$lambda$6(TextContextMenuSession r0, TextContextMenuDataProvider r1, Function0 r2, int r3, Composer r4, int r5) {
        OpenContextMenu(r0, r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ProvideDefaultTextContextMenuDropdown$lambda$0(Function2 r0, int r1, Composer r2, int r3) {
        ProvideDefaultTextContextMenuDropdown(r0, r2, RecomposeScopeImplKt.updateChangedFlags(r1 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ProvideDefaultTextContextMenuDropdown$lambda$1(Modifier r0, Function2 r1, int r2, Composer r3, int r4) {
        ProvideDefaultTextContextMenuDropdown(r0, r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$DefaultTextContextMenuDropdown(TextContextMenuSession r0, TextContextMenuData r1, Composer r2, int r3) {
        DefaultTextContextMenuDropdown(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: access$IconBox-RPmYEkk, reason: not valid java name */
    public static final /* synthetic */ void m1670access$IconBoxRPmYEkk(int r0, long r1, Composer r3, int r4) {
        m1669IconBoxRPmYEkk(r0, r1, r3, r4);
    }

    public static final /* synthetic */ void access$OpenContextMenu(TextContextMenuSession r0, TextContextMenuDataProvider r1, Function0 r2, Composer r3, int r4) {
        OpenContextMenu(r0, r1, r2, r3, r4);
    }

    public static final void ProvideDefaultTextContextMenuDropdown(final Function2<? super Composer, ? super Integer, Unit> r4, Composer r5, final int r6) {
        Composer r7 = r5.startRestartGroup(422095256);
        ComposerKt.sourceInformation(r7, "C(ProvideDefaultTextContextMenuDropdown)N(content)72@3752L297:DefaultTextContextMenuDropdownProvider.android.kt#18dpbw");
        if ((r6 & 6) == 0) goto L5;
        int r1 = r6;
    L11:
        if ((r1 & 3) == 2) goto L13;
        boolean r2 = true;
    L15:
        if (r7.shouldExecute(r2, r1 & 1) == true) goto L17;
        r7.skipToGroupEnd();
    L23:
        ScopeUpdateScope r8 = r7.endRestartGroup();
        if (r8 == null) goto L27;
        r8.updateScope(new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda1(r4, r6));
        return;
    L27:
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(422095256, r1, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:71)");
    L19:
        BasicTextContextMenuProviderKt.ProvideBasicTextContextMenu(TextContextMenuProviderKt.getLocalTextContextMenuDropdownProvider(), ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.INSTANCE.getLambda$129995601$foundation_release(), r4, r7, ((r1 << 6) & 896) | 54);
        if (ComposerKt.isTraceInProgress() == false) goto L23;
        ComposerKt.traceEventEnd();
        goto L23
    L13:
        r2 = false;
        goto L15
    L5:
        if (r7.changedInstance(r4) == false) goto L7;
        int r3 = 4;
    L8:
        r1 = r3 | r6;
        goto L11
    L7:
        r3 = 2;
        goto L8
    }

    public static final void ProvideDefaultTextContextMenuDropdown(Modifier r7, Function2<? super Composer, ? super Integer, Unit> r8, Composer r9, final int r10) {
        Composer r5 = r9.startRestartGroup(1392105195);
        ComposerKt.sourceInformation(r5, "C(ProvideDefaultTextContextMenuDropdown)N(modifier,content)86@4186L326:DefaultTextContextMenuDropdownProvider.android.kt#18dpbw");
        if ((r10 & 6) == 0) goto L5;
        int r11 = r10;
    L11:
        if ((r10 & 48) != 0) goto L18;
        if (r5.changedInstance(r8) == false) goto L15;
        int r1 = 32;
    L16:
        r11 = r11 | r1;
        goto L18
    L15:
        r1 = 16;
    L18:
        if ((r11 & 19) == 18) goto L20;
        boolean r2 = true;
    L22:
        if (r5.shouldExecute(r2, r11 & 1) == true) goto L24;
        final Modifier r3 = r7;
        final Function2<? super Composer, ? super Integer, Unit> r4 = r8;
        r5.skipToGroupEnd();
    L30:
        ScopeUpdateScope r12 = r5.endRestartGroup();
        if (r12 == null) goto L34;
        r12.updateScope(new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda4(r3, r4, r10));
        return;
    L34:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventStart(1392105195, r11, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:85)");
    L26:
        r3 = r7;
        r4 = r8;
        BasicTextContextMenuProviderKt.ProvideBasicTextContextMenu(r3, TextContextMenuProviderKt.getLocalTextContextMenuDropdownProvider(), ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.INSTANCE.getLambda$636288403$foundation_release(), r4, r5, ((r11 & 14) | 432) | ((r11 << 6) & 7168));
        if (ComposerKt.isTraceInProgress() == false) goto L30;
        ComposerKt.traceEventEnd();
        goto L30
    L20:
        r2 = false;
        goto L22
    L5:
        if (r5.changed(r7) == false) goto L7;
        int r13 = 4;
    L8:
        r11 = r13 | r10;
        goto L11
    L7:
        r13 = 2;
        goto L8
    }

    public static final BasicTextContextMenuProvider defaultTextContextMenuDropdown(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, 1197778906, "C(defaultTextContextMenuDropdown)98@4610L158:DefaultTextContextMenuDropdownProvider.android.kt#18dpbw");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1197778906, r4, -1, "androidx.compose.foundation.text.contextmenu.internal.defaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:98)");
    L5:
        BasicTextContextMenuProvider r5 = BasicTextContextMenuProviderKt.basicTextContextMenuProvider(ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.INSTANCE.m1665getLambda$1357803046$foundation_release(), r3, 6);
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r5;
    }

    static {
        DefaultPopupProperties = new PopupProperties(true, false, false, false, 14, null);
    }

    private static final void OpenContextMenu(final TextContextMenuSession r10, final TextContextMenuDataProvider r11, final Function0<? extends LayoutCoordinates> r12, Composer r13, final int r14) {
        Composer r5 = r13.startRestartGroup(-2040393164);
        ComposerKt.sourceInformation(r5, "C(OpenContextMenu)N(session,dataProvider,anchorLayoutCoordinates)111@5065L252,121@5412L19,123@5484L143,119@5323L304:DefaultTextContextMenuDropdownProvider.android.kt#18dpbw");
        if ((r14 & 6) == 0) goto L5;
        int r15 = r14;
    L14:
        if ((r14 & 48) != 0) goto L24;
        if ((r14 & 64) != 0) goto L18;
        boolean r3 = r5.changed(r11);
    L19:
        if (r3 == false) goto L21;
        int r4 = 32;
    L22:
        r15 = r15 | r4;
        goto L24
    L21:
        r4 = 16;
        goto L22
    L18:
        r3 = r5.changedInstance(r11);
    L24:
        if ((r14 & 384) == 0) goto L26;
    L30:
        boolean r7 = false;
        if ((r15 & 147) == 146) goto L33;
        boolean r6 = true;
    L35:
        if (r5.shouldExecute(r6, r15 & 1) == true) goto L37;
        r5.skipToGroupEnd();
    L69:
        ScopeUpdateScope r16 = r5.endRestartGroup();
        if (r16 == null) goto L73;
        r16.updateScope(new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda9(r10, r11, r12, r14));
        return;
    L73:
        return;
    L37:
        if (ComposerKt.isTraceInProgress() == false) goto L39;
        ComposerKt.traceEventStart(-2040393164, r15, -1, "androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu (DefaultTextContextMenuDropdownProvider.android.kt:109)");
    L39:
        ComposerKt.sourceInformationMarkerStart(r5, 1982231056, "CC(remember):DefaultTextContextMenuDropdownProvider.android.kt#9igjgp");
        if ((r15 & 112) != 32) goto L42;
    L47:
        boolean r0 = true;
    L48:
        Object r8 = r5.rememberedValue();
        if (r0 == false) goto L51;
    L52:
        r8 = new MaintainWindowPositionPopupPositionProvider(new ContextMenuPopupPositionProvider(new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7(r11, r12), null, 2, null));
        r5.updateRememberedValue(r8);
    L53:
        ComposerKt.sourceInformationMarkerEnd(r5);
        MaintainWindowPositionPopupPositionProvider r9 = (MaintainWindowPositionPopupPositionProvider) r8;
        ComposerKt.sourceInformationMarkerStart(r5, 1982241927, "CC(remember):DefaultTextContextMenuDropdownProvider.android.kt#9igjgp");
        if ((r15 & 14) != 4) goto L56;
    L59:
        r7 = true;
    L60:
        Object r17 = r5.rememberedValue();
        if (r7 == false) goto L63;
    L64:
        r17 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8(r10);
        r5.updateRememberedValue(r17);
    L65:
        ComposerKt.sourceInformationMarkerEnd(r5);
        AndroidPopup_androidKt.Popup(r9, (Function0) r17, DefaultPopupProperties, ComposableLambdaKt.rememberComposableLambda(1315155414, true, new AnonymousClass2(r11, r10), r5, 54), r5, 3456, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L69;
        ComposerKt.traceEventEnd();
        goto L69
    L63:
        if (r17 != Composer.Companion.getEmpty()) goto L65;
    L56:
        if ((r15 & 8) == 0) goto L60;
        if (r5.changedInstance(r10) == false) goto L60;
    L51:
        if (r8 != Composer.Companion.getEmpty()) goto L53;
    L42:
        if ((r15 & 64) != 0) goto L44;
    L46:
        r0 = false;
        goto L48
    L44:
        if (r5.changed(r11) == false) goto L46;
    L33:
        r6 = false;
        goto L35
    L26:
        if (r5.changedInstance(r12) == false) goto L28;
        int r18 = 256;
    L29:
        r15 = r15 | r18;
        goto L30
    L28:
        r18 = 128;
        goto L29
    L5:
        if ((r14 & 8) != 0) goto L7;
        boolean r19 = r5.changed(r10);
    L8:
        if (r19 == false) goto L10;
        int r110 = 4;
    L11:
        r15 = r110 | r14;
        goto L14
    L10:
        r110 = 2;
        goto L11
    L7:
        r19 = r5.changedInstance(r10);
        goto L8
    }

    private static final IntOffset OpenContextMenu$lambda$3$lambda$2(TextContextMenuDataProvider r0, Function0 r1) {
        return IntOffset.box-impl(IntOffsetKt.round-k-4lQ0M(r0.mo1693positiontuRUvjQ((LayoutCoordinates) r1.invoke())));
    }

    private static final Unit OpenContextMenu$lambda$5$lambda$4(TextContextMenuSession r0) {
        r0.close();
        return Unit.INSTANCE;
    }

    private static final void DefaultTextContextMenuDropdown(final TextContextMenuSession r7, final TextContextMenuData r8, Composer r9, final int r10) {
        Composer r4 = r9.startRestartGroup(1904307118);
        ComposerKt.sourceInformation(r4, "C(DefaultTextContextMenuDropdown)N(session,data)140@5937L900,140@5912L925:DefaultTextContextMenuDropdownProvider.android.kt#18dpbw");
        if ((r10 & 6) == 0) goto L5;
        int r11 = r10;
    L14:
        if ((r10 & 48) == 0) goto L16;
    L20:
        boolean r5 = false;
        if ((r11 & 19) == 18) goto L23;
        boolean r2 = true;
    L25:
        if (r4.shouldExecute(r2, r11 & 1) == true) goto L27;
        r4.skipToGroupEnd();
    L45:
        ScopeUpdateScope r12 = r4.endRestartGroup();
        if (r12 == null) goto L49;
        r12.updateScope(new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda3(r7, r8, r10));
        return;
    L49:
        return;
    L27:
        if (ComposerKt.isTraceInProgress() == false) goto L29;
        ComposerKt.traceEventStart(1904307118, r11, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:133)");
    L29:
        r4.startReplaceGroup(-1009462744);
        ComposerKt.sourceInformation(r4, "136@5856L7");
        CompositionLocal r0 = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r1 = r4.consume(r0);
        ComposerKt.sourceInformationMarkerEnd(r4);
        final Context r3 = (Context) r1;
        r4.endReplaceGroup();
        ComposerKt.sourceInformationMarkerStart(r4, 383082994, "CC(remember):DefaultTextContextMenuDropdownProvider.android.kt#9igjgp");
        boolean r6 = r4.changedInstance(r8);
        if ((r11 & 14) != 4) goto L32;
    L35:
        r5 = true;
    L36:
        boolean r13 = (r6 | r5) | r4.changedInstance(r3);
        Object r14 = r4.rememberedValue();
        if (r13 == false) goto L39;
    L40:
        r14 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda2(r8, r3, r7);
        r4.updateRememberedValue(r14);
    L41:
        ComposerKt.sourceInformationMarkerEnd(r4);
        ContextMenuUi_androidKt.ContextMenuColumnBuilder(null, null, (Function1) r14, r4, 0, 3);
        if (ComposerKt.isTraceInProgress() == false) goto L45;
        ComposerKt.traceEventEnd();
        goto L45
    L39:
        if (r14 != Composer.Companion.getEmpty()) goto L41;
    L32:
        if ((r11 & 8) == 0) goto L36;
        if (r4.changedInstance(r7) == false) goto L36;
    L23:
        r2 = false;
        goto L25
    L16:
        if (r4.changedInstance(r8) == false) goto L18;
        int r15 = 32;
    L19:
        r11 = r11 | r15;
        goto L20
    L18:
        r15 = 16;
        goto L19
    L5:
        if ((r10 & 8) != 0) goto L7;
        boolean r16 = r4.changed(r7);
    L8:
        if (r16 == false) goto L10;
        int r17 = 4;
    L11:
        r11 = r17 | r10;
        goto L14
    L10:
        r17 = 2;
        goto L11
    L7:
        r16 = r4.changedInstance(r7);
        goto L8
    }

    private static final Unit DefaultTextContextMenuDropdown$lambda$10$lambda$9(TextContextMenuData r12, Context r13, final TextContextMenuSession r14, ContextMenuScope r15) {
        List<TextContextMenuComponent> r16 = r12.getComponents();
        int r0 = r16.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L19;
        final TextContextMenuComponent r2 = r16.get(r1);
        if ((r2 instanceof TextContextMenuItem) == false) goto L11;
        Function2<Composer, Integer, String> r5 = new DefaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$1(r2);
        if (((TextContextMenuItem) r2).getLeadingIcon() != 0) goto L9;
        Function3 r3 = null;
    L10:
        ContextMenuScope r4 = r15;
        ContextMenuScope.item$default(r4, r5, null, false, r3, new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0(r2, r14), 6, null);
    L17:
        r1 = r1 + 1;
        r15 = r4;
        goto L3
    L9:
        r3 = ComposableLambdaKt.composableLambdaInstance(-1930700965, true, new DefaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$2(r2));
        goto L10
    L11:
        r4 = r15;
        if ((r2 instanceof TextContextMenuTextClassificationItem) == false) goto L15;
        TextContextMenuHelperApi28.INSTANCE.textClassificationItem(r4, r13, (TextContextMenuTextClassificationItem) r2);
        goto L17
    L15:
        if ((r2 instanceof TextContextMenuSeparator) == false) goto L17;
        r4.separator();
        goto L17
    L19:
        return Unit.INSTANCE;
    }

    private static final Unit DefaultTextContextMenuDropdown$lambda$10$lambda$9$lambda$8$lambda$7(TextContextMenuComponent r0, TextContextMenuSession r1) {
        ((TextContextMenuItem) r0).getOnClick().invoke(r1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: IconBox-RPmYEkk, reason: not valid java name */
    private static final void m1669IconBoxRPmYEkk(final int r22, final long r23, Composer r25, final int r26) {
        Composer r8 = r25.startRestartGroup(-1240244237);
        ComposerKt.sourceInformation(r8, "C(IconBox)N(resId,tint:c#ui.graphics.Color)167@6979L7,169@7024L182,176@7267L35,177@7325L75,178@7405L146:DefaultTextContextMenuDropdownProvider.android.kt#18dpbw");
        if ((r26 & 6) == 0) goto L5;
        int r4 = r26;
    L11:
        if ((r26 & 48) == 0) goto L13;
    L17:
        boolean r11 = true;
        if ((r4 & 19) == 18) goto L20;
        boolean r6 = true;
    L22:
        if (r8.shouldExecute(r6, r4 & 1) == true) goto L24;
        r8.skipToGroupEnd();
    L62:
        ScopeUpdateScope r1 = r8.endRestartGroup();
        if (r1 == null) goto L66;
        Function2 r5 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda6(r22, r23, r26);
    L43:
        r1.updateScope(r5);
        return;
    L66:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventStart(-1240244237, r4, -1, "androidx.compose.foundation.text.contextmenu.internal.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:166)");
    L26:
        CompositionLocal r2 = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(r8, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r3 = r8.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r8);
        Context r7 = (Context) r3;
        ComposerKt.sourceInformationMarkerStart(r8, 2126201449, "CC(remember):DefaultTextContextMenuDropdownProvider.android.kt#9igjgp");
        boolean r9 = r8.changed(r7);
        if ((r4 & 14) != 4) goto L29;
        boolean r10 = true;
    L30:
        boolean r12 = r10 | r9;
        Object r13 = r8.rememberedValue();
        if (r12 == false) goto L33;
    L34:
        r13 = Integer.valueOf(r7.obtainStyledAttributes(new int[]{r22}).getResourceId(0, -1));
        r8.updateRememberedValue(r13);
    L35:
        int r14 = ((Number) r13).intValue();
        ComposerKt.sourceInformationMarkerEnd(r8);
        if (r14 == (-1)) goto L38;
        Painter r15 = PainterResources_androidKt.painterResource(r14, r8, 0);
        ComposerKt.sourceInformationMarkerStart(r8, 2126210974, "CC(remember):DefaultTextContextMenuDropdownProvider.android.kt#9igjgp");
        if ((r4 & 112) == 32) goto L49;
        r11 = false;
    L49:
        Object r16 = r8.rememberedValue();
        if (r11 == true) goto L54;
        if (r16 == Composer.Companion.getEmpty()) goto L54;
    L58:
        ComposerKt.sourceInformationMarkerEnd(r8);
        BoxKt.Box(PainterModifierKt.paint$default(SizeKt.m1083size3ABfNKs(Modifier.Companion, ContextMenuSpec.INSTANCE.m505getIconSizeD9Ej5fM()), r15, false, null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) r16, 22, null), r8, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L62;
        ComposerKt.traceEventEnd();
    L54:
        if (r23 != 16) goto L56;
        r16 = null;
    L57:
        r8.updateRememberedValue(r16);
        goto L58
    L56:
        r16 = ColorFilter.Companion.tint-xETnrds$default(ColorFilter.Companion, r23, 0, 2, null);
        goto L57
    L38:
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventEnd();
    L40:
        r1 = r8.endRestartGroup();
        if (r1 == null) goto L65;
        r5 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda5(r22, r23, r26);
        goto L43
    L65:
        return;
    L33:
        if (r13 != Composer.Companion.getEmpty()) goto L35;
    L29:
        r10 = false;
        goto L30
    L20:
        r6 = false;
        goto L22
    L13:
        if (r8.changed(r23) == false) goto L15;
        int r17 = 32;
    L16:
        r4 = r4 | r17;
        goto L17
    L15:
        r17 = 16;
        goto L16
    L5:
        if (r8.changed(r22) == false) goto L7;
        int r18 = 4;
    L8:
        r4 = r18 | r26;
        goto L11
    L7:
        r18 = 2;
        goto L8
    }
}
