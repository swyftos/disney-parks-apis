package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.CancelParty;
import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCmsTextWithIcon;
import com.disney.wdpro.ma.das.cms.dynamicdata.JamDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.PrimaryGuest;
import com.disney.wdpro.ma.das.cms.dynamicdata.RawLegalDetailsContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.Review;
import com.disney.wdpro.ma.das.cms.dynamicdata.SelectGuest;
import com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party.DasCancelGuestCmsToCancelSpecificContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party.DasCancelPartySpecificContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasTextWithIcon;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonCmsToScreenContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.mapper.DasCmsTextWithIconMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.jam.DasJamCmsToScreenContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.jam.DasJamScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.legal.DasLegalDetailsScreenContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking.DasBookingPartySpecificContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking.DasSelectGuestCmsToBookingPartySpecificContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection.DasPrimarySelectionCmsToSpecficContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection.DasPrimarySelectionSpecificContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.DasReviewCmsToScreenContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.ReviewConfirmScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.legal.ui.MALegalDetailsScreenContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH\u0007J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\b\u001a\u00020\rH\u0007J\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u00052\u0006\u0010\b\u001a\u00020\u0011H\u0007J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00052\u0006\u0010\b\u001a\u00020\u0015H\u0007J\u001e\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0014\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u0005H\u0007J\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u00052\u0006\u0010\b\u001a\u00020!H\u0007J\u001c\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00052\u0006\u0010\b\u001a\u00020%H\u0007¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/di/DasScreenContentMappersModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "providePrimarySelectionMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionSpecificContent;", "contentMapper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionCmsToSpecficContentMapper;", "provideSelectGuestSelectionMapper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasBookingPartySpecificContent;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasSelectGuestCmsToBookingPartySpecificContentMapper;", "provideJamMapper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamCmsToScreenContentMapper;", "provideReviewScreenContentMapper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/DasReviewCmsToScreenContentMapper;", "provideTextWithIconMapper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCmsTextWithIcon;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasTextWithIcon;", "textWithIconMapper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/mapper/DasCmsTextWithIconMapper;", "provideLegalDetailsContentMapper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent;", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsScreenContent;", "provideCancelPartyContentMapper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartySpecificContent;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelGuestCmsToCancelSpecificContentMapper;", "provideCommonContentMapper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonCmsToScreenContentMapper;", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasScreenContentMappersModule {
    @NotNull
    public final ModelMapper<CancelParty, DasCancelPartySpecificContent> provideCancelPartyContentMapper(@NotNull DasCancelGuestCmsToCancelSpecificContentMapper contentMapper) {
        Intrinsics.checkNotNullParameter(contentMapper, "contentMapper");
        return contentMapper;
    }

    @NotNull
    public final ModelMapper<CommonContent, DasCommonScreenContent> provideCommonContentMapper(@NotNull DasCommonCmsToScreenContentMapper contentMapper) {
        Intrinsics.checkNotNullParameter(contentMapper, "contentMapper");
        return contentMapper;
    }

    @NotNull
    public final ModelMapper<JamDocument, DasJamScreenContent> provideJamMapper(@NotNull DasJamCmsToScreenContentMapper contentMapper) {
        Intrinsics.checkNotNullParameter(contentMapper, "contentMapper");
        return contentMapper;
    }

    @NotNull
    public final ModelMapper<RawLegalDetailsContent, MALegalDetailsScreenContent> provideLegalDetailsContentMapper() {
        return new DasLegalDetailsScreenContentMapper();
    }

    @NotNull
    public final ModelMapper<PrimaryGuest, DasPrimarySelectionSpecificContent> providePrimarySelectionMapper(@NotNull DasPrimarySelectionCmsToSpecficContentMapper contentMapper) {
        Intrinsics.checkNotNullParameter(contentMapper, "contentMapper");
        return contentMapper;
    }

    @NotNull
    public final ModelMapper<Review, ReviewConfirmScreenContent> provideReviewScreenContentMapper(@NotNull DasReviewCmsToScreenContentMapper contentMapper) {
        Intrinsics.checkNotNullParameter(contentMapper, "contentMapper");
        return contentMapper;
    }

    @NotNull
    public final ModelMapper<SelectGuest, DasBookingPartySpecificContent> provideSelectGuestSelectionMapper(@NotNull DasSelectGuestCmsToBookingPartySpecificContentMapper contentMapper) {
        Intrinsics.checkNotNullParameter(contentMapper, "contentMapper");
        return contentMapper;
    }

    @NotNull
    public final ModelMapper<DasCmsTextWithIcon, DasTextWithIcon> provideTextWithIconMapper(@NotNull DasCmsTextWithIconMapper textWithIconMapper) {
        Intrinsics.checkNotNullParameter(textWithIconMapper, "textWithIconMapper");
        return textWithIconMapper;
    }
}
