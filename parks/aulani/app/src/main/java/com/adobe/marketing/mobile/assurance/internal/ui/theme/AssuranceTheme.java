package com.adobe.marketing.mobile.assurance.internal.ui.theme;

import androidx.compose.ui.graphics.ColorKt;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: AssuranceTheme.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001f\u0010\u0003\u001a\u00020\u0004X\u0080\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\f\u001a\u00020\u0004X\u0080\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/AssuranceTheme;", "", "()V", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Landroidx/compose/ui/graphics/Color;", "getBackgroundColor-0d7_KjU$assurance_phoneRelease", "()J", "J", "dimensions", "Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions;", "getDimensions$assurance_phoneRelease", "()Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions;", "statusLogBackgroundColor", "getStatusLogBackgroundColor-0d7_KjU$assurance_phoneRelease", "typography", "Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Fonts;", "getTypography$assurance_phoneRelease", "()Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Fonts;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AssuranceTheme {
    public static final AssuranceTheme INSTANCE = new AssuranceTheme();
    private static final long backgroundColor = ColorKt.Color(4280033064L);
    private static final long statusLogBackgroundColor = ColorKt.Color(4281743682L);
    private static final Dimensions dimensions = Dimensions.INSTANCE;
    private static final Fonts typography = Fonts.INSTANCE;

    private AssuranceTheme() {
    }

    /* JADX INFO: renamed from: getBackgroundColor-0d7_KjU$assurance_phoneRelease, reason: not valid java name */
    public final long m79getBackgroundColor0d7_KjU$assurance_phoneRelease() {
        return backgroundColor;
    }

    /* JADX INFO: renamed from: getStatusLogBackgroundColor-0d7_KjU$assurance_phoneRelease, reason: not valid java name */
    public final long m80getStatusLogBackgroundColor0d7_KjU$assurance_phoneRelease() {
        return statusLogBackgroundColor;
    }

    public final Dimensions getDimensions$assurance_phoneRelease() {
        return dimensions;
    }

    public final Fonts getTypography$assurance_phoneRelease() {
        return typography;
    }
}
