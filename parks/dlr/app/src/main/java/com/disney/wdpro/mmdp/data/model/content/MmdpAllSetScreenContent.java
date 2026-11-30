package com.disney.wdpro.mmdp.data.model.content;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JM\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/content/MmdpAllSetScreenContent;", "", "screenTitle", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "animationContent", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;", "tipsHeader", "tipsItemModelList", "", "addPassesAgainCta", "doneCta", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/util/List;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)V", "getScreenTitle", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getAnimationContent", "()Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;", "getTipsHeader", "getTipsItemModelList", "()Ljava/util/List;", "getAddPassesAgainCta", "getDoneCta", "component1", "component2", "component3", "component4", "component5", "component6", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpAllSetScreenContent {

    @NotNull
    private final MmdpAccessibilityText addPassesAgainCta;

    @Nullable
    private final MmdpAnimationContent animationContent;

    @NotNull
    private final MmdpAccessibilityText doneCta;

    @NotNull
    private final MmdpAccessibilityText screenTitle;

    @NotNull
    private final MmdpAccessibilityText tipsHeader;

    @NotNull
    private final List<MmdpAccessibilityText> tipsItemModelList;

    public MmdpAllSetScreenContent(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @Nullable MmdpAnimationContent mmdpAnimationContent, @NotNull MmdpAccessibilityText mmdpAccessibilityText2, @NotNull List<MmdpAccessibilityText> list, @NotNull MmdpAccessibilityText mmdpAccessibilityText3, @NotNull MmdpAccessibilityText mmdpAccessibilityText4) {
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "screenTitle");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText2, "tipsHeader");
        Intrinsics.checkNotNullParameter(list, "tipsItemModelList");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText3, "addPassesAgainCta");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText4, "doneCta");
        this.screenTitle = mmdpAccessibilityText;
        this.animationContent = mmdpAnimationContent;
        this.tipsHeader = mmdpAccessibilityText2;
        this.tipsItemModelList = list;
        this.addPassesAgainCta = mmdpAccessibilityText3;
        this.doneCta = mmdpAccessibilityText4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpAllSetScreenContent copy$default(MmdpAllSetScreenContent mmdpAllSetScreenContent, MmdpAccessibilityText mmdpAccessibilityText, MmdpAnimationContent mmdpAnimationContent, MmdpAccessibilityText mmdpAccessibilityText2, List list, MmdpAccessibilityText mmdpAccessibilityText3, MmdpAccessibilityText mmdpAccessibilityText4, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpAccessibilityText = mmdpAllSetScreenContent.screenTitle;
        }
        if ((i & 2) != 0) {
            mmdpAnimationContent = mmdpAllSetScreenContent.animationContent;
        }
        if ((i & 4) != 0) {
            mmdpAccessibilityText2 = mmdpAllSetScreenContent.tipsHeader;
        }
        if ((i & 8) != 0) {
            list = mmdpAllSetScreenContent.tipsItemModelList;
        }
        if ((i & 16) != 0) {
            mmdpAccessibilityText3 = mmdpAllSetScreenContent.addPassesAgainCta;
        }
        if ((i & 32) != 0) {
            mmdpAccessibilityText4 = mmdpAllSetScreenContent.doneCta;
        }
        MmdpAccessibilityText mmdpAccessibilityText5 = mmdpAccessibilityText3;
        MmdpAccessibilityText mmdpAccessibilityText6 = mmdpAccessibilityText4;
        return mmdpAllSetScreenContent.copy(mmdpAccessibilityText, mmdpAnimationContent, mmdpAccessibilityText2, list, mmdpAccessibilityText5, mmdpAccessibilityText6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpAccessibilityText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpAnimationContent getAnimationContent() {
        return this.animationContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpAccessibilityText getTipsHeader() {
        return this.tipsHeader;
    }

    @NotNull
    public final List<MmdpAccessibilityText> component4() {
        return this.tipsItemModelList;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MmdpAccessibilityText getAddPassesAgainCta() {
        return this.addPassesAgainCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MmdpAccessibilityText getDoneCta() {
        return this.doneCta;
    }

    @NotNull
    public final MmdpAllSetScreenContent copy(@NotNull MmdpAccessibilityText screenTitle, @Nullable MmdpAnimationContent animationContent, @NotNull MmdpAccessibilityText tipsHeader, @NotNull List<MmdpAccessibilityText> tipsItemModelList, @NotNull MmdpAccessibilityText addPassesAgainCta, @NotNull MmdpAccessibilityText doneCta) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(tipsHeader, "tipsHeader");
        Intrinsics.checkNotNullParameter(tipsItemModelList, "tipsItemModelList");
        Intrinsics.checkNotNullParameter(addPassesAgainCta, "addPassesAgainCta");
        Intrinsics.checkNotNullParameter(doneCta, "doneCta");
        return new MmdpAllSetScreenContent(screenTitle, animationContent, tipsHeader, tipsItemModelList, addPassesAgainCta, doneCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpAllSetScreenContent)) {
            return false;
        }
        MmdpAllSetScreenContent mmdpAllSetScreenContent = (MmdpAllSetScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, mmdpAllSetScreenContent.screenTitle) && Intrinsics.areEqual(this.animationContent, mmdpAllSetScreenContent.animationContent) && Intrinsics.areEqual(this.tipsHeader, mmdpAllSetScreenContent.tipsHeader) && Intrinsics.areEqual(this.tipsItemModelList, mmdpAllSetScreenContent.tipsItemModelList) && Intrinsics.areEqual(this.addPassesAgainCta, mmdpAllSetScreenContent.addPassesAgainCta) && Intrinsics.areEqual(this.doneCta, mmdpAllSetScreenContent.doneCta);
    }

    @NotNull
    public final MmdpAccessibilityText getAddPassesAgainCta() {
        return this.addPassesAgainCta;
    }

    @Nullable
    public final MmdpAnimationContent getAnimationContent() {
        return this.animationContent;
    }

    @NotNull
    public final MmdpAccessibilityText getDoneCta() {
        return this.doneCta;
    }

    @NotNull
    public final MmdpAccessibilityText getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final MmdpAccessibilityText getTipsHeader() {
        return this.tipsHeader;
    }

    @NotNull
    public final List<MmdpAccessibilityText> getTipsItemModelList() {
        return this.tipsItemModelList;
    }

    public int hashCode() {
        int iHashCode = this.screenTitle.hashCode() * 31;
        MmdpAnimationContent mmdpAnimationContent = this.animationContent;
        return ((((((((iHashCode + (mmdpAnimationContent == null ? 0 : mmdpAnimationContent.hashCode())) * 31) + this.tipsHeader.hashCode()) * 31) + this.tipsItemModelList.hashCode()) * 31) + this.addPassesAgainCta.hashCode()) * 31) + this.doneCta.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpAllSetScreenContent(screenTitle=" + this.screenTitle + ", animationContent=" + this.animationContent + ", tipsHeader=" + this.tipsHeader + ", tipsItemModelList=" + this.tipsItemModelList + ", addPassesAgainCta=" + this.addPassesAgainCta + ", doneCta=" + this.doneCta + ")";
    }
}
