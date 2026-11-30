package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkTimeData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.GetHomeTileResponse;
import com.disney.wdpro.recommender.services.model.Queue;
import com.disney.wdpro.recommender.services.model.QueuePosition;
import com.disney.wdpro.support.views.h0;
import java.text.SimpleDateFormat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bV\b\u0007\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0014R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0014R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0014R\u0018\u0010 \u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0014R\u0018\u0010!\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0014R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0014R\u0018\u0010#\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0014R\u0018\u0010$\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0014R\u0018\u0010%\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0014R\u0018\u0010&\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0014R\u0018\u0010'\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u0014R\u0018\u0010(\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0014R\u0018\u0010)\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0014R\u0018\u0010*\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u0014R\u0018\u0010+\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u0014R\u0018\u0010,\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u0014R\u0018\u0010-\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u0014R\u0018\u0010.\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u0014R\u0018\u0010/\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u0014R\u0018\u00100\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010\u0014R\u0018\u00101\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u0014R\u0018\u00102\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u0014R\u0018\u00103\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u0014R\u0018\u00104\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010\u0014R\u0018\u00105\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010\u0014R\u0018\u00106\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\u0014R\u0018\u00107\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010\u0014R\u0018\u00108\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010\u0014R\u0018\u00109\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010\u0014R\u0018\u0010:\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010\u0014R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010>\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010\u0014R\u0018\u0010?\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010\u0014R\u0018\u0010@\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010\u0014R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010\u0014R\u0018\u0010E\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010\u0014R\u0016\u0010F\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010\u0014R\u0016\u0010H\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\u0016R\u0014\u0010J\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010\u0016R\u0016\u0010L\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u0016R\u0016\u0010N\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u0016R\u0016\u0010P\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u0016R\u0016\u0010R\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u0016R\u0016\u0010T\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010\u0016R\u0016\u0010V\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u0016R\u0016\u0010X\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010\u0016R\u0016\u0010Z\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010\u0016R\u0016\u0010\\\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\u0016R\u0016\u0010^\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010\u0016R\u0016\u0010`\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010\u0016R\u0016\u0010b\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010\u0016R\u0016\u0010d\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010\u0016R\u0016\u0010f\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010\u0016R\u0016\u0010h\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010\u0016R\u0016\u0010j\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bi\u0010\u0016R\u0016\u0010l\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u0010\u0016R\u0016\u0010n\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010\u0016R\u0016\u0010p\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010\u0016R\u0016\u0010r\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010\u0016R\u0016\u0010t\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bs\u0010\u0016R\u0016\u0010v\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010\u0016R\u0016\u0010x\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bw\u0010\u0016R\u0016\u0010z\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\by\u0010\u0016R\u0016\u0010|\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010\u0016R\u0016\u0010~\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b}\u0010\u0016R\u0017\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010\u0016R\u0018\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\u0016R\u0018\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010\u0016R\u0017\u0010\u0087\u0001\u001a\u00020;8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u0016R\u0018\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u0016R\u0018\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u0016R\u0017\u0010\u0090\u0001\u001a\u00020A8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0016\u0010\u0092\u0001\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010\u0016R\u0018\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010\u0016R\u0016\u0010\u0096\u0001\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010\u0016¨\u0006\u0097\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardDataModelImpl;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardDataModel;", "Lcom/disney/wdpro/recommender/services/model/GetHomeTileResponse;", "getHomeTileResponse", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "dashboardTypeData", "", "drawableFolder", "progressBarUrl", "progressBarAccessibility", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/recommender/services/model/GetHomeTileResponse;Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/services/model/GetHomeTileResponse;", "getGetHomeTileResponse", "()Lcom/disney/wdpro/recommender/services/model/GetHomeTileResponse;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "getDashboardTypeData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "Ljava/lang/String;", "getDrawableFolder", "()Ljava/lang/String;", "getProgressBarUrl", "getProgressBarAccessibility", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "_header", "_title", "_subtitle", "_description", "_firstLineDescription", "_firstLineBoldDescription", "_firstLineDescriptionAccessibility", "_secondLineDescription", "_secondLineBoldDescription", "_secondLineDescriptionAccessibility", "_headerIconId", "_headerIconAccessibility", "_descriptionIconId", "_descriptionIconAccessibility", "_disclaimerIconId", "_disclaimerIconAccessibility", "_disclaimer", "_disclaimerBold", "_imageBannerUrl", "_titleImageUrl", "_backgroundGradientStart", "_backgroundGradientEnd", "_backgroundImageUrl", "_primaryCTATitle", "_primaryCTADeeplink", "_primaryCTAAccessibility", "_primaryCTAAnalytics", "_secondaryCTATitle", "_secondaryCTADeeplink", "_secondaryCTAAccessibility", "_secondaryCTAAnalytics", "Lcom/disney/wdpro/support/views/h0;", "_secondaryCTAStyle", "Lcom/disney/wdpro/support/views/h0;", "_moduleAnalytics", "_progressBarLottieURL", "_progressBarLottieAccessibility", "Lcom/disney/wdpro/recommender/core/manager/dashboard/DashboardRecommenderVirtualQueueTemplateId;", "_templateId", "Lcom/disney/wdpro/recommender/core/manager/dashboard/DashboardRecommenderVirtualQueueTemplateId;", "_cardStateAnalytics", "_moduleContextAnalytics", "_analyticsListValue", "getHeader", "header", "getTitle", "title", "getSubtitle", "subtitle", "getDescription", RecommenderThemerConstants.DESCRIPTION, "getFirstLineDescription", "firstLineDescription", "getFirstLineBoldDescription", "firstLineBoldDescription", "getFirstLineDescriptionAccessibility", "firstLineDescriptionAccessibility", "getSecondLineDescription", "secondLineDescription", "getSecondLineBoldDescription", "secondLineBoldDescription", "getSecondLineDescriptionAccessibility", "secondLineDescriptionAccessibility", "getHeaderIconId", "headerIconId", "getHeaderIconAccessibility", "headerIconAccessibility", "getDescriptionIconId", "descriptionIconId", "getDescriptionIconAccessibility", "descriptionIconAccessibility", "getDisclaimerIconId", "disclaimerIconId", "getDisclaimerIconAccessbility", "disclaimerIconAccessbility", "getDiscaimer", "discaimer", "getDisclaimerBold", "disclaimerBold", "getImageBannerUrl", "imageBannerUrl", "getTitleImageUrl", "titleImageUrl", "getBackgroundGradientStart", "backgroundGradientStart", "getBackgroundGradientEnd", "backgroundGradientEnd", "getBackgroundImageUrl", "backgroundImageUrl", "getPrimaryCTATitle", "primaryCTATitle", "getPrimaryCTADeeplink", "primaryCTADeeplink", "getPrimaryCTAAccessibility", "primaryCTAAccessibility", "getPrimaryCTAAnalytics", "primaryCTAAnalytics", "getSecondaryCTATitle", "secondaryCTATitle", "getSecondaryCTADeeplink", "secondaryCTADeeplink", "getSecondaryCTAAccessibility", "secondaryCTAAccessibility", "getSecondaryCTAAnalytics", "secondaryCTAAnalytics", "getSecondaryCTAStyle", "()Lcom/disney/wdpro/support/views/h0;", "secondaryCTAStyle", "getModuleAnalytics", "moduleAnalytics", "getProgressBarLottieURL", "progressBarLottieURL", "getProgressBarLottieAccessibility", "progressBarLottieAccessibility", "getTemplateId", "()Lcom/disney/wdpro/recommender/core/manager/dashboard/DashboardRecommenderVirtualQueueTemplateId;", "templateId", "getCardStateAnalytics", "cardStateAnalytics", "getModuleContextAnalytics", "moduleContextAnalytics", "getAnalyticsListValue", "analyticsListValue", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderVirtualQueueDashboardDataModelImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderVirtualQueueDashboardDataModelImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardDataModelImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
public final class RecommenderVirtualQueueDashboardDataModelImpl implements RecommenderVirtualQueueDashboardDataModel {
    public static final int $stable = 8;

