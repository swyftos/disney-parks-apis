package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import com.coroutines.MMEConstants;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.utils.DeepLinkUriParserUtils;
import com.disney.wdpro.eservices_ui.commons.utils.FacilityUtilsKt;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.resort.dto.Branding;
import com.disney.wdpro.eservices_ui.resort.dto.DTRDetails;
import com.disney.wdpro.eservices_ui.resort.dto.HelperDetails;
import com.disney.wdpro.eservices_ui.resort.dto.Link;
import com.disney.wdpro.eservices_ui.resort.dto.NextStep;
import com.disney.wdpro.eservices_ui.resort.dto.WelcomeMoment;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B!\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b#\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0016\u0010'\u001a\u00020\n8\u0012@\u0012X\u0092.¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\r\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/DirectToRoomAdapterPresenter;", "", "Lcom/disney/wdpro/commons/monitor/v;", "monitor", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "resortConfigurationHelper", "<init>", "(Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/DirectToRoomView;", "view", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", MMEConstants.ML_MODEL, "", "setViewAndModel", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/view/DirectToRoomView;Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "onModelError", "()V", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "dtrDetails", "showDirectToRoom$resort_ui_keyRelease", "(Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;)V", "showDirectToRoom", "onWelcomeMomentLinkTap", "onRestartAnimation", "reload", "onDtrReloadSuccess", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "onBrandingLinkTap", "()Lkotlin/Unit;", "Lcom/disney/wdpro/eservices_ui/resort/dto/Link;", "link", "onAncillaryLinkTap", "(Lcom/disney/wdpro/eservices_ui/resort/dto/Link;)Lkotlin/Unit;", "onNextStepLinkTap", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "dtrView", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/DirectToRoomView;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDirectToRoomAdapterPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DirectToRoomAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/resort/mvp/presenter/DirectToRoomAdapterPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1563#2:128\n1634#2,3:129\n1#3:132\n*S KotlinDebug\n*F\n+ 1 DirectToRoomAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/resort/mvp/presenter/DirectToRoomAdapterPresenter\n*L\n64#1:128\n64#1:129,3\n*E\n"})
public class DirectToRoomAdapterPresenter {

    @NotNull
    private final ResortAnalyticsUtils analyticsUtils;
    private DirectToRoomView dtrView;

    @Nullable
    private ResortReservationModel model;

    @NotNull
    private final v monitor;

    @NotNull
    private final ResortConfigurationHelper resortConfigurationHelper;

    @Inject
    public DirectToRoomAdapterPresenter(@NotNull v vVar, @NotNull ResortAnalyticsUtils resortAnalyticsUtils, @NotNull ResortConfigurationHelper resortConfigurationHelper) {
        Intrinsics.checkNotNullParameter(vVar, "monitor");
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(resortConfigurationHelper, "resortConfigurationHelper");
        this.monitor = vVar;
        this.analyticsUtils = resortAnalyticsUtils;
        this.resortConfigurationHelper = resortConfigurationHelper;
    }

    @Nullable
    public Unit onAncillaryLinkTap(@NotNull Link link) {
        ResortItem reservation;
        ResortItem reservation2;
        Intrinsics.checkNotNullParameter(link, "link");
        this.analyticsUtils.trackDTRAction(link.getAnalyticsAction(), this.model);
        String deepLink = link.getDeepLink();
        DirectToRoomView directToRoomView = null;
        if (deepLink != null) {
            ResortReservationModel resortReservationModel = this.model;
            String reservationNumber = (resortReservationModel == null || (reservation2 = resortReservationModel.getReservation()) == null) ? null : reservation2.getReservationNumber();
            ResortReservationModel resortReservationModel2 = this.model;
            String facilityId = FacilityUtilsKt.getFacilityId((resortReservationModel2 == null || (reservation = resortReservationModel2.getReservation()) == null) ? null : reservation.getFacilityId());
            ResortConfigurationModel.DTRToggles dtrToggles = this.resortConfigurationHelper.getDtrToggles();
            String facilityId2 = FacilityUtilsKt.getFacilityId(dtrToggles != null ? dtrToggles.getLearnMoreFacilityIdDTR() : null);
            ResortConfigurationModel.DigitalKeyToggles digitalKeyToggles = this.resortConfigurationHelper.getDigitalKeyToggles();
            String deepLinkUri = DeepLinkUriParserUtils.getDeepLinkUri(deepLink, reservationNumber, facilityId, facilityId2, FacilityUtilsKt.getFacilityId(digitalKeyToggles != null ? digitalKeyToggles.getDigitalKeyLearnMoreFacilityId() : null));
            if (deepLinkUri != null) {
                DirectToRoomView directToRoomView2 = this.dtrView;
                if (directToRoomView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dtrView");
                } else {
                    directToRoomView = directToRoomView2;
                }
                return directToRoomView.onAncillaryLinkTap(deepLinkUri);
            }
        }
        return null;
    }

