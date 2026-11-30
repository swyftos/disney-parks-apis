package com.disney.wdpro.recommender.core.manager.dashboard;

import android.net.Uri;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b3\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010$\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0016\u0010&\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010#R\u0016\u0010(\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010#R\u0016\u0010*\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010#R\u0016\u0010,\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010#R\u0016\u0010.\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010#R\u0016\u00100\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010#R\"\u00102\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0016\u00105\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010#R\u0016\u00107\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010#R\u0016\u00109\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010#R\u0016\u0010;\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010#R\"\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u00104R\u0016\u0010?\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010#R\u0016\u0010A\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010#R\u0016\u0010C\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010#R\u0016\u0010E\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010#R\"\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u00104¨\u0006I"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieFooterDataModelImpl;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieFooterDataModel;", "footer", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "<init>", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "getFooter", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "_description", "", "_descriptionIcon", "_descriptionAccessibility", "_descriptionIconBackgroundColor", "_descriptionIconColor", "_backgroundColor", "_ctaDeeplink", "_ctaAnalyticsAction", "_ctaAnalyticsData", "", "_primaryCtaTitle", "_primaryCtaDeeplink", "_primaryCtaAccessibility", "_primaryCtaAnalyticsAction", "_primaryCtaAnalyticsData", "_secondaryCtaTitle", "_secondaryCtaDeeplink", "_secondaryCtaAccessibility", "_secondaryCtaAnalyticsAction", "_secondaryCtaAnalyticsData", RecommenderThemerConstants.DESCRIPTION, "getDescription", "()Ljava/lang/String;", "descriptionIcon", "getDescriptionIcon", "descriptionAccessibility", "getDescriptionAccessibility", "descriptionIconBackgroundColor", "getDescriptionIconBackgroundColor", "descriptionIconColor", "getDescriptionIconColor", "backgroundColor", "getBackgroundColor", "ctaDeeplink", "getCtaDeeplink", "ctaAnalyticsAction", "getCtaAnalyticsAction", "ctaAnalyticsData", "getCtaAnalyticsData", "()Ljava/util/Map;", "primaryCtaTitle", "getPrimaryCtaTitle", "primaryCtaDeeplink", "getPrimaryCtaDeeplink", "primaryCtaAccessibility", "getPrimaryCtaAccessibility", "primaryCtaAnalyticsAction", "getPrimaryCtaAnalyticsAction", "primaryCtaAnalyticsData", "getPrimaryCtaAnalyticsData", "secondaryCtaTitle", "getSecondaryCtaTitle", "secondaryCtaDeeplink", "getSecondaryCtaDeeplink", "secondaryCtaAccessibility", "getSecondaryCtaAccessibility", "secondaryCtaAnalyticsAction", "getSecondaryCtaAnalyticsAction", "secondaryCtaAnalyticsData", "getSecondaryCtaAnalyticsData", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderGenieFooterDataModelImpl implements RecommenderGenieFooterDataModel {
    public static final int $stable = 8;

    @Nullable
    private String _backgroundColor;

    @Nullable
    private String _ctaAnalyticsAction;

    @Nullable
    private Map<String, String> _ctaAnalyticsData;

    @Nullable
    private String _ctaDeeplink;

    @Nullable
    private String _description;

    @Nullable
    private String _descriptionAccessibility;

    @Nullable
    private String _descriptionIcon;

    @Nullable
    private String _descriptionIconBackgroundColor;

    @Nullable
    private String _descriptionIconColor;

    @Nullable
    private String _primaryCtaAccessibility;

    @Nullable
    private String _primaryCtaAnalyticsAction;

    @Nullable
    private Map<String, String> _primaryCtaAnalyticsData;

    @Nullable
    private String _primaryCtaDeeplink;

    @Nullable
    private String _primaryCtaTitle;

    @Nullable
    private String _secondaryCtaAccessibility;

    @Nullable
    private String _secondaryCtaAnalyticsAction;

    @Nullable
    private Map<String, String> _secondaryCtaAnalyticsData;

    @Nullable
    private String _secondaryCtaDeeplink;

    @Nullable
    private String _secondaryCtaTitle;

    @NotNull
    private final UIRecommenderItem.StatusInfo footer;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    public RecommenderGenieFooterDataModelImpl(@NotNull UIRecommenderItem.StatusInfo statusInfo, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(statusInfo, "footer");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.footer = statusInfo;
        this.recommenderThemer = recommenderThemer;
        this._description = statusInfo.getDescription();
        this._descriptionIcon = statusInfo.getIcon();
        this._descriptionIconColor = statusInfo.getIconColor();
        this._descriptionIconBackgroundColor = statusInfo.getIconBackgroundColor();
        this._primaryCtaTitle = statusInfo.getPrompt();
        DeepLinkNavigationEntry deepLink = statusInfo.getDeepLink();
        if (deepLink != null) {
            this._primaryCtaDeeplink = ((Uri) deepLink.getTarget()).toString();
        }
        this._primaryCtaAccessibility = recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, this._description + RecommenderConstants.SPACE + this._primaryCtaTitle)));
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getBackgroundColor, reason: from getter */
    public String get_backgroundColor() {
        return this._backgroundColor;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getCtaAnalyticsAction, reason: from getter */
    public String get_ctaAnalyticsAction() {
        return this._ctaAnalyticsAction;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    public Map<String, String> getCtaAnalyticsData() {
        return this._ctaAnalyticsData;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getCtaDeeplink, reason: from getter */
    public String get_ctaDeeplink() {
        return this._ctaDeeplink;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getDescription, reason: from getter */
    public String get_description() {
        return this._description;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getDescriptionAccessibility, reason: from getter */
    public String get_descriptionAccessibility() {
        return this._descriptionAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getDescriptionIcon, reason: from getter */
    public String get_descriptionIcon() {
        return this._descriptionIcon;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getDescriptionIconBackgroundColor, reason: from getter */
    public String get_descriptionIconBackgroundColor() {
        return this._descriptionIconBackgroundColor;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getDescriptionIconColor, reason: from getter */
    public String get_descriptionIconColor() {
        return this._descriptionIconColor;
    }

    @NotNull
    public final UIRecommenderItem.StatusInfo getFooter() {
        return this.footer;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCtaAccessibility, reason: from getter */
    public String get_primaryCtaAccessibility() {
        return this._primaryCtaAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCtaAnalyticsAction, reason: from getter */
    public String get_primaryCtaAnalyticsAction() {
        return this._primaryCtaAnalyticsAction;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    public Map<String, String> getPrimaryCtaAnalyticsData() {
        return this._primaryCtaAnalyticsData;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCtaDeeplink, reason: from getter */
    public String get_primaryCtaDeeplink() {
        return this._primaryCtaDeeplink;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCtaTitle, reason: from getter */
    public String get_primaryCtaTitle() {
        return this._primaryCtaTitle;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        return this.recommenderThemer;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCtaAccessibility, reason: from getter */
    public String get_secondaryCtaAccessibility() {
        return this._secondaryCtaAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCtaAnalyticsAction, reason: from getter */
    public String get_secondaryCtaAnalyticsAction() {
        return this._secondaryCtaAnalyticsAction;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    public Map<String, String> getSecondaryCtaAnalyticsData() {
        return this._secondaryCtaAnalyticsData;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCtaDeeplink, reason: from getter */
    public String get_secondaryCtaDeeplink() {
        return this._secondaryCtaDeeplink;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieFooterDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCtaTitle, reason: from getter */
    public String get_secondaryCtaTitle() {
        return this._secondaryCtaTitle;
    }
}
