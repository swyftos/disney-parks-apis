package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepLazyColumnStyle.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepLazyColumnStyle;", "", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Ljava/lang/Boolean;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;Ljava/lang/Boolean;)V", "getContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "setContentPadding", "(Landroidx/compose/foundation/layout/PaddingValues;)V", "getFlingBehavior", "()Landroidx/compose/foundation/gestures/FlingBehavior;", "setFlingBehavior", "(Landroidx/compose/foundation/gestures/FlingBehavior;)V", "getHorizontalAlignment", "()Landroidx/compose/ui/Alignment$Horizontal;", "setHorizontalAlignment", "(Landroidx/compose/ui/Alignment$Horizontal;)V", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "getReverseLayout", "()Ljava/lang/Boolean;", "setReverseLayout", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getUserScrollEnabled", "setUserScrollEnabled", "getVerticalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "setVerticalArrangement", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;)V", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepLazyColumnStyle {
    private PaddingValues contentPadding;
    private FlingBehavior flingBehavior;
    private Alignment.Horizontal horizontalAlignment;
    private Modifier modifier;
    private Boolean reverseLayout;
    private Boolean userScrollEnabled;
    private Arrangement.Vertical verticalArrangement;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public AepLazyColumnStyle() {
        this(null, null, null, null, null, null, null, SignalFilter.MAX_RSSI, null);
    }

    public AepLazyColumnStyle(Modifier modifier, PaddingValues paddingValues, Boolean bool, Arrangement.Vertical vertical, Alignment.Horizontal horizontal, FlingBehavior flingBehavior, Boolean bool2) {
        this.modifier = modifier;
        this.contentPadding = paddingValues;
        this.reverseLayout = bool;
        this.verticalArrangement = vertical;
        this.horizontalAlignment = horizontal;
        this.flingBehavior = flingBehavior;
        this.userScrollEnabled = bool2;
    }

    public /* synthetic */ AepLazyColumnStyle(Modifier modifier, PaddingValues paddingValues, Boolean bool, Arrangement.Vertical vertical, Alignment.Horizontal horizontal, FlingBehavior flingBehavior, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : modifier, (i & 2) != 0 ? null : paddingValues, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : vertical, (i & 16) != 0 ? null : horizontal, (i & 32) != 0 ? null : flingBehavior, (i & 64) != 0 ? null : bool2);
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final void setModifier(Modifier modifier) {
        this.modifier = modifier;
    }

    public final PaddingValues getContentPadding() {
        return this.contentPadding;
    }

    public final void setContentPadding(PaddingValues paddingValues) {
        this.contentPadding = paddingValues;
    }

    public final Boolean getReverseLayout() {
        return this.reverseLayout;
    }

    public final void setReverseLayout(Boolean bool) {
        this.reverseLayout = bool;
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

    public final FlingBehavior getFlingBehavior() {
        return this.flingBehavior;
    }

    public final void setFlingBehavior(FlingBehavior flingBehavior) {
        this.flingBehavior = flingBehavior;
    }

    public final Boolean getUserScrollEnabled() {
        return this.userScrollEnabled;
    }

    public final void setUserScrollEnabled(Boolean bool) {
        this.userScrollEnabled = bool;
    }

    /* JADX INFO: compiled from: AepLazyColumnStyle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepLazyColumnStyle$Companion;", "", "()V", "merge", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepLazyColumnStyle;", "defaultStyle", "overridingStyle", "merge$messaging_phoneRelease", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AepLazyColumnStyle merge$messaging_phoneRelease(AepLazyColumnStyle defaultStyle, AepLazyColumnStyle overridingStyle) {
            Intrinsics.checkNotNullParameter(defaultStyle, "defaultStyle");
            if (overridingStyle == null) {
                return defaultStyle;
            }
            Modifier modifier = overridingStyle.getModifier();
            if (modifier == null) {
                modifier = defaultStyle.getModifier();
            }
            Modifier modifier2 = modifier;
            PaddingValues contentPadding = overridingStyle.getContentPadding();
            if (contentPadding == null) {
                contentPadding = defaultStyle.getContentPadding();
            }
            PaddingValues paddingValues = contentPadding;
            Boolean reverseLayout = overridingStyle.getReverseLayout();
            if (reverseLayout == null) {
                reverseLayout = defaultStyle.getReverseLayout();
            }
            Boolean bool = reverseLayout;
            Arrangement.Vertical verticalArrangement = overridingStyle.getVerticalArrangement();
            if (verticalArrangement == null) {
                verticalArrangement = defaultStyle.getVerticalArrangement();
            }
            Arrangement.Vertical vertical = verticalArrangement;
            Alignment.Horizontal horizontalAlignment = overridingStyle.getHorizontalAlignment();
            if (horizontalAlignment == null) {
                horizontalAlignment = defaultStyle.getHorizontalAlignment();
            }
            Alignment.Horizontal horizontal = horizontalAlignment;
            FlingBehavior flingBehavior = overridingStyle.getFlingBehavior();
            if (flingBehavior == null) {
                flingBehavior = defaultStyle.getFlingBehavior();
            }
            FlingBehavior flingBehavior2 = flingBehavior;
            Boolean userScrollEnabled = overridingStyle.getUserScrollEnabled();
            if (userScrollEnabled == null) {
                userScrollEnabled = defaultStyle.getUserScrollEnabled();
            }
            return new AepLazyColumnStyle(modifier2, paddingValues, bool, vertical, horizontal, flingBehavior2, userScrollEnabled);
        }
    }
}