    @Nullable
    public Unit onBrandingLinkTap() {
        DTRDetails dtrDetails;
        Branding branding;
        ResortReservationModel resortReservationModel = this.model;
        DirectToRoomView directToRoomView = null;
        if (resortReservationModel != null && (dtrDetails = resortReservationModel.getDtrDetails()) != null && (branding = dtrDetails.getBranding()) != null) {
            this.analyticsUtils.trackDTRAction(branding.getAnalyticsAction(), this.model);
            String videoURL = branding.getVideoURL();
            if (videoURL != null) {
                DirectToRoomView directToRoomView2 = this.dtrView;
                if (directToRoomView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dtrView");
                } else {
                    directToRoomView = directToRoomView2;
                }
                return directToRoomView.onBrandingLinkTap(DeepLinkUriParserUtils.addPrefixForVideoURLDeeplink(videoURL));
            }
        }
        return null;
    }

    public void onDtrReloadSuccess(@Nullable ResortReservationModel model) {
        if ((model != null ? model.getDtrDetails() : null) == null) {
            DTRDetails dtrDetails = model != null ? model.getDtrDetails() : null;
            Intrinsics.checkNotNull(dtrDetails);
            if (dtrDetails.isEmpty()) {
                DTRDetails dtrDetails2 = model.getDtrDetails();
                Intrinsics.checkNotNull(dtrDetails2);
                if (!dtrDetails2.isValidRequiredData()) {
                    return;
                }
            }
        }
        this.model = model;
        DTRDetails dtrDetails3 = model != null ? model.getDtrDetails() : null;
        Intrinsics.checkNotNull(dtrDetails3);
        showDirectToRoom$resort_ui_keyRelease(dtrDetails3);
    }

    public void onModelError() {
        DirectToRoomView directToRoomView = this.dtrView;
        if (directToRoomView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dtrView");
            directToRoomView = null;
        }
        DirectToRoomView.clear$default(directToRoomView, false, 1, null);
        Unit unit = Unit.INSTANCE;
        ResortReservationModel resortReservationModel = this.model;
        if (resortReservationModel != null) {
            DirectToRoomView directToRoomView2 = this.dtrView;
            if (directToRoomView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dtrView");
                directToRoomView2 = null;
            }
            resortReservationModel.setDtrError(directToRoomView2.getDTRError());
        }
        wm.a.b bVarR = this.monitor.r();
        boolean zB = bVarR != null ? bVarR.b() : false;
        if (zB) {
            ResortAnalyticsUtils resortAnalyticsUtils = this.analyticsUtils;
            String name = getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            resortAnalyticsUtils.trackDTRRetryErrorState(name, this.model);
        } else {
            ResortAnalyticsUtils resortAnalyticsUtils2 = this.analyticsUtils;
            String name2 = getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            resortAnalyticsUtils2.trackDTRHardErrorState(name2, this.model);
        }
        DirectToRoomView directToRoomView3 = this.dtrView;
        if (directToRoomView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dtrView");
            directToRoomView3 = null;
        }
        ResortReservationModel resortReservationModel2 = this.model;
        directToRoomView3.showError(zB, resortReservationModel2 != null ? resortReservationModel2.getDtrError() : null);
    }

    @Nullable
    public Unit onNextStepLinkTap() {
        DTRDetails dtrDetails;
        NextStep nextStep;
        ResortItem reservation;
        ResortReservationModel resortReservationModel = this.model;
        DirectToRoomView directToRoomView = null;
        if (resortReservationModel != null && (dtrDetails = resortReservationModel.getDtrDetails()) != null && (nextStep = dtrDetails.getNextStep()) != null) {
            this.analyticsUtils.trackDTRAction(nextStep.getAnalyticsAction(), this.model);
            String deepLink = nextStep.getDeepLink();
            if (deepLink != null) {
                ResortReservationModel resortReservationModel2 = this.model;
                String deepLinkUri$default = DeepLinkUriParserUtils.getDeepLinkUri$default(deepLink, (resortReservationModel2 == null || (reservation = resortReservationModel2.getReservation()) == null) ? null : reservation.getReservationNumber(), (String) null, (String) null, (String) null, 28, (Object) null);
                if (deepLinkUri$default != null) {
                    DirectToRoomView directToRoomView2 = this.dtrView;
                    if (directToRoomView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dtrView");
                    } else {
                        directToRoomView = directToRoomView2;
                    }
                    return directToRoomView.onNextStepLinkTap(deepLinkUri$default);
                }
            }
        }
        return null;
    }

