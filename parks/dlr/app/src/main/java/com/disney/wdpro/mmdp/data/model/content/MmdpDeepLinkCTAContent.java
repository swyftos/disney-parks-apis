package com.disney.wdpro.mmdp.data.model.content;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/content/MmdpDeepLinkCTAContent;", "", "buttonText", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "buttonUriLink", "", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/lang/String;)V", "getButtonText", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getButtonUriLink", "()Ljava/lang/String;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDeepLinkCTAContent {

    @NotNull
    private final MmdpAccessibilityText buttonText;

    @NotNull
    private final String buttonUriLink;

    public MmdpDeepLinkCTAContent(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull String str) {
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "buttonText");
        Intrinsics.checkNotNullParameter(str, "buttonUriLink");
        this.buttonText = mmdpAccessibilityText;
        this.buttonUriLink = str;
    }

    public static /* synthetic */ MmdpDeepLinkCTAContent copy$default(MmdpDeepLinkCTAContent mmdpDeepLinkCTAContent, MmdpAccessibilityText mmdpAccessibilityText, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpAccessibilityText = mmdpDeepLinkCTAContent.buttonText;
        }
        if ((i & 2) != 0) {
            str = mmdpDeepLinkCTAContent.buttonUriLink;
        }
        return mmdpDeepLinkCTAContent.copy(mmdpAccessibilityText, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpAccessibilityText getButtonText() {
        return this.buttonText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getButtonUriLink() {
        return this.buttonUriLink;
    }

    @NotNull
    public final MmdpDeepLinkCTAContent copy(@NotNull MmdpAccessibilityText buttonText, @NotNull String buttonUriLink) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(buttonUriLink, "buttonUriLink");
        return new MmdpDeepLinkCTAContent(buttonText, buttonUriLink);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpDeepLinkCTAContent)) {
            return false;
        }
        MmdpDeepLinkCTAContent mmdpDeepLinkCTAContent = (MmdpDeepLinkCTAContent) other;
        return Intrinsics.areEqual(this.buttonText, mmdpDeepLinkCTAContent.buttonText) && Intrinsics.areEqual(this.buttonUriLink, mmdpDeepLinkCTAContent.buttonUriLink);
    }

    @NotNull
    public final MmdpAccessibilityText getButtonText() {
        return this.buttonText;
    }

    @NotNull
    public final String getButtonUriLink() {
        return this.buttonUriLink;
    }

    public int hashCode() {
        return (this.buttonText.hashCode() * 31) + this.buttonUriLink.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpDeepLinkCTAContent(buttonText=" + this.buttonText + ", buttonUriLink=" + this.buttonUriLink + ")";
    }
}
