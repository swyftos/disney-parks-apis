package yr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lyr/c;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "a", "titleAccessibility", "b", "Lyr/e0;", "upToDateState", "Lyr/e0;", "c", "()Lyr/e0;", "Lyr/h0;", "updateAvailableState", "Lyr/h0;", "d", "()Lyr/h0;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMBPlusUpdateSectionRawContent {

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    @Nullable
    private final IconWithTextRawContent upToDateState;

    @Nullable
    private final TextWithCtaRawContent updateAvailableState;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final IconWithTextRawContent getUpToDateState() {
        return this.upToDateState;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextWithCtaRawContent getUpdateAvailableState() {
        return this.updateAvailableState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMBPlusUpdateSectionRawContent)) {
            return false;
        }
        HawkeyeMBPlusUpdateSectionRawContent hawkeyeMBPlusUpdateSectionRawContent = (HawkeyeMBPlusUpdateSectionRawContent) other;
        return Intrinsics.areEqual(this.title, hawkeyeMBPlusUpdateSectionRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeMBPlusUpdateSectionRawContent.titleAccessibility) && Intrinsics.areEqual(this.upToDateState, hawkeyeMBPlusUpdateSectionRawContent.upToDateState) && Intrinsics.areEqual(this.updateAvailableState, hawkeyeMBPlusUpdateSectionRawContent.updateAvailableState);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        IconWithTextRawContent iconWithTextRawContent = this.upToDateState;
        int iHashCode3 = (iHashCode2 + (iconWithTextRawContent == null ? 0 : iconWithTextRawContent.hashCode())) * 31;
        TextWithCtaRawContent textWithCtaRawContent = this.updateAvailableState;
        return iHashCode3 + (textWithCtaRawContent != null ? textWithCtaRawContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeMBPlusUpdateSectionRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", upToDateState=" + this.upToDateState + ", updateAvailableState=" + this.updateAvailableState + ")";
    }
}
