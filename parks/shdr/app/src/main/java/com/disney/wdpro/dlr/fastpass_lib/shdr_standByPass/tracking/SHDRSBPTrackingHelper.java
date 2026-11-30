package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.profile_ui.utils.Constants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u001e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\tJ\u0006\u0010\u0011\u001a\u00020\tJ\u0006\u0010\u0012\u001a\u00020\tJ.\u0010\u0013\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rJ\u0006\u0010\u0018\u001a\u00020\tJ\u0016\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rJ\u0016\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rJ\u0016\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rJ.\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rJ\u0006\u0010\u001f\u001a\u00020\tJ.\u0010 \u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rJ.\u0010!\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rJ\u0016\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\rJ\u0016\u0010%\u001a\u00020\t2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\rJ\u0010\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020(H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006)"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "trackCreatePartyPageView", "", "trackCreatePartyLinkTicketClick", "trackCreatePartyPartyClick", "partyNumber", "", HybridConstant.SBP_FACILITY_ID_LIST, HybridConstant.SBP_FACILITY_NAME_LIST, "trackChooseAnExperiencePageView", "trackChooseAnExperienceEditGroupClick", "trackChooseAnExperienceChangeCategoryClick", "trackChooseAnExperienceGetClick", "facilityName", "facilityId", "facilityType", "timeSlot", "trackChooseAnExperienceGetDpaClick", "trackChooseAnExperienceDetailPageClick", "trackExperienceDetailPageView", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "trackExperienceDetailGalleryClick", "trackExperienceDetailGetClick", "productName", "trackReviewAndConfirmPageView", "trackReviewAndConfirmBookClick", "trackReviewAndConfirmBookSuccess", "trackReviewAndConfirmPopupMyPlanClick", "title", "message", "trackReviewAndConfirmPopupHomeClick", "track", "model", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRSBPTrackingHelper {
    private final AnalyticsHelper analyticsHelper;

    @Inject
    public SHDRSBPTrackingHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    private final void track(SHDREventModel model) {
        this.analyticsHelper.trackEvent(model.getEventName(), model.getCombinedProperties());
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    public final void trackChooseAnExperienceChangeCategoryClick() {
        track(SHDREventModel.ChooseAnExperienceChangeCategoryClick.INSTANCE);
    }

    public final void trackChooseAnExperienceDetailPageClick(String facilityType, String facilityId) {
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        track(new SHDREventModel.ChooseAnExperiencePageDetailClick(facilityType, (String) StringsKt.split$default((CharSequence) facilityId, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null).get(0)));
    }

    public final void trackChooseAnExperienceEditGroupClick() {
        track(SHDREventModel.ChooseAnExperienceEditGroupClick.INSTANCE);
    }

    public final void trackChooseAnExperienceGetClick(String partyNumber, String facilityName, String facilityId, String facilityType, String timeSlot) {
        Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
        track(new SHDREventModel.ChooseAnExperienceGetClick(partyNumber, facilityName, (String) StringsKt.split$default((CharSequence) facilityId, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null).get(0), facilityType, timeSlot));
    }

    public final void trackChooseAnExperienceGetDpaClick() {
        track(SHDREventModel.ChooseAnExperienceGetDpaClick.INSTANCE);
    }

    public final void trackChooseAnExperiencePageView() {
        track(SHDREventModel.ChooseAnExperiencePageView.INSTANCE);
    }

    public final void trackCreatePartyLinkTicketClick() {
        track(SHDREventModel.CreatePartyLinkTicketClick.INSTANCE);
    }

    public final void trackCreatePartyPageView() {
        track(SHDREventModel.CreatePartyPageView.INSTANCE);
    }

    public final void trackCreatePartyPartyClick(String partyNumber, String facilityIdList, String facilityNameList) {
        Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
        Intrinsics.checkNotNullParameter(facilityIdList, "facilityIdList");
        Intrinsics.checkNotNullParameter(facilityNameList, "facilityNameList");
        track(new SHDREventModel.CreatePartyPartyClick(partyNumber, facilityIdList, facilityNameList));
    }

    public final void trackExperienceDetailGalleryClick(String entityType, String facilityId) {
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        track(new SHDREventModel.ExperienceDetailGalleryClick(entityType, facilityId));
    }

    public final void trackExperienceDetailGetClick(String entityType, String facilityId, String partyNumber, String productName, String timeSlot) {
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
        track(new SHDREventModel.ExperienceDetailGetClick(entityType, (String) StringsKt.split$default((CharSequence) facilityId, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null).get(0), partyNumber, productName, timeSlot));
    }

    public final void trackExperienceDetailPageView(String entityType, String facilityId) {
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        track(new SHDREventModel.ExperienceDetailPageView(entityType, facilityId));
    }

    public final void trackReviewAndConfirmBookClick(String partyNumber, String facilityName, String facilityId, String facilityType, String timeSlot) {
        Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
        track(new SHDREventModel.ReviewAndConfirmBookClick(partyNumber, facilityName, (String) StringsKt.split$default((CharSequence) facilityId, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null).get(0), facilityType, timeSlot));
    }

    public final void trackReviewAndConfirmBookSuccess(String partyNumber, String facilityName, String facilityId, String facilityType, String timeSlot) {
        Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
        track(new SHDREventModel.ReviewAndConfirmBookSuccess(partyNumber, facilityName, (String) StringsKt.split$default((CharSequence) facilityId, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null).get(0), facilityType, timeSlot));
    }

    public final void trackReviewAndConfirmPageView() {
        track(SHDREventModel.ReviewAndConfirmPageView.INSTANCE);
    }

    public final void trackReviewAndConfirmPopupHomeClick(String title, String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        track(new SHDREventModel.ReviewAndConfirmPopupHomeClick(title, message));
    }

    public final void trackReviewAndConfirmPopupMyPlanClick(String title, String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        track(new SHDREventModel.ReviewAndConfirmPopupMyPlanClick(title, message));
    }
}