    @NotNull
    private String _analyticsListValue;

    @Nullable
    private String _backgroundGradientEnd;

    @Nullable
    private String _backgroundGradientStart;

    @Nullable
    private String _backgroundImageUrl;

    @NotNull
    private String _cardStateAnalytics;

    @Nullable
    private String _description;

    @Nullable
    private String _descriptionIconAccessibility;

    @Nullable
    private String _descriptionIconId;

    @Nullable
    private String _disclaimer;

    @Nullable
    private String _disclaimerBold;

    @Nullable
    private String _disclaimerIconAccessibility;

    @Nullable
    private String _disclaimerIconId;

    @Nullable
    private String _firstLineBoldDescription;

    @Nullable
    private String _firstLineDescription;

    @Nullable
    private String _firstLineDescriptionAccessibility;

    @Nullable
    private String _header;

    @Nullable
    private String _headerIconAccessibility;

    @Nullable
    private String _headerIconId;

    @Nullable
    private String _imageBannerUrl;

    @Nullable
    private String _moduleAnalytics;

    @Nullable
    private String _moduleContextAnalytics;

    @Nullable
    private String _primaryCTAAccessibility;

    @Nullable
    private String _primaryCTAAnalytics;

    @Nullable
    private String _primaryCTADeeplink;

    @Nullable
    private String _primaryCTATitle;

