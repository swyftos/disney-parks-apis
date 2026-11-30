package zu;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zu.e, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lzu/e;", "", "", "text", "textColor", "Lzu/d;", "leftIcon", "backgroundColor", "rightIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lzu/d;Ljava/lang/String;Lzu/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "e", "Lzu/d;", "b", "()Lzu/d;", "a", "c", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AffiliationTagModel {
    private final String backgroundColor;
    private final d leftIcon;
    private final d rightIcon;
    private final String text;
    private final String textColor;

    public AffiliationTagModel(String str, String str2, d dVar, String str3, d dVar2) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str2, "textColor");
        Intrinsics.checkNotNullParameter(dVar, "leftIcon");
        Intrinsics.checkNotNullParameter(str3, "backgroundColor");
        Intrinsics.checkNotNullParameter(dVar2, "rightIcon");
        this.text = str;
        this.textColor = str2;
        this.leftIcon = dVar;
        this.backgroundColor = str3;
        this.rightIcon = dVar2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final d getLeftIcon() {
        return this.leftIcon;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final d getRightIcon() {
        return this.rightIcon;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliationTagModel)) {
            return false;
        }
        AffiliationTagModel affiliationTagModel = (AffiliationTagModel) other;
        return Intrinsics.areEqual(this.text, affiliationTagModel.text) && Intrinsics.areEqual(this.textColor, affiliationTagModel.textColor) && Intrinsics.areEqual(this.leftIcon, affiliationTagModel.leftIcon) && Intrinsics.areEqual(this.backgroundColor, affiliationTagModel.backgroundColor) && Intrinsics.areEqual(this.rightIcon, affiliationTagModel.rightIcon);
    }

    public int hashCode() {
        return (((((((this.text.hashCode() * 31) + this.textColor.hashCode()) * 31) + this.leftIcon.hashCode()) * 31) + this.backgroundColor.hashCode()) * 31) + this.rightIcon.hashCode();
    }

    public String toString() {
        return "AffiliationTagModel(text=" + this.text + ", textColor=" + this.textColor + ", leftIcon=" + this.leftIcon + ", backgroundColor=" + this.backgroundColor + ", rightIcon=" + this.rightIcon + ")";
    }
}
