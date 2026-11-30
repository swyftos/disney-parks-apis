package com.adobe.marketing.mobile.aepcomposeui.style;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepUIStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepUIStyle;", "", "smallImageUiStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;)V", "getSmallImageUiStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AepUIStyle {
    public static final int $stable = 8;
    private final SmallImageUIStyle smallImageUiStyle;

    /* JADX WARN: Multi-variable type inference failed */
    public AepUIStyle() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public AepUIStyle(SmallImageUIStyle smallImageUiStyle) {
        Intrinsics.checkNotNullParameter(smallImageUiStyle, "smallImageUiStyle");
        this.smallImageUiStyle = smallImageUiStyle;
    }

    public /* synthetic */ AepUIStyle(SmallImageUIStyle smallImageUIStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new SmallImageUIStyle.Builder().build() : smallImageUIStyle);
    }

    public final SmallImageUIStyle getSmallImageUiStyle() {
        return this.smallImageUiStyle;
    }
}
