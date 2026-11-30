package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepButtonStyle.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "elevation", "Landroidx/compose/material3/ButtonElevation;", "shape", "Landroidx/compose/ui/graphics/Shape;", "border", "Landroidx/compose/foundation/BorderStroke;", "colors", "Landroidx/compose/material3/ButtonColors;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "textStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "(Landroidx/compose/ui/Modifier;Ljava/lang/Boolean;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/material3/ButtonColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;)V", "getBorder", "()Landroidx/compose/foundation/BorderStroke;", "setBorder", "(Landroidx/compose/foundation/BorderStroke;)V", "getColors", "()Landroidx/compose/material3/ButtonColors;", "setColors", "(Landroidx/compose/material3/ButtonColors;)V", "getContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "setContentPadding", "(Landroidx/compose/foundation/layout/PaddingValues;)V", "getElevation", "()Landroidx/compose/material3/ButtonElevation;", "setElevation", "(Landroidx/compose/material3/ButtonElevation;)V", "getEnabled", "()Ljava/lang/Boolean;", "setEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "setInteractionSource", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "getTextStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "setTextStyle", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;)V", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepButtonStyle {
    private BorderStroke border;
    private ButtonColors colors;
    private PaddingValues contentPadding;
    private ButtonElevation elevation;
    private Boolean enabled;
    private MutableInteractionSource interactionSource;
    private Modifier modifier;
    private Shape shape;
    private AepTextStyle textStyle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public AepButtonStyle() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public AepButtonStyle(Modifier modifier, Boolean bool, ButtonElevation buttonElevation, Shape shape, BorderStroke borderStroke, ButtonColors buttonColors, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, AepTextStyle aepTextStyle) {
        this.modifier = modifier;
        this.enabled = bool;
        this.elevation = buttonElevation;
        this.shape = shape;
        this.border = borderStroke;
        this.colors = buttonColors;
        this.contentPadding = paddingValues;
        this.interactionSource = mutableInteractionSource;
        this.textStyle = aepTextStyle;
    }

    public /* synthetic */ AepButtonStyle(Modifier modifier, Boolean bool, ButtonElevation buttonElevation, Shape shape, BorderStroke borderStroke, ButtonColors buttonColors, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, AepTextStyle aepTextStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : modifier, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : buttonElevation, (i & 8) != 0 ? null : shape, (i & 16) != 0 ? null : borderStroke, (i & 32) != 0 ? null : buttonColors, (i & 64) != 0 ? null : paddingValues, (i & 128) != 0 ? null : mutableInteractionSource, (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? null : aepTextStyle);
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final void setModifier(Modifier modifier) {
        this.modifier = modifier;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public final ButtonElevation getElevation() {
        return this.elevation;
    }

    public final void setElevation(ButtonElevation buttonElevation) {
        this.elevation = buttonElevation;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final void setShape(Shape shape) {
        this.shape = shape;
    }

    public final BorderStroke getBorder() {
        return this.border;
    }

    public final void setBorder(BorderStroke borderStroke) {
        this.border = borderStroke;
    }

    public final ButtonColors getColors() {
        return this.colors;
    }

    public final void setColors(ButtonColors buttonColors) {
        this.colors = buttonColors;
    }

    public final PaddingValues getContentPadding() {
        return this.contentPadding;
    }

    public final void setContentPadding(PaddingValues paddingValues) {
        this.contentPadding = paddingValues;
    }

    public final MutableInteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    public final void setInteractionSource(MutableInteractionSource mutableInteractionSource) {
        this.interactionSource = mutableInteractionSource;
    }

    public final AepTextStyle getTextStyle() {
        return this.textStyle;
    }

    public final void setTextStyle(AepTextStyle aepTextStyle) {
        this.textStyle = aepTextStyle;
    }

    /* JADX INFO: compiled from: AepButtonStyle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle$Companion;", "", "()V", "merge", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "defaultStyle", "overridingStyle", "merge$messaging_phoneRelease", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ AepButtonStyle merge$messaging_phoneRelease$default(Companion companion, AepButtonStyle aepButtonStyle, AepButtonStyle aepButtonStyle2, int i, Object obj) {
            if ((i & 1) != 0) {
                aepButtonStyle = new AepButtonStyle(null, null, null, null, null, null, null, null, null, 511, null);
            }
            if ((i & 2) != 0) {
                aepButtonStyle2 = null;
            }
            return companion.merge$messaging_phoneRelease(aepButtonStyle, aepButtonStyle2);
        }

        public final AepButtonStyle merge$messaging_phoneRelease(AepButtonStyle defaultStyle, AepButtonStyle overridingStyle) {
            Intrinsics.checkNotNullParameter(defaultStyle, "defaultStyle");
            if (overridingStyle == null) {
                return defaultStyle;
            }
            Modifier modifier = overridingStyle.getModifier();
            if (modifier == null) {
                modifier = defaultStyle.getModifier();
            }
            Modifier modifier2 = modifier;
            Boolean enabled = overridingStyle.getEnabled();
            if (enabled == null) {
                enabled = defaultStyle.getEnabled();
            }
            Boolean bool = enabled;
            ButtonElevation elevation = overridingStyle.getElevation();
            if (elevation == null) {
                elevation = defaultStyle.getElevation();
            }
            ButtonElevation buttonElevation = elevation;
            Shape shape = overridingStyle.getShape();
            if (shape == null) {
                shape = defaultStyle.getShape();
            }
            Shape shape2 = shape;
            BorderStroke border = overridingStyle.getBorder();
            if (border == null) {
                border = defaultStyle.getBorder();
            }
            BorderStroke borderStroke = border;
            ButtonColors colors = overridingStyle.getColors();
            if (colors == null) {
                colors = defaultStyle.getColors();
            }
            ButtonColors buttonColors = colors;
            PaddingValues contentPadding = overridingStyle.getContentPadding();
            if (contentPadding == null) {
                contentPadding = defaultStyle.getContentPadding();
            }
            PaddingValues paddingValues = contentPadding;
            MutableInteractionSource interactionSource = overridingStyle.getInteractionSource();
            if (interactionSource == null) {
                interactionSource = defaultStyle.getInteractionSource();
            }
            MutableInteractionSource mutableInteractionSource = interactionSource;
            AepTextStyle.Companion companion = AepTextStyle.INSTANCE;
            AepTextStyle textStyle = defaultStyle.getTextStyle();
            if (textStyle == null) {
                textStyle = new AepTextStyle(null, null, null, null, null, null, 63, null);
            }
            return new AepButtonStyle(modifier2, bool, buttonElevation, shape2, borderStroke, buttonColors, paddingValues, mutableInteractionSource, companion.merge$messaging_phoneRelease(textStyle, overridingStyle.getTextStyle()));
        }
    }
}
