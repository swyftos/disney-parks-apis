package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase;

import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003Jo\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;", "", "moduleId", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "title", "Lcom/disney/wdpro/support/dashboard/Text;", "titleAccessibility", "iconURL", "backgroundGradient", "Lcom/disney/wdpro/support/flex/ColorUI;", "analyticsListValue", "cards", "", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassModule;", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/flex/ColorUI;Ljava/lang/String;Ljava/util/List;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getTitleAccessibility", "getIconURL", "getBackgroundGradient", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getAnalyticsListValue", "getCards", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPostPurchasePassesContainerModule {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final ColorUI backgroundGradient;

    @Nullable
    private final List<RecommenderPostPurchasePassModule> cards;

    @Nullable
    private final String dynamicModuleId;

    @Nullable
    private final String iconURL;

    @Nullable
    private final CardItem.Module moduleId;

    @Nullable
    private final Text title;

    @Nullable
    private final String titleAccessibility;

    public RecommenderPostPurchasePassesContainerModule(@Nullable CardItem.Module module, @Nullable String str, @Nullable Text text, @Nullable String str2, @Nullable String str3, @Nullable ColorUI colorUI, @Nullable String str4, @Nullable List<RecommenderPostPurchasePassModule> list) {
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.title = text;
        this.titleAccessibility = str2;
        this.iconURL = str3;
        this.backgroundGradient = colorUI;
        this.analyticsListValue = str4;
        this.cards = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderPostPurchasePassesContainerModule copy$default(RecommenderPostPurchasePassesContainerModule recommenderPostPurchasePassesContainerModule, CardItem.Module module, String str, Text text, String str2, String str3, ColorUI colorUI, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            module = recommenderPostPurchasePassesContainerModule.moduleId;
        }
        if ((i & 2) != 0) {
            str = recommenderPostPurchasePassesContainerModule.dynamicModuleId;
        }
        if ((i & 4) != 0) {
            text = recommenderPostPurchasePassesContainerModule.title;
        }
        if ((i & 8) != 0) {
            str2 = recommenderPostPurchasePassesContainerModule.titleAccessibility;
        }
        if ((i & 16) != 0) {
            str3 = recommenderPostPurchasePassesContainerModule.iconURL;
        }
        if ((i & 32) != 0) {
            colorUI = recommenderPostPurchasePassesContainerModule.backgroundGradient;
        }
        if ((i & 64) != 0) {
            str4 = recommenderPostPurchasePassesContainerModule.analyticsListValue;
        }
        if ((i & 128) != 0) {
            list = recommenderPostPurchasePassesContainerModule.cards;
        }
        String str5 = str4;
        List list2 = list;
        String str6 = str3;
        ColorUI colorUI2 = colorUI;
        return recommenderPostPurchasePassesContainerModule.copy(module, str, text, str2, str6, colorUI2, str5, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIconURL() {
        return this.iconURL;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ColorUI getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final List<RecommenderPostPurchasePassModule> component8() {
        return this.cards;
    }

    @NotNull
    public final RecommenderPostPurchasePassesContainerModule copy(@Nullable CardItem.Module moduleId, @Nullable String dynamicModuleId, @Nullable Text title, @Nullable String titleAccessibility, @Nullable String iconURL, @Nullable ColorUI backgroundGradient, @Nullable String analyticsListValue, @Nullable List<RecommenderPostPurchasePassModule> cards) {
        return new RecommenderPostPurchasePassesContainerModule(moduleId, dynamicModuleId, title, titleAccessibility, iconURL, backgroundGradient, analyticsListValue, cards);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPostPurchasePassesContainerModule)) {
            return false;
        }
        RecommenderPostPurchasePassesContainerModule recommenderPostPurchasePassesContainerModule = (RecommenderPostPurchasePassesContainerModule) other;
        return this.moduleId == recommenderPostPurchasePassesContainerModule.moduleId && Intrinsics.areEqual(this.dynamicModuleId, recommenderPostPurchasePassesContainerModule.dynamicModuleId) && Intrinsics.areEqual(this.title, recommenderPostPurchasePassesContainerModule.title) && Intrinsics.areEqual(this.titleAccessibility, recommenderPostPurchasePassesContainerModule.titleAccessibility) && Intrinsics.areEqual(this.iconURL, recommenderPostPurchasePassesContainerModule.iconURL) && Intrinsics.areEqual(this.backgroundGradient, recommenderPostPurchasePassesContainerModule.backgroundGradient) && Intrinsics.areEqual(this.analyticsListValue, recommenderPostPurchasePassesContainerModule.analyticsListValue) && Intrinsics.areEqual(this.cards, recommenderPostPurchasePassesContainerModule.cards);
    }

    @Nullable
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final ColorUI getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @Nullable
    public final List<RecommenderPostPurchasePassModule> getCards() {
        return this.cards;
    }

    @Nullable
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    public final String getIconURL() {
        return this.iconURL;
    }

    @Nullable
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        CardItem.Module module = this.moduleId;
        int iHashCode = (module == null ? 0 : module.hashCode()) * 31;
        String str = this.dynamicModuleId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.title;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        String str2 = this.titleAccessibility;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconURL;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ColorUI colorUI = this.backgroundGradient;
        int iHashCode6 = (iHashCode5 + (colorUI == null ? 0 : colorUI.hashCode())) * 31;
        String str4 = this.analyticsListValue;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<RecommenderPostPurchasePassModule> list = this.cards;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderPostPurchasePassesContainerModule(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", iconURL=" + this.iconURL + ", backgroundGradient=" + this.backgroundGradient + ", analyticsListValue=" + this.analyticsListValue + ", cards=" + this.cards + ")";
    }

    public /* synthetic */ RecommenderPostPurchasePassesContainerModule(CardItem.Module module, String str, Text text, String str2, String str3, ColorUI colorUI, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : text, str2, (i & 16) != 0 ? null : str3, colorUI, str4, list);
    }
}