    public void onRestartAnimation() {
        DirectToRoomView directToRoomView = this.dtrView;
        if (directToRoomView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dtrView");
            directToRoomView = null;
        }
        directToRoomView.restartAnimation();
    }

    public void onWelcomeMomentLinkTap() {
        DTRDetails dtrDetails;
        DirectToRoomView directToRoomView = this.dtrView;
        if (directToRoomView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dtrView");
            directToRoomView = null;
        }
        directToRoomView.onWelcomeMomentLinkTap();
        Unit unit = Unit.INSTANCE;
        ResortReservationModel resortReservationModel = this.model;
        if (resortReservationModel != null && (dtrDetails = resortReservationModel.getDtrDetails()) != null) {
            dtrDetails.getWelcomeMoment();
        }
        this.analyticsUtils.trackDTRViewWelcomeMomentLinkAction(this.model);
    }

    public void reload() {
        DirectToRoomView directToRoomView = this.dtrView;
        DirectToRoomView directToRoomView2 = null;
        if (directToRoomView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dtrView");
            directToRoomView = null;
        }
        DirectToRoomView.clear$default(directToRoomView, false, 1, null);
        DirectToRoomView directToRoomView3 = this.dtrView;
        if (directToRoomView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dtrView");
        } else {
            directToRoomView2 = directToRoomView3;
        }
        directToRoomView2.showLoading();
        this.analyticsUtils.trackDTRTryAgainErrorAction(this.model);
        onModelError();
    }

    public void setViewAndModel(@NotNull DirectToRoomView view, @Nullable ResortReservationModel model) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.dtrView = view;
        this.model = model;
        DirectToRoomView directToRoomView = null;
        if (model == null || !model.isDTREnable()) {
            DirectToRoomView directToRoomView2 = this.dtrView;
            if (directToRoomView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dtrView");
            } else {
                directToRoomView = directToRoomView2;
            }
            directToRoomView.clear(model != null && model.isDTREnable());
            return;
        }
        if (model.getDtrDetails() != null) {
            DTRDetails dtrDetails = model.getDtrDetails();
            Boolean boolValueOf = dtrDetails != null ? Boolean.valueOf(dtrDetails.isEmpty()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue()) {
                DTRDetails dtrDetails2 = model.getDtrDetails();
                Intrinsics.checkNotNull(dtrDetails2);
                if (dtrDetails2.isValidRequiredData()) {
                    DTRDetails dtrDetails3 = model.getDtrDetails();
                    Intrinsics.checkNotNull(dtrDetails3);
                    showDirectToRoom$resort_ui_keyRelease(dtrDetails3);
                    return;
                }
            }
        }
        onModelError();
    }

    public void showDirectToRoom$resort_ui_keyRelease(@NotNull DTRDetails dtrDetails) {
        Intrinsics.checkNotNullParameter(dtrDetails, "dtrDetails");
        DirectToRoomView directToRoomView = this.dtrView;
        if (directToRoomView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dtrView");
            directToRoomView = null;
        }
        ResortReservationModel resortReservationModel = this.model;
        if (resortReservationModel != null) {
            resortReservationModel.updateDTR(dtrDetails);
        }
        DirectToRoomView.clear$default(directToRoomView, false, 1, null);
        WelcomeMoment welcomeMoment = dtrDetails.getWelcomeMoment();
        if (welcomeMoment != null) {
            this.analyticsUtils.trackDTRViewWelcomeMomentAction(this.model);
            directToRoomView.showWelcomeMoment(welcomeMoment);
        }
        List listListOf = CollectionsKt.listOf(new Object[]{dtrDetails.getBranding(), dtrDetails.getNextStep(), dtrDetails.getLinks()});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        for (Object obj : listListOf) {
            if (obj == null) {
                return;
            } else {
                arrayList.add(obj);
            }
        }
        directToRoomView.showHelperDetails(new HelperDetails(dtrDetails.getBranding(), dtrDetails.getLinks(), dtrDetails.getNextStep()));
        this.analyticsUtils.trackDTRHubStatusAction(this.model);
    }
}