    @Nullable
    private String _progressBarLottieAccessibility;

    @Nullable
    private String _progressBarLottieURL;

    @Nullable
    private String _secondLineBoldDescription;

    @Nullable
    private String _secondLineDescription;

    @Nullable
    private String _secondLineDescriptionAccessibility;

    @Nullable
    private String _secondaryCTAAccessibility;

    @Nullable
    private String _secondaryCTAAnalytics;

    @Nullable
    private String _secondaryCTADeeplink;

    @NotNull
    private h0 _secondaryCTAStyle;

    @Nullable
    private String _secondaryCTATitle;

    @Nullable
    private String _subtitle;

    @NotNull
    private DashboardRecommenderVirtualQueueTemplateId _templateId;

    @NotNull
    private String _title;

    @Nullable
    private String _titleImageUrl;

    @Nullable
    private final DashboardTypeData dashboardTypeData;

    @NotNull
    private final String drawableFolder;

    @Nullable
    private final GetHomeTileResponse getHomeTileResponse;

    @Nullable
    private final String progressBarAccessibility;

    @Nullable
    private final String progressBarUrl;

    @NotNull
    private final x time;

    /* JADX WARN: Code duplicated, block: B:98:0x027e  */
    public RecommenderVirtualQueueDashboardDataModelImpl(@Nullable GetHomeTileResponse getHomeTileResponse, @Nullable DashboardTypeData dashboardTypeData, @NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull x xVar) {
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        String strReplace$default4;
        String strReplace$default5;
        Intrinsics.checkNotNullParameter(str, "drawableFolder");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.getHomeTileResponse = getHomeTileResponse;
        this.dashboardTypeData = dashboardTypeData;
        this.drawableFolder = str;
        this.progressBarUrl = str2;
        this.progressBarAccessibility = str3;
        this.time = xVar;
        this._title = "";
        this._secondaryCTAStyle = h0.regular;
        this._templateId = DashboardRecommenderVirtualQueueTemplateId.showcaseLarge;
        this._cardStateAnalytics = "";
        this._analyticsListValue = "";
        if (dashboardTypeData != null) {
            this._headerIconId = dashboardTypeData.getHeaderIconId();
            this._headerIconAccessibility = dashboardTypeData.getHeaderIconAccessibility();
            this._header = dashboardTypeData.getHeader();
            String title = dashboardTypeData.getTitle();
            this._title = title == null ? "" : title;
            this._subtitle = dashboardTypeData.getSubtitle();
            this._description = dashboardTypeData.getDescription();
            this._descriptionIconId = dashboardTypeData.getDescriptionIconId();
            this._descriptionIconAccessibility = dashboardTypeData.getDescriptionIconAccessibility();
            this._firstLineDescription = dashboardTypeData.getFirstLineDescription();
            this._firstLineBoldDescription = dashboardTypeData.getFirstLineDescriptionBold();
            this._secondLineDescription = dashboardTypeData.getSecondLineDescription();
            this._secondLineBoldDescription = dashboardTypeData.getSecondLineDescriptionBold();
            this._disclaimerIconId = dashboardTypeData.getDisclaimerIconId();
            this._disclaimerIconAccessibility = dashboardTypeData.getDisclaimerIconAccessibility();
            this._disclaimer = dashboardTypeData.getDisclaimer();
            this._disclaimerBold = dashboardTypeData.getDisclaimerBold();
            this._progressBarLottieURL = str2;
            this._progressBarLottieAccessibility = str3;
            Boolean showPrimaryCTA = dashboardTypeData.getShowPrimaryCTA();
            if (showPrimaryCTA != null ? showPrimaryCTA.booleanValue() : false) {
                this._primaryCTATitle = dashboardTypeData.getPrimaryCTATitle();
                this._primaryCTADeeplink = dashboardTypeData.getPrimaryCTADeeplink();
                this._primaryCTAAnalytics = dashboardTypeData.getPrimaryCTAAnalytics();
            }
            Boolean showSecondaryCTA = dashboardTypeData.getShowSecondaryCTA();
            if (showSecondaryCTA != null ? showSecondaryCTA.booleanValue() : false) {
                this._secondaryCTATitle = dashboardTypeData.getSecondaryCTATitle();
                this._secondaryCTADeeplink = dashboardTypeData.getSecondaryCTADeeplink();
                this._secondaryCTAAnalytics = dashboardTypeData.getSecondaryCTAAnalytics();
                String secondaryCTAStyle = dashboardTypeData.getSecondaryCTAStyle();
                if (secondaryCTAStyle != null) {
                    try {
                        this._secondaryCTAStyle = h0.valueOf(secondaryCTAStyle);
                        Unit unit = Unit.INSTANCE;
                    } catch (IllegalArgumentException e) {
                        e.getMessage();
                    }
                }
            }
            this._moduleAnalytics = dashboardTypeData.getModuleAnalytics();
            this._backgroundGradientStart = dashboardTypeData.getBackgroundGradientStart();
            this._backgroundGradientEnd = dashboardTypeData.getBackgroundGradientEnd();
            String backgroundImageUrlAndroid = dashboardTypeData.getBackgroundImageUrlAndroid();
            String strRemovePrefix = null;
            this._backgroundImageUrl = backgroundImageUrlAndroid != null ? StringsKt.replace$default(backgroundImageUrlAndroid, "[drawableFolder]", this.drawableFolder, false, 4, (Object) null) : null;
            String imageBannerUrlAndroid = dashboardTypeData.getImageBannerUrlAndroid();
            this._imageBannerUrl = imageBannerUrlAndroid != null ? StringsKt.replace$default(imageBannerUrlAndroid, "[drawableFolder]", this.drawableFolder, false, 4, (Object) null) : null;
            String titleImageUrlAndroid = dashboardTypeData.getTitleImageUrlAndroid();
            this._titleImageUrl = titleImageUrlAndroid != null ? StringsKt.replace$default(titleImageUrlAndroid, "[drawableFolder]", this.drawableFolder, false, 4, (Object) null) : null;
            this._templateId = DashboardRecommenderVirtualQueueTemplateId.showcaseLarge;
            String templateId = dashboardTypeData.getTemplateId();
            if (templateId != null) {
                try {
                    this._templateId = DashboardRecommenderVirtualQueueTemplateId.valueOf(templateId);
                    Unit unit2 = Unit.INSTANCE;
                } catch (IllegalArgumentException e2) {
                    e2.getMessage();
                }
            }
            String cardStateAnalytics = dashboardTypeData.getCardStateAnalytics();
            this._cardStateAnalytics = cardStateAnalytics == null ? "" : cardStateAnalytics;
            this._moduleContextAnalytics = dashboardTypeData.getModuleContextAnalytics();
            GetHomeTileResponse getHomeTileResponse2 = this.getHomeTileResponse;
            if (getHomeTileResponse2 != null) {
                boolean z = true;
                if (getHomeTileResponse2.getPosition() != null) {
                    QueuePosition position = getHomeTileResponse2.getPosition();
                    String subtitle = dashboardTypeData.getSubtitle();
                    if (subtitle != null) {
                        strReplace$default2 = StringsKt.replace$default(subtitle, RecommenderConstants.BRACKETS_GROUP, String.valueOf(position != null ? position.getBoardingGroup() : null), false, 4, (Object) null);
                    } else {
                        strReplace$default2 = null;
                    }
                    this._subtitle = strReplace$default2;
                    Queue queue = getHomeTileResponse2.getQueue();
                    if (queue != null) {
                        String name = queue.getName();
                        if (name != null) {
                            this._title = name;
                        }
                        if (queue.getCurrentArrivingGroupStart() != null) {
                            this._firstLineDescription = dashboardTypeData.getFirstLineDescription();
                            Integer currentArrivingGroupStart = queue.getCurrentArrivingGroupStart();
                            Integer currentArrivingGroupEnd = queue.getCurrentArrivingGroupEnd();
                            if (!Intrinsics.areEqual(currentArrivingGroupStart, currentArrivingGroupEnd)) {
                                String firstLineDescriptionBoldPlural = dashboardTypeData.getFirstLineDescriptionBoldPlural();
                                this._firstLineBoldDescription = (firstLineDescriptionBoldPlural == null || (strReplace$default5 = StringsKt.replace$default(firstLineDescriptionBoldPlural, RecommenderConstants.BRACKETS_GROUP_1, String.valueOf(currentArrivingGroupStart), false, 4, (Object) null)) == null) ? null : StringsKt.replace$default(strReplace$default5, RecommenderConstants.BRACKETS_GROUP_2, String.valueOf(currentArrivingGroupEnd), false, 4, (Object) null);
                                String firstLineDescriptionAccessibilityPlural = dashboardTypeData.getFirstLineDescriptionAccessibilityPlural();
                                this._firstLineDescriptionAccessibility = (firstLineDescriptionAccessibilityPlural == null || (strReplace$default4 = StringsKt.replace$default(firstLineDescriptionAccessibilityPlural, RecommenderConstants.BRACKETS_GROUP_1, String.valueOf(currentArrivingGroupStart), false, 4, (Object) null)) == null) ? null : StringsKt.replace$default(strReplace$default4, RecommenderConstants.BRACKETS_GROUP_2, String.valueOf(currentArrivingGroupEnd), false, 4, (Object) null);
                            } else if (currentArrivingGroupStart != null && currentArrivingGroupStart.intValue() == 0) {
                                this._firstLineBoldDescription = dashboardTypeData.getFirstLineDescriptionBoldStandard();
                            } else {
                                String firstLineDescriptionBoldSingular = dashboardTypeData.getFirstLineDescriptionBoldSingular();
                                this._firstLineBoldDescription = firstLineDescriptionBoldSingular != null ? StringsKt.replace$default(firstLineDescriptionBoldSingular, RecommenderConstants.BRACKETS_GROUP, String.valueOf(currentArrivingGroupStart), false, 4, (Object) null) : null;
                            }
                        } else {
                            this._firstLineDescription = null;
                            this._firstLineBoldDescription = null;
                        }
                    }
                    Integer waitTime = position != null ? position.getWaitTime() : null;
                    if (waitTime != null) {
                        if (waitTime.intValue() == 1) {
                            String secondLineDescriptionBoldSingular = dashboardTypeData.getSecondLineDescriptionBoldSingular();
                            if (secondLineDescriptionBoldSingular != null) {
                                strReplace$default3 = StringsKt.replace$default(secondLineDescriptionBoldSingular, RecommenderConstants.BRACKETS_MINUTES, String.valueOf(waitTime.intValue()), false, 4, (Object) null);
                            } else {
                                strReplace$default3 = null;
                            }
                        } else {
                            String secondLineDescriptionBoldPlural = dashboardTypeData.getSecondLineDescriptionBoldPlural();
                            if (secondLineDescriptionBoldPlural != null) {
                                strReplace$default3 = StringsKt.replace$default(secondLineDescriptionBoldPlural, RecommenderConstants.BRACKETS_MINUTES, String.valueOf(waitTime.intValue()), false, 4, (Object) null);
                            } else {
                                strReplace$default3 = null;
                            }
                        }
                        this._secondLineBoldDescription = strReplace$default3;
                    } else {
                        this._secondLineDescription = null;
                        this._secondLineBoldDescription = null;
                    }
                    String expiresAt = position != null ? position.getExpiresAt() : null;
                    if (expiresAt != null && !StringsKt.isBlank(expiresAt)) {
                        z = false;
                    }
                    if (z) {
                        if (position != null ? Intrinsics.areEqual(position.isSummoned(), Boolean.TRUE) : false) {
                            this._secondLineDescription = dashboardTypeData.getSecondLineDescriptionStandard();
                        }
                    } else {
                        try {
                            expiresAt = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, this.time.r()).format(new SimpleDateFormat("HH:mm:ss", this.time.r()).parse(expiresAt));
                        } catch (Exception e3) {
                            e3.getMessage();
                        }
                        String secondLineDescription = dashboardTypeData.getSecondLineDescription();
                        this._secondLineDescription = secondLineDescription != null ? StringsKt.replace$default(secondLineDescription, RecommenderConstants.BRACKETS_TIME, String.valueOf(expiresAt), false, 4, (Object) null) : null;
                    }
                } else {
                    Queue queue2 = getHomeTileResponse2.getQueue();
                    if (queue2 != null) {
                        String name2 = queue2.getName();
                        if (name2 != null) {
                            this._title = name2;
                        }
                        Boolean boolIsAcceptingJoins = queue2.isAcceptingJoins();
                        if (!(boolIsAcceptingJoins != null ? boolIsAcceptingJoins.booleanValue() : false)) {
                            String nextScheduledOpenTime = queue2.getNextScheduledOpenTime();
                            if (nextScheduledOpenTime != null) {
                                try {
                                    String str4 = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, this.time.r()).format(new SimpleDateFormat("HH:mm:ss", this.time.r()).parse(nextScheduledOpenTime));
                                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                                    nextScheduledOpenTime = str4;
                                } catch (Exception e4) {
                                    e4.getMessage();
                                }
                                String firstLineDescriptionBold = dashboardTypeData.getFirstLineDescriptionBold();
                                this._firstLineBoldDescription = firstLineDescriptionBold != null ? StringsKt.replace$default(firstLineDescriptionBold, RecommenderConstants.BRACKETS_TIME, String.valueOf(nextScheduledOpenTime), false, 4, (Object) null) : null;
                            }
                        } else if (queue2.getWaitTime() != null) {
                            Integer waitTime2 = queue2.getWaitTime();
                            if (waitTime2 != null && waitTime2.intValue() == 1) {
                                String secondLineDescriptionBoldSingular2 = dashboardTypeData.getSecondLineDescriptionBoldSingular();
                                this._secondLineBoldDescription = secondLineDescriptionBoldSingular2 != null ? StringsKt.replace$default(secondLineDescriptionBoldSingular2, RecommenderConstants.BRACKETS_MINUTES, String.valueOf(waitTime2.intValue()), false, 4, (Object) null) : null;
                            } else {
                                String secondLineDescriptionBoldPlural2 = dashboardTypeData.getSecondLineDescriptionBoldPlural();
                                this._secondLineBoldDescription = secondLineDescriptionBoldPlural2 != null ? StringsKt.replace$default(secondLineDescriptionBoldPlural2, RecommenderConstants.BRACKETS_MINUTES, String.valueOf(waitTime2), false, 4, (Object) null) : null;
                            }
                        } else {
                            this._secondLineDescription = null;
                            this._secondLineBoldDescription = null;
                        }
                    }
                }
                String multipleQueuesOpeningTime = getHomeTileResponse2.getMultipleQueuesOpeningTime();
                if (multipleQueuesOpeningTime != null) {
                    try {
                        String str5 = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, this.time.r()).format(new SimpleDateFormat("HH:mm:ss", this.time.r()).parse(multipleQueuesOpeningTime));
                        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                        multipleQueuesOpeningTime = str5;
                    } catch (Exception e5) {
                        e5.getMessage();
                    }
                    String firstLineDescriptionBold2 = dashboardTypeData.getFirstLineDescriptionBold();
                    this._firstLineBoldDescription = firstLineDescriptionBold2 != null ? StringsKt.replace$default(firstLineDescriptionBold2, RecommenderConstants.BRACKETS_MINUTES, String.valueOf(multipleQueuesOpeningTime), false, 4, (Object) null) : null;
                }
            }
            String analyticsListValue = dashboardTypeData.getAnalyticsListValue();
            if (analyticsListValue != null && (strReplace$default = StringsKt.replace$default(analyticsListValue, RecommenderConstants.BRACKETS_TITLE, this._title, false, 4, (Object) null)) != null) {
                strRemovePrefix = StringsKt.removePrefix(strReplace$default, RecommenderConstants.COLON);
            }
            this._analyticsListValue = strRemovePrefix != null ? strRemovePrefix : "";
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @NotNull
    /* JADX INFO: renamed from: getAnalyticsListValue, reason: from getter */
    public String get_analyticsListValue() {
        return this._analyticsListValue;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBackgroundGradientEnd, reason: from getter */
    public String get_backgroundGradientEnd() {
        return this._backgroundGradientEnd;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBackgroundGradientStart, reason: from getter */
    public String get_backgroundGradientStart() {
        return this._backgroundGradientStart;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBackgroundImageUrl, reason: from getter */
    public String get_backgroundImageUrl() {
        return this._backgroundImageUrl;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @NotNull
    /* JADX INFO: renamed from: getCardStateAnalytics, reason: from getter */
    public String get_cardStateAnalytics() {
        return this._cardStateAnalytics;
    }

    @Nullable
    public final DashboardTypeData getDashboardTypeData() {
        return this.dashboardTypeData;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getDescription, reason: from getter */
    public String get_description() {
        return this._description;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getDescriptionIconAccessibility, reason: from getter */
    public String get_descriptionIconAccessibility() {
        return this._descriptionIconAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getDescriptionIconId, reason: from getter */
    public String get_descriptionIconId() {
        return this._descriptionIconId;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getDiscaimer, reason: from getter */
    public String get_disclaimer() {
        return this._disclaimer;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getDisclaimerBold, reason: from getter */
    public String get_disclaimerBold() {
        return this._disclaimerBold;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getDisclaimerIconAccessbility, reason: from getter */
    public String get_disclaimerIconAccessibility() {
        return this._disclaimerIconAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getDisclaimerIconId, reason: from getter */
    public String get_disclaimerIconId() {
        return this._disclaimerIconId;
    }

    @NotNull
    public final String getDrawableFolder() {
        return this.drawableFolder;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFirstLineBoldDescription, reason: from getter */
    public String get_firstLineBoldDescription() {
        return this._firstLineBoldDescription;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFirstLineDescription, reason: from getter */
    public String get_firstLineDescription() {
        return this._firstLineDescription;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFirstLineDescriptionAccessibility, reason: from getter */
    public String get_firstLineDescriptionAccessibility() {
        return this._firstLineDescriptionAccessibility;
    }

    @Nullable
    public final GetHomeTileResponse getGetHomeTileResponse() {
        return this.getHomeTileResponse;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getHeader, reason: from getter */
    public String get_header() {
        return this._header;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getHeaderIconAccessibility, reason: from getter */
    public String get_headerIconAccessibility() {
        return this._headerIconAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getHeaderIconId, reason: from getter */
    public String get_headerIconId() {
        return this._headerIconId;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getImageBannerUrl, reason: from getter */
    public String get_imageBannerUrl() {
        return this._imageBannerUrl;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getModuleAnalytics, reason: from getter */
    public String get_moduleAnalytics() {
        return this._moduleAnalytics;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getModuleContextAnalytics, reason: from getter */
    public String get_moduleContextAnalytics() {
        return this._moduleContextAnalytics;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCTAAccessibility, reason: from getter */
    public String get_primaryCTAAccessibility() {
        return this._primaryCTAAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCTAAnalytics, reason: from getter */
    public String get_primaryCTAAnalytics() {
        return this._primaryCTAAnalytics;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCTADeeplink, reason: from getter */
    public String get_primaryCTADeeplink() {
        return this._primaryCTADeeplink;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCTATitle, reason: from getter */
    public String get_primaryCTATitle() {
        return this._primaryCTATitle;
    }

    @Nullable
    public final String getProgressBarAccessibility() {
        return this.progressBarAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getProgressBarLottieAccessibility, reason: from getter */
    public String get_progressBarLottieAccessibility() {
        return this._progressBarLottieAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getProgressBarLottieURL, reason: from getter */
    public String get_progressBarLottieURL() {
        return this._progressBarLottieURL;
    }

    @Nullable
    public final String getProgressBarUrl() {
        return this.progressBarUrl;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondLineBoldDescription, reason: from getter */
    public String get_secondLineBoldDescription() {
        return this._secondLineBoldDescription;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondLineDescription, reason: from getter */
    public String get_secondLineDescription() {
        return this._secondLineDescription;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondLineDescriptionAccessibility, reason: from getter */
    public String get_secondLineDescriptionAccessibility() {
        return this._secondLineDescriptionAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTAAccessibility, reason: from getter */
    public String get_secondaryCTAAccessibility() {
        return this._secondaryCTAAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTAAnalytics, reason: from getter */
    public String get_secondaryCTAAnalytics() {
        return this._secondaryCTAAnalytics;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTADeeplink, reason: from getter */
    public String get_secondaryCTADeeplink() {
        return this._secondaryCTADeeplink;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @NotNull
    /* JADX INFO: renamed from: getSecondaryCTAStyle, reason: from getter */
    public h0 get_secondaryCTAStyle() {
        return this._secondaryCTAStyle;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTATitle, reason: from getter */
    public String get_secondaryCTATitle() {
        return this._secondaryCTATitle;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSubtitle, reason: from getter */
    public String get_subtitle() {
        return this._subtitle;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @NotNull
    /* JADX INFO: renamed from: getTemplateId, reason: from getter */
    public DashboardRecommenderVirtualQueueTemplateId get_templateId() {
        return this._templateId;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @NotNull
    /* JADX INFO: renamed from: getTitle, reason: from getter */
    public String get_title() {
        return this._title;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardDataModel
    @Nullable
    /* JADX INFO: renamed from: getTitleImageUrl, reason: from getter */
    public String get_titleImageUrl() {
        return this._titleImageUrl;
    }
}
