package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bM\n\u0002\u0010\u000b\n\u0003\b\u008e\u0001\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001c\u0010C\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR\u001c\u0010F\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR\u001c\u0010I\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0007\"\u0004\bK\u0010\tR\u001c\u0010L\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR\u001c\u0010O\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR\u001e\u0010R\u001a\u0004\u0018\u00010SX\u0086\u000e¢\u0006\u0010\n\u0002\u0010X\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001c\u0010Y\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u0007\"\u0004\b[\u0010\tR\u001c\u0010\\\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0007\"\u0004\b^\u0010\tR\u001c\u0010_\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u0007\"\u0004\ba\u0010\tR\u001e\u0010b\u001a\u0004\u0018\u00010SX\u0086\u000e¢\u0006\u0010\n\u0002\u0010X\u001a\u0004\bc\u0010U\"\u0004\bd\u0010WR\u001c\u0010e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0007\"\u0004\bg\u0010\tR\u001c\u0010h\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0007\"\u0004\bj\u0010\tR\u001c\u0010k\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0007\"\u0004\bm\u0010\tR\u001c\u0010n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0007\"\u0004\bp\u0010\tR\u001c\u0010q\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u0007\"\u0004\bs\u0010\tR\u001c\u0010t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010\u0007\"\u0004\bv\u0010\tR\u001c\u0010w\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010\u0007\"\u0004\by\u0010\tR\u001c\u0010z\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010\u0007\"\u0004\b|\u0010\tR\u001c\u0010}\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010\u0007\"\u0004\b\u007f\u0010\tR\u001f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0007\"\u0005\b\u0082\u0001\u0010\tR\u001f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u0007\"\u0005\b\u0085\u0001\u0010\tR\u001f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0007\"\u0005\b\u0088\u0001\u0010\tR\u001f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u0007\"\u0005\b\u008b\u0001\u0010\tR\u001f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u0007\"\u0005\b\u008e\u0001\u0010\tR\u001f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010\u0007\"\u0005\b\u0091\u0001\u0010\tR\u001f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u0007\"\u0005\b\u0094\u0001\u0010\tR\u001f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0007\"\u0005\b\u0097\u0001\u0010\tR\u001f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0007\"\u0005\b\u009a\u0001\u0010\tR\u001f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010\u0007\"\u0005\b\u009d\u0001\u0010\tR\u001f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0001\u0010\u0007\"\u0005\b \u0001\u0010\tR\u001f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0001\u0010\u0007\"\u0005\b£\u0001\u0010\tR\u001f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010\u0007\"\u0005\b¦\u0001\u0010\tR\u001f\u0010§\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0001\u0010\u0007\"\u0005\b©\u0001\u0010\tR\u001f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0001\u0010\u0007\"\u0005\b¬\u0001\u0010\tR\u001f\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b®\u0001\u0010\u0007\"\u0005\b¯\u0001\u0010\tR\u001f\u0010°\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b±\u0001\u0010\u0007\"\u0005\b²\u0001\u0010\tR!\u0010³\u0001\u001a\u0004\u0018\u00010SX\u0086\u000e¢\u0006\u0012\n\u0002\u0010X\u001a\u0005\b³\u0001\u0010U\"\u0005\b´\u0001\u0010WR\u001d\u0010µ\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¶\u0001\u0010\u0007\"\u0005\b·\u0001\u0010\tR\u001f\u0010¸\u0001\u001a\u00020SX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R\u001f\u0010½\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¾\u0001\u0010\u0007\"\u0005\b¿\u0001\u0010\tR\u001f\u0010À\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÁ\u0001\u0010\u0007\"\u0005\bÂ\u0001\u0010\tR\u001f\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÄ\u0001\u0010\u0007\"\u0005\bÅ\u0001\u0010\tR\u001f\u0010Æ\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÇ\u0001\u0010\u0007\"\u0005\bÈ\u0001\u0010\tR\u001f\u0010É\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÊ\u0001\u0010\u0007\"\u0005\bË\u0001\u0010\tR!\u0010Ì\u0001\u001a\u0004\u0018\u00010SX\u0086\u000e¢\u0006\u0012\n\u0002\u0010X\u001a\u0005\bÍ\u0001\u0010U\"\u0005\bÎ\u0001\u0010WR\u001f\u0010Ï\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÐ\u0001\u0010\u0007\"\u0005\bÑ\u0001\u0010\tR\u001f\u0010Ò\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÓ\u0001\u0010\u0007\"\u0005\bÔ\u0001\u0010\tR\u001f\u0010Õ\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÖ\u0001\u0010\u0007\"\u0005\b×\u0001\u0010\tR\u001f\u0010Ø\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÙ\u0001\u0010\u0007\"\u0005\bÚ\u0001\u0010\tR\u001f\u0010Û\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÜ\u0001\u0010\u0007\"\u0005\bÝ\u0001\u0010\tR\u001f\u0010Þ\u0001\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bß\u0001\u0010\u0007\"\u0005\bà\u0001\u0010\t¨\u0006á\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "", "<init>", "()V", RecommenderConstants.ID, "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "templateId", "getTemplateId", "setTemplateId", "headerIconAccessibility", "getHeaderIconAccessibility", "setHeaderIconAccessibility", "headerIconId", "getHeaderIconId", "setHeaderIconId", "header", "getHeader", "setHeader", "title", "getTitle", "setTitle", "subtitle", "getSubtitle", "setSubtitle", RecommenderThemerConstants.DESCRIPTION, "getDescription", "setDescription", "descriptionIconId", "getDescriptionIconId", "setDescriptionIconId", "descriptionIconAccessibility", "getDescriptionIconAccessibility", "setDescriptionIconAccessibility", "firstLineDescription", "getFirstLineDescription", "setFirstLineDescription", "firstLineDescriptionBold", "getFirstLineDescriptionBold", "setFirstLineDescriptionBold", "firstLineDescriptionBoldPlural", "getFirstLineDescriptionBoldPlural", "setFirstLineDescriptionBoldPlural", "firstLineDescriptionBoldSingular", "getFirstLineDescriptionBoldSingular", "setFirstLineDescriptionBoldSingular", "firstLineDescriptionBoldStandard", "getFirstLineDescriptionBoldStandard", "setFirstLineDescriptionBoldStandard", "firstLineDescriptionAccessibilityPlural", "getFirstLineDescriptionAccessibilityPlural", "setFirstLineDescriptionAccessibilityPlural", "secondLineDescription", "getSecondLineDescription", "setSecondLineDescription", "secondLineDescriptionStandard", "getSecondLineDescriptionStandard", "setSecondLineDescriptionStandard", "secondLineDescriptionBold", "getSecondLineDescriptionBold", "setSecondLineDescriptionBold", "secondLineDescriptionBoldPlural", "getSecondLineDescriptionBoldPlural", "setSecondLineDescriptionBoldPlural", "secondLineDescriptionBoldSingular", "getSecondLineDescriptionBoldSingular", "setSecondLineDescriptionBoldSingular", "disclaimerIconAccessibility", "getDisclaimerIconAccessibility", "setDisclaimerIconAccessibility", "disclaimerIconId", "getDisclaimerIconId", "setDisclaimerIconId", "disclaimer", "getDisclaimer", "setDisclaimer", "disclaimerBold", "getDisclaimerBold", "setDisclaimerBold", "showPrimaryCTA", "", "getShowPrimaryCTA", "()Ljava/lang/Boolean;", "setShowPrimaryCTA", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "primaryCTATitle", "getPrimaryCTATitle", "setPrimaryCTATitle", "primaryCTADeeplink", "getPrimaryCTADeeplink", "setPrimaryCTADeeplink", "primaryCTAAnalytics", "getPrimaryCTAAnalytics", "setPrimaryCTAAnalytics", "showSecondaryCTA", "getShowSecondaryCTA", "setShowSecondaryCTA", "secondaryCTATitle", "getSecondaryCTATitle", "setSecondaryCTATitle", "secondaryCTADeeplink", "getSecondaryCTADeeplink", "setSecondaryCTADeeplink", "secondaryCTAAccessibility", "getSecondaryCTAAccessibility", "setSecondaryCTAAccessibility", "secondaryCTAAnalytics", "getSecondaryCTAAnalytics", "setSecondaryCTAAnalytics", "secondaryCTAStyle", "getSecondaryCTAStyle", "setSecondaryCTAStyle", "moduleAnalytics", "getModuleAnalytics", "setModuleAnalytics", "analyticsContentId", "getAnalyticsContentId", "setAnalyticsContentId", "backgroundColor", "getBackgroundColor", "setBackgroundColor", "backgroundGradientStart", "getBackgroundGradientStart", "setBackgroundGradientStart", "backgroundGradientEnd", "getBackgroundGradientEnd", "setBackgroundGradientEnd", "backgroundImageTypeAndroid", "getBackgroundImageTypeAndroid", "setBackgroundImageTypeAndroid", "backgroundImageUrlAndroid", "getBackgroundImageUrlAndroid", "setBackgroundImageUrlAndroid", "bottomBackgroundImageType", "getBottomBackgroundImageType", "setBottomBackgroundImageType", "bottomBackgroundImageUrl", "getBottomBackgroundImageUrl", "setBottomBackgroundImageUrl", "middleBackgroundImageType", "getMiddleBackgroundImageType", "setMiddleBackgroundImageType", "middleBackgroundImageUrl", "getMiddleBackgroundImageUrl", "setMiddleBackgroundImageUrl", "topBackgroundImageType", "getTopBackgroundImageType", "setTopBackgroundImageType", "topBackgroundImageUrl", "getTopBackgroundImageUrl", "setTopBackgroundImageUrl", "titleImageUrlAndroid", "getTitleImageUrlAndroid", "setTitleImageUrlAndroid", "imageBannerUrlAndroid", "getImageBannerUrlAndroid", "setImageBannerUrlAndroid", "cardStateAnalytics", "getCardStateAnalytics", "setCardStateAnalytics", "moduleContextAnalytics", "getModuleContextAnalytics", "setModuleContextAnalytics", "analyticsListValue", "getAnalyticsListValue", "setAnalyticsListValue", "thumbnailUrlAndroid", "getThumbnailUrlAndroid", "setThumbnailUrlAndroid", "thumbnailUrlAccessibility", "getThumbnailUrlAccessibility", "setThumbnailUrlAccessibility", "thumbnailTypeAndroid", "getThumbnailTypeAndroid", "setThumbnailTypeAndroid", "isModuleThumbnail", "setModuleThumbnail", "minAppVersion", "getMinAppVersion", "setMinAppVersion", "darkMode", "getDarkMode", "()Z", "setDarkMode", "(Z)V", "onboardingAnalyticsContentId", "getOnboardingAnalyticsContentId", "setOnboardingAnalyticsContentId", "onboardingBackgroundGradientEnd", "getOnboardingBackgroundGradientEnd", "setOnboardingBackgroundGradientEnd", "onboardingBackgroundGradientStart", "getOnboardingBackgroundGradientStart", "setOnboardingBackgroundGradientStart", "onboardingBackgroundImageType", "getOnboardingBackgroundImageType", "setOnboardingBackgroundImageType", "onboardingBackgroundImageUrl", "getOnboardingBackgroundImageUrl", "setOnboardingBackgroundImageUrl", "onboardingDarkMode", "getOnboardingDarkMode", "setOnboardingDarkMode", "onboardingPrimaryCTADeeplink", "getOnboardingPrimaryCTADeeplink", "setOnboardingPrimaryCTADeeplink", "onboardingPrimaryCTATitle", "getOnboardingPrimaryCTATitle", "setOnboardingPrimaryCTATitle", "onboardingSecondaryCTADeeplink", "getOnboardingSecondaryCTADeeplink", "setOnboardingSecondaryCTADeeplink", "onboardingSecondaryCTATitle", "getOnboardingSecondaryCTATitle", "setOnboardingSecondaryCTATitle", "onboardingSubtitle", "getOnboardingSubtitle", "setOnboardingSubtitle", "onboardingTitle", "getOnboardingTitle", "setOnboardingTitle", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class DashboardTypeData {

    @Nullable
    private String analyticsContentId;

    @Nullable
    private String analyticsListValue;

    @Nullable
    private String backgroundColor;

    @Nullable
    private String backgroundGradientEnd;

    @Nullable
    private String backgroundGradientStart;

    @Nullable
    private String backgroundImageTypeAndroid;

    @Nullable
    private String backgroundImageUrlAndroid;

    @Nullable
    private String bottomBackgroundImageType;

    @Nullable
    private String bottomBackgroundImageUrl;

    @Nullable
    private String cardStateAnalytics;
    private boolean darkMode;

    @Nullable
    private String description;

    @Nullable
    private String descriptionIconAccessibility;

    @Nullable
    private String descriptionIconId;

    @Nullable
    private String disclaimer;

    @Nullable
    private String disclaimerBold;

    @Nullable
    private String disclaimerIconAccessibility;

    @Nullable
    private String disclaimerIconId;

    @Nullable
    private String firstLineDescription;

    @Nullable
    private String firstLineDescriptionAccessibilityPlural;

    @Nullable
    private String firstLineDescriptionBold;

    @Nullable
    private String firstLineDescriptionBoldPlural;

    @Nullable
    private String firstLineDescriptionBoldSingular;

    @Nullable
    private String firstLineDescriptionBoldStandard;

    @Nullable
    private String header;

    @Nullable
    private String headerIconAccessibility;

    @Nullable
    private String headerIconId;

    @Nullable
    private String imageBannerUrlAndroid;

    @Nullable
    private Boolean isModuleThumbnail;

    @Nullable
    private String middleBackgroundImageType;

    @Nullable
    private String middleBackgroundImageUrl;

    @Nullable
    private String moduleAnalytics;

    @Nullable
    private String moduleContextAnalytics;

    @Nullable
    private String onboardingAnalyticsContentId;

    @Nullable
    private String onboardingBackgroundGradientEnd;

    @Nullable
    private String onboardingBackgroundGradientStart;

    @Nullable
    private String onboardingBackgroundImageType;

    @Nullable
    private String onboardingBackgroundImageUrl;

    @Nullable
    private Boolean onboardingDarkMode;

    @Nullable
    private String onboardingPrimaryCTADeeplink;

    @Nullable
    private String onboardingPrimaryCTATitle;

    @Nullable
    private String onboardingSecondaryCTADeeplink;

    @Nullable
    private String onboardingSecondaryCTATitle;

    @Nullable
    private String onboardingSubtitle;

    @Nullable
    private String onboardingTitle;

    @Nullable
    private String primaryCTAAnalytics;

    @Nullable
    private String primaryCTADeeplink;

    @Nullable
    private String primaryCTATitle;

    @Nullable
    private String secondLineDescription;

    @Nullable
    private String secondLineDescriptionBold;

    @Nullable
    private String secondLineDescriptionBoldPlural;

    @Nullable
    private String secondLineDescriptionBoldSingular;

    @Nullable
    private String secondLineDescriptionStandard;

    @Nullable
    private String secondaryCTAAccessibility;

    @Nullable
    private String secondaryCTAAnalytics;

    @Nullable
    private String secondaryCTADeeplink;

    @Nullable
    private String secondaryCTAStyle;

    @Nullable
    private String secondaryCTATitle;

    @Nullable
    private Boolean showPrimaryCTA;

    @Nullable
    private Boolean showSecondaryCTA;

    @Nullable
    private String subtitle;

    @Nullable
    private String templateId;

    @Nullable
    private String thumbnailTypeAndroid;

    @Nullable
    private String thumbnailUrlAccessibility;

    @Nullable
    private String thumbnailUrlAndroid;

    @Nullable
    private String title;

    @Nullable
    private String titleImageUrlAndroid;

    @Nullable
    private String topBackgroundImageType;

    @Nullable
    private String topBackgroundImageUrl;

    @NotNull
    private String id = "";

    @NotNull
    private String minAppVersion = "";

    @Nullable
    public final String getAnalyticsContentId() {
        return this.analyticsContentId;
    }

    @Nullable
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    @Nullable
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    @Nullable
    public final String getBackgroundImageTypeAndroid() {
        return this.backgroundImageTypeAndroid;
    }

    @Nullable
    public final String getBackgroundImageUrlAndroid() {
        return this.backgroundImageUrlAndroid;
    }

    @Nullable
    public final String getBottomBackgroundImageType() {
        return this.bottomBackgroundImageType;
    }

    @Nullable
    public final String getBottomBackgroundImageUrl() {
        return this.bottomBackgroundImageUrl;
    }

    @Nullable
    public final String getCardStateAnalytics() {
        return this.cardStateAnalytics;
    }

    public final boolean getDarkMode() {
        return this.darkMode;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getDescriptionIconAccessibility() {
        return this.descriptionIconAccessibility;
    }

    @Nullable
    public final String getDescriptionIconId() {
        return this.descriptionIconId;
    }

    @Nullable
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @Nullable
    public final String getDisclaimerBold() {
        return this.disclaimerBold;
    }

    @Nullable
    public final String getDisclaimerIconAccessibility() {
        return this.disclaimerIconAccessibility;
    }

    @Nullable
    public final String getDisclaimerIconId() {
        return this.disclaimerIconId;
    }

    @Nullable
    public final String getFirstLineDescription() {
        return this.firstLineDescription;
    }

    @Nullable
    public final String getFirstLineDescriptionAccessibilityPlural() {
        return this.firstLineDescriptionAccessibilityPlural;
    }

    @Nullable
    public final String getFirstLineDescriptionBold() {
        return this.firstLineDescriptionBold;
    }

    @Nullable
    public final String getFirstLineDescriptionBoldPlural() {
        return this.firstLineDescriptionBoldPlural;
    }

    @Nullable
    public final String getFirstLineDescriptionBoldSingular() {
        return this.firstLineDescriptionBoldSingular;
    }

    @Nullable
    public final String getFirstLineDescriptionBoldStandard() {
        return this.firstLineDescriptionBoldStandard;
    }

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final String getHeaderIconAccessibility() {
        return this.headerIconAccessibility;
    }

    @Nullable
    public final String getHeaderIconId() {
        return this.headerIconId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImageBannerUrlAndroid() {
        return this.imageBannerUrlAndroid;
    }

    @Nullable
    public final String getMiddleBackgroundImageType() {
        return this.middleBackgroundImageType;
    }

    @Nullable
    public final String getMiddleBackgroundImageUrl() {
        return this.middleBackgroundImageUrl;
    }

    @NotNull
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public final String getModuleAnalytics() {
        return this.moduleAnalytics;
    }

    @Nullable
    public final String getModuleContextAnalytics() {
        return this.moduleContextAnalytics;
    }

    @Nullable
    public final String getOnboardingAnalyticsContentId() {
        return this.onboardingAnalyticsContentId;
    }

    @Nullable
    public final String getOnboardingBackgroundGradientEnd() {
        return this.onboardingBackgroundGradientEnd;
    }

    @Nullable
    public final String getOnboardingBackgroundGradientStart() {
        return this.onboardingBackgroundGradientStart;
    }

    @Nullable
    public final String getOnboardingBackgroundImageType() {
        return this.onboardingBackgroundImageType;
    }

    @Nullable
    public final String getOnboardingBackgroundImageUrl() {
        return this.onboardingBackgroundImageUrl;
    }

    @Nullable
    public final Boolean getOnboardingDarkMode() {
        return this.onboardingDarkMode;
    }

    @Nullable
    public final String getOnboardingPrimaryCTADeeplink() {
        return this.onboardingPrimaryCTADeeplink;
    }

    @Nullable
    public final String getOnboardingPrimaryCTATitle() {
        return this.onboardingPrimaryCTATitle;
    }

    @Nullable
    public final String getOnboardingSecondaryCTADeeplink() {
        return this.onboardingSecondaryCTADeeplink;
    }

    @Nullable
    public final String getOnboardingSecondaryCTATitle() {
        return this.onboardingSecondaryCTATitle;
    }

    @Nullable
    public final String getOnboardingSubtitle() {
        return this.onboardingSubtitle;
    }

    @Nullable
    public final String getOnboardingTitle() {
        return this.onboardingTitle;
    }

    @Nullable
    public final String getPrimaryCTAAnalytics() {
        return this.primaryCTAAnalytics;
    }

    @Nullable
    public final String getPrimaryCTADeeplink() {
        return this.primaryCTADeeplink;
    }

    @Nullable
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @Nullable
    public final String getSecondLineDescription() {
        return this.secondLineDescription;
    }

    @Nullable
    public final String getSecondLineDescriptionBold() {
        return this.secondLineDescriptionBold;
    }

    @Nullable
    public final String getSecondLineDescriptionBoldPlural() {
        return this.secondLineDescriptionBoldPlural;
    }

    @Nullable
    public final String getSecondLineDescriptionBoldSingular() {
        return this.secondLineDescriptionBoldSingular;
    }

    @Nullable
    public final String getSecondLineDescriptionStandard() {
        return this.secondLineDescriptionStandard;
    }

    @Nullable
    public final String getSecondaryCTAAccessibility() {
        return this.secondaryCTAAccessibility;
    }

    @Nullable
    public final String getSecondaryCTAAnalytics() {
        return this.secondaryCTAAnalytics;
    }

    @Nullable
    public final String getSecondaryCTADeeplink() {
        return this.secondaryCTADeeplink;
    }

    @Nullable
    public final String getSecondaryCTAStyle() {
        return this.secondaryCTAStyle;
    }

    @Nullable
    public final String getSecondaryCTATitle() {
        return this.secondaryCTATitle;
    }

    @Nullable
    public final Boolean getShowPrimaryCTA() {
        return this.showPrimaryCTA;
    }

    @Nullable
    public final Boolean getShowSecondaryCTA() {
        return this.showSecondaryCTA;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    public final String getThumbnailTypeAndroid() {
        return this.thumbnailTypeAndroid;
    }

    @Nullable
    public final String getThumbnailUrlAccessibility() {
        return this.thumbnailUrlAccessibility;
    }

    @Nullable
    public final String getThumbnailUrlAndroid() {
        return this.thumbnailUrlAndroid;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTitleImageUrlAndroid() {
        return this.titleImageUrlAndroid;
    }

    @Nullable
    public final String getTopBackgroundImageType() {
        return this.topBackgroundImageType;
    }

    @Nullable
    public final String getTopBackgroundImageUrl() {
        return this.topBackgroundImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: isModuleThumbnail, reason: from getter */
    public final Boolean getIsModuleThumbnail() {
        return this.isModuleThumbnail;
    }

    public final void setAnalyticsContentId(@Nullable String str) {
        this.analyticsContentId = str;
    }

    public final void setAnalyticsListValue(@Nullable String str) {
        this.analyticsListValue = str;
    }

    public final void setBackgroundColor(@Nullable String str) {
        this.backgroundColor = str;
    }

    public final void setBackgroundGradientEnd(@Nullable String str) {
        this.backgroundGradientEnd = str;
    }

    public final void setBackgroundGradientStart(@Nullable String str) {
        this.backgroundGradientStart = str;
    }

    public final void setBackgroundImageTypeAndroid(@Nullable String str) {
        this.backgroundImageTypeAndroid = str;
    }

    public final void setBackgroundImageUrlAndroid(@Nullable String str) {
        this.backgroundImageUrlAndroid = str;
    }

    public final void setBottomBackgroundImageType(@Nullable String str) {
        this.bottomBackgroundImageType = str;
    }

    public final void setBottomBackgroundImageUrl(@Nullable String str) {
        this.bottomBackgroundImageUrl = str;
    }

    public final void setCardStateAnalytics(@Nullable String str) {
        this.cardStateAnalytics = str;
    }

    public final void setDarkMode(boolean z) {
        this.darkMode = z;
    }

    public final void setDescription(@Nullable String str) {
        this.description = str;
    }

    public final void setDescriptionIconAccessibility(@Nullable String str) {
        this.descriptionIconAccessibility = str;
    }

    public final void setDescriptionIconId(@Nullable String str) {
        this.descriptionIconId = str;
    }

    public final void setDisclaimer(@Nullable String str) {
        this.disclaimer = str;
    }

    public final void setDisclaimerBold(@Nullable String str) {
        this.disclaimerBold = str;
    }

    public final void setDisclaimerIconAccessibility(@Nullable String str) {
        this.disclaimerIconAccessibility = str;
    }

    public final void setDisclaimerIconId(@Nullable String str) {
        this.disclaimerIconId = str;
    }

    public final void setFirstLineDescription(@Nullable String str) {
        this.firstLineDescription = str;
    }

    public final void setFirstLineDescriptionAccessibilityPlural(@Nullable String str) {
        this.firstLineDescriptionAccessibilityPlural = str;
    }

    public final void setFirstLineDescriptionBold(@Nullable String str) {
        this.firstLineDescriptionBold = str;
    }

    public final void setFirstLineDescriptionBoldPlural(@Nullable String str) {
        this.firstLineDescriptionBoldPlural = str;
    }

    public final void setFirstLineDescriptionBoldSingular(@Nullable String str) {
        this.firstLineDescriptionBoldSingular = str;
    }

    public final void setFirstLineDescriptionBoldStandard(@Nullable String str) {
        this.firstLineDescriptionBoldStandard = str;
    }

    public final void setHeader(@Nullable String str) {
        this.header = str;
    }

    public final void setHeaderIconAccessibility(@Nullable String str) {
        this.headerIconAccessibility = str;
    }

    public final void setHeaderIconId(@Nullable String str) {
        this.headerIconId = str;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setImageBannerUrlAndroid(@Nullable String str) {
        this.imageBannerUrlAndroid = str;
    }

    public final void setMiddleBackgroundImageType(@Nullable String str) {
        this.middleBackgroundImageType = str;
    }

    public final void setMiddleBackgroundImageUrl(@Nullable String str) {
        this.middleBackgroundImageUrl = str;
    }

    public final void setMinAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.minAppVersion = str;
    }

    public final void setModuleAnalytics(@Nullable String str) {
        this.moduleAnalytics = str;
    }

    public final void setModuleContextAnalytics(@Nullable String str) {
        this.moduleContextAnalytics = str;
    }

    public final void setModuleThumbnail(@Nullable Boolean bool) {
        this.isModuleThumbnail = bool;
    }

    public final void setOnboardingAnalyticsContentId(@Nullable String str) {
        this.onboardingAnalyticsContentId = str;
    }

    public final void setOnboardingBackgroundGradientEnd(@Nullable String str) {
        this.onboardingBackgroundGradientEnd = str;
    }

    public final void setOnboardingBackgroundGradientStart(@Nullable String str) {
        this.onboardingBackgroundGradientStart = str;
    }

    public final void setOnboardingBackgroundImageType(@Nullable String str) {
        this.onboardingBackgroundImageType = str;
    }

    public final void setOnboardingBackgroundImageUrl(@Nullable String str) {
        this.onboardingBackgroundImageUrl = str;
    }

    public final void setOnboardingDarkMode(@Nullable Boolean bool) {
        this.onboardingDarkMode = bool;
    }

    public final void setOnboardingPrimaryCTADeeplink(@Nullable String str) {
        this.onboardingPrimaryCTADeeplink = str;
    }

    public final void setOnboardingPrimaryCTATitle(@Nullable String str) {
        this.onboardingPrimaryCTATitle = str;
    }

    public final void setOnboardingSecondaryCTADeeplink(@Nullable String str) {
        this.onboardingSecondaryCTADeeplink = str;
    }

    public final void setOnboardingSecondaryCTATitle(@Nullable String str) {
        this.onboardingSecondaryCTATitle = str;
    }

    public final void setOnboardingSubtitle(@Nullable String str) {
        this.onboardingSubtitle = str;
    }

    public final void setOnboardingTitle(@Nullable String str) {
        this.onboardingTitle = str;
    }

    public final void setPrimaryCTAAnalytics(@Nullable String str) {
        this.primaryCTAAnalytics = str;
    }

    public final void setPrimaryCTADeeplink(@Nullable String str) {
        this.primaryCTADeeplink = str;
    }

    public final void setPrimaryCTATitle(@Nullable String str) {
        this.primaryCTATitle = str;
    }

    public final void setSecondLineDescription(@Nullable String str) {
        this.secondLineDescription = str;
    }

    public final void setSecondLineDescriptionBold(@Nullable String str) {
        this.secondLineDescriptionBold = str;
    }

    public final void setSecondLineDescriptionBoldPlural(@Nullable String str) {
        this.secondLineDescriptionBoldPlural = str;
    }

    public final void setSecondLineDescriptionBoldSingular(@Nullable String str) {
        this.secondLineDescriptionBoldSingular = str;
    }

    public final void setSecondLineDescriptionStandard(@Nullable String str) {
        this.secondLineDescriptionStandard = str;
    }

    public final void setSecondaryCTAAccessibility(@Nullable String str) {
        this.secondaryCTAAccessibility = str;
    }

    public final void setSecondaryCTAAnalytics(@Nullable String str) {
        this.secondaryCTAAnalytics = str;
    }

    public final void setSecondaryCTADeeplink(@Nullable String str) {
        this.secondaryCTADeeplink = str;
    }

    public final void setSecondaryCTAStyle(@Nullable String str) {
        this.secondaryCTAStyle = str;
    }

    public final void setSecondaryCTATitle(@Nullable String str) {
        this.secondaryCTATitle = str;
    }

    public final void setShowPrimaryCTA(@Nullable Boolean bool) {
        this.showPrimaryCTA = bool;
    }

    public final void setShowSecondaryCTA(@Nullable Boolean bool) {
        this.showSecondaryCTA = bool;
    }

    public final void setSubtitle(@Nullable String str) {
        this.subtitle = str;
    }

    public final void setTemplateId(@Nullable String str) {
        this.templateId = str;
    }

    public final void setThumbnailTypeAndroid(@Nullable String str) {
        this.thumbnailTypeAndroid = str;
    }

    public final void setThumbnailUrlAccessibility(@Nullable String str) {
        this.thumbnailUrlAccessibility = str;
    }

    public final void setThumbnailUrlAndroid(@Nullable String str) {
        this.thumbnailUrlAndroid = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setTitleImageUrlAndroid(@Nullable String str) {
        this.titleImageUrlAndroid = str;
    }

    public final void setTopBackgroundImageType(@Nullable String str) {
        this.topBackgroundImageType = str;
    }

    public final void setTopBackgroundImageUrl(@Nullable String str) {
        this.topBackgroundImageUrl = str;
    }
}
