package com.disney.wdpro.ma.orion.ui.experiences.analytics;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainBannerNotPurchasedDisplayState;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLanePremierBannerDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusBannerDisplayDomainV2;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionClosedFacility;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExpeditedAccess;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueDisplayType;
import com.disney.wdpro.ma.orion.ui.common.analytics.AnalyticsViewType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardGeniePlusBanner;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionBannerUnavailableContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionClosedExperienceFacilityPressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceAnalyticsScreenLoadContextMapBanner;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceBannerServiceFailureReloadContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceEAPurchasePressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceEditPreferencesPressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceFacilityPressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceGenieBannerContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceGenieTileCtaPressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceNoExperiencesContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceParkSelectedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperiencePremierBannerContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperiencePullToRefreshContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceServiceFailureContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceServiceFailureReloadContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceStandByViewDetailsPressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceTabClickedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceUnPurchasedBannerContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceVQJoinPressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionTopPicksUnavailableContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardSmartBannerView;
import com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.maps.OrionDiningTabClickedContextMap;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.analytics.OrionGeniePlusBannerClickedContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.chrono.ChronoLocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BI\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010(\u001a\u00020'*\u00020&2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\"2\u0006\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\"H\u0002¢\u0006\u0004\b,\u0010-JE\u00104\u001a\u0004\u0018\u00010\"2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u00010\"2\u0018\u00103\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\"02H\u0002¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u0002062\u0006\u0010\u0006\u001a\u00020'¢\u0006\u0004\b7\u00108Jù\u0001\u0010Z\u001a\u0002062\u0006\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u00020.2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\"2\u0006\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020\"2\u0006\u0010B\u001a\u00020\"2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\"2\u0006\u0010H\u001a\u00020\"2\u0006\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\"2\u0006\u0010K\u001a\u00020\"2\u0006\u0010L\u001a\u00020\"2\u0006\u0010M\u001a\u00020\"2\u0006\u0010N\u001a\u00020\"2\u0006\u0010O\u001a\u00020.2\u0006\u0010P\u001a\u00020\"2\u0006\u0010Q\u001a\u00020\"2\u0006\u0010R\u001a\u00020\"2\u0006\u0010S\u001a\u00020\"2\u0006\u0010T\u001a\u00020\"2\u0006\u0010U\u001a\u00020.2\u0006\u0010V\u001a\u00020.2\u0006\u0010W\u001a\u00020.2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0X¢\u0006\u0004\bZ\u0010[J\u0091\u0001\u0010k\u001a\u0002062\u0006\u0010]\u001a\u00020\\2\u0006\u0010_\u001a\u00020^2\u0006\u0010`\u001a\u00020\"2\u0006\u00109\u001a\u00020\"2\u0006\u0010>\u001a\u00020=2\b\u0010a\u001a\u0004\u0018\u00010\"2\b\u0010b\u001a\u0004\u0018\u00010&2\u0006\u0010c\u001a\u00020\"2\u0006\u0010D\u001a\u00020C2\u0006\u0010d\u001a\u00020.2\u0006\u0010e\u001a\u00020C2\u0006\u0010f\u001a\u00020C2\u0006\u0010g\u001a\u00020\"2\u0006\u0010h\u001a\u00020\"2\u0006\u0010i\u001a\u00020\"2\u0006\u0010j\u001a\u00020\"¢\u0006\u0004\bk\u0010lJ\u0091\u0001\u0010p\u001a\u0002062\u0006\u0010_\u001a\u00020^2\u0006\u0010`\u001a\u00020\"2\u0006\u00109\u001a\u00020\"2\u0006\u0010D\u001a\u00020C2\u0006\u0010m\u001a\u00020.2\u0006\u0010n\u001a\u00020.2\u0006\u0010>\u001a\u00020=2\b\u0010b\u001a\u0004\u0018\u00010&2\b\u0010a\u001a\u0004\u0018\u00010\"2\u0006\u0010c\u001a\u00020\"2\u0006\u0010o\u001a\u00020\u001a2\u0006\u0010e\u001a\u00020C2\u0006\u0010f\u001a\u00020C2\u0006\u0010g\u001a\u00020\"2\u0006\u0010h\u001a\u00020\"2\u0006\u0010i\u001a\u00020\"¢\u0006\u0004\bp\u0010qJ}\u0010t\u001a\u0002062\u0006\u0010_\u001a\u00020^2\u0006\u0010r\u001a\u00020\"2\u0006\u0010`\u001a\u00020\"2\u0006\u00109\u001a\u00020\"2\u0006\u0010b\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010D\u001a\u00020C2\u0006\u0010s\u001a\u00020\"2\u0006\u0010e\u001a\u00020C2\u0006\u0010f\u001a\u00020C2\u0006\u0010g\u001a\u00020\"2\u0006\u0010h\u001a\u00020\"2\u0006\u0010i\u001a\u00020\"2\u0006\u0010j\u001a\u00020\"¢\u0006\u0004\bt\u0010uJ\r\u0010v\u001a\u000206¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u000206¢\u0006\u0004\bx\u0010wJ\u0015\u0010y\u001a\u0002062\u0006\u00109\u001a\u00020\"¢\u0006\u0004\by\u0010zJE\u0010~\u001a\u0002062\u0006\u0010>\u001a\u00020=2\u0006\u0010{\u001a\u00020\"2\u0006\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u00020.2\u0006\u0010?\u001a\u00020\"2\u0006\u0010|\u001a\u00020\"2\u0006\u0010}\u001a\u00020\"¢\u0006\u0004\b~\u0010\u007fJ\u000f\u0010\u0080\u0001\u001a\u000206¢\u0006\u0005\b\u0080\u0001\u0010wJ\u008d\u0001\u0010\u0084\u0001\u001a\u0002062\u0006\u0010_\u001a\u00020^2\u0006\u0010`\u001a\u00020\"2\u0006\u00109\u001a\u00020\"2\u0006\u0010>\u001a\u00020=2\b\u0010b\u001a\u0004\u0018\u00010'2\u0007\u0010\u0081\u0001\u001a\u00020.2\u0006\u0010\u001f\u001a\u00020\u001e2\u0007\u0010\u0082\u0001\u001a\u00020C2\u0006\u0010e\u001a\u00020C2\u0006\u0010f\u001a\u00020C2\u0006\u0010g\u001a\u00020\"2\u0006\u0010h\u001a\u00020\"2\u0006\u0010i\u001a\u00020\"2\u0007\u0010\u0083\u0001\u001a\u00020.2\u0006\u0010N\u001a\u00020\"¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001Jr\u0010\u0088\u0001\u001a\u0002062\u0006\u00109\u001a\u00020\"2\u0006\u0010>\u001a\u00020=2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\"2\u0006\u0010H\u001a\u00020\"2\u0006\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\"2\u0006\u0010K\u001a\u00020\"2\u0006\u0010L\u001a\u00020\"2\u0006\u0010M\u001a\u00020\"2\u0006\u0010N\u001a\u00020\"2\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001JX\u0010\u008a\u0001\u001a\u0002062\u0006\u00109\u001a\u00020\"2\u0006\u0010>\u001a\u00020=2\u0006\u0010H\u001a\u00020\"2\u0006\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\"2\u0006\u0010K\u001a\u00020\"2\u0006\u0010L\u001a\u00020\"2\u0006\u0010M\u001a\u00020\"2\u0006\u0010N\u001a\u00020\"¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001JS\u0010\u008e\u0001\u001a\u0002062\b\u0010\u008d\u0001\u001a\u00030\u008c\u00012\u0006\u0010m\u001a\u00020.2\u0007\u0010\u0081\u0001\u001a\u00020.2\u0006\u0010e\u001a\u00020C2\u0006\u0010g\u001a\u00020\"2\u0006\u0010D\u001a\u00020C2\u0006\u0010_\u001a\u00020^2\u0006\u0010j\u001a\u00020\"¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001a\u0010\u0091\u0001\u001a\u0002062\b\u0010\u008d\u0001\u001a\u00030\u0090\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u000f\u0010\u0093\u0001\u001a\u000206¢\u0006\u0005\b\u0093\u0001\u0010wJ\u000f\u0010\u0094\u0001\u001a\u000206¢\u0006\u0005\b\u0094\u0001\u0010wJG\u0010\u0098\u0001\u001a\u0002062\u0006\u0010?\u001a\u00020\"2\u0007\u0010\u0095\u0001\u001a\u00020\"2\u0007\u0010\u0096\u0001\u001a\u00020\"2\u0006\u0010|\u001a\u00020\"2\u0006\u0010}\u001a\u00020\"2\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010\"¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0017\u0010\u009a\u0001\u001a\u0002062\u0006\u0010|\u001a\u00020\"¢\u0006\u0005\b\u009a\u0001\u0010zJ\u0017\u0010\u009b\u0001\u001a\u0002062\u0006\u0010|\u001a\u00020\"¢\u0006\u0005\b\u009b\u0001\u0010zJ)\u0010\u009c\u0001\u001a\u0002062\u0006\u00109\u001a\u00020\"2\u0006\u0010>\u001a\u00020=2\u0007\u0010\u0095\u0001\u001a\u00020\"¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0018\u0010\u009e\u0001\u001a\u0002062\u0007\u0010\u0095\u0001\u001a\u00020\"¢\u0006\u0005\b\u009e\u0001\u0010zJ\u0018\u0010\u009f\u0001\u001a\u0002062\u0006\u0010O\u001a\u00020.¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J8\u0010¡\u0001\u001a\u0002062\u0006\u0010<\u001a\u00020;2\u0006\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020\"2\u0006\u0010B\u001a\u00020\"2\u0006\u0010D\u001a\u00020C¢\u0006\u0006\b¡\u0001\u0010¢\u0001J \u0010£\u0001\u001a\u0002062\u0006\u00109\u001a\u00020\"2\u0006\u0010R\u001a\u00020\"¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0018\u0010¦\u0001\u001a\u0002062\u0007\u0010¥\u0001\u001a\u00020\"¢\u0006\u0005\b¦\u0001\u0010zJ\u001e\u0010¨\u0001\u001a\u00020\"*\u00030\u008c\u00012\u0007\u0010§\u0001\u001a\u00020'¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001b\u0010«\u0001\u001a\u00030ª\u00012\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001c\u0010¯\u0001\u001a\u00020\"2\n\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u0001¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001c\u0010±\u0001\u001a\u00020\"2\n\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u0001¢\u0006\u0006\b±\u0001\u0010°\u0001J\u001c\u0010²\u0001\u001a\u00020\"2\n\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u0001¢\u0006\u0006\b²\u0001\u0010°\u0001J\u001c\u0010³\u0001\u001a\u00020\"2\n\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u0001¢\u0006\u0006\b³\u0001\u0010°\u0001J%\u0010·\u0001\u001a\u00020\"2\t\u0010´\u0001\u001a\u0004\u0018\u00010;2\b\u0010¶\u0001\u001a\u00030µ\u0001¢\u0006\u0006\b·\u0001\u0010¸\u0001J%\u0010¹\u0001\u001a\u00020\"2\t\u0010´\u0001\u001a\u0004\u0018\u00010;2\b\u0010¶\u0001\u001a\u00030µ\u0001¢\u0006\u0006\b¹\u0001\u0010¸\u0001J\u001b\u0010º\u0001\u001a\u00020.2\t\u0010´\u0001\u001a\u0004\u0018\u00010;¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001b\u0010¼\u0001\u001a\u00020.2\t\u0010´\u0001\u001a\u0004\u0018\u00010;¢\u0006\u0006\b¼\u0001\u0010»\u0001J\u0019\u0010U\u001a\u00020.2\t\u0010´\u0001\u001a\u0004\u0018\u00010;¢\u0006\u0005\bU\u0010»\u0001J\u001c\u0010¾\u0001\u001a\u00020\"2\n\u0010®\u0001\u001a\u0005\u0018\u00010½\u0001¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u001c\u0010Â\u0001\u001a\u00020\"2\n\u0010Á\u0001\u001a\u0005\u0018\u00010À\u0001¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J&\u0010Ä\u0001\u001a\u00020\"2\n\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u00012\b\u0010¶\u0001\u001a\u00030µ\u0001¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001c\u0010Æ\u0001\u001a\u00020\"2\n\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u0001¢\u0006\u0006\bÆ\u0001\u0010°\u0001R\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010Ç\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010È\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010É\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010Ê\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010Ë\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010Ì\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010Í\u0001R\u0019\u0010Î\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001¨\u0006Ð\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceSListHelper;", "orionExperienceSListHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "orionStandbyTypeResolver", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "maParkAppConfiguration", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceSListHelper;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;", "ea", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;", "getIndividualPurchaseViewType", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;)Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "vq", "getVirtualQueueViewType", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;)Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "flex", "getGeniePurchaseViewType", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;)Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;", "", "parkId", "getParkSelectedAction", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/time/LocalTime;", "Ljava/time/LocalDateTime;", "toLocalDateTimeToday", "(Ljava/time/LocalTime;Lcom/disney/wdpro/commons/x;)Ljava/time/LocalDateTime;", "string", "suffix", "removeSuffix", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "isBannerDisplayed", "isBothBannerPresent", "bannerTitle", "Lkotlin/Function2;", "getSLists", "getBannerSLists", "(ZZLjava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "", "setPageLoadTime", "(Ljava/time/LocalDateTime;)V", "parkName", "isOnboarded", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;", OrionDeepLinkConstants.PAM_EXPERIENCES, "Ljava/time/LocalDate;", "searchDate", "callingClassName", "preferredSection", "moreSection", "closedSection", "", "partySize", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardGeniePlusBanner;", "genieBannerState", "bannerDisplayPrice", OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BOOKING_SELECTION_DISPLAY_STATE, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BANNER_CTA_DISPLAY_STATE, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_PURCHASED_FOOTER_DISPLAY_STATE, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_NOT_PURCHASED_DISPLAY_STATE, "flexEligibilityWindowTime", "flexEligibilityWindowTimeStatus", "moduleTile", "isLightningLaneEnabled", "lightningLaneBannerDisplay", "premierPassBannerDisplay", "premierPassTitle", "multiPassPurchasedTitle", "multiPassNotPurchasedTitle", "isPremierBannerDisplayed", "isMultiPassPurchasedBundleBannerDisplayed", "isMultiPassNotPurchasedBundleBannerDisplayed", "", "brcSegmentsTitleMap", "trackStateTipBoardExperiencesScreenLoad", "(Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardGeniePlusBanner;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/util/Map;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "sb", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "attractionName", "waitTime", "searchTime", "discoverySource", "isNextShow", MooPath.PATH_PLACE_ORDER, "suborder", "section", "productString", "events", "moduleTitle", "trackStateStandByViewDetailsPressed", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;IZIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isAvailable", "isPreSelectParty", "virtualQueue", "trackActionVQJoinPressed", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;IZZLjava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "productId", "price", "trackActionEAPurchasePressed", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackStateEditPreferencesPressed", "()V", "trackStateChangeParkPressed", "trackStateParkSelected", "(Ljava/lang/String;)V", "searchResults", "pageVariant", "state", "trackStateNoExperienceScreenLoad", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionPullToRefresh", "isBooked", "guestsSize", "isReturnTimeDisplayed", "trackActionGenieTileCtaClicked", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalDateTime;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$ContainerState;", "bannerContainerState", "trackActionGeniePlusPurchaseBannerClick", "(Ljava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardGeniePlusBanner;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$ContainerState;)V", "trackActionGeniePlusBannerClick", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "experience", "trackActionExperienceClicked", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;ZZILjava/lang/String;ILcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionClosedFacility;", "trackActionClosedExperienceClicked", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionClosedFacility;)V", "trackActionExperiencesTabClick", "trackActionDiningTabClick", "alertMessage", "alertTitle", "location", "trackStateAvailabilityServiceError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionAvailabilityServiceErrorReload", "trackActionBannerServiceErrorReload", "trackActionTopPicksUnavailable", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;)V", "trackActionBannerUnavailable", "trackLightningLaneToggleAction", "(Z)V", "trackActionUnPurchasedBundleBannerClick", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "trackActionPremierBundleBannerClick", "(Ljava/lang/String;Ljava/lang/String;)V", "passTitle", "trackActionBundleBannerClick", "current", "getSearchWindow", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;Ljava/time/LocalDateTime;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getSearchDataForExperience", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;)Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;", "bannerDisplay", "getBannerNotPurchasedDisplayState", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;)Ljava/lang/String;", "getPurchasedBannerDisplayState", "getPurchasedCTADisplayState", "getPurchasedFooterDisplayState", "orionExperiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "content", "geMultiPassNotPurchasedBannerTitle", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;)Ljava/lang/String;", "geMultiPassPurchasedBannerTitle", "isNotPurchasedBundleBannerDisplayed", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;)Z", "isPurchasedBundleBannerDisplayed", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;", "getLightningLaneBannerDisplayState", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePremierBannerDisplay;", "premierBannerDisplay", "getLightningLanePremierBannerDisplay", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePremierBannerDisplay;)Ljava/lang/String;", "getModuleTile", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;)Ljava/lang/String;", "getStaticBannerPrice", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceSListHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "pageLoadTime", "Ljava/time/LocalDateTime;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExperienceAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1132:1\n1563#2:1133\n1634#2,3:1134\n1563#2:1137\n1634#2,3:1138\n774#2:1141\n865#2,2:1142\n1563#2:1144\n1634#2,3:1145\n1#3:1148\n536#4:1149\n521#4,6:1150\n126#5:1156\n153#5,3:1157\n*S KotlinDebug\n*F\n+ 1 OrionExperienceAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper\n*L\n159#1:1133\n159#1:1134,3\n170#1:1137\n170#1:1138,3\n182#1:1141\n182#1:1142,2\n199#1:1144\n199#1:1145,3\n1107#1:1149\n1107#1:1150,6\n1109#1:1156\n1109#1:1157,3\n*E\n"})
public final class OrionExperienceAnalyticsHelper extends OrionCommonAnalytics implements MAAnalyticsDurationExtensions {
    public static final int $stable = 8;

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;

