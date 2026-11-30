package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.BookingConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CancelParty;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionEligibleExperiencesDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionJamDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionLandingIntro;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyFlexRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PartySelection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PaymentConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PricingSegments;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.SelectTime;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionCmsCommonContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionCmsTextWithIconMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionDialogWithSingleOptionContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionDialogWithTwoOptionsContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionEligibleExperiencesContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionErrorBannerToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionImportantDetailsToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.confirm.OrionSelectionConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.confirm.OrionSelectionConfirmedContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.eligible_experiences.OrionEligibleExperiencesModalScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.OrionHubScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.OrionHubScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.raw.HubContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionLandingIntroToOrionIntroScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.jam.OrionJamContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.jam.OrionJamDocumentToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsToScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionPreArrivalImportantDetailsToScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm.OrionFlexModsSelectionConfirmedContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm.OrionFlexModsSelectionConfirmedScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience.ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.OrionPaymentOrderConfirmedContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.OrionPaymentOrderConfirmedScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.OrionPaymentOrderConfirmedV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.OrionPaymentOrderConfirmedV2ToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel.OrionCancelPartyScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel.OrionCancelPartyScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentsScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonGateErrorContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonGeniePlusProductContentMapperV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonLoaderContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentMapperV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select.OrionGenieMultipleParksToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select.OrionGenieParkSelectV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailsEmptyStateToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.OrionGenieReviewDetailsV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.OrionReviewOrderContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.ReviewOrderToOrionReviewOrderContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.select_time.OrionSelectTime;
import com.disney.wdpro.ma.orion.cms.dynamicdata.select_time.OrionSelectTimeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro.OrionGeniePlusIntroScreenContentMapperV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro.OrionGeniePlusIntroScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsToScreenContentMapperV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieOrderConfirmedV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieParkSelectV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieReviewDetailsV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.LegalDetailsRawData;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008e\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH\u0007J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u001c\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u001e\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u00052\u0006\u0010!\u001a\u00020\"H\u0007J*\u0010#\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010&0$\u0012\u0004\u0012\u00020'0\u00052\u0006\u0010(\u001a\u00020)H\u0007J\u001c\u0010*\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020'0\u00052\u0006\u0010,\u001a\u00020-H\u0007J\u001c\u0010.\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000\u00052\u0006\u00101\u001a\u000202H\u0007J\u001c\u00103\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002050\u00052\u0006\u00106\u001a\u000207H\u0007J\u001c\u00108\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:0\u00052\u0006\u0010;\u001a\u00020<H\u0007J\u001c\u0010=\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020?0\u00052\u0006\u0010@\u001a\u00020AH\u0007J\u001c\u0010B\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D0\u00052\u0006\u0010E\u001a\u00020FH\u0007J\u001c\u0010G\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020I0\u00052\u0006\u0010J\u001a\u00020KH\u0007J\u001c\u0010L\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020N0\u00052\u0006\u0010E\u001a\u00020OH\u0007J\u001c\u0010P\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020R0\u00052\u0006\u0010E\u001a\u00020SH\u0007J\u001c\u0010T\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V0\u00052\u0006\u0010E\u001a\u00020WH\u0007J\u001c\u0010X\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020Z0\u00052\u0006\u0010E\u001a\u00020[H\u0007J\u001c\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020^0\u00052\u0006\u0010E\u001a\u00020_H\u0007J\u001e\u0010`\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010a\u0012\u0004\u0012\u00020b0\u00052\u0006\u0010E\u001a\u00020cH\u0007J\u001e\u0010d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010e\u0012\u0004\u0012\u00020f0\u00052\u0006\u0010E\u001a\u00020gH\u0007J\u001c\u0010h\u001a\u000e\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020j0\u00052\u0006\u0010E\u001a\u00020kH\u0007J\u001c\u0010l\u001a\u000e\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020n0\u00052\u0006\u0010E\u001a\u00020oH\u0007J\u001c\u0010p\u001a\u000e\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020r0\u00052\u0006\u0010E\u001a\u00020sH\u0007J\u001e\u0010t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010u\u0012\u0004\u0012\u00020v0\u00052\u0006\u0010E\u001a\u00020wH\u0007J\u001c\u0010x\u001a\u000e\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020z0\u00052\u0006\u0010E\u001a\u00020{H\u0007J\u001c\u0010|\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020~0\u00052\u0006\u0010E\u001a\u00020\u007fH\u0007J\"\u0010\u0080\u0001\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u0001\u0012\u0005\u0012\u00030\u0082\u00010\u00052\u0007\u0010E\u001a\u00030\u0083\u0001H\u0007J\"\u0010\u0084\u0001\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u0001\u0012\u0005\u0012\u00030\u0086\u00010\u00052\u0007\u0010E\u001a\u00030\u0087\u0001H\u0007J \u0010\u0088\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0089\u0001\u0012\u0005\u0012\u00030\u008a\u00010\u00052\u0007\u0010E\u001a\u00030\u008b\u0001H\u0007J!\u0010\u008c\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u008d\u0001\u0012\u0005\u0012\u00030\u008e\u00010\u00052\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001H\u0007J\"\u0010\u0091\u0001\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010\u0092\u0001\u0012\u0005\u0012\u00030\u0093\u00010\u00052\u0007\u0010E\u001a\u00030\u0094\u0001H\u0007J\"\u0010\u0095\u0001\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010\u0096\u0001\u0012\u0005\u0012\u00030\u0097\u00010\u00052\u0007\u0010E\u001a\u00030\u0098\u0001H\u0007J\"\u0010\u0099\u0001\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010\u009a\u0001\u0012\u0005\u0012\u00030\u009b\u00010\u00052\u0007\u0010E\u001a\u00030\u009c\u0001H\u0007¨\u0006\u009d\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/di/OrionScreenContentMappersModule;", "", "<init>", "()V", "provideHubScreenContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/raw/HubContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/OrionHubScreenContent;", "hubScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/OrionHubScreenContentMapper;", "provideTipboardScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentRepository$TipBoardContentV2;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "tipBoardScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentMapper;", "provideReviewOrderContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent;", "reviewOrderContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/ReviewOrderToOrionReviewOrderContentMapper;", "provideJamToJamScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent;", "jamScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamDocumentToContentMapper;", "provideTextWithIconMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "textWithIconMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionCmsTextWithIconMapper;", "provideIntroScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent;", "introScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionLandingIntroToOrionIntroScreenContentMapper;", "provideLegalDetailsScreenContentMapper", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$LegalDetails;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsScreenContent;", "legalDetailsMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsToScreenContentMapper;", "provideImportantDetailsScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/LegalDetailsRawData;", "importantDetailsMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionPreArrivalImportantDetailsToScreenContentMapper;", "providePartySelectionScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "partySelectionContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContentMapper;", "providePricingSegmentsScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PricingSegments;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentsScreenContent;", "pricingSegmentsContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentsScreenContentMapper;", "provideEligibleExperiencesMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionEligibleExperiencesDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/eligible_experiences/OrionEligibleExperiencesModalScreenContent;", "eligibleExperiencesMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionEligibleExperiencesContentMapper;", "provideSelectTimeContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/SelectTime;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTime;", "selectTimeContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeMapper;", "provideCommonContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent;", "mapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionCmsCommonContentMapper;", "provideCancelPartyScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CancelParty;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent;", "cancelPartyContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContentMapper;", "provideSelectionConfirmedContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/BookingConfirmed;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmed;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedContentMapper;", "providePaymentOrderConfirmedContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentConfirmed;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedContentMapper;", "providePaymentOrderConfirmedV2ContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieOrderConfirmedV2RawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ToContentMapper;", "provideFlexModifyExperienceContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper;", "provideFlexModifySelectionConfirmedContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsSelectionConfirmedRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedContentMapper;", "provideGeniePlusMultipleParksContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieParkSelectV2RawContent$OrionGenieMultipleParksRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent$OrionGenieMultipleParksScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieMultipleParksToContentMapper;", "provideImportantDetailsContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionImportantDetailsToContentMapper;", "provideOrionGenieLegalDetailsToScreenContentMapperV2", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentRepositoryV2$LegalDetail;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentV2;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsToScreenContentMapperV2;", "provideEligibleExperiencesV2ContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContentMapper$OrionEligibleExperiencesMapperInput;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContentMapper;", "provideGeniePlusReviewDetailsContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailToContentMapper;", "provideGeniePlusV2ReviewDetailErrorBannerContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionErrorBannerToContentMapper;", "provideGeniePlusV2ReviewDetailsEmptyStateToContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsEmptyStateRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsEmptyStateScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailsEmptyStateToContentMapper;", "provideGeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsLoadingFailedErrorRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsLoadingFailedErrorScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper;", "provideOrionDialogWithTwoOptionsContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionDialogWithTwoOptionsContentMapper;", "provideOrionDialogWithSingleOptionContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionDialogWithSingleOptionContentMapper;", "provideCommonScreenContentMapperV2", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentMapperV2;", "provideGenieIntroV2ScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentMapperV2$OrionGeniePlusIntroScreenContentMapperV2Input;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2;", "genieIntroV2ScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentMapperV2;", "provideGateErrorsMapperV2", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorsRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionUserEligibilityGateErrors;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonGateErrorContentMapper;", "provideCommonLoaderContentMapperV2", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoaderRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoaderContentV2;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonLoaderContentMapper;", "provideGeniePlusProductMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonV2ProductOptionRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGenieCommonV2ProductOptionScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonGeniePlusProductContentMapperV2;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionScreenContentMappersModule {
    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<CancelParty, OrionCancelPartyScreenContent> provideCancelPartyScreenContentMapper(@NotNull OrionCancelPartyScreenContentMapper cancelPartyContentMapper) {
        Intrinsics.checkNotNullParameter(cancelPartyContentMapper, "cancelPartyContentMapper");
        return cancelPartyContentMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<CommonContent, OrionCommonContent> provideCommonContentMapper(@NotNull OrionCmsCommonContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2> provideCommonLoaderContentMapperV2(@NotNull OrionCommonLoaderContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2> provideCommonScreenContentMapperV2(@NotNull OrionCommonScreenContentMapperV2 mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionEligibleExperiencesDocument, OrionEligibleExperiencesModalScreenContent> provideEligibleExperiencesMapper(@NotNull OrionEligibleExperiencesContentMapper eligibleExperiencesMapper) {
        Intrinsics.checkNotNullParameter(eligibleExperiencesMapper, "eligibleExperiencesMapper");
        return eligibleExperiencesMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionEligibleExperiencesV2ScreenContentMapper.OrionEligibleExperiencesMapperInput, OrionEligibleExperiencesV2ScreenContent> provideEligibleExperiencesV2ContentMapper(@NotNull OrionEligibleExperiencesV2ScreenContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent, OrionFlexModsModifyExperienceScreenContent> provideFlexModifyExperienceContentMapper(@NotNull ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent> provideFlexModifySelectionConfirmedContentMapper(@NotNull OrionFlexModsSelectionConfirmedContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionGenieCommonV2RawContent.OrionGateErrorsRawContent, OrionCommonScreenContentV2.OrionUserEligibilityGateErrors> provideGateErrorsMapperV2(@NotNull OrionCommonGateErrorContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionGeniePlusIntroScreenContentMapperV2.OrionGeniePlusIntroScreenContentMapperV2Input, OrionGeniePlusIntroScreenContentV2> provideGenieIntroV2ScreenContentMapper(@NotNull OrionGeniePlusIntroScreenContentMapperV2 genieIntroV2ScreenContentMapper) {
        Intrinsics.checkNotNullParameter(genieIntroV2ScreenContentMapper, "genieIntroV2ScreenContentMapper");
        return genieIntroV2ScreenContentMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionGenieParkSelectV2RawContent.OrionGenieMultipleParksRawContent, OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent> provideGeniePlusMultipleParksContentMapper(@NotNull OrionGenieMultipleParksToContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> provideGeniePlusProductMapper(@NotNull OrionCommonGeniePlusProductContentMapperV2 mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionGenieReviewDetailsV2RawContent, OrionGenieReviewDetailsV2ScreenContent> provideGeniePlusReviewDetailsContentMapper(@NotNull GeniePlusV2ReviewDetailToContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> provideGeniePlusV2ReviewDetailErrorBannerContentMapper(@NotNull OrionErrorBannerToContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent> provideGeniePlusV2ReviewDetailsEmptyStateToContentMapper(@NotNull GeniePlusV2ReviewDetailsEmptyStateToContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsLoadingFailedErrorRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent> provideGeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper(@NotNull GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<HubContent, OrionHubScreenContent> provideHubScreenContentMapper(@NotNull OrionHubScreenContentMapper hubScreenContentMapper) {
        Intrinsics.checkNotNullParameter(hubScreenContentMapper, "hubScreenContentMapper");
        return hubScreenContentMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent> provideImportantDetailsContentMapper(@NotNull OrionImportantDetailsToContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<LegalDetailsRawData, OrionLegalDetailsScreenContent> provideImportantDetailsScreenContentMapper(@NotNull OrionPreArrivalImportantDetailsToScreenContentMapper importantDetailsMapper) {
        Intrinsics.checkNotNullParameter(importantDetailsMapper, "importantDetailsMapper");
        return importantDetailsMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionLandingIntro, OrionIntroScreenContent> provideIntroScreenContentMapper(@NotNull OrionLandingIntroToOrionIntroScreenContentMapper introScreenContentMapper) {
        Intrinsics.checkNotNullParameter(introScreenContentMapper, "introScreenContentMapper");
        return introScreenContentMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionJamDocument, OrionJamContent> provideJamToJamScreenContentMapper(@NotNull OrionJamDocumentToContentMapper jamScreenContentMapper) {
        Intrinsics.checkNotNullParameter(jamScreenContentMapper, "jamScreenContentMapper");
        return jamScreenContentMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<Map<String, ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent> provideLegalDetailsScreenContentMapper(@NotNull OrionLegalDetailsToScreenContentMapper legalDetailsMapper) {
        Intrinsics.checkNotNullParameter(legalDetailsMapper, "legalDetailsMapper");
        return legalDetailsMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent> provideOrionDialogWithSingleOptionContentMapper(@NotNull OrionDialogWithSingleOptionContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionDialogWithTwoOptionsRawContent, OrionDialogWithTwoOptionsContent> provideOrionDialogWithTwoOptionsContentMapper(@NotNull OrionDialogWithTwoOptionsContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionGenieLegalDetailsScreenContentRepositoryV2.LegalDetail, OrionGenieLegalDetailsScreenContentV2> provideOrionGenieLegalDetailsToScreenContentMapperV2(@NotNull OrionGenieLegalDetailsToScreenContentMapperV2 mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<PartySelection, OrionPartySelectionScreenContent> providePartySelectionScreenContentMapper(@NotNull OrionPartySelectionScreenContentMapper partySelectionContentMapper) {
        Intrinsics.checkNotNullParameter(partySelectionContentMapper, "partySelectionContentMapper");
        return partySelectionContentMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<PaymentConfirmed, OrionPaymentOrderConfirmedScreenContent> providePaymentOrderConfirmedContentMapper(@NotNull OrionPaymentOrderConfirmedContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionGenieOrderConfirmedV2RawContent, OrionPaymentOrderConfirmedV2ScreenContent> providePaymentOrderConfirmedV2ContentMapper(@NotNull OrionPaymentOrderConfirmedV2ToContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<PricingSegments, OrionPricingSegmentsScreenContent> providePricingSegmentsScreenContentMapper(@NotNull OrionPricingSegmentsScreenContentMapper pricingSegmentsContentMapper) {
        Intrinsics.checkNotNullParameter(pricingSegmentsContentMapper, "pricingSegmentsContentMapper");
        return pricingSegmentsContentMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<ReviewOrder, OrionReviewOrderContent> provideReviewOrderContentMapper(@NotNull ReviewOrderToOrionReviewOrderContentMapper reviewOrderContentMapper) {
        Intrinsics.checkNotNullParameter(reviewOrderContentMapper, "reviewOrderContentMapper");
        return reviewOrderContentMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<SelectTime, OrionSelectTime> provideSelectTimeContentMapper(@NotNull OrionSelectTimeMapper selectTimeContentMapper) {
        Intrinsics.checkNotNullParameter(selectTimeContentMapper, "selectTimeContentMapper");
        return selectTimeContentMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<BookingConfirmed, OrionSelectionConfirmed> provideSelectionConfirmedContentMapper(@NotNull OrionSelectionConfirmedContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> provideTextWithIconMapper(@NotNull OrionCmsTextWithIconMapper textWithIconMapper) {
        Intrinsics.checkNotNullParameter(textWithIconMapper, "textWithIconMapper");
        return textWithIconMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final ModelMapper<OrionTipBoardScreenContentRepository.TipBoardContentV2, OrionTipBoardScreenContent> provideTipboardScreenContentMapper(@NotNull OrionTipBoardScreenContentMapper tipBoardScreenContentMapper) {
        Intrinsics.checkNotNullParameter(tipBoardScreenContentMapper, "tipBoardScreenContentMapper");
        return tipBoardScreenContentMapper;
    }
}
