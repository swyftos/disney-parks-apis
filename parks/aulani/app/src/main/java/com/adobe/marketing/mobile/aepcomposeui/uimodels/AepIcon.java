package com.adobe.marketing.mobile.aepcomposeui.uimodels;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: AepIcon.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "", "drawableId", "", "(I)V", "getDrawableId", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class AepIcon {
    public static final int $stable = 0;
    private final int drawableId;

    public static /* synthetic */ AepIcon copy$default(AepIcon aepIcon, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aepIcon.drawableId;
        }
        return aepIcon.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDrawableId() {
        return this.drawableId;
    }

    public final AepIcon copy(int drawableId) {
        return new AepIcon(drawableId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AepIcon) && this.drawableId == ((AepIcon) other).drawableId;
    }

    public int hashCode() {
        return Integer.hashCode(this.drawableId);
    }

    public String toString() {
        return "AepIcon(drawableId=" + this.drawableId + ')';
    }

    public AepIcon(int i) {
        this.drawableId = i;
    }

    public final int getDrawableId() {
        return this.drawableId;
    }
}
