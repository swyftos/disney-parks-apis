package ir;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ir.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lir/d;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "subTitle", "enabledCta", "disabledCta", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "b", "a", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeManageScreenSectionWithCtaStateContent {

    @Nullable
    private final MAAssetType asset;

    @NotNull
    private final TextWithAccessibility disabledCta;

    @NotNull
    private final TextWithAccessibility enabledCta;

    @NotNull
    private final TextWithAccessibility subTitle;

    @NotNull
    private final TextWithAccessibility title;

    public HawkeyeManageScreenSectionWithCtaStateContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @Nullable MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "subTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "enabledCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "disabledCta");
        this.title = textWithAccessibility;
        this.subTitle = textWithAccessibility2;
        this.enabledCta = textWithAccessibility3;
        this.disabledCta = textWithAccessibility4;
        this.asset = mAAssetType;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextWithAccessibility getDisabledCta() {
        return this.disabledCta;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextWithAccessibility getEnabledCta() {
        return this.enabledCta;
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
        if (!(other instanceof HawkeyeManageScreenSectionWithCtaStateContent)) {
            return false;
        }
        HawkeyeManageScreenSectionWithCtaStateContent hawkeyeManageScreenSectionWithCtaStateContent = (HawkeyeManageScreenSectionWithCtaStateContent) other;
        return Intrinsics.areEqual(this.title, hawkeyeManageScreenSectionWithCtaStateContent.title) && Intrinsics.areEqual(this.subTitle, hawkeyeManageScreenSectionWithCtaStateContent.subTitle) && Intrinsics.areEqual(this.enabledCta, hawkeyeManageScreenSectionWithCtaStateContent.enabledCta) && Intrinsics.areEqual(this.disabledCta, hawkeyeManageScreenSectionWithCtaStateContent.disabledCta) && Intrinsics.areEqual(this.asset, hawkeyeManageScreenSectionWithCtaStateContent.asset);
    }

    public int hashCode() {
        int iHashCode = ((((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.enabledCta.hashCode()) * 31) + this.disabledCta.hashCode()) * 31;
        MAAssetType mAAssetType = this.asset;
        return iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeManageScreenSectionWithCtaStateContent(title=" + this.title + ", subTitle=" + this.subTitle + ", enabledCta=" + this.enabledCta + ", disabledCta=" + this.disabledCta + ", asset=" + this.asset + ")";
    }
}
