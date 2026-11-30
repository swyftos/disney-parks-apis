package com.disney.wdpro.mmdp.data.model.content;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/content/MmdpViewGooglePassesCtaContent;", "", "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "linkUri", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLinkUri", "()Ljava/lang/String;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpViewGooglePassesCtaContent {

    @NotNull
    private final String linkUri;

    @NotNull
    private final TextWithAccessibility text;

    public MmdpViewGooglePassesCtaContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
        Intrinsics.checkNotNullParameter(str, "linkUri");
        this.text = textWithAccessibility;
        this.linkUri = str;
    }

    public static /* synthetic */ MmdpViewGooglePassesCtaContent copy$default(MmdpViewGooglePassesCtaContent mmdpViewGooglePassesCtaContent, TextWithAccessibility textWithAccessibility, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mmdpViewGooglePassesCtaContent.text;
        }
        if ((i & 2) != 0) {
            str = mmdpViewGooglePassesCtaContent.linkUri;
        }
        return mmdpViewGooglePassesCtaContent.copy(textWithAccessibility, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLinkUri() {
        return this.linkUri;
    }

    @NotNull
    public final MmdpViewGooglePassesCtaContent copy(@NotNull TextWithAccessibility text, @NotNull String linkUri) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(linkUri, "linkUri");
        return new MmdpViewGooglePassesCtaContent(text, linkUri);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpViewGooglePassesCtaContent)) {
            return false;
        }
        MmdpViewGooglePassesCtaContent mmdpViewGooglePassesCtaContent = (MmdpViewGooglePassesCtaContent) other;
        return Intrinsics.areEqual(this.text, mmdpViewGooglePassesCtaContent.text) && Intrinsics.areEqual(this.linkUri, mmdpViewGooglePassesCtaContent.linkUri);
    }

    @NotNull
    public final String getLinkUri() {
        return this.linkUri;
    }

    @NotNull
    public final TextWithAccessibility getText() {
        return this.text;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.linkUri.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpViewGooglePassesCtaContent(text=" + this.text + ", linkUri=" + this.linkUri + ")";
    }
}
