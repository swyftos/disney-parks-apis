package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionGeneralLoaderContent;", "", "loaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "elapsedLoadingMessage", "elapsedLoadingMessageThresholdInSeconds", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;)V", "getLoaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getElapsedLoadingMessage", "getElapsedLoadingMessageThresholdInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionGeneralLoaderContent;", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeneralLoaderContent {

    @NotNull
    private final TextWithAccessibility elapsedLoadingMessage;

    @Nullable
    private final Long elapsedLoadingMessageThresholdInSeconds;

    @NotNull
    private final TextWithAccessibility loaderText;

    public OrionGeneralLoaderContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderText");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "elapsedLoadingMessage");
        this.loaderText = textWithAccessibility;
        this.elapsedLoadingMessage = textWithAccessibility2;
        this.elapsedLoadingMessageThresholdInSeconds = l;
    }

    public static /* synthetic */ OrionGeneralLoaderContent copy$default(OrionGeneralLoaderContent orionGeneralLoaderContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionGeneralLoaderContent.loaderText;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionGeneralLoaderContent.elapsedLoadingMessage;
        }
        if ((i & 4) != 0) {
            l = orionGeneralLoaderContent.elapsedLoadingMessageThresholdInSeconds;
        }
        return orionGeneralLoaderContent.copy(textWithAccessibility, textWithAccessibility2, l);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getElapsedLoadingMessage() {
        return this.elapsedLoadingMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getElapsedLoadingMessageThresholdInSeconds() {
        return this.elapsedLoadingMessageThresholdInSeconds;
    }

    @NotNull
    public final OrionGeneralLoaderContent copy(@NotNull TextWithAccessibility loaderText, @NotNull TextWithAccessibility elapsedLoadingMessage, @Nullable Long elapsedLoadingMessageThresholdInSeconds) {
        Intrinsics.checkNotNullParameter(loaderText, "loaderText");
        Intrinsics.checkNotNullParameter(elapsedLoadingMessage, "elapsedLoadingMessage");
        return new OrionGeneralLoaderContent(loaderText, elapsedLoadingMessage, elapsedLoadingMessageThresholdInSeconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeneralLoaderContent)) {
            return false;
        }
        OrionGeneralLoaderContent orionGeneralLoaderContent = (OrionGeneralLoaderContent) other;
        return Intrinsics.areEqual(this.loaderText, orionGeneralLoaderContent.loaderText) && Intrinsics.areEqual(this.elapsedLoadingMessage, orionGeneralLoaderContent.elapsedLoadingMessage) && Intrinsics.areEqual(this.elapsedLoadingMessageThresholdInSeconds, orionGeneralLoaderContent.elapsedLoadingMessageThresholdInSeconds);
    }

    @NotNull
    public final TextWithAccessibility getElapsedLoadingMessage() {
        return this.elapsedLoadingMessage;
    }

    @Nullable
    public final Long getElapsedLoadingMessageThresholdInSeconds() {
        return this.elapsedLoadingMessageThresholdInSeconds;
    }

    @NotNull
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    public int hashCode() {
        int iHashCode = ((this.loaderText.hashCode() * 31) + this.elapsedLoadingMessage.hashCode()) * 31;
        Long l = this.elapsedLoadingMessageThresholdInSeconds;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionGeneralLoaderContent(loaderText=" + this.loaderText + ", elapsedLoadingMessage=" + this.elapsedLoadingMessage + ", elapsedLoadingMessageThresholdInSeconds=" + this.elapsedLoadingMessageThresholdInSeconds + ")";
    }
}
