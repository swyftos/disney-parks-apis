package com.disney.wdpro.mmdp.data.repositories.content.learnmore;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationContent;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J]\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreScreenContent;", "", "title", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "animationContent", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;", "subtitle", "listItems", "", "tipsTitle", "tipsListItems", "disclaimer", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/util/List;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/util/List;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)V", "getTitle", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getAnimationContent", "()Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;", "getSubtitle", "getListItems", "()Ljava/util/List;", "getTipsTitle", "getTipsListItems", "getDisclaimer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpLearnMoreScreenContent {

    @Nullable
    private final MmdpAnimationContent animationContent;

    @NotNull
    private final MmdpAccessibilityText disclaimer;

    @NotNull
    private final List<MmdpAccessibilityText> listItems;

    @NotNull
    private final MmdpAccessibilityText subtitle;

    @NotNull
    private final List<MmdpAccessibilityText> tipsListItems;

    @NotNull
    private final MmdpAccessibilityText tipsTitle;

    @NotNull
    private final MmdpAccessibilityText title;

    public MmdpLearnMoreScreenContent(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @Nullable MmdpAnimationContent mmdpAnimationContent, @NotNull MmdpAccessibilityText mmdpAccessibilityText2, @NotNull List<MmdpAccessibilityText> list, @NotNull MmdpAccessibilityText mmdpAccessibilityText3, @NotNull List<MmdpAccessibilityText> list2, @NotNull MmdpAccessibilityText mmdpAccessibilityText4) {
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "title");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText2, "subtitle");
        Intrinsics.checkNotNullParameter(list, "listItems");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText3, "tipsTitle");
        Intrinsics.checkNotNullParameter(list2, "tipsListItems");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText4, "disclaimer");
        this.title = mmdpAccessibilityText;
        this.animationContent = mmdpAnimationContent;
        this.subtitle = mmdpAccessibilityText2;
        this.listItems = list;
        this.tipsTitle = mmdpAccessibilityText3;
        this.tipsListItems = list2;
        this.disclaimer = mmdpAccessibilityText4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpLearnMoreScreenContent copy$default(MmdpLearnMoreScreenContent mmdpLearnMoreScreenContent, MmdpAccessibilityText mmdpAccessibilityText, MmdpAnimationContent mmdpAnimationContent, MmdpAccessibilityText mmdpAccessibilityText2, List list, MmdpAccessibilityText mmdpAccessibilityText3, List list2, MmdpAccessibilityText mmdpAccessibilityText4, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpAccessibilityText = mmdpLearnMoreScreenContent.title;
        }
        if ((i & 2) != 0) {
            mmdpAnimationContent = mmdpLearnMoreScreenContent.animationContent;
        }
        if ((i & 4) != 0) {
            mmdpAccessibilityText2 = mmdpLearnMoreScreenContent.subtitle;
        }
        if ((i & 8) != 0) {
            list = mmdpLearnMoreScreenContent.listItems;
        }
        if ((i & 16) != 0) {
            mmdpAccessibilityText3 = mmdpLearnMoreScreenContent.tipsTitle;
        }
        if ((i & 32) != 0) {
            list2 = mmdpLearnMoreScreenContent.tipsListItems;
        }
        if ((i & 64) != 0) {
            mmdpAccessibilityText4 = mmdpLearnMoreScreenContent.disclaimer;
        }
        List list3 = list2;
        MmdpAccessibilityText mmdpAccessibilityText5 = mmdpAccessibilityText4;
        MmdpAccessibilityText mmdpAccessibilityText6 = mmdpAccessibilityText3;
        MmdpAccessibilityText mmdpAccessibilityText7 = mmdpAccessibilityText2;
        return mmdpLearnMoreScreenContent.copy(mmdpAccessibilityText, mmdpAnimationContent, mmdpAccessibilityText7, list, mmdpAccessibilityText6, list3, mmdpAccessibilityText5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpAccessibilityText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpAnimationContent getAnimationContent() {
        return this.animationContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpAccessibilityText getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final List<MmdpAccessibilityText> component4() {
        return this.listItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MmdpAccessibilityText getTipsTitle() {
        return this.tipsTitle;
    }

    @NotNull
    public final List<MmdpAccessibilityText> component6() {
        return this.tipsListItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MmdpAccessibilityText getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final MmdpLearnMoreScreenContent copy(@NotNull MmdpAccessibilityText title, @Nullable MmdpAnimationContent animationContent, @NotNull MmdpAccessibilityText subtitle, @NotNull List<MmdpAccessibilityText> listItems, @NotNull MmdpAccessibilityText tipsTitle, @NotNull List<MmdpAccessibilityText> tipsListItems, @NotNull MmdpAccessibilityText disclaimer) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        Intrinsics.checkNotNullParameter(tipsTitle, "tipsTitle");
        Intrinsics.checkNotNullParameter(tipsListItems, "tipsListItems");
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        return new MmdpLearnMoreScreenContent(title, animationContent, subtitle, listItems, tipsTitle, tipsListItems, disclaimer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpLearnMoreScreenContent)) {
            return false;
        }
        MmdpLearnMoreScreenContent mmdpLearnMoreScreenContent = (MmdpLearnMoreScreenContent) other;
        return Intrinsics.areEqual(this.title, mmdpLearnMoreScreenContent.title) && Intrinsics.areEqual(this.animationContent, mmdpLearnMoreScreenContent.animationContent) && Intrinsics.areEqual(this.subtitle, mmdpLearnMoreScreenContent.subtitle) && Intrinsics.areEqual(this.listItems, mmdpLearnMoreScreenContent.listItems) && Intrinsics.areEqual(this.tipsTitle, mmdpLearnMoreScreenContent.tipsTitle) && Intrinsics.areEqual(this.tipsListItems, mmdpLearnMoreScreenContent.tipsListItems) && Intrinsics.areEqual(this.disclaimer, mmdpLearnMoreScreenContent.disclaimer);
    }

    @Nullable
    public final MmdpAnimationContent getAnimationContent() {
        return this.animationContent;
    }

    @NotNull
    public final MmdpAccessibilityText getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final List<MmdpAccessibilityText> getListItems() {
        return this.listItems;
    }

    @NotNull
    public final MmdpAccessibilityText getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final List<MmdpAccessibilityText> getTipsListItems() {
        return this.tipsListItems;
    }

    @NotNull
    public final MmdpAccessibilityText getTipsTitle() {
        return this.tipsTitle;
    }

    @NotNull
    public final MmdpAccessibilityText getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        MmdpAnimationContent mmdpAnimationContent = this.animationContent;
        return ((((((((((iHashCode + (mmdpAnimationContent == null ? 0 : mmdpAnimationContent.hashCode())) * 31) + this.subtitle.hashCode()) * 31) + this.listItems.hashCode()) * 31) + this.tipsTitle.hashCode()) * 31) + this.tipsListItems.hashCode()) * 31) + this.disclaimer.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpLearnMoreScreenContent(title=" + this.title + ", animationContent=" + this.animationContent + ", subtitle=" + this.subtitle + ", listItems=" + this.listItems + ", tipsTitle=" + this.tipsTitle + ", tipsListItems=" + this.tipsListItems + ", disclaimer=" + this.disclaimer + ")";
    }

    public /* synthetic */ MmdpLearnMoreScreenContent(MmdpAccessibilityText mmdpAccessibilityText, MmdpAnimationContent mmdpAnimationContent, MmdpAccessibilityText mmdpAccessibilityText2, List list, MmdpAccessibilityText mmdpAccessibilityText3, List list2, MmdpAccessibilityText mmdpAccessibilityText4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mmdpAccessibilityText, mmdpAnimationContent, mmdpAccessibilityText2, list, mmdpAccessibilityText3, (i & 32) != 0 ? CollectionsKt.emptyList() : list2, mmdpAccessibilityText4);
    }
}