    @NotNull
    private final MAParkAppConfiguration maParkAppConfiguration;

    @NotNull
    private final OrionExperienceSListHelper orionExperienceSListHelper;

    @NotNull
    private final OrionStandbyTypeResolver orionStandbyTypeResolver;

    @NotNull
    private LocalDateTime pageLoadTime;

    @NotNull
    private final OrionExperienceProductStringHelper productStringHelper;

    @NotNull
    private final x time;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OrionTipBoardGeniePlusBanner.values().length];
            try {
                iArr[OrionTipBoardGeniePlusBanner.SMARTER_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionTipBoardGeniePlusBanner.STATIC_BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OrionTipBoardSmartBannerView.ContainerState.values().length];
            try {
                iArr2[OrionTipBoardSmartBannerView.ContainerState.Opened.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionExperienceAnalyticsHelper(@NotNull OrionExperienceProductStringHelper orionExperienceProductStringHelper, @NotNull x xVar, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull OrionExperienceSListHelper orionExperienceSListHelper, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull OrionStandbyTypeResolver orionStandbyTypeResolver, @NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        super(kVar);
        Intrinsics.checkNotNullParameter(orionExperienceProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(orionExperienceSListHelper, "orionExperienceSListHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionStandbyTypeResolver, "orionStandbyTypeResolver");
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "globalCtaAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        this.productStringHelper = orionExperienceProductStringHelper;
        this.time = xVar;
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.orionExperienceSListHelper = orionExperienceSListHelper;
        this.orionStandbyTypeResolver = orionStandbyTypeResolver;
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
        this.maParkAppConfiguration = mAParkAppConfiguration;
        this.pageLoadTime = TimeExtensionsKt.toLocalDateTime(xVar);
    }

    private final String getBannerSLists(boolean isBannerDisplayed, boolean isBothBannerPresent, String bannerTitle, Function2<? super String, ? super Boolean, String> getSLists) {
        if (!isBannerDisplayed) {
            return null;
        }
        if (bannerTitle == null) {
            bannerTitle = "";
        }
        String str = (String) getSLists.invoke(bannerTitle, Boolean.valueOf(isBothBannerPresent));
        if (str.length() == 0) {
            return null;
        }
        return str;
    }

    private final AnalyticsViewType getGeniePurchaseViewType(OrionFlex flex) {
        if (flex != null ? Intrinsics.areEqual(flex.getPreexistingPlan(), Boolean.TRUE) : false) {
            return AnalyticsViewType.FLEX;
        }
        return flex != null ? Intrinsics.areEqual(flex.getAvailable(), Boolean.TRUE) : false ? AnalyticsViewType.AVAILABLE : AnalyticsViewType.UNAVAILABLE;
    }

    private final AnalyticsViewType getIndividualPurchaseViewType(OrionExpeditedAccess ea) {
        if (ea == null || !ea.getPreExistingPlan()) {
            return (ea == null || !ea.isAvailable()) ? AnalyticsViewType.UNAVAILABLE : AnalyticsViewType.AVAILABLE;
        }
        return AnalyticsViewType.EA;
    }

    private final String getParkSelectedAction(String parkId) {
        switch (parkId) {
            case "80007823":
                return "SelectPark_AnimalKingdom";
            case "80007838":
                return "SelectPark_Epcot";
            case "80007944":
                return "SelectPark_MagicKingdom";
            case "80007998":
                return "SelectPark_HollywoodStudios";
            case "330339":
                return "SelectPark_Disneyland";
            case "336894":
                return "SelectPark_CaliforniaAdventure";
            default:
                return OrionExperienceAnalyticsConstants.VALUE_PAGE_VARIANT_UNKNOWN;
        }
    }

    private final AnalyticsViewType getVirtualQueueViewType(OrionVirtualQueue vq) {
        if (vq == null || !vq.getPreExistingPlan()) {
            return (vq == null || !vq.isAvailable()) ? AnalyticsViewType.UNAVAILABLE : AnalyticsViewType.AVAILABLE;
        }
        return AnalyticsViewType.VIRTUAL_QUEUE;
    }

    private final String removeSuffix(String string, String suffix) {
        return (string.length() <= 0 || !StringsKt.contains$default(string, suffix, false, 2, (Object) null)) ? string : (String) new Regex(suffix).split(string, 2).get(0);
    }

    private final LocalDateTime toLocalDateTimeToday(LocalTime localTime, x xVar) {
        LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(xVar), localTime);
        Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
        return localDateTimeOf;
    }

    public static /* synthetic */ void trackStateAvailabilityServiceError$default(OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 32) != 0) {
            str6 = null;
        }
        orionExperienceAnalyticsHelper.trackStateAvailabilityServiceError(str, str2, str3, str4, str5, str6);
    }

    @NotNull
    public final String geMultiPassNotPurchasedBannerTitle(@Nullable OrionExperiences orionExperiences, @NotNull OrionTipBoardScreenContent content) {
        TextWithAccessibility title;
        String text;
        LightningLaneBundleBannerDisplay bundleBannerDisplay;
        Intrinsics.checkNotNullParameter(content, "content");
        if (isNotPurchasedBundleBannerDisplayed(orionExperiences)) {
            LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState bannerDisplayState = (orionExperiences == null || (bundleBannerDisplay = orionExperiences.getBundleBannerDisplay()) == null) ? null : bundleBannerDisplay.getBannerDisplayState();
            Intrinsics.checkNotNull(bannerDisplayState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.NotPurchasedBundleBannerDisplay");
            DomainBannerNotPurchasedDisplayState bannerNotPurchasedDisplayState = ((LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.NotPurchasedBundleBannerDisplay) bannerDisplayState).getBannerNotPurchasedDisplayState();
            OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerData = (OrionTipBoardScreenContent.TipBoardBundleBannerData) content.getTipBoardBundleBannerContent().getMultiPass().getBanner().getTipBoardNotPurchasedBundleBannerStates().get(bannerNotPurchasedDisplayState != null ? bannerNotPurchasedDisplayState.name() : null);
            if (tipBoardBundleBannerData != null && (title = tipBoardBundleBannerData.getTitle()) != null && (text = title.getText()) != null) {
                return text;
            }
        }
        return "";
    }

    @NotNull
    public final String geMultiPassPurchasedBannerTitle(@Nullable OrionExperiences orionExperiences, @NotNull OrionTipBoardScreenContent content) {
        TextWithAccessibility title;
        String text;
        LightningLaneBundleBannerDisplay bundleBannerDisplay;
        Intrinsics.checkNotNullParameter(content, "content");
        if (isPurchasedBundleBannerDisplayed(orionExperiences)) {
            LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState bannerDisplayState = (orionExperiences == null || (bundleBannerDisplay = orionExperiences.getBundleBannerDisplay()) == null) ? null : bundleBannerDisplay.getBannerDisplayState();
            Intrinsics.checkNotNull(bannerDisplayState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay");
            LightningLanePurchasedBannerDisplay bannerPurchasedDisplayState = ((LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay) bannerDisplayState).getBannerPurchasedDisplayState();
            LightningLanePurchasedBannerDisplay.DomainBannerPurchasedDisplayState bannerPurchasedDisplayState2 = bannerPurchasedDisplayState != null ? bannerPurchasedDisplayState.getBannerPurchasedDisplayState() : null;
            OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerData = (OrionTipBoardScreenContent.TipBoardBundleBannerData) content.getTipBoardBundleBannerContent().getMultiPass().getBanner().getTipBoardPurchasedBundleBannerStates().get(bannerPurchasedDisplayState2 != null ? bannerPurchasedDisplayState2.name() : null);
            if (tipBoardBundleBannerData != null && (title = tipBoardBundleBannerData.getTitle()) != null && (text = title.getText()) != null) {
                return text;
            }
        }
        return "";
    }

    @NotNull
    public final String getBannerNotPurchasedDisplayState(@Nullable GeniePlusBannerDisplayDomainV2 bannerDisplay) {
        if (!((bannerDisplay != null ? bannerDisplay.getGeniePlusBannerState() : null) instanceof GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusNotPurchasedBannerDisplay)) {
            return "";
        }
        GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusNotPurchasedBannerDisplay geniePlusBannerState = bannerDisplay.getGeniePlusBannerState();
        Intrinsics.checkNotNull(geniePlusBannerState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusNotPurchasedBannerDisplay");
        return geniePlusBannerState.getBannerNotPurchasedDisplayState();
    }

    @NotNull
    public final String getLightningLaneBannerDisplayState(@Nullable LightningLaneBundleBannerDisplay bannerDisplay) {
        DomainBannerNotPurchasedDisplayState bannerNotPurchasedDisplayState;
        String strName;
        LightningLanePurchasedBannerDisplay.DomainBannerPurchasedDisplayState bannerPurchasedDisplayState;
        String strName2;
        LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState bannerDisplayState = bannerDisplay != null ? bannerDisplay.getBannerDisplayState() : null;
        if (!(bannerDisplayState instanceof LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay)) {
            return (!(bannerDisplayState instanceof LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.NotPurchasedBundleBannerDisplay) || (bannerNotPurchasedDisplayState = ((LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.NotPurchasedBundleBannerDisplay) bannerDisplayState).getBannerNotPurchasedDisplayState()) == null || (strName = bannerNotPurchasedDisplayState.name()) == null) ? "" : strName;
        }
        LightningLanePurchasedBannerDisplay bannerPurchasedDisplayState2 = ((LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay) bannerDisplayState).getBannerPurchasedDisplayState();
        return (bannerPurchasedDisplayState2 == null || (bannerPurchasedDisplayState = bannerPurchasedDisplayState2.getBannerPurchasedDisplayState()) == null || (strName2 = bannerPurchasedDisplayState.name()) == null) ? "" : strName2;
    }

    @NotNull
    public final String getLightningLanePremierBannerDisplay(@Nullable DomainLightningLanePremierBannerDisplay premierBannerDisplay) {
        return (premierBannerDisplay == null || premierBannerDisplay.getPurchasedBanner() == null) ? "" : "Booked";
    }

    @NotNull
    public final String getModuleTile(@Nullable GeniePlusBannerDisplayDomainV2 bannerDisplay, @NotNull OrionTipBoardScreenContent content) {
        TextWithAccessibility text;
        String text2;
        Intrinsics.checkNotNullParameter(content, "content");
        String str = "";
        if ((bannerDisplay != null ? bannerDisplay.getGeniePlusBannerState() : null) instanceof GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay) {
            GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay geniePlusBannerState = bannerDisplay.getGeniePlusBannerState();
            Intrinsics.checkNotNull(geniePlusBannerState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay");
            String bannerBookingSelectionDisplayState = geniePlusBannerState.getBannerBookingSelectionDisplayState();
            if (bannerBookingSelectionDisplayState.length() > 0) {
                Map bannerBookingSelectionDisplayState2 = content.getTipBoardBannerV2Content().getTipBoardGeniePlusPurchasedBannerStates().getBannerBookingSelectionDisplayState();
                OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2 tipBoardBannerContentV2 = bannerBookingSelectionDisplayState2 != null ? (OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2) bannerBookingSelectionDisplayState2.get(bannerBookingSelectionDisplayState) : null;
                if (tipBoardBannerContentV2 != null && (text = tipBoardBannerContentV2.getText()) != null && (text2 = text.getText()) != null) {
                    str = text2;
                }
                return removeSuffix(str, "\n");
            }
        }
        return "";
    }

    @NotNull
    public final String getPurchasedBannerDisplayState(@Nullable GeniePlusBannerDisplayDomainV2 bannerDisplay) {
        if (!((bannerDisplay != null ? bannerDisplay.getGeniePlusBannerState() : null) instanceof GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay)) {
            return "";
        }
        GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay geniePlusBannerState = bannerDisplay.getGeniePlusBannerState();
        Intrinsics.checkNotNull(geniePlusBannerState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay");
        return geniePlusBannerState.getBannerBookingSelectionDisplayState();
    }

    @NotNull
    public final String getPurchasedCTADisplayState(@Nullable GeniePlusBannerDisplayDomainV2 bannerDisplay) {
        if (!((bannerDisplay != null ? bannerDisplay.getGeniePlusBannerState() : null) instanceof GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay)) {
            return "";
        }
        GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay geniePlusBannerState = bannerDisplay.getGeniePlusBannerState();
        Intrinsics.checkNotNull(geniePlusBannerState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay");
        return geniePlusBannerState.getBannerCTADisplayState();
    }

    @NotNull
    public final String getPurchasedFooterDisplayState(@Nullable GeniePlusBannerDisplayDomainV2 bannerDisplay) {
        if (!((bannerDisplay != null ? bannerDisplay.getGeniePlusBannerState() : null) instanceof GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay)) {
            return "";
        }
        GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay geniePlusBannerState = bannerDisplay.getGeniePlusBannerState();
        Intrinsics.checkNotNull(geniePlusBannerState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay");
        return geniePlusBannerState.getPurchasedFooterDisplayState();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    @NotNull
    public final MAAnalyticsSearchData getSearchDataForExperience(@NotNull OrionExperience experience) {
        OrionFlex flexProduct;
        LocalTime nextAvailableTime;
        OrionVirtualQueue virtualQueue;
        LocalTime availableTime;
        OrionExpeditedAccess expeditedAccess;
        LocalTime availableTime2;
        Intrinsics.checkNotNullParameter(experience, "experience");
        MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory = new MAAnalyticsSearchDataFactory(this.time);
        LocalDateTime localDateTimeNow = null;
        if (experience.getStandbyWait() != null) {
            OrionStandbyWait standbyWait = experience.getStandbyWait();
            if ((standbyWait != null ? standbyWait.getNextShowTime() : null) != null) {
                LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
                OrionStandbyWait standbyWait2 = experience.getStandbyWait();
                localDateTimeNow = LocalDateTime.of(localDate, standbyWait2 != null ? standbyWait2.getNextShowTime() : null);
            } else if (experience.getExpeditedAccess() != null) {
                expeditedAccess = experience.getExpeditedAccess();
                if (expeditedAccess != null) {
                    localDateTimeNow = LocalDateTime.now();
                } else {
                    localDateTimeNow = LocalDateTime.now();
                }
            } else if (experience.getVirtualQueue() != null) {
                virtualQueue = experience.getVirtualQueue();
                if (virtualQueue != null) {
                    localDateTimeNow = LocalDateTime.now();
                } else {
                    localDateTimeNow = LocalDateTime.now();
                }
            } else if (experience.getFlexProduct() != null) {
                localDateTimeNow = LocalDateTime.now();
            }
        } else if (experience.getExpeditedAccess() != null) {
            expeditedAccess = experience.getExpeditedAccess();
            if (expeditedAccess != null || (availableTime2 = expeditedAccess.getAvailableTime()) == null || (localDateTimeNow = toLocalDateTimeToday(availableTime2, this.time)) == null) {
                localDateTimeNow = LocalDateTime.now();
            }
        } else if (experience.getVirtualQueue() != null) {
            virtualQueue = experience.getVirtualQueue();
            if (virtualQueue != null || (availableTime = virtualQueue.getAvailableTime()) == null || (localDateTimeNow = toLocalDateTimeToday(availableTime, this.time)) == null) {
                localDateTimeNow = LocalDateTime.now();
            }
        } else if (experience.getFlexProduct() != null && ((flexProduct = experience.getFlexProduct()) == null || (nextAvailableTime = flexProduct.getNextAvailableTime()) == null || (localDateTimeNow = toLocalDateTimeToday(nextAvailableTime, this.time)) == null)) {
            localDateTimeNow = LocalDateTime.now();
        }
        return MAAnalyticsSearchDataFactory.create$default(mAAnalyticsSearchDataFactory, localDateTimeNow, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    @NotNull
    public final String getSearchWindow(@NotNull OrionExperience orionExperience, @NotNull LocalDateTime localDateTime) {
        LocalTime localTime;
        String waitTime;
        Intrinsics.checkNotNullParameter(orionExperience, "<this>");
        Intrinsics.checkNotNullParameter(localDateTime, "current");
        if (orionExperience.getStandbyWait() != null) {
            OrionStandbyWait standbyWait = orionExperience.getStandbyWait();
            if (standbyWait == null || (localTime = standbyWait.getNextShowTime()) == null) {
                LocalTime localTime2 = localDateTime.toLocalTime();
                OrionStandbyWait standbyWait2 = orionExperience.getStandbyWait();
                localTime = localTime2.plusMinutes((standbyWait2 == null || (waitTime = standbyWait2.getWaitTime()) == null) ? 0L : Long.parseLong(waitTime));
            }
        } else {
            OrionVirtualQueue virtualQueue = orionExperience.getVirtualQueue();
            if ((virtualQueue != null ? virtualQueue.getAvailableTime() : null) != null) {
                OrionVirtualQueue virtualQueue2 = orionExperience.getVirtualQueue();
                if (virtualQueue2 != null) {
                    localTime = virtualQueue2.getAvailableTime();
                } else {
                    localTime = null;
                }
            } else {
                OrionFlex flexProduct = orionExperience.getFlexProduct();
                if ((flexProduct != null ? flexProduct.getNextAvailableTime() : null) != null) {
                    OrionFlex flexProduct2 = orionExperience.getFlexProduct();
                    if (flexProduct2 != null) {
                        localTime = flexProduct2.getNextAvailableTime();
                    } else {
                        localTime = null;
                    }
                } else {
                    OrionExpeditedAccess expeditedAccess = orionExperience.getExpeditedAccess();
                    if ((expeditedAccess != null ? expeditedAccess.getAvailableTime() : null) != null) {
                        OrionExpeditedAccess expeditedAccess2 = orionExperience.getExpeditedAccess();
                        if (expeditedAccess2 != null) {
                            localTime = expeditedAccess2.getAvailableTime();
                        } else {
                            localTime = null;
                        }
                    } else {
                        localTime = localDateTime.toLocalTime();
                    }
                }
            }
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(localDateTime.toLocalDate(), localTime);
        if (localDateTime.compareTo((ChronoLocalDateTime<?>) localDateTimeOf) >= 0) {
            return "0";
        }
        Duration durationBetween = Duration.between(localDateTime.withSecond(0), localDateTimeOf);
        Intrinsics.checkNotNullExpressionValue(durationBetween, "between(...)");
        return String.valueOf(toAtLeastOneMinute(durationBetween));
    }

    @NotNull
    public final String getStaticBannerPrice(@Nullable GeniePlusBannerDisplayDomainV2 bannerDisplay) {
        Map tipBoardDynamicValue;
        String value = "";
        if (bannerDisplay != null && (tipBoardDynamicValue = bannerDisplay.getTipBoardDynamicValue()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : tipBoardDynamicValue.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), "PRICE")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (entry2.getValue() instanceof ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.Data) {
                    Object value2 = entry2.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.Data");
                    value = ((ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.Data) value2).getValue();
                }
                arrayList.add(Unit.INSTANCE);
            }
        }
        return value;
    }

    public final boolean isNotPurchasedBundleBannerDisplayed(@Nullable OrionExperiences orionExperiences) {
        LightningLaneBundleBannerDisplay bundleBannerDisplay;
        return ((orionExperiences == null || (bundleBannerDisplay = orionExperiences.getBundleBannerDisplay()) == null) ? null : bundleBannerDisplay.getBannerDisplayState()) instanceof LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.NotPurchasedBundleBannerDisplay;
    }

    public final boolean isPremierBannerDisplayed(@Nullable OrionExperiences orionExperiences) {
        DomainLightningLanePremierBannerDisplay premierBannerDisplay;
        return ((orionExperiences == null || (premierBannerDisplay = orionExperiences.getPremierBannerDisplay()) == null) ? null : premierBannerDisplay.getPurchasedBanner()) != null;
    }

    public final boolean isPurchasedBundleBannerDisplayed(@Nullable OrionExperiences orionExperiences) {
        LightningLaneBundleBannerDisplay bundleBannerDisplay;
        return ((orionExperiences == null || (bundleBannerDisplay = orionExperiences.getBundleBannerDisplay()) == null) ? null : bundleBannerDisplay.getBannerDisplayState()) instanceof LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay;
    }

    public final void setPageLoadTime(@NotNull LocalDateTime time) {
        Intrinsics.checkNotNullParameter(time, "time");
        this.pageLoadTime = time;
    }

    public final void trackActionAvailabilityServiceErrorReload(@NotNull String pageVariant) {
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_AVAILABILITY_ERROR_RELOAD, new OrionExperienceServiceFailureReloadContextMap(pageVariant).build());
    }

    public final void trackActionBannerServiceErrorReload(@NotNull String pageVariant) {
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_AVAILABILITY_ERROR_RELOAD, new OrionExperienceBannerServiceFailureReloadContextMap(pageVariant).build());
    }

    public final void trackActionBannerUnavailable(@NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        getAnalyticsHelper().b(OrionCommonAnalyticsConstants.ACTION_TIP_BOARD_USER_ALERT, new OrionBannerUnavailableContextMap(OrionExperienceAnalyticsConstants.VALUE_NO_PREFERRED_EXPERIENCES, alertMessage).build());
    }

    public final void trackActionBundleBannerClick(@NotNull String passTitle) {
        Intrinsics.checkNotNullParameter(passTitle, "passTitle");
        getAnalyticsHelper().b(this.maParkAppConfiguration.isWDW() ? "wdw_experience_tipboard_experiences_banner_click" : "dlr_experience_tipboard_experiences_banner_click", new OrionExperienceGenieBannerContextMap(OrionGlobalCtaAnalyticsHelper.getGeniePlusBannerSLists$default(this.globalCtaAnalyticsHelper, true, null, passTitle, 2, null)).build());
    }

    public final void trackActionClosedExperienceClicked(@NotNull OrionClosedFacility experience) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        String name = experience.getName();
        String id = experience.getId();
        String reason = experience.getReason();
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        String lowerCase = reason.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.ACTION_PRODUCT_DETAILS, new OrionClosedExperienceFacilityPressedContextMap(name, id, lowerCase).build());
    }

    public final void trackActionDiningTabClick() {
        getAnalyticsHelper().b("Dining", new OrionDiningTabClickedContextMap().build());
    }

    public final void trackActionEAPurchasePressed(@NotNull OrionFacilityInfo facilityInfo, @NotNull String productId, @NotNull String attractionName, @NotNull String parkName, @NotNull LocalTime searchTime, @NotNull OrionExpeditedAccess ea, int partySize, @NotNull String price, int order, int suborder, @NotNull String section, @NotNull String productString, @NotNull String events, @NotNull String moduleTitle) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(ea, "ea");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        String durationInMinutesFrom = getDurationInMinutesFrom(LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime), this.pageLoadTime);
        getAnalyticsHelper().b(ea.getPreExistingPlan() ? OrionExperienceAnalyticsConstants.ACTION_EA_PURCHASE_ANOTHER : OrionExperienceAnalyticsConstants.ACTION_PURCHASE_EA, new OrionExperienceEAPurchasePressedContextMap(facilityInfo, productId, attractionName, parkName, TimeExtensionsKt.toLocalDate(this.time), TimeExtensionsKt.toLocalDate(this.time), searchTime, durationInMinutesFrom, getIndividualPurchaseViewType(ea).getValue(), partySize, price, this.orionExperienceSListHelper.getEAPurchasePressedSList(ea.getPreExistingPlan(), ea.getStatusInfo().getStatus(), facilityInfo, order, suborder, section, searchTime, durationInMinutesFrom, price, partySize, moduleTitle).toString(), productString, events).build());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    public final void trackActionExperienceClicked(@NotNull OrionExperience experience, boolean isAvailable, boolean isBooked, int order, @NotNull String section, int partySize, @NotNull OrionFacilityInfo facilityInfo, @NotNull String moduleTitle) throws NoWhenBranchMatchedException {
        String price;
        MAAnalyticsSList.Companion.Type type;
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        OrionExpeditedAccess expeditedAccess = experience.getExpeditedAccess();
        if (expeditedAccess == null || (price = expeditedAccess.getPrice()) == null) {
            price = "";
        }
        String str = price;
        String availableExperienceProductString = this.productStringHelper.getAvailableExperienceProductString(experience, facilityInfo, partySize);
        OrionStandbyWait standbyWait = experience.getStandbyWait();
        if (standbyWait != null) {
            OrionStandbyTypeResolver.OrionStandbyType standbyState = this.orionStandbyTypeResolver.getStandbyState(standbyWait);
            if (standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime) {
                type = MAAnalyticsSList.Companion.Type.ATTR;
            } else {
                if (!(standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.NextShow)) {
                    throw new NoWhenBranchMatchedException();
                }
                type = MAAnalyticsSList.Companion.Type.ENT;
            }
            if (type == null) {
                type = MAAnalyticsSList.Companion.Type.ATTR_ENT;
            }
        } else {
            type = MAAnalyticsSList.Companion.Type.ATTR_ENT;
        }
        MAAnalyticsSList.Companion.Type type2 = type;
        String name = experience.getName();
        boolean z = isAvailable && availableExperienceProductString.length() > 0;
        MAAnalyticsSearchData searchDataForExperience = getSearchDataForExperience(experience);
        OrionStandbyWait standbyWait2 = experience.getStandbyWait();
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.ACTION_PRODUCT_DETAILS, new OrionExperienceFacilityPressedContextMap(name, availableExperienceProductString, z, isBooked, order, section, searchDataForExperience, str, facilityInfo, type2, null, Integer.valueOf(partySize), standbyWait2 != null ? standbyWait2.getWaitTime() : null, moduleTitle, 1024, null).build());
    }

    public final void trackActionExperiencesTabClick() {
        getAnalyticsHelper().b("Experiences", new OrionExperienceTabClickedContextMap().build());
    }

    public final void trackActionGeniePlusBannerClick(@NotNull String parkName, @NotNull LocalDate searchDate, @NotNull String bannerBookingSelectionDisplayState, @NotNull String bannerCTADisplayState, @NotNull String purchasedFooterDisplayState, @NotNull String bannerNotPurchasedDisplayState, @NotNull String flexEligibilityWindowTime, @NotNull String flexEligibilityWindowTimeStatus, @NotNull String moduleTile) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(bannerBookingSelectionDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BOOKING_SELECTION_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(bannerCTADisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BANNER_CTA_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(purchasedFooterDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_PURCHASED_FOOTER_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(bannerNotPurchasedDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_NOT_PURCHASED_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(flexEligibilityWindowTime, "flexEligibilityWindowTime");
        Intrinsics.checkNotNullParameter(flexEligibilityWindowTimeStatus, "flexEligibilityWindowTimeStatus");
        Intrinsics.checkNotNullParameter(moduleTile, "moduleTile");
        String geniePlusBannerSLists$default = OrionGlobalCtaAnalyticsHelper.getGeniePlusBannerSLists$default(this.globalCtaAnalyticsHelper, true, null, moduleTile, 2, null);
        String geniePlusBannerProductString$default = OrionExperienceProductStringHelper.getGeniePlusBannerProductString$default(this.productStringHelper, false, null, 2, null);
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(this.maParkAppConfiguration.isWDW() ? "wdw_experience_tipboard_experiences_banner_click" : "dlr_experience_tipboard_experiences_banner_click", new OrionGeniePlusBannerClickedContextMap(parkName, str, geniePlusBannerSLists$default, geniePlusBannerProductString$default, "", OrionCommonAnalyticsConstants.VALUE_BANNER_EXPAND_PURCHASE, new OrionExperienceAnalyticsScreenLoadContextMapBanner(bannerBookingSelectionDisplayState, bannerCTADisplayState, purchasedFooterDisplayState, bannerNotPurchasedDisplayState, flexEligibilityWindowTime, flexEligibilityWindowTimeStatus, null, null, 192, null)).build());
    }

    public final void trackActionGeniePlusPurchaseBannerClick(@NotNull String parkName, @NotNull LocalDate searchDate, @NotNull OrionTipBoardGeniePlusBanner genieBannerState, @NotNull String bannerDisplayPrice, @NotNull String bannerBookingSelectionDisplayState, @NotNull String bannerCTADisplayState, @NotNull String purchasedFooterDisplayState, @NotNull String bannerNotPurchasedDisplayState, @NotNull String flexEligibilityWindowTime, @NotNull String flexEligibilityWindowTimeStatus, @NotNull String moduleTile, @NotNull OrionTipBoardSmartBannerView.ContainerState bannerContainerState) {
        String geniePlusBannerProductString$default;
        String string;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(genieBannerState, "genieBannerState");
        Intrinsics.checkNotNullParameter(bannerDisplayPrice, "bannerDisplayPrice");
        Intrinsics.checkNotNullParameter(bannerBookingSelectionDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BOOKING_SELECTION_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(bannerCTADisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BANNER_CTA_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(purchasedFooterDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_PURCHASED_FOOTER_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(bannerNotPurchasedDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_NOT_PURCHASED_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(flexEligibilityWindowTime, "flexEligibilityWindowTime");
        Intrinsics.checkNotNullParameter(flexEligibilityWindowTimeStatus, "flexEligibilityWindowTimeStatus");
        Intrinsics.checkNotNullParameter(moduleTile, "moduleTile");
        Intrinsics.checkNotNullParameter(bannerContainerState, "bannerContainerState");
        int i = WhenMappings.$EnumSwitchMapping$0[genieBannerState.ordinal()];
        String str3 = OrionExperienceAnalyticsConstants.ACTION_DISNEY_GENIE_PLUS_PURCHASE;
        String str4 = OrionCommonAnalyticsConstants.VALUE_BANNER_RESERVE;
        String geniePlusBannerSLists$default = "";
        if (i != 1) {
            if (i != 2) {
                str = "";
                geniePlusBannerProductString$default = str;
                str2 = geniePlusBannerProductString$default;
                str4 = str2;
            } else {
                geniePlusBannerSLists$default = OrionGlobalCtaAnalyticsHelper.getGeniePlusBannerSLists$default(this.globalCtaAnalyticsHelper, false, bannerDisplayPrice, null, 4, null);
                String geniePlusBannerProductString = this.productStringHelper.getGeniePlusBannerProductString(true, bannerDisplayPrice);
                string = this.productStringHelper.getBannerEventString(true, bannerDisplayPrice).toString();
                geniePlusBannerProductString$default = geniePlusBannerProductString;
            }
            String str5 = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            OrionExperienceAnalyticsScreenLoadContextMapBanner orionExperienceAnalyticsScreenLoadContextMapBanner = new OrionExperienceAnalyticsScreenLoadContextMapBanner(bannerBookingSelectionDisplayState, bannerCTADisplayState, purchasedFooterDisplayState, bannerNotPurchasedDisplayState, flexEligibilityWindowTime, flexEligibilityWindowTimeStatus, null, null, 192, null);
            String str6 = geniePlusBannerSLists$default;
            getAnalyticsHelper().b(str2, new OrionGeniePlusBannerClickedContextMap(parkName, str5, str6, geniePlusBannerProductString$default, str, str4, orionExperienceAnalyticsScreenLoadContextMapBanner).build());
        }
        String geniePlusBannerSLists$default2 = OrionGlobalCtaAnalyticsHelper.getGeniePlusBannerSLists$default(this.globalCtaAnalyticsHelper, true, null, moduleTile, 2, null);
        geniePlusBannerProductString$default = OrionExperienceProductStringHelper.getGeniePlusBannerProductString$default(this.productStringHelper, false, null, 2, null);
        if (WhenMappings.$EnumSwitchMapping$1[bannerContainerState.ordinal()] == 1) {
            str3 = OrionExperienceAnalyticsConstants.ACTION_EXPAND_BANNER_CLICK;
        }
        string = "";
        geniePlusBannerSLists$default = geniePlusBannerSLists$default2;
        str = string;
        str2 = str3;
        String str7 = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
        OrionExperienceAnalyticsScreenLoadContextMapBanner orionExperienceAnalyticsScreenLoadContextMapBanner2 = new OrionExperienceAnalyticsScreenLoadContextMapBanner(bannerBookingSelectionDisplayState, bannerCTADisplayState, purchasedFooterDisplayState, bannerNotPurchasedDisplayState, flexEligibilityWindowTime, flexEligibilityWindowTimeStatus, null, null, 192, null);
        String str8 = geniePlusBannerSLists$default;
        getAnalyticsHelper().b(str2, new OrionGeniePlusBannerClickedContextMap(parkName, str7, str8, geniePlusBannerProductString$default, str, str4, orionExperienceAnalyticsScreenLoadContextMapBanner2).build());
    }

    public final void trackActionGenieTileCtaClicked(@NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @NotNull String parkName, @NotNull LocalDate searchDate, @Nullable LocalDateTime searchTime, boolean isBooked, @NotNull OrionFlex flex, int guestsSize, int order, int suborder, @NotNull String section, @NotNull String productString, @NotNull String events, boolean isReturnTimeDisplayed, @NotNull String moduleTile) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(flex, "flex");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(moduleTile, "moduleTile");
        if (searchTime != null) {
            MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, searchTime, (LocalDateTime) null, searchDate, 2, (Object) null);
            OrionExperienceSListHelper orionExperienceSListHelper = this.orionExperienceSListHelper;
            LocalTime localTime = searchTime.toLocalTime();
            Intrinsics.checkNotNullExpressionValue(localTime, "toLocalTime(...)");
            getAnalyticsHelper().b(isBooked ? OrionExperienceAnalyticsConstants.ACTION_LL_MAKE_ANOTHER_SELECTION : OrionExperienceAnalyticsConstants.ACTION_LL_INCLUDED_WITH_GENIE, new OrionExperienceGenieTileCtaPressedContextMap(facilityInfo, attractionName, parkName, mAAnalyticsSearchDataCreate$default, getDurationInMinutesFrom(searchTime, this.pageLoadTime), isBooked, getGeniePurchaseViewType(flex).getValue(), guestsSize, orionExperienceSListHelper.getGenieTileCTAPressedSList(flex, order, suborder, section, localTime, getDurationInMinutesFrom(searchTime, this.pageLoadTime), facilityInfo, guestsSize, isReturnTimeDisplayed, moduleTile).toString(), productString, events, isReturnTimeDisplayed).build());
        }
    }

    public final void trackActionPremierBundleBannerClick(@NotNull String parkName, @NotNull String premierPassTitle) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(premierPassTitle, "premierPassTitle");
        getAnalyticsHelper().b(this.maParkAppConfiguration.isWDW() ? "wdw_experience_tipboard_experiences_banner_click" : "dlr_experience_tipboard_experiences_banner_click", new OrionExperiencePremierBannerContextMap(parkName, OrionGlobalCtaAnalyticsHelper.getPremierBannerSLists$default(this.globalCtaAnalyticsHelper, premierPassTitle, false, 2, null)).build());
    }

    public final void trackActionPullToRefresh() {
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.ACTION_PULL_TO_REFRESH, new OrionExperiencePullToRefreshContextMap().build());
    }

    public final void trackActionTopPicksUnavailable(@NotNull String parkName, @NotNull LocalDate searchDate, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(OrionCommonAnalyticsConstants.ACTION_TIP_BOARD_USER_ALERT, new OrionTopPicksUnavailableContextMap(parkName, str, OrionExperienceAnalyticsConstants.VALUE_NO_PREFERRED_EXPERIENCES, alertMessage).build());
    }

    public final void trackActionUnPurchasedBundleBannerClick(@NotNull OrionExperiences experiences, @NotNull String preferredSection, @NotNull String moreSection, @NotNull String closedSection, int partySize) {
        Intrinsics.checkNotNullParameter(experiences, OrionDeepLinkConstants.PAM_EXPERIENCES);
        Intrinsics.checkNotNullParameter(preferredSection, "preferredSection");
        Intrinsics.checkNotNullParameter(moreSection, "moreSection");
        Intrinsics.checkNotNullParameter(closedSection, "closedSection");
        getAnalyticsHelper().b(this.maParkAppConfiguration.isWDW() ? "wdw_experience_tipboard_experiences_banner_click" : "dlr_experience_tipboard_experiences_banner_click", new OrionExperienceUnPurchasedBannerContextMap(this.orionExperienceSListHelper.getSListsForOrionExperiences(experiences, preferredSection, moreSection, closedSection, partySize, this.pageLoadTime, (64 & 64) != 0 ? MapsKt.emptyMap() : null)).build());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackActionVQJoinPressed(@NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @NotNull String parkName, int partySize, boolean isAvailable, boolean isPreSelectParty, @NotNull LocalDate searchDate, @Nullable LocalTime searchTime, @Nullable String waitTime, @NotNull String discoverySource, @NotNull OrionVirtualQueue virtualQueue, int order, int suborder, @NotNull String section, @NotNull String productString, @NotNull String events) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(discoverySource, "discoverySource");
        Intrinsics.checkNotNullParameter(virtualQueue, "virtualQueue");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(events, "events");
        LocalDateTime localDateTimeOf = null;
        if (waitTime != null) {
            Long longOrNull = StringsKt.toLongOrNull(waitTime);
            if (longOrNull != null) {
                localDateTimeOf = TimeExtensionsKt.toLocalDateTime(this.time).plusMinutes(longOrNull.longValue());
            }
        } else if (searchTime != null) {
            localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime);
        }
        if (localDateTimeOf == null) {
            localDateTimeOf = TimeExtensionsKt.toLocalDateTime(this.time);
        }
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimeOf, (LocalDateTime) null, searchDate, 2, (Object) null);
        boolean z = virtualQueue.getDisplayType() == OrionVirtualQueueDisplayType.MULTIPLE_QUEUES;
        MAAnalyticsSList virtualQueueJoinPressedSList = this.orionExperienceSListHelper.getVirtualQueueJoinPressedSList(virtualQueue, order, suborder, section, facilityInfo.getPreferenceStatus(), facilityInfo.getId(), partySize);
        Map<String, String> mapBuild = new OrionExperienceVQJoinPressedContextMap(facilityInfo, attractionName, parkName, partySize, isAvailable, virtualQueue.getPreExistingPlan(), mAAnalyticsSearchDataCreate$default, waitTime == null ? "0" : waitTime, waitTime, discoverySource, getVirtualQueueViewType(virtualQueue), virtualQueueJoinPressedSList.toString(), productString, events).build();
        if (isPreSelectParty) {
            str = OrionExperienceAnalyticsConstants.ACTION_VQ_PRESELECT_PARTY;
        } else if (virtualQueue.getPreExistingPlan()) {
            str = OrionExperienceAnalyticsConstants.ACTION_VQ_JOIN_ANOTHER;
        } else {
            str = z ? OrionExperienceAnalyticsConstants.ACTION_VQ_VIEW_QUEUES : OrionExperienceAnalyticsConstants.ACTION_VQ_JOIN;
        }
        getAnalyticsHelper().b(str, mapBuild);
    }

    public final void trackLightningLaneToggleAction(boolean isLightningLaneEnabled) {
        getAnalyticsHelper().b(isLightningLaneEnabled ? OrionExperienceAnalyticsConstants.LIGHTNING_LANE_TOGGLE_ON : OrionExperienceAnalyticsConstants.LIGHTNING_LANE_TOGGLE_OFF, MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to("flow.name", "Genie_TipBoard")}));
    }

    public final void trackStateAvailabilityServiceError(@NotNull String callingClassName, @NotNull String alertMessage, @NotNull String alertTitle, @NotNull String pageVariant, @NotNull String state, @Nullable String location) {
        Intrinsics.checkNotNullParameter(callingClassName, "callingClassName");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        Intrinsics.checkNotNullParameter(state, "state");
        getAnalyticsHelper().d(state, callingClassName, new OrionExperienceServiceFailureContextMap(pageVariant, alertMessage, alertTitle, location).build());
    }

    public final void trackStateChangeParkPressed() {
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.ACTION_CHANGE_PARK, new OrionExperienceEditPreferencesPressedContextMap().build());
    }

    public final void trackStateEditPreferencesPressed() {
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.ACTION_EDIT_PREFERENCES, new OrionExperienceEditPreferencesPressedContextMap().build());
    }

    public final void trackStateNoExperienceScreenLoad(@NotNull LocalDate searchDate, @NotNull String searchResults, @NotNull String parkName, boolean isOnboarded, @NotNull String callingClassName, @NotNull String pageVariant, @NotNull String state) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchResults, "searchResults");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(callingClassName, "callingClassName");
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        Intrinsics.checkNotNullParameter(state, "state");
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().d(state, callingClassName, new OrionExperienceNoExperiencesContextMap(str, "0", getAnalyticsOnboardingStatus(isOnboarded), parkName, searchResults, String.valueOf(Period.between(TimeExtensionsKt.toLocalDate(this.time), searchDate).getDays()), pageVariant).build());
    }

    public final void trackStateParkSelected(@NotNull String parkName) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        getAnalyticsHelper().b(getParkSelectedAction(parkName), new OrionExperienceParkSelectedContextMap().build());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackStateStandByViewDetailsPressed(@NotNull OrionStandbyWait sb, @NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @NotNull String parkName, @NotNull LocalDate searchDate, @Nullable String waitTime, @Nullable LocalTime searchTime, @NotNull String discoverySource, int partySize, boolean isNextShow, int order, int suborder, @NotNull String section, @NotNull String productString, @NotNull String events, @NotNull String moduleTitle) throws NoWhenBranchMatchedException {
        AnalyticsViewType analyticsViewType;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(sb, "sb");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(discoverySource, "discoverySource");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        LocalDateTime localDateTimeOf = null;
        if (waitTime == null || waitTime.length() == 0) {
            if (searchTime != null) {
                localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime);
            }
        } else if (waitTime != null && (longOrNull = StringsKt.toLongOrNull(waitTime)) != null) {
            localDateTimeOf = TimeExtensionsKt.toLocalDateTime(this.time).plusMinutes(longOrNull.longValue());
        }
        if (localDateTimeOf == null) {
            localDateTimeOf = TimeExtensionsKt.toLocalDateTime(this.time);
        }
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimeOf, (LocalDateTime) null, searchDate, 2, (Object) null);
        boolean zIsAvailable = sb.isAvailable();
        if (zIsAvailable) {
            analyticsViewType = AnalyticsViewType.AVAILABLE;
        } else {
            if (zIsAvailable) {
                throw new NoWhenBranchMatchedException();
            }
            analyticsViewType = AnalyticsViewType.UNAVAILABLE;
        }
        AnalyticsViewType analyticsViewType2 = analyticsViewType;
        getAnalyticsHelper().b(isNextShow ? OrionExperienceAnalyticsConstants.ACTION_NEXT_SHOW_VIEW_DETAILS : OrionExperienceAnalyticsConstants.ACTION_STANDBY_LINE_VIEW_DETAILS, new OrionExperienceStandByViewDetailsPressedContextMap(facilityInfo, attractionName, parkName, mAAnalyticsSearchDataCreate$default, waitTime == null ? "" : waitTime, getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime), discoverySource, partySize, this.orionExperienceSListHelper.getStandByViewDetailsPressedSList(sb, facilityInfo, order, suborder, section, waitTime == null ? "" : waitTime, getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime), partySize, moduleTitle).toString(), analyticsViewType2.getValue(), productString, events).build());
    }

    public final void trackStateTipBoardExperiencesScreenLoad(@NotNull String parkName, boolean isOnboarded, @NotNull OrionExperiences experiences, @NotNull LocalDate searchDate, @NotNull String callingClassName, @NotNull String preferredSection, @NotNull String moreSection, @NotNull String closedSection, int partySize, @NotNull OrionTipBoardGeniePlusBanner genieBannerState, @NotNull String bannerDisplayPrice, @NotNull String bannerBookingSelectionDisplayState, @NotNull String bannerCTADisplayState, @NotNull String purchasedFooterDisplayState, @NotNull String bannerNotPurchasedDisplayState, @NotNull String flexEligibilityWindowTime, @NotNull String flexEligibilityWindowTimeStatus, @NotNull String moduleTile, boolean isLightningLaneEnabled, @NotNull String lightningLaneBannerDisplay, @NotNull String premierPassBannerDisplay, @NotNull String premierPassTitle, @NotNull String multiPassPurchasedTitle, @NotNull String multiPassNotPurchasedTitle, boolean isPremierBannerDisplayed, boolean isMultiPassPurchasedBundleBannerDisplayed, boolean isMultiPassNotPurchasedBundleBannerDisplayed, @NotNull Map<String, String> brcSegmentsTitleMap) {
        String str;
        boolean z;
        String str2;
        boolean z2;
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(experiences, OrionDeepLinkConstants.PAM_EXPERIENCES);
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(callingClassName, "callingClassName");
        Intrinsics.checkNotNullParameter(preferredSection, "preferredSection");
        Intrinsics.checkNotNullParameter(moreSection, "moreSection");
        Intrinsics.checkNotNullParameter(closedSection, "closedSection");
        Intrinsics.checkNotNullParameter(genieBannerState, "genieBannerState");
        Intrinsics.checkNotNullParameter(bannerDisplayPrice, "bannerDisplayPrice");
        Intrinsics.checkNotNullParameter(bannerBookingSelectionDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BOOKING_SELECTION_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(bannerCTADisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BANNER_CTA_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(purchasedFooterDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_PURCHASED_FOOTER_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(bannerNotPurchasedDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_NOT_PURCHASED_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(flexEligibilityWindowTime, "flexEligibilityWindowTime");
        Intrinsics.checkNotNullParameter(flexEligibilityWindowTimeStatus, "flexEligibilityWindowTimeStatus");
        Intrinsics.checkNotNullParameter(moduleTile, "moduleTile");
        Intrinsics.checkNotNullParameter(lightningLaneBannerDisplay, "lightningLaneBannerDisplay");
        Intrinsics.checkNotNullParameter(premierPassBannerDisplay, "premierPassBannerDisplay");
        Intrinsics.checkNotNullParameter(premierPassTitle, "premierPassTitle");
        Intrinsics.checkNotNullParameter(multiPassPurchasedTitle, "multiPassPurchasedTitle");
        Intrinsics.checkNotNullParameter(multiPassNotPurchasedTitle, "multiPassNotPurchasedTitle");
        Intrinsics.checkNotNullParameter(brcSegmentsTitleMap, "brcSegmentsTitleMap");
        List experiences2 = experiences.getExperiences();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(experiences2, 10));
        for (Iterator it = experiences2.iterator(); it.hasNext(); it = it) {
            OrionExperience orionExperience = (OrionExperience) it.next();
            arrayList.add(this.productStringHelper.getAvailableExperienceProductString(orionExperience, new OrionFacilityInfo(orionExperience.getId(), orionExperience.getType(), OrionFacilityInfo.PreferenceStatus.NOT_PREFERRED), partySize));
        }
        List preferredExperiences = experiences.getPreferredExperiences();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(preferredExperiences, 10));
        for (Iterator it2 = preferredExperiences.iterator(); it2.hasNext(); it2 = it2) {
            OrionExperience orionExperience2 = (OrionExperience) it2.next();
            arrayList2.add(this.productStringHelper.getAvailableExperienceProductString(orionExperience2, new OrionFacilityInfo(orionExperience2.getId(), orionExperience2.getType(), OrionFacilityInfo.PreferenceStatus.PREFERRED), partySize));
        }
        List listPlus = CollectionsKt.plus(arrayList, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listPlus) {
            if (((String) obj).length() > 0) {
                arrayList3.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList3, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        String sListsForOrionExperiences = this.orionExperienceSListHelper.getSListsForOrionExperiences(experiences, preferredSection, moreSection, closedSection, partySize, this.pageLoadTime, brcSegmentsTitleMap);
        String sList2ValueForLightningLane = this.orionExperienceSListHelper.getSList2ValueForLightningLane(isLightningLaneEnabled);
        List listPlus2 = CollectionsKt.plus(experiences.getExperiences(), experiences.getPreferredExperiences());
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus2, 10));
        Iterator it3 = listPlus2.iterator();
        while (it3.hasNext()) {
            arrayList4.add(OrionExperienceExtensionsKt.getAvailableExperienceEventKeys((OrionExperience) it3.next(), this.productStringHelper));
        }
        String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.toSet(CollectionsKt.flatten(arrayList4)), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        int i = WhenMappings.$EnumSwitchMapping$0[genieBannerState.ordinal()];
        boolean z3 = false;
        if (i == 1) {
            str = ",";
            z = true;
            sListsForOrionExperiences = OrionGlobalCtaAnalyticsHelper.getGeniePlusBannerSLists$default(this.globalCtaAnalyticsHelper, true, null, moduleTile, 2, null) + str + ((Object) sListsForOrionExperiences);
            z3 = false;
            str2 = OrionExperienceProductStringHelper.getGeniePlusBannerProductString$default(this.productStringHelper, false, null, 2, null) + ", " + strJoinToString$default;
            z2 = true;
        } else if (i != 2) {
            str = ",";
            z2 = false;
            z = true;
            str2 = strJoinToString$default;
        } else {
            str = ",";
            z = true;
            sListsForOrionExperiences = OrionGlobalCtaAnalyticsHelper.getGeniePlusBannerSLists$default(this.globalCtaAnalyticsHelper, false, bannerDisplayPrice, null, 4, null) + str + ((Object) sListsForOrionExperiences);
            str2 = this.productStringHelper.getGeniePlusBannerProductString(true, bannerDisplayPrice) + ", " + strJoinToString$default;
            z2 = true;
            z3 = false;
        }
        String bannerSLists = getBannerSLists(isPremierBannerDisplayed, (isPremierBannerDisplayed && z2) ? z : z3, premierPassTitle, new OrionExperienceAnalyticsHelper$trackStateTipBoardExperiencesScreenLoad$premierBannerSLists$1(this.globalCtaAnalyticsHelper));
        String bannerSLists2 = getBannerSLists(isMultiPassPurchasedBundleBannerDisplayed, (isPremierBannerDisplayed && isMultiPassPurchasedBundleBannerDisplayed) ? z : z3, multiPassPurchasedTitle, new OrionExperienceAnalyticsHelper$trackStateTipBoardExperiencesScreenLoad$multiPassPurchasedBannerSLists$1(this.globalCtaAnalyticsHelper));
        if (isPremierBannerDisplayed && isMultiPassPurchasedBundleBannerDisplayed) {
            z3 = z;
        }
        String strJoinToString$default3 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{bannerSLists, getBannerSLists(isMultiPassNotPurchasedBundleBannerDisplayed, z3, multiPassNotPurchasedTitle, new OrionExperienceAnalyticsHelper$trackStateTipBoardExperiencesScreenLoad$multiPassNotPurchasedBannerSLists$1(this.globalCtaAnalyticsHelper)), bannerSLists2}), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (strJoinToString$default3.length() > 0) {
            sListsForOrionExperiences = strJoinToString$default3 + str + ((Object) sListsForOrionExperiences);
        }
        String analyticsOnboardingStatus = getAnalyticsOnboardingStatus(isOnboarded);
        String str3 = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        getAnalyticsHelper().d(OrionExperienceAnalyticsConstants.VALUE_TIPBOARD_EXPERIENCES_PAGE_NAME, callingClassName, new OrionExperienceAnalyticsScreenLoadContextMap(parkName, analyticsOnboardingStatus, str2, strJoinToString$default2, str3, experiences.getExperiences().size() + experiences.getPreferredExperiences().size(), sListsForOrionExperiences, sList2ValueForLightningLane, new OrionExperienceAnalyticsScreenLoadContextMapBanner(bannerBookingSelectionDisplayState, bannerCTADisplayState, purchasedFooterDisplayState, bannerNotPurchasedDisplayState, flexEligibilityWindowTime, flexEligibilityWindowTimeStatus, lightningLaneBannerDisplay, premierPassBannerDisplay)).build());
    }
}
