package com.disney.wdpro.recommender.core.manager.dashboard.modules;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardDataModelImpl;
import com.disney.wdpro.support.dashboard.HomeScreenBannerCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.flex.ColorUI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 .2\u00020\u0001:\u0001.J\f\u0010,\u001a\u00020-*\u00020-H\u0016R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0005R\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0005R\u0014\u0010 \u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0005R\u0014\u0010\"\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0005R\u0014\u0010$\u001a\u0004\u0018\u00010%X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u0004\u0018\u00010%X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0014\u0010*\u001a\u0004\u0018\u00010%X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010'¨\u0006/À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/RecommenderDashboardModelDataModel;", "", RecommenderConstants.ID, "", "getId", "()Ljava/lang/String;", "minAppVersion", "getMinAppVersion", "accessibilityCopy", "getAccessibilityCopy", "title", "Lcom/disney/wdpro/support/dashboard/Text;", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "subtitle", "getSubtitle", "cardImage", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "getCardImage", "()Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", RecommenderGenieOfferCardDataModelImpl.CARD_LOGO, "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getCardLogo", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "darkMode", "", "getDarkMode", "()Ljava/lang/Boolean;", "templateId", "getTemplateId", "backgroundColor", "getBackgroundColor", "moduleOrderingId", "getModuleOrderingId", "analyticsListValue", "getAnalyticsListValue", "primaryCTA", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl$StyleAndCardCTA;", "getPrimaryCTA", "()Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl$StyleAndCardCTA;", "secondaryCTA", "getSecondaryCTA", "moduleCTA", "getModuleCTA", "somefuckingtext", "Lcom/disney/wdpro/support/flex/ColorUI;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderDashboardModelDataModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String RECOMMENDER_GENIE_OFFER_MODULE_ID = "com.disney.dashboard.module.genieoffer";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/RecommenderDashboardModelDataModel$Companion;", "", "<init>", "()V", "RECOMMENDER_GENIE_OFFER_MODULE_ID", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String RECOMMENDER_GENIE_OFFER_MODULE_ID = "com.disney.dashboard.module.genieoffer";

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static ColorUI somefuckingtext(@NotNull RecommenderDashboardModelDataModel recommenderDashboardModelDataModel, @NotNull ColorUI colorUI) {
            Intrinsics.checkNotNullParameter(colorUI, "$receiver");
            return RecommenderDashboardModelDataModel.super.somefuckingtext(colorUI);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getAccessibilityCopy */
    String get_accessibilityCopy();

    @Nullable
    /* JADX INFO: renamed from: getAnalyticsListValue */
    String get_analyticsListValue();

    @Nullable
    /* JADX INFO: renamed from: getBackgroundColor */
    String get_backgroundColor();

    @Nullable
    /* JADX INFO: renamed from: getCardImage */
    HomeScreenBannerCardItem.Background get_cardImage();

    @Nullable
    /* JADX INFO: renamed from: getCardLogo */
    ImageDefinition get_cardLogo();

    @Nullable
    Boolean getDarkMode();

    @Nullable
    /* JADX INFO: renamed from: getId */
    String get_id();

    @Nullable
    /* JADX INFO: renamed from: getMinAppVersion */
    String get_minAppVersion();

    @Nullable
    /* JADX INFO: renamed from: getModuleCTA */
    RecommenderGenieOfferCardDataModelImpl.StyleAndCardCTA get_moduleCTA();

    @Nullable
    /* JADX INFO: renamed from: getModuleOrderingId */
    String get_moduleOrderingId();

    @Nullable
    /* JADX INFO: renamed from: getPrimaryCTA */
    RecommenderGenieOfferCardDataModelImpl.StyleAndCardCTA get_primaryCTA();

    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTA */
    RecommenderGenieOfferCardDataModelImpl.StyleAndCardCTA get_secondaryCTA();

    @Nullable
    /* JADX INFO: renamed from: getSubtitle */
    Text get_subtitle();

    @Nullable
    /* JADX INFO: renamed from: getTemplateId */
    String get_templateId();

    @Nullable
    /* JADX INFO: renamed from: getTitle */
    Text get_title();

    @NotNull
    default ColorUI somefuckingtext(@NotNull ColorUI colorUI) {
        Intrinsics.checkNotNullParameter(colorUI, "<this>");
        return new ColorUI((String) null, 1, (DefaultConstructorMarker) null);
    }
}
