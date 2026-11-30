package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepColumnStyle.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "", "modifier", "Landroidx/compose/ui/Modifier;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;)V", "getHorizontalAlignment", "()Landroidx/compose/ui/Alignment$Horizontal;", "setHorizontalAlignment", "(Landroidx/compose/ui/Alignment$Horizontal;)V", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "getVerticalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "setVerticalArrangement", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;)V", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepColumnStyle {
    private Alignment.Horizontal horizontalAlignment;
    private Modifier modifier;
    private Arrangement.Vertical verticalArrangement;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public AepColumnStyle() {
        this(null, null, null, 7, null);
    }

    public AepColumnStyle(Modifier modifier, Arrangement.Vertical vertical, Alignment.Horizontal horizontal) {
        this.modifier = modifier;
        this.verticalArrangement = vertical;
        this.horizontalAlignment = horizontal;
    }

    public /* synthetic */ AepColumnStyle(Modifier modifier, Arrangement.Vertical vertical, Alignment.Horizontal horizontal, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : modifier, (i & 2) != 0 ? null : vertical, (i & 4) != 0 ? null : horizontal);
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final void setModifier(Modifier modifier) {
        this.modifier = modifier;
    }

    public final Arrangement.Vertical getVerticalArrangement() {
        return this.verticalArrangement;
    }

    public final void setVerticalArrangement(Arrangement.Vertical vertical) {
        this.verticalArrangement = vertical;
    }

    public final Alignment.Horizontal getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    public final void setHorizontalAlignment(Alignment.Horizontal horizontal) {
        this.horizontalAlignment = horizontal;
    }

    /* JADX INFO: compiled from: AepColumnStyle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle$Companion;", "", "()V", "merge", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "defaultStyle", "overridingStyle", "merge$messaging_phoneRelease", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ AepColumnStyle merge$messaging_phoneRelease$default(Companion companion, AepColumnStyle aepColumnStyle, AepColumnStyle aepColumnStyle2, int i, Object obj) {
            if ((i & 1) != 0) {
                aepColumnStyle = new AepColumnStyle(null, null, null, 7, null);
            }
            if ((i & 2) != 0) {
                aepColumnStyle2 = null;
            }
            return companion.merge$messaging_phoneRelease(aepColumnStyle, aepColumnStyle2);
        }

        public final AepColumnStyle merge$messaging_phoneRelease(AepColumnStyle defaultStyle, AepColumnStyle overridingStyle) {
            Intrinsics.checkNotNullParameter(defaultStyle, "defaultStyle");
            if (overridingStyle == null) {
                return defaultStyle;
            }
            Modifier modifier = overridingStyle.getModifier();
            if (modifier == null) {
                modifier = defaultStyle.getModifier();
            }
            Arrangement.Vertical verticalArrangement = overridingStyle.getVerticalArrangement();
            if (verticalArrangement == null) {
                verticalArrangement = defaultStyle.getVerticalArrangement();
            }
            Alignment.Horizontal horizontalAlignment = overridingStyle.getHorizontalAlignment();
            if (horizontalAlignment == null) {
                horizontalAlignment = defaultStyle.getHorizontalAlignment();
            }
            return new AepColumnStyle(modifier, verticalArrangement, horizontalAlignment);
        }
    }
}
