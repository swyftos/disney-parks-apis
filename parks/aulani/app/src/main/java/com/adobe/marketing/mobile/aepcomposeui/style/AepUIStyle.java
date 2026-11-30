package com.adobe.marketing.mobile.aepcomposeui.style;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepUIStyle.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepUIStyle;", "", "smallImageUIStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "largeImageUIStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/LargeImageUIStyle;", "imageOnlyUIStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/LargeImageUIStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;)V", "getImageOnlyUIStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;", "getLargeImageUIStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/LargeImageUIStyle;", "getSmallImageUIStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepUIStyle {
    public static final int $stable = 8;
    private final ImageOnlyUIStyle imageOnlyUIStyle;
    private final LargeImageUIStyle largeImageUIStyle;
    private final SmallImageUIStyle smallImageUIStyle;

    public AepUIStyle() {
        this(null, null, null, 7, null);
    }

    public AepUIStyle(SmallImageUIStyle smallImageUIStyle, LargeImageUIStyle largeImageUIStyle, ImageOnlyUIStyle imageOnlyUIStyle) {
        Intrinsics.checkNotNullParameter(smallImageUIStyle, "smallImageUIStyle");
        Intrinsics.checkNotNullParameter(largeImageUIStyle, "largeImageUIStyle");
        Intrinsics.checkNotNullParameter(imageOnlyUIStyle, "imageOnlyUIStyle");
        this.smallImageUIStyle = smallImageUIStyle;
        this.largeImageUIStyle = largeImageUIStyle;
        this.imageOnlyUIStyle = imageOnlyUIStyle;
    }

    public /* synthetic */ AepUIStyle(SmallImageUIStyle smallImageUIStyle, LargeImageUIStyle largeImageUIStyle, ImageOnlyUIStyle imageOnlyUIStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new SmallImageUIStyle.Builder().build() : smallImageUIStyle, (i & 2) != 0 ? new LargeImageUIStyle.Builder().build() : largeImageUIStyle, (i & 4) != 0 ? new ImageOnlyUIStyle.Builder().build() : imageOnlyUIStyle);
    }

    public final SmallImageUIStyle getSmallImageUIStyle() {
        return this.smallImageUIStyle;
    }

    public final LargeImageUIStyle getLargeImageUIStyle() {
        return this.largeImageUIStyle;
    }

    public final ImageOnlyUIStyle getImageOnlyUIStyle() {
        return this.imageOnlyUIStyle;
    }
}
