package com.go.disney.disneycruise.widget.composables;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Dimens.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/widget/composables/Dimens;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "ZERO_SPACE", "F", "getZERO_SPACE-D9Ej5fM", "()F", "PROGRESS_WHEEL_STROKE_WIDTH", "getPROGRESS_WHEEL_STROKE_WIDTH-D9Ej5fM", "DIVIDER_THICKNESS", "getDIVIDER_THICKNESS-D9Ej5fM", "HEADER_HEIGHT", "getHEADER_HEIGHT-D9Ej5fM", "PROGRESS_WHEEL_SIZE", "getPROGRESS_WHEEL_SIZE-D9Ej5fM", "LOADING_MESSAGE_BOTTOM_PADDING", "getLOADING_MESSAGE_BOTTOM_PADDING-D9Ej5fM", "PREVIEW_SURFACE_SIZE", "getPREVIEW_SURFACE_SIZE-D9Ej5fM", "HEADER_ICON_PADDING_HORIZONTAL", "getHEADER_ICON_PADDING_HORIZONTAL-D9Ej5fM", "ICON_TOP_PADDING", "getICON_TOP_PADDING-D9Ej5fM", "PREVIEW_BOX_SIZE", "getPREVIEW_BOX_SIZE-D9Ej5fM", "PROGRESS_WHEEL_CANVAS_SIZE", "getPROGRESS_WHEEL_CANVAS_SIZE-D9Ej5fM", "PROGRESS_WHEEL_RIM_WIDTH", "getPROGRESS_WHEEL_RIM_WIDTH-D9Ej5fM", "PROGRESS_WHEEL_BAR_WIDTH", "getPROGRESS_WHEEL_BAR_WIDTH-D9Ej5fM", "Landroidx/compose/ui/unit/TextUnit;", "LOADING_MESSAGE_LINE_HEIGHT", "J", "getLOADING_MESSAGE_LINE_HEIGHT-XSAIIZE", "()J", "ICON_FONT_SIZE", "getICON_FONT_SIZE-XSAIIZE", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDimens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dimens.kt\ncom/go/disney/disneycruise/widget/composables/Dimens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,24:1\n113#2:25\n113#2:26\n113#2:27\n113#2:28\n113#2:29\n113#2:30\n113#2:31\n113#2:32\n113#2:33\n113#2:34\n113#2:35\n113#2:36\n113#2:37\n*S KotlinDebug\n*F\n+ 1 Dimens.kt\ncom/go/disney/disneycruise/widget/composables/Dimens\n*L\n8#1:25\n9#1:26\n10#1:27\n11#1:28\n12#1:29\n13#1:30\n14#1:31\n15#1:32\n16#1:33\n17#1:34\n18#1:35\n19#1:36\n20#1:37\n*E\n"})
public final class Dimens {
    private static final float PREVIEW_BOX_SIZE;
    private static final float PROGRESS_WHEEL_BAR_WIDTH;
    private static final float PROGRESS_WHEEL_CANVAS_SIZE;
    private static final float PROGRESS_WHEEL_RIM_WIDTH;
    public static final Dimens INSTANCE = new Dimens();
    private static final float ZERO_SPACE = Dp.constructor-impl(0);
    private static final float PROGRESS_WHEEL_STROKE_WIDTH = Dp.constructor-impl(4);
    private static final float DIVIDER_THICKNESS = Dp.constructor-impl(1);
    private static final float HEADER_HEIGHT = Dp.constructor-impl(56);
    private static final float PROGRESS_WHEEL_SIZE = Dp.constructor-impl(32);
    private static final float LOADING_MESSAGE_BOTTOM_PADDING = Dp.constructor-impl(80);
    private static final float PREVIEW_SURFACE_SIZE = Dp.constructor-impl(500);
    private static final float HEADER_ICON_PADDING_HORIZONTAL = Dp.constructor-impl(12);
    private static final float ICON_TOP_PADDING = Dp.constructor-impl(8);
    private static final long LOADING_MESSAGE_LINE_HEIGHT = TextUnitKt.getSp(4);
    private static final long ICON_FONT_SIZE = TextUnitKt.getSp(20);

    private Dimens() {
    }

    /* JADX INFO: renamed from: getZERO_SPACE-D9Ej5fM, reason: not valid java name */
    public final float m1831getZERO_SPACED9Ej5fM() {
        return ZERO_SPACE;
    }

    /* JADX INFO: renamed from: getPROGRESS_WHEEL_STROKE_WIDTH-D9Ej5fM, reason: not valid java name */
    public final float m1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM() {
        return PROGRESS_WHEEL_STROKE_WIDTH;
    }

    /* JADX INFO: renamed from: getDIVIDER_THICKNESS-D9Ej5fM, reason: not valid java name */
    public final float m1821getDIVIDER_THICKNESSD9Ej5fM() {
        return DIVIDER_THICKNESS;
    }

    /* JADX INFO: renamed from: getHEADER_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m1822getHEADER_HEIGHTD9Ej5fM() {
        return HEADER_HEIGHT;
    }

    /* JADX INFO: renamed from: getPROGRESS_WHEEL_SIZE-D9Ej5fM, reason: not valid java name */
    public final float m1829getPROGRESS_WHEEL_SIZED9Ej5fM() {
        return PROGRESS_WHEEL_SIZE;
    }

    /* JADX INFO: renamed from: getLOADING_MESSAGE_BOTTOM_PADDING-D9Ej5fM, reason: not valid java name */
    public final float m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM() {
        return LOADING_MESSAGE_BOTTOM_PADDING;
    }

    /* JADX INFO: renamed from: getHEADER_ICON_PADDING_HORIZONTAL-D9Ej5fM, reason: not valid java name */
    public final float m1823getHEADER_ICON_PADDING_HORIZONTALD9Ej5fM() {
        return HEADER_ICON_PADDING_HORIZONTAL;
    }

    /* JADX INFO: renamed from: getICON_TOP_PADDING-D9Ej5fM, reason: not valid java name */
    public final float m1825getICON_TOP_PADDINGD9Ej5fM() {
        return ICON_TOP_PADDING;
    }

    /* JADX INFO: renamed from: getPROGRESS_WHEEL_CANVAS_SIZE-D9Ej5fM, reason: not valid java name */
    public final float m1828getPROGRESS_WHEEL_CANVAS_SIZED9Ej5fM() {
        return PROGRESS_WHEEL_CANVAS_SIZE;
    }

    /* JADX INFO: renamed from: getLOADING_MESSAGE_LINE_HEIGHT-XSAIIZE, reason: not valid java name */
    public final long m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE() {
        return LOADING_MESSAGE_LINE_HEIGHT;
    }

    /* JADX INFO: renamed from: getICON_FONT_SIZE-XSAIIZE, reason: not valid java name */
    public final long m1824getICON_FONT_SIZEXSAIIZE() {
        return ICON_FONT_SIZE;
    }

    static {
        float f = 100;
        PREVIEW_BOX_SIZE = Dp.constructor-impl(f);
        PROGRESS_WHEEL_CANVAS_SIZE = Dp.constructor-impl(f);
        float f2 = 6;
        PROGRESS_WHEEL_RIM_WIDTH = Dp.constructor-impl(f2);
        PROGRESS_WHEEL_BAR_WIDTH = Dp.constructor-impl(f2);
    }
}
