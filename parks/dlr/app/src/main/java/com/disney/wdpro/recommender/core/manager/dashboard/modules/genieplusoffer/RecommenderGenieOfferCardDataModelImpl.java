package com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.CardCTA;
import com.disney.wdpro.recommender.cms.database.dto.model.BannerCopy;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardConfigurationData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardDeeplinkData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardMediaData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardModuleData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardSection;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.passes.RecommenderPostPurchaseAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.passes.RecommenderPrePurchaseAnalyticsHelper;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.support.dashboard.HomeScreenBannerCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b,\b\u0007\u0018\u0000 |2\u00020\u0001:\u0002}|B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u001cR\u0018\u0010/\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u001cR\u0018\u00100\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010\u001cR\u0018\u00101\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u001cR\u0018\u00102\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0018\u00105\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0016\u0010Z\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010\u001eR\u0016\u0010\\\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\u001eR\u0016\u0010^\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010\u001eR\u0016\u0010a\u001a\u0004\u0018\u00010\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0016\u0010c\u001a\u0004\u0018\u00010\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010`R\u0016\u0010f\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u0016\u0010i\u001a\u0004\u0018\u00010)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0016\u0010n\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010\u001eR\u0016\u0010p\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010\u001eR\u0016\u0010r\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010\u001eR\u0016\u0010t\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bs\u0010\u001eR\u0016\u0010w\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010vR\u0016\u0010y\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bx\u0010vR\u0016\u0010{\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010v¨\u0006~"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/RecommenderDashboardModelDataModel;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardModuleData;", "dashboardModuleData", "", "price", "Lcom/disney/wdpro/recommender/cms/database/dto/model/BannerCopy;", "geniePlusBannerCopyV2", "bannerState", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardModuleData;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/BannerCopy;Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/model/CardCTA;", "cardCTA", "", "isDarkMode", "", "analytics", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl$StyleAndCardCTA;", "createStyleAndCardCTA", "(Lcom/disney/wdpro/facility/model/CardCTA;ZLjava/util/Map;)Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl$StyleAndCardCTA;", "Lcom/disney/wdpro/support/flex/ColorUI;", "determineColorUIForText", "(Z)Lcom/disney/wdpro/support/flex/ColorUI;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "getPrice", "()Ljava/lang/String;", "_id", "_minAppVersion", "_accessibilityCopy", "Lcom/disney/wdpro/support/dashboard/Text;", "_title", "Lcom/disney/wdpro/support/dashboard/Text;", "_subtitle", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "_cardImage", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "_cardLogo", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "_darkMode", "Z", "_templateId", "_backgroundColor", "_moduleOrderingId", "_analyticsListValue", "_primaryCTA", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl$StyleAndCardCTA;", "_secondaryCTA", "_moduleCTA", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "getAnalyticsUtils", "()Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "setAnalyticsUtils", "(Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPostPurchaseAnalyticsHelper;", "postPurchaseAnalyticsHelper", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPostPurchaseAnalyticsHelper;", "getPostPurchaseAnalyticsHelper", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPostPurchaseAnalyticsHelper;", "setPostPurchaseAnalyticsHelper", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPostPurchaseAnalyticsHelper;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPrePurchaseAnalyticsHelper;", "prePurchaseAnalyticsHelper", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPrePurchaseAnalyticsHelper;", "getPrePurchaseAnalyticsHelper", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPrePurchaseAnalyticsHelper;", "setPrePurchaseAnalyticsHelper", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPrePurchaseAnalyticsHelper;)V", "getId", RecommenderConstants.ID, "getMinAppVersion", "minAppVersion", "getAccessibilityCopy", "accessibilityCopy", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "title", "getSubtitle", "subtitle", "getCardImage", "()Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "cardImage", "getCardLogo", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", RecommenderGenieOfferCardDataModelImpl.CARD_LOGO, "getDarkMode", "()Ljava/lang/Boolean;", "darkMode", "getTemplateId", "templateId", "getBackgroundColor", "backgroundColor", "getModuleOrderingId", "moduleOrderingId", "getAnalyticsListValue", "analyticsListValue", "getPrimaryCTA", "()Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl$StyleAndCardCTA;", "primaryCTA", "getSecondaryCTA", "secondaryCTA", "getModuleCTA", "moduleCTA", "Companion", "StyleAndCardCTA", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGenieOfferCardDataModelImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGenieOfferCardDataModelImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,225:1\n1193#2,2:226\n1267#2,4:228\n1193#2,2:233\n1267#2,4:235\n1#3:232\n*S KotlinDebug\n*F\n+ 1 RecommenderGenieOfferCardDataModelImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl\n*L\n122#1:226,2\n122#1:228,4\n147#1:233,2\n147#1:235,4\n*E\n"})
public final class RecommenderGenieOfferCardDataModelImpl implements RecommenderDashboardModelDataModel {

    @NotNull
    public static final String CARD_IMAGE = "cardBackground";

    @NotNull
    public static final String CARD_LOGO = "cardLogo";

    @NotNull
    public static final String CLOSING_TOKEN = "]";

    @NotNull
    public static final String MODULE_CTA = "moduleCta";

    @NotNull
    public static final String NO_TILE = "NO_TILE";

    @NotNull
    public static final String OPENING_TOKEN = "[";

    @NotNull
    public static final String PRICE_PLACEHOLDER = "price";

    @NotNull
    public static final String PRIMARY_CTA = "primaryCta";

    @NotNull
    public static final String SECONDARY_CTA = "secondaryCta";

    @Nullable
    private String _accessibilityCopy;

    @Nullable
    private String _analyticsListValue;

    @Nullable
    private String _backgroundColor;

    @Nullable
    private HomeScreenBannerCardItem.Background _cardImage;

    @Nullable
    private ImageDefinition _cardLogo;
    private boolean _darkMode;

    @Nullable
    private String _id;

    @Nullable
    private String _minAppVersion;

    @Nullable
    private StyleAndCardCTA _moduleCTA;

    @Nullable
    private String _moduleOrderingId;

    @Nullable
    private StyleAndCardCTA _primaryCTA;

    @Nullable
    private StyleAndCardCTA _secondaryCTA;

    @Nullable
    private Text _subtitle;

    @Nullable
    private String _templateId;

    @Nullable
    private Text _title;

    @Inject
    public AnalyticsUtils analyticsUtils;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final Context context;

    @Inject
    public RecommenderPostPurchaseAnalyticsHelper postPurchaseAnalyticsHelper;

    @Inject
    public RecommenderPrePurchaseAnalyticsHelper prePurchaseAnalyticsHelper;

    @Nullable
    private final String price;

    @Inject
    public RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    public RecommenderGenieOfferCardDataModelImpl(@NotNull Context context, @Nullable DashboardModuleData dashboardModuleData, @Nullable String str, @Nullable BannerCopy bannerCopy, @Nullable String str2) {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        String text;
        DashboardSection sections;
        String title;
        String str3;
        String str4;
        List<DashboardMediaData> media;
        CardCTA cardCTA;
        CardCTA cardCTA2;
        CardCTA cardCTA3;
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.price = str;
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((RecommenderComponentProvider) applicationContext).getRecommenderComponent().inject(this);
        DashboardConfigurationData configurations = dashboardModuleData != null ? dashboardModuleData.getConfigurations() : null;
        if (configurations != null) {
            this._analyticsListValue = configurations.getAnalyticsListValue();
            this._backgroundColor = configurations.getBackgroundColor();
            this._darkMode = configurations.getDarkMode();
            this._minAppVersion = configurations.getMinAppVersion();
            this._moduleOrderingId = configurations.getModuleId();
        }
        List<DashboardDeeplinkData> deepLinks = dashboardModuleData != null ? dashboardModuleData.getDeepLinks() : null;
        if (deepLinks != null) {
            List<DashboardDeeplinkData> list = deepLinks;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (DashboardDeeplinkData dashboardDeeplinkData : list) {
                Pair pair = TuplesKt.to(dashboardDeeplinkData.getId(), new CardCTA((JsonNode) null, dashboardDeeplinkData.getHref(), dashboardDeeplinkData.getId(), dashboardDeeplinkData.getTitle()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            linkedHashMap = null;
        }
        boolean z = this._darkMode;
        this._primaryCTA = (linkedHashMap == null || (cardCTA3 = (CardCTA) linkedHashMap.get("primaryCta")) == null) ? null : createStyleAndCardCTA(cardCTA3, z, MapsKt.mapOf(new Pair[]{TuplesKt.to("link.type", "PrimaryCTA:" + cardCTA3.getText()), TuplesKt.to("page.detailname", "Lightning Lane Purchase")}));
        this._secondaryCTA = (linkedHashMap == null || (cardCTA2 = (CardCTA) linkedHashMap.get("secondaryCta")) == null) ? null : createStyleAndCardCTA(cardCTA2, z, MapsKt.mapOf(new Pair[]{TuplesKt.to("link.type", "SecondaryCTA:" + cardCTA2.getText()), TuplesKt.to("page.detailname", "Lightning Lane Purchase")}));
        this._moduleCTA = (linkedHashMap == null || (cardCTA = (CardCTA) linkedHashMap.get("moduleCta")) == null) ? null : createStyleAndCardCTA(cardCTA, z, null);
        if (dashboardModuleData == null || (media = dashboardModuleData.getMedia()) == null) {
            linkedHashMap2 = null;
        } else {
            List<DashboardMediaData> list2 = media;
            linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
            for (DashboardMediaData dashboardMediaData : list2) {
                Pair pair2 = TuplesKt.to(dashboardMediaData.getId(), dashboardMediaData.getUrl());
                linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
            }
        }
        this._cardImage = (linkedHashMap2 == null || (str4 = (String) linkedHashMap2.get(CARD_IMAGE)) == null) ? new HomeScreenBannerCardItem.Background.SolidBackground((ImageDefinition) null, RecommenderGenieOfferCardColors.COLOR_WHITE_TEXT, 1, (DefaultConstructorMarker) null) : new HomeScreenBannerCardItem.Background.ImageBackground(new ImageDefinition(str4, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null));
        this._cardLogo = (linkedHashMap2 == null || (str3 = (String) linkedHashMap2.get(CARD_LOGO)) == null) ? null : new ImageDefinition(str3, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
        ColorUI colorUIDetermineColorUIForText = determineColorUIForText(z);
        this._title = (dashboardModuleData == null || (sections = dashboardModuleData.getSections()) == null || (title = sections.getTitle()) == null) ? null : new Text(title, (String) null, (TextStyle) null, (String) null, (ColorUI) null, colorUIDetermineColorUIForText, 30, (DefaultConstructorMarker) null);
        String str5 = this.price;
        if (str5 != null && !Intrinsics.areEqual(str5, "") && bannerCopy != null) {
            String themedString = getRecommenderThemer().getThemedString(bannerCopy.getSubtitle(), MapsKt.mapOf(TuplesKt.to("price", this.price)));
            this._subtitle = themedString != null ? new Text(themedString, (String) null, (TextStyle) null, (String) null, (ColorUI) null, colorUIDetermineColorUIForText, 30, (DefaultConstructorMarker) null) : null;
        }
        Text text2 = this._title;
        if (text2 == null || (text = text2.getText()) == null || !StringsKt.contains$default(text, "GENIE", false, 2, (Object) null)) {
            this._analyticsListValue = Intrinsics.areEqual(str2, RecommenderConstants.STATE_PURCHASED) ? getPostPurchaseAnalyticsHelper().buildMultiPassAnalyticsListValue(null) : getPrePurchaseAnalyticsHelper().buildAnalyticsListValue();
        }
    }

    private final StyleAndCardCTA createStyleAndCardCTA(CardCTA cardCTA, boolean isDarkMode, Map<String, String> analytics) {
        String str = isDarkMode ? RecommenderGenieOfferCardColors.COLOR_WHITE_TEXT : RecommenderGenieOfferCardColors.COLOR_DISNEY_BLUE;
        return new StyleAndCardCTA(cardCTA, str, str, analytics);
    }

    private final ColorUI determineColorUIForText(boolean isDarkMode) {
        return new ColorUI(isDarkMode ? RecommenderGenieOfferCardColors.COLOR_WHITE_TEXT : RecommenderGenieOfferCardColors.COLOR_DISNEY_BLACK);
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getAccessibilityCopy, reason: from getter */
    public String get_accessibilityCopy() {
        return this._accessibilityCopy;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getAnalyticsListValue, reason: from getter */
    public String get_analyticsListValue() {
        return this._analyticsListValue;
    }

    @NotNull
    public final AnalyticsUtils getAnalyticsUtils() {
        AnalyticsUtils analyticsUtils = this.analyticsUtils;
        if (analyticsUtils != null) {
            return analyticsUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtils");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getBackgroundColor, reason: from getter */
    public String get_backgroundColor() {
        return this._backgroundColor;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getCardImage, reason: from getter */
    public HomeScreenBannerCardItem.Background get_cardImage() {
        return this._cardImage;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getCardLogo, reason: from getter */
    public ImageDefinition get_cardLogo() {
        return this._cardLogo;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @NotNull
    public Boolean getDarkMode() {
        return Boolean.valueOf(this._darkMode);
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getId, reason: from getter */
    public String get_id() {
        return this._id;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getMinAppVersion, reason: from getter */
    public String get_minAppVersion() {
        return this._minAppVersion;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getModuleCTA, reason: from getter */
    public StyleAndCardCTA get_moduleCTA() {
        return this._moduleCTA;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getModuleOrderingId, reason: from getter */
    public String get_moduleOrderingId() {
        return this._moduleOrderingId;
    }

    @NotNull
    public final RecommenderPostPurchaseAnalyticsHelper getPostPurchaseAnalyticsHelper() {
        RecommenderPostPurchaseAnalyticsHelper recommenderPostPurchaseAnalyticsHelper = this.postPurchaseAnalyticsHelper;
        if (recommenderPostPurchaseAnalyticsHelper != null) {
            return recommenderPostPurchaseAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("postPurchaseAnalyticsHelper");
        return null;
    }

    @NotNull
    public final RecommenderPrePurchaseAnalyticsHelper getPrePurchaseAnalyticsHelper() {
        RecommenderPrePurchaseAnalyticsHelper recommenderPrePurchaseAnalyticsHelper = this.prePurchaseAnalyticsHelper;
        if (recommenderPrePurchaseAnalyticsHelper != null) {
            return recommenderPrePurchaseAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("prePurchaseAnalyticsHelper");
        return null;
    }

    @Nullable
    public final String getPrice() {
        return this.price;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCTA, reason: from getter */
    public StyleAndCardCTA get_primaryCTA() {
        return this._primaryCTA;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTA, reason: from getter */
    public StyleAndCardCTA get_secondaryCTA() {
        return this._secondaryCTA;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getSubtitle, reason: from getter */
    public Text get_subtitle() {
        return this._subtitle;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getTemplateId, reason: from getter */
    public String get_templateId() {
        return this._templateId;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @Nullable
    /* JADX INFO: renamed from: getTitle, reason: from getter */
    public Text get_title() {
        return this._title;
    }

    public final void setAnalyticsUtils(@NotNull AnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(analyticsUtils, "<set-?>");
        this.analyticsUtils = analyticsUtils;
    }

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setPostPurchaseAnalyticsHelper(@NotNull RecommenderPostPurchaseAnalyticsHelper recommenderPostPurchaseAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(recommenderPostPurchaseAnalyticsHelper, "<set-?>");
        this.postPurchaseAnalyticsHelper = recommenderPostPurchaseAnalyticsHelper;
    }

    public final void setPrePurchaseAnalyticsHelper(@NotNull RecommenderPrePurchaseAnalyticsHelper recommenderPrePurchaseAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(recommenderPrePurchaseAnalyticsHelper, "<set-?>");
        this.prePurchaseAnalyticsHelper = recommenderPrePurchaseAnalyticsHelper;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel
    @NotNull
    public /* bridge */ ColorUI somefuckingtext(@NotNull ColorUI colorUI) {
        return super.somefuckingtext(colorUI);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl$StyleAndCardCTA;", "", "cardInfo", "Lcom/disney/wdpro/facility/model/CardCTA;", "textColorHex", "", "borderColorHex", "analytics", "", "<init>", "(Lcom/disney/wdpro/facility/model/CardCTA;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getCardInfo", "()Lcom/disney/wdpro/facility/model/CardCTA;", "getTextColorHex", "()Ljava/lang/String;", "getBorderColorHex", "getAnalytics", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StyleAndCardCTA {
        public static final int $stable = 8;

        @Nullable
        private final Map<String, String> analytics;

        @Nullable
        private final String borderColorHex;

        @NotNull
        private final CardCTA cardInfo;

        @Nullable
        private final String textColorHex;

        public StyleAndCardCTA(@NotNull CardCTA cardCTA, @Nullable String str, @Nullable String str2, @Nullable Map<String, String> map) {
            Intrinsics.checkNotNullParameter(cardCTA, "cardInfo");
            this.cardInfo = cardCTA;
            this.textColorHex = str;
            this.borderColorHex = str2;
            this.analytics = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StyleAndCardCTA copy$default(StyleAndCardCTA styleAndCardCTA, CardCTA cardCTA, String str, String str2, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                cardCTA = styleAndCardCTA.cardInfo;
            }
            if ((i & 2) != 0) {
                str = styleAndCardCTA.textColorHex;
            }
            if ((i & 4) != 0) {
                str2 = styleAndCardCTA.borderColorHex;
            }
            if ((i & 8) != 0) {
                map = styleAndCardCTA.analytics;
            }
            return styleAndCardCTA.copy(cardCTA, str, str2, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CardCTA getCardInfo() {
            return this.cardInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTextColorHex() {
            return this.textColorHex;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBorderColorHex() {
            return this.borderColorHex;
        }

        @Nullable
        public final Map<String, String> component4() {
            return this.analytics;
        }

        @NotNull
        public final StyleAndCardCTA copy(@NotNull CardCTA cardInfo, @Nullable String textColorHex, @Nullable String borderColorHex, @Nullable Map<String, String> analytics) {
            Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
            return new StyleAndCardCTA(cardInfo, textColorHex, borderColorHex, analytics);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StyleAndCardCTA)) {
                return false;
            }
            StyleAndCardCTA styleAndCardCTA = (StyleAndCardCTA) other;
            return Intrinsics.areEqual(this.cardInfo, styleAndCardCTA.cardInfo) && Intrinsics.areEqual(this.textColorHex, styleAndCardCTA.textColorHex) && Intrinsics.areEqual(this.borderColorHex, styleAndCardCTA.borderColorHex) && Intrinsics.areEqual(this.analytics, styleAndCardCTA.analytics);
        }

        @Nullable
        public final Map<String, String> getAnalytics() {
            return this.analytics;
        }

        @Nullable
        public final String getBorderColorHex() {
            return this.borderColorHex;
        }

        @NotNull
        public final CardCTA getCardInfo() {
            return this.cardInfo;
        }

        @Nullable
        public final String getTextColorHex() {
            return this.textColorHex;
        }

        public int hashCode() {
            int iHashCode = this.cardInfo.hashCode() * 31;
            String str = this.textColorHex;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.borderColorHex;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Map<String, String> map = this.analytics;
            return iHashCode3 + (map != null ? map.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StyleAndCardCTA(cardInfo=" + this.cardInfo + ", textColorHex=" + this.textColorHex + ", borderColorHex=" + this.borderColorHex + ", analytics=" + this.analytics + ")";
        }

        public /* synthetic */ StyleAndCardCTA(CardCTA cardCTA, String str, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(cardCTA, str, str2, (i & 8) != 0 ? null : map);
        }
    }

    public /* synthetic */ RecommenderGenieOfferCardDataModelImpl(Context context, DashboardModuleData dashboardModuleData, String str, BannerCopy bannerCopy, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : dashboardModuleData, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : bannerCopy, str2);
    }
}
