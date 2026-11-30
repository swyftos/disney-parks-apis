package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepRowStyle.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "", "modifier", "Landroidx/compose/ui/Modifier;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;)V", "getHorizontalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "setHorizontalArrangement", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;)V", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "getVerticalAlignment", "()Landroidx/compose/ui/Alignment$Vertical;", "setVerticalAlignment", "(Landroidx/compose/ui/Alignment$Vertical;)V", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepRowStyle {
    private Arrangement.Horizontal horizontalArrangement;
    private Modifier modifier;
    private Alignment.Vertical verticalAlignment;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public AepRowStyle() {
        this(null, null, null, 7, null);
    }

    public AepRowStyle(Modifier modifier, Arrangement.Horizontal horizontal, Alignment.Vertical vertical) {
        this.modifier = modifier;
        this.horizontalArrangement = horizontal;
        this.verticalAlignment = vertical;
    }

    public /* synthetic */ AepRowStyle(Modifier modifier, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : modifier, (i & 2) != 0 ? null : horizontal, (i & 4) != 0 ? null : vertical);
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final void setModifier(Modifier modifier) {
        this.modifier = modifier;
    }

    public final Arrangement.Horizontal getHorizontalArrangement() {
        return this.horizontalArrangement;
    }

    public final void setHorizontalArrangement(Arrangement.Horizontal horizontal) {
        this.horizontalArrangement = horizontal;
    }

    public final Alignment.Vertical getVerticalAlignment() {
        return this.verticalAlignment;
    }

    public final void setVerticalAlignment(Alignment.Vertical vertical) {
        this.verticalAlignment = vertical;
    }

    /* JADX INFO: compiled from: AepRowStyle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle$Companion;", "", "()V", "merge", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "defaultStyle", "overridingStyle", "merge$messaging_phoneRelease", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ AepRowStyle merge$messaging_phoneRelease$default(Companion companion, AepRowStyle aepRowStyle, AepRowStyle aepRowStyle2, int i, Object obj) {
            if ((i & 1) != 0) {
                aepRowStyle = new AepRowStyle(null, null, null, 7, null);
            }
            if ((i & 2) != 0) {
                aepRowStyle2 = null;
            }
            return companion.merge$messaging_phoneRelease(aepRowStyle, aepRowStyle2);
        }

        public final AepRowStyle merge$messaging_phoneRelease(AepRowStyle defaultStyle, AepRowStyle overridingStyle) {
            Intrinsics.checkNotNullParameter(defaultStyle, "defaultStyle");
            if (overridingStyle == null) {
                return defaultStyle;
            }
            Modifier modifier = overridingStyle.getModifier();
            if (modifier == null) {
                modifier = defaultStyle.getModifier();
            }
            Arrangement.Horizontal horizontalArrangement = overridingStyle.getHorizontalArrangement();
            if (horizontalArrangement == null) {
                horizontalArrangement = defaultStyle.getHorizontalArrangement();
            }
            Alignment.Vertical verticalAlignment = overridingStyle.getVerticalAlignment();
            if (verticalAlignment == null) {
                verticalAlignment = defaultStyle.getVerticalAlignment();
            }
            return new AepRowStyle(modifier, horizontalArrangement, verticalAlignment);
        }
    }
}
