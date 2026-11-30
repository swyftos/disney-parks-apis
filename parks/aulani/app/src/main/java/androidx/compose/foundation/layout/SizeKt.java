package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0000\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\u0004\u001a#\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0000\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000e\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\n\u001a'\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\n\u001a;\u0010\u0014\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0000\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001c\u0010\u0004\u001a\u001b\u0010\u001d\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001e\u0010\u0004\u001a\u001b\u0010\u001f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b \u0010\u0004\u001a#\u0010\u001f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0000\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b!\u0010\n\u001a\u001b\u0010\u001f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\"\u0010\r\u001a'\u0010#\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002H\u0007¢\u0006\u0004\b$\u0010\n\u001a'\u0010%\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002H\u0007¢\u0006\u0004\b&\u0010\n\u001a;\u0010'\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0002H\u0007¢\u0006\u0004\b(\u0010\u001a\u001a\u0016\u0010)\u001a\u00020\u0001*\u00020\u00012\b\b\u0003\u0010*\u001a\u00020+H\u0007\u001a\u0016\u0010.\u001a\u00020\u0001*\u00020\u00012\b\b\u0003\u0010*\u001a\u00020+H\u0007\u001a\u0016\u00100\u001a\u00020\u0001*\u00020\u00012\b\b\u0003\u0010*\u001a\u00020+H\u0007\u001a \u00102\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u000206H\u0007\u001a \u0010:\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u00103\u001a\u00020;2\b\b\u0002\u00105\u001a\u000206H\u0007\u001a \u0010>\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u00103\u001a\u00020?2\b\b\u0002\u00105\u001a\u000206H\u0007\u001a'\u0010B\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0002H\u0007¢\u0006\u0004\bC\u0010\n\"\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010/\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u00109\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010<\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010=\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010@\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010A\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"width", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Dp;", "width-3ABfNKs", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "height", "height-3ABfNKs", "size", "size-3ABfNKs", "size-VpY3zN4", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/DpSize;", "size-6HolHcs", "(Landroidx/compose/ui/Modifier;J)Landroidx/compose/ui/Modifier;", "widthIn", "min", "max", "widthIn-VpY3zN4", "heightIn", "heightIn-VpY3zN4", "sizeIn", "minWidth", "minHeight", "maxWidth", "maxHeight", "sizeIn-qDBjuR0", "(Landroidx/compose/ui/Modifier;FFFF)Landroidx/compose/ui/Modifier;", "requiredWidth", "requiredWidth-3ABfNKs", "requiredHeight", "requiredHeight-3ABfNKs", "requiredSize", "requiredSize-3ABfNKs", "requiredSize-VpY3zN4", "requiredSize-6HolHcs", "requiredWidthIn", "requiredWidthIn-VpY3zN4", "requiredHeightIn", "requiredHeightIn-VpY3zN4", "requiredSizeIn", "requiredSizeIn-qDBjuR0", "fillMaxWidth", "fraction", "", "FillWholeMaxWidth", "Landroidx/compose/foundation/layout/FillElement;", "fillMaxHeight", "FillWholeMaxHeight", "fillMaxSize", "FillWholeMaxSize", "wrapContentWidth", "align", "Landroidx/compose/ui/Alignment$Horizontal;", "unbounded", "", "WrapContentWidthCenter", "Landroidx/compose/foundation/layout/WrapContentElement;", "WrapContentWidthStart", "wrapContentHeight", "Landroidx/compose/ui/Alignment$Vertical;", "WrapContentHeightCenter", "WrapContentHeightTop", "wrapContentSize", "Landroidx/compose/ui/Alignment;", "WrapContentSizeCenter", "WrapContentSizeTopStart", "defaultMinSize", "defaultMinSize-VpY3zN4", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SizeKt {
    private static final FillElement FillWholeMaxHeight = null;
    private static final FillElement FillWholeMaxSize = null;
    private static final FillElement FillWholeMaxWidth = null;
    private static final WrapContentElement WrapContentHeightCenter = null;
    private static final WrapContentElement WrapContentHeightTop = null;
    private static final WrapContentElement WrapContentSizeCenter = null;
    private static final WrapContentElement WrapContentSizeTopStart = null;
    private static final WrapContentElement WrapContentWidthCenter = null;
    private static final WrapContentElement WrapContentWidthStart = null;

    /* JADX INFO: renamed from: width-3ABfNKs, reason: not valid java name */
    public static final Modifier m1088width3ABfNKs(Modifier r9, final float r10) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SizeKt$width3ABfNKs$$inlined$debugInspectorInfo$1(r10);
    L7:
        return r9.then(new SizeElement(r10, 0.0f, r10, 0.0f, true, r1, 10, null));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: height-3ABfNKs, reason: not valid java name */
    public static final Modifier m1069height3ABfNKs(Modifier r9, final float r10) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SizeKt$height3ABfNKs$$inlined$debugInspectorInfo$1(r10);
    L7:
        return r9.then(new SizeElement(0.0f, r10, 0.0f, r10, true, r1, 5, null));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: size-6HolHcs, reason: not valid java name */
    public static final Modifier m1084size6HolHcs(Modifier r1, long r2) {
        return m1085sizeVpY3zN4(r1, DpSize.getWidth-D9Ej5fM(r2), DpSize.getHeight-D9Ej5fM(r2));
    }

    /* JADX INFO: renamed from: widthIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1090widthInVpY3zN4$default(Modifier r0, float r1, float r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = Dp.Companion.getUnspecified-D9Ej5fM();
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = Dp.Companion.getUnspecified-D9Ej5fM();
    L9:
        return m1089widthInVpY3zN4(r0, r1, r2);
    }

    /* JADX INFO: renamed from: widthIn-VpY3zN4, reason: not valid java name */
    public static final Modifier m1089widthInVpY3zN4(Modifier r9, final float r10, final float r11) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SizeKt$widthInVpY3zN4$$inlined$debugInspectorInfo$1(r10, r11);
    L7:
        return r9.then(new SizeElement(r10, 0.0f, r11, 0.0f, true, r1, 10, null));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: heightIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1071heightInVpY3zN4$default(Modifier r0, float r1, float r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = Dp.Companion.getUnspecified-D9Ej5fM();
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = Dp.Companion.getUnspecified-D9Ej5fM();
    L9:
        return m1070heightInVpY3zN4(r0, r1, r2);
    }

    /* JADX INFO: renamed from: heightIn-VpY3zN4, reason: not valid java name */
    public static final Modifier m1070heightInVpY3zN4(Modifier r9, final float r10, final float r11) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SizeKt$heightInVpY3zN4$$inlined$debugInspectorInfo$1(r10, r11);
    L7:
        return r9.then(new SizeElement(0.0f, r10, 0.0f, r11, true, r1, 5, null));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: sizeIn-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1087sizeInqDBjuR0$default(Modifier r0, float r1, float r2, float r3, float r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = Dp.Companion.getUnspecified-D9Ej5fM();
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = Dp.Companion.getUnspecified-D9Ej5fM();
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = Dp.Companion.getUnspecified-D9Ej5fM();
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = Dp.Companion.getUnspecified-D9Ej5fM();
    L15:
        return m1086sizeInqDBjuR0(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: sizeIn-qDBjuR0, reason: not valid java name */
    public static final Modifier m1086sizeInqDBjuR0(Modifier r8, final float r9, final float r10, final float r11, final float r12) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SizeKt$sizeInqDBjuR0$$inlined$debugInspectorInfo$1(r9, r10, r11, r12);
    L7:
        return r8.then(new SizeElement(r9, r10, r11, r12, true, r1, null));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: requiredWidth-3ABfNKs, reason: not valid java name */
    public static final Modifier m1080requiredWidth3ABfNKs(Modifier r9, final float r10) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SizeKt$requiredWidth3ABfNKs$$inlined$debugInspectorInfo$1(r10);
    L7:
        return r9.then(new SizeElement(r10, 0.0f, r10, 0.0f, false, r1, 10, null));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: requiredHeight-3ABfNKs, reason: not valid java name */
    public static final Modifier m1072requiredHeight3ABfNKs(Modifier r9, final float r10) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SizeKt$requiredHeight3ABfNKs$$inlined$debugInspectorInfo$1(r10);
    L7:
        return r9.then(new SizeElement(0.0f, r10, 0.0f, r10, false, r1, 5, null));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: requiredSize-6HolHcs, reason: not valid java name */
    public static final Modifier m1076requiredSize6HolHcs(Modifier r1, long r2) {
        return m1077requiredSizeVpY3zN4(r1, DpSize.getWidth-D9Ej5fM(r2), DpSize.getHeight-D9Ej5fM(r2));
    }

    /* JADX INFO: renamed from: requiredWidthIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1082requiredWidthInVpY3zN4$default(Modifier r0, float r1, float r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = Dp.Companion.getUnspecified-D9Ej5fM();
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = Dp.Companion.getUnspecified-D9Ej5fM();
    L9:
        return m1081requiredWidthInVpY3zN4(r0, r1, r2);
    }

    /* JADX INFO: renamed from: requiredWidthIn-VpY3zN4, reason: not valid java name */
    public static final Modifier m1081requiredWidthInVpY3zN4(Modifier r9, final float r10, final float r11) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SizeKt$requiredWidthInVpY3zN4$$inlined$debugInspectorInfo$1(r10, r11);
    L7:
        return r9.then(new SizeElement(r10, 0.0f, r11, 0.0f, false, r1, 10, null));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: requiredHeightIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1074requiredHeightInVpY3zN4$default(Modifier r0, float r1, float r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = Dp.Companion.getUnspecified-D9Ej5fM();
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = Dp.Companion.getUnspecified-D9Ej5fM();
    L9:
        return m1073requiredHeightInVpY3zN4(r0, r1, r2);
    }

    /* JADX INFO: renamed from: requiredHeightIn-VpY3zN4, reason: not valid java name */
    public static final Modifier m1073requiredHeightInVpY3zN4(Modifier r9, final float r10, final float r11) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SizeKt$requiredHeightInVpY3zN4$$inlined$debugInspectorInfo$1(r10, r11);
    L7:
        return r9.then(new SizeElement(0.0f, r10, 0.0f, r11, false, r1, 5, null));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: requiredSizeIn-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1079requiredSizeInqDBjuR0$default(Modifier r0, float r1, float r2, float r3, float r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = Dp.Companion.getUnspecified-D9Ej5fM();
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = Dp.Companion.getUnspecified-D9Ej5fM();
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = Dp.Companion.getUnspecified-D9Ej5fM();
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = Dp.Companion.getUnspecified-D9Ej5fM();
    L15:
        return m1078requiredSizeInqDBjuR0(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: requiredSizeIn-qDBjuR0, reason: not valid java name */
    public static final Modifier m1078requiredSizeInqDBjuR0(Modifier r8, final float r9, final float r10, final float r11, final float r12) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SizeKt$requiredSizeInqDBjuR0$$inlined$debugInspectorInfo$1(r9, r10, r11, r12);
    L7:
        return r8.then(new SizeElement(r9, r10, r11, r12, false, r1, null));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    public static /* synthetic */ Modifier fillMaxWidth$default(Modifier r0, float r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = 1.0f;
    L6:
        return fillMaxWidth(r0, r1);
    }

    public static final Modifier fillMaxWidth(Modifier r1, float r2) {
        if (r2 != 1.0f) goto L5;
        FillElement r3 = FillWholeMaxWidth;
    L7:
        return r1.then((Modifier) r3);
    L5:
        r3 = FillElement.Companion.width(r2);
        goto L7
    }

    static {
        FillWholeMaxWidth = FillElement.Companion.width(1.0f);
        FillWholeMaxHeight = FillElement.Companion.height(1.0f);
        FillWholeMaxSize = FillElement.Companion.size(1.0f);
        WrapContentWidthCenter = WrapContentElement.Companion.width(Alignment.Companion.getCenterHorizontally(), false);
        WrapContentWidthStart = WrapContentElement.Companion.width(Alignment.Companion.getStart(), false);
        WrapContentHeightCenter = WrapContentElement.Companion.height(Alignment.Companion.getCenterVertically(), false);
        WrapContentHeightTop = WrapContentElement.Companion.height(Alignment.Companion.getTop(), false);
        WrapContentSizeCenter = WrapContentElement.Companion.size(Alignment.Companion.getCenter(), false);
        WrapContentSizeTopStart = WrapContentElement.Companion.size(Alignment.Companion.getTopStart(), false);
    }

    public static /* synthetic */ Modifier fillMaxHeight$default(Modifier r0, float r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = 1.0f;
    L6:
        return fillMaxHeight(r0, r1);
    }

    public static final Modifier fillMaxHeight(Modifier r1, float r2) {
        if (r2 != 1.0f) goto L5;
        FillElement r3 = FillWholeMaxHeight;
    L7:
        return r1.then((Modifier) r3);
    L5:
        r3 = FillElement.Companion.height(r2);
        goto L7
    }

    public static /* synthetic */ Modifier fillMaxSize$default(Modifier r0, float r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = 1.0f;
    L6:
        return fillMaxSize(r0, r1);
    }

    public static final Modifier fillMaxSize(Modifier r1, float r2) {
        if (r2 != 1.0f) goto L5;
        FillElement r3 = FillWholeMaxSize;
    L7:
        return r1.then((Modifier) r3);
    L5:
        r3 = FillElement.Companion.size(r2);
        goto L7
    }

    public static /* synthetic */ Modifier wrapContentWidth$default(Modifier r0, Alignment.Horizontal r1, boolean r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = Alignment.Companion.getCenterHorizontally();
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = false;
    L9:
        return wrapContentWidth(r0, r1, r2);
    }

    public static final Modifier wrapContentWidth(Modifier r1, Alignment.Horizontal r2, boolean r3) {
        if (Intrinsics.areEqual(r2, Alignment.Companion.getCenterHorizontally()) == false) goto L7;
        if (r3 == true) goto L7;
        WrapContentElement r4 = WrapContentWidthCenter;
    L12:
        return r1.then((Modifier) r4);
    L7:
        if (Intrinsics.areEqual(r2, Alignment.Companion.getStart()) == false) goto L10;
        if (r3 == true) goto L10;
        r4 = WrapContentWidthStart;
    L10:
        r4 = WrapContentElement.Companion.width(r2, r3);
        goto L12
    }

    public static /* synthetic */ Modifier wrapContentHeight$default(Modifier r0, Alignment.Vertical r1, boolean r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = Alignment.Companion.getCenterVertically();
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = false;
    L9:
        return wrapContentHeight(r0, r1, r2);
    }

    public static final Modifier wrapContentHeight(Modifier r1, Alignment.Vertical r2, boolean r3) {
        if (Intrinsics.areEqual(r2, Alignment.Companion.getCenterVertically()) == false) goto L7;
        if (r3 == true) goto L7;
        WrapContentElement r4 = WrapContentHeightCenter;
    L12:
        return r1.then((Modifier) r4);
    L7:
        if (Intrinsics.areEqual(r2, Alignment.Companion.getTop()) == false) goto L10;
        if (r3 == true) goto L10;
        r4 = WrapContentHeightTop;
    L10:
        r4 = WrapContentElement.Companion.height(r2, r3);
        goto L12
    }

    public static /* synthetic */ Modifier wrapContentSize$default(Modifier r0, Alignment r1, boolean r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = Alignment.Companion.getCenter();
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = false;
    L9:
        return wrapContentSize(r0, r1, r2);
    }

    public static final Modifier wrapContentSize(Modifier r1, Alignment r2, boolean r3) {
        if (Intrinsics.areEqual(r2, Alignment.Companion.getCenter()) == false) goto L7;
        if (r3 == true) goto L7;
        WrapContentElement r4 = WrapContentSizeCenter;
    L12:
        return r1.then((Modifier) r4);
    L7:
        if (Intrinsics.areEqual(r2, Alignment.Companion.getTopStart()) == false) goto L10;
        if (r3 == true) goto L10;
        r4 = WrapContentSizeTopStart;
    L10:
        r4 = WrapContentElement.Companion.size(r2, r3);
        goto L12
    }

    /* JADX INFO: renamed from: defaultMinSize-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1068defaultMinSizeVpY3zN4$default(Modifier r0, float r1, float r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = Dp.Companion.getUnspecified-D9Ej5fM();
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = Dp.Companion.getUnspecified-D9Ej5fM();
    L9:
        return m1067defaultMinSizeVpY3zN4(r0, r1, r2);
    }

    /* JADX INFO: renamed from: defaultMinSize-VpY3zN4, reason: not valid java name */
    public static final Modifier m1067defaultMinSizeVpY3zN4(Modifier r2, float r3, float r4) {
        return r2.then(new UnspecifiedConstraintsElement(r3, r4, null));
    }

    /* JADX INFO: renamed from: size-3ABfNKs, reason: not valid java name */
    public static final Modifier m1083size3ABfNKs(Modifier r9, final float r10) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r0 = new SizeKt$size3ABfNKs$$inlined$debugInspectorInfo$1(r10);
    L7:
        return r9.then(new SizeElement(r10, r10, r10, r10, true, r0, null));
    L5:
        r0 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: size-VpY3zN4, reason: not valid java name */
    public static final Modifier m1085sizeVpY3zN4(Modifier r9, final float r10, final float r11) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r0 = new SizeKt$sizeVpY3zN4$$inlined$debugInspectorInfo$1(r10, r11);
    L7:
        return r9.then(new SizeElement(r10, r11, r10, r11, true, r0, null));
    L5:
        r0 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: requiredSize-3ABfNKs, reason: not valid java name */
    public static final Modifier m1075requiredSize3ABfNKs(Modifier r9, final float r10) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r0 = new SizeKt$requiredSize3ABfNKs$$inlined$debugInspectorInfo$1(r10);
    L7:
        return r9.then(new SizeElement(r10, r10, r10, r10, false, r0, null));
    L5:
        r0 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: requiredSize-VpY3zN4, reason: not valid java name */
    public static final Modifier m1077requiredSizeVpY3zN4(Modifier r9, final float r10, final float r11) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r0 = new SizeKt$requiredSizeVpY3zN4$$inlined$debugInspectorInfo$1(r10, r11);
    L7:
        return r9.then(new SizeElement(r10, r11, r10, r11, false, r0, null));
    L5:
        r0 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }
}
