package ir;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ir.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lir/c;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "subTitle", "cta", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "Lir/e;", "secondaryCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lir/e;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "a", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lir/e;", "b", "()Lir/e;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeManageScreenSectionContent {

    @Nullable
    private final MAAssetType asset;

    @NotNull
    private final TextWithAccessibility cta;

    @Nullable
    private final HawkeyeSecondaryCta secondaryCta;

    @NotNull
    private final TextWithAccessibility subTitle;

    @NotNull
    private final TextWithAccessibility title;

    public HawkeyeManageScreenSectionContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @Nullable MAAssetType mAAssetType, @Nullable HawkeyeSecondaryCta hawkeyeSecondaryCta) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "subTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "cta");
        this.title = textWithAccessibility;
        this.subTitle = textWithAccessibility2;
        this.cta = textWithAccessibility3;
        this.asset = mAAssetType;
        this.secondaryCta = hawkeyeSecondaryCta;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextWithAccessibility getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeSecondaryCta getSecondaryCta() {
        return this.secondaryCta;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAccessibility getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeManageScreenSectionContent)) {
            return false;
        }
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContent = (HawkeyeManageScreenSectionContent) other;
        return Intrinsics.areEqual(this.title, hawkeyeManageScreenSectionContent.title) && Intrinsics.areEqual(this.subTitle, hawkeyeManageScreenSectionContent.subTitle) && Intrinsics.areEqual(this.cta, hawkeyeManageScreenSectionContent.cta) && Intrinsics.areEqual(this.asset, hawkeyeManageScreenSectionContent.asset) && Intrinsics.areEqual(this.secondaryCta, hawkeyeManageScreenSectionContent.secondaryCta);
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.cta.hashCode()) * 31;
        MAAssetType mAAssetType = this.asset;
        int iHashCode2 = (iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31;
        HawkeyeSecondaryCta hawkeyeSecondaryCta = this.secondaryCta;
        return iHashCode2 + (hawkeyeSecondaryCta != null ? hawkeyeSecondaryCta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeManageScreenSectionContent(title=" + this.title + ", subTitle=" + this.subTitle + ", cta=" + this.cta + ", asset=" + this.asset + ", secondaryCta=" + this.secondaryCta + ")";
    }

    public /* synthetic */ HawkeyeManageScreenSectionContent(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAAssetType mAAssetType, HawkeyeSecondaryCta hawkeyeSecondaryCta, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, mAAssetType, (i & 16) != 0 ? null : hawkeyeSecondaryCta);
    }
}
