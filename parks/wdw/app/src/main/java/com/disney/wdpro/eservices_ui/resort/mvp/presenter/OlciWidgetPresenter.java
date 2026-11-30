package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfo;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.StringktKt;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.utils.ResortCacheUtils;
import com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetView;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidget;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.service.model.resort.ResortItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ$\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020:2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010;\u001a\u000206H\u0002J\b\u0010<\u001a\u000206H\u0002J\u0010\u0010=\u001a\u0002062\b\u00103\u001a\u0004\u0018\u000104J \u0010>\u001a\u0002062\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010?\u001a\u0002082\b\u0010@\u001a\u0004\u0018\u000108J \u0010A\u001a\u0002062\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010?\u001a\u0002082\b\u0010@\u001a\u0004\u0018\u000108R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\tX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\u000bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/OlciWidgetPresenter;", "", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "context", "Landroid/content/Context;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "resortAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "resortCardInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfoManager;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfoManager;)V", "getDateTimeUtils", "()Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "getContext", "()Landroid/content/Context;", "getAccessManager", "()Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "getResortAnalyticsUtils", "()Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "getResortCardInfoManager", "()Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfoManager;", "setResortCardInfoManager", "(Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfoManager;)V", "value", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "setResortItem", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "resortCardInfo", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfo;", "getResortCardInfo", "()Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfo;", "setResortCardInfo", "(Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfo;)V", "resortIsDisneyOwned", "", "getResortIsDisneyOwned", "()Z", "setResortIsDisneyOwned", "(Z)V", "view", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/OlciWidgetView;", "getView", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/view/OlciWidgetView;", "setView", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/view/OlciWidgetView;)V", "olciWidgetListener", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidget$OlciWidgetListener;", "checkStatus", "", SelfEncodeViewModel.ENCODE_STATUS, "", "daysPendingUntilOlci", "", "showComplete", "showActive", "setOlciWidgetListener", "olciButtonClick", "pageKey", "action", "olciUpdateButtonClick", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class OlciWidgetPresenter {

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final Context context;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Nullable
    private OlciWidget.OlciWidgetListener olciWidgetListener;

    @NotNull
    private final ResortAnalyticsUtils resortAnalyticsUtils;

    @Nullable
    private ResortCardInfo resortCardInfo;

    @NotNull
    private ResortCardInfoManager resortCardInfoManager;
    private boolean resortIsDisneyOwned;

    @Nullable
    private ResortItem resortItem;

    @Nullable
    private OlciWidgetView view;

    @Inject
    public OlciWidgetPresenter(@NotNull DateTimeUtils dateTimeUtils, @NotNull Context context, @NotNull AccessManager accessManager, @NotNull ResortAnalyticsUtils resortAnalyticsUtils, @NotNull ResortCardInfoManager resortCardInfoManager) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "resortAnalyticsUtils");
        Intrinsics.checkNotNullParameter(resortCardInfoManager, "resortCardInfoManager");
        this.dateTimeUtils = dateTimeUtils;
        this.context = context;
        this.accessManager = accessManager;
        this.resortAnalyticsUtils = resortAnalyticsUtils;
        this.resortCardInfoManager = resortCardInfoManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _set_resortItem_$lambda$0(OlciWidgetPresenter olciWidgetPresenter, String str, int i, ResortItem resortItem) {
        olciWidgetPresenter.checkStatus(str, i, resortItem);
        OlciWidgetView olciWidgetView = olciWidgetPresenter.view;
        if (olciWidgetView != null) {
            olciWidgetView.hideLoading();
        }
        return Unit.INSTANCE;
    }

    private final void checkStatus(String status, int daysPendingUntilOlci, ResortItem resortItem) {
        if (status != null) {
            int iHashCode = status.hashCode();
            if (iHashCode == 35394935) {
                if (status.equals("PENDING")) {
                    String strAsEServicesGlueTextFormatted = GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getResources().getQuantityString(R.plurals.checkin_day_pending, daysPendingUntilOlci), new Object[]{Integer.valueOf(daysPendingUntilOlci)});
                    OlciWidgetView olciWidgetView = this.view;
                    if (olciWidgetView != null) {
                        olciWidgetView.showPending(strAsEServicesGlueTextFormatted);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iHashCode != 1383663147) {
                if (iHashCode == 1925346054 && status.equals("ACTIVE")) {
                    showActive();
                    return;
                }
                return;
            }
            if (status.equals(ResortCacheUtils.OLCI_COMPLETED_STATUS)) {
                if (this.dateTimeUtils.isOnGoingReservation(resortItem != null ? resortItem.getStartDateTime() : null, resortItem != null ? resortItem.getEndDateTime() : null)) {
                    return;
                }
                showComplete();
            }
        }
    }

    private final void showActive() {
        ResortCardInfo resortCardInfo = this.resortCardInfo;
        String strIsNullOrEmptyReturn = StringktKt.isNullOrEmptyReturn(resortCardInfo != null ? resortCardInfo.getMainCtaText() : null, GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.card_start_check_in)));
        ResortCardInfo resortCardInfo2 = this.resortCardInfo;
        String strIsNullOrEmptyReturn2 = StringktKt.isNullOrEmptyReturn(resortCardInfo2 != null ? resortCardInfo2.getMainCtaAnalyticsAction() : null, "StartCheckIn");
        ResortCardInfo resortCardInfo3 = this.resortCardInfo;
        String strIsNullOrEmptyReturn3 = StringktKt.isNullOrEmptyReturn(resortCardInfo3 != null ? resortCardInfo3.getExplanatoryText() : null, GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.dtr_checkin_text)));
        OlciWidgetView olciWidgetView = this.view;
        if (olciWidgetView != null) {
            olciWidgetView.showActive(strIsNullOrEmptyReturn3, strIsNullOrEmptyReturn, strIsNullOrEmptyReturn2);
        }
    }

    private final void showComplete() {
        ResortCardInfo resortCardInfo = this.resortCardInfo;
        String strIsNullOrEmptyReturn = StringktKt.isNullOrEmptyReturn(resortCardInfo != null ? resortCardInfo.getExplanatoryText() : null, GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.dtr_checkin_modify_check_in_headline)));
        ResortCardInfo resortCardInfo2 = this.resortCardInfo;
        String strIsNullOrEmptyReturn2 = StringktKt.isNullOrEmptyReturn(resortCardInfo2 != null ? resortCardInfo2.getMainCtaText() : null, GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.update_check_in)));
        ResortCardInfo resortCardInfo3 = this.resortCardInfo;
        String strIsNullOrEmptyReturn3 = StringktKt.isNullOrEmptyReturn(resortCardInfo3 != null ? resortCardInfo3.getMainCtaAnalyticsAction() : null, "UpdateCheckInAction");
        OlciWidgetView olciWidgetView = this.view;
        if (olciWidgetView != null) {
            olciWidgetView.showCompleted(strIsNullOrEmptyReturn, strIsNullOrEmptyReturn2, strIsNullOrEmptyReturn3);
        }
    }

    @NotNull
    protected final AccessManager getAccessManager() {
        return this.accessManager;
    }

    @NotNull
    protected final Context getContext() {
        return this.context;
    }

    @NotNull
    protected final DateTimeUtils getDateTimeUtils() {
        return this.dateTimeUtils;
    }

    @NotNull
    protected final ResortAnalyticsUtils getResortAnalyticsUtils() {
        return this.resortAnalyticsUtils;
    }

    @Nullable
    protected final ResortCardInfo getResortCardInfo() {
        return this.resortCardInfo;
    }

    @NotNull
    protected final ResortCardInfoManager getResortCardInfoManager() {
        return this.resortCardInfoManager;
    }

    public final boolean getResortIsDisneyOwned() {
        return this.resortIsDisneyOwned;
    }

    @Nullable
    public ResortItem getResortItem() {
        return this.resortItem;
    }

    @Nullable
    public final OlciWidgetView getView() {
        return this.view;
    }

    public final void olciButtonClick(@NotNull Context context, @NotNull String pageKey, @Nullable String action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        ResortItem resortItem = getResortItem();
        if (resortItem != null) {
            ResortCheckInActivity.Companion companion = ResortCheckInActivity.INSTANCE;
            String reservationNumber = resortItem.getReservationNumber();
            Intrinsics.checkNotNullExpressionValue(reservationNumber, "getReservationNumber(...)");
            Intent intentCreateIntentForCheckIn = companion.createIntentForCheckIn(context, reservationNumber, pageKey);
            intentCreateIntentForCheckIn.setFlags(268435456);
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intentCreateIntentForCheckIn).withAnimations(new SlidingUpAnimation()).m();
            this.resortAnalyticsUtils.trackOlciCtaAnalytics(resortItem, "ResortDetail", action);
            OlciWidget.OlciWidgetListener olciWidgetListener = this.olciWidgetListener;
            if (olciWidgetListener == null || olciWidgetListener == null) {
                return;
            }
            Intrinsics.checkNotNull(intentNavigationEntryM);
            olciWidgetListener.onOlciButtonClicked(intentNavigationEntryM);
        }
    }

    public final void olciUpdateButtonClick(@NotNull Context context, @NotNull String pageKey, @Nullable String action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        ResortItem resortItem = getResortItem();
        if (resortItem != null) {
            ResortCheckInActivity.Companion companion = ResortCheckInActivity.INSTANCE;
            String reservationNumber = resortItem.getReservationNumber();
            Intrinsics.checkNotNullExpressionValue(reservationNumber, "getReservationNumber(...)");
            Intent intentCreateIntentToUpdateCheckIn = companion.createIntentToUpdateCheckIn(context, reservationNumber, pageKey);
            intentCreateIntentToUpdateCheckIn.setFlags(268435456);
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intentCreateIntentToUpdateCheckIn).withAnimations(new SlidingUpAnimation()).m();
            this.resortAnalyticsUtils.trackOlciCtaAnalytics(resortItem, "ResortDetail", action);
            OlciWidget.OlciWidgetListener olciWidgetListener = this.olciWidgetListener;
            if (olciWidgetListener == null || olciWidgetListener == null) {
                return;
            }
            Intrinsics.checkNotNull(intentNavigationEntryM);
            olciWidgetListener.onOlciButtonClicked(intentNavigationEntryM);
        }
    }

    public final void setOlciWidgetListener(@Nullable OlciWidget.OlciWidgetListener olciWidgetListener) {
        this.olciWidgetListener = olciWidgetListener;
    }

    protected final void setResortCardInfo(@Nullable ResortCardInfo resortCardInfo) {
        this.resortCardInfo = resortCardInfo;
    }

    protected final void setResortCardInfoManager(@NotNull ResortCardInfoManager resortCardInfoManager) {
        Intrinsics.checkNotNullParameter(resortCardInfoManager, "<set-?>");
        this.resortCardInfoManager = resortCardInfoManager;
    }

    public final void setResortIsDisneyOwned(boolean z) {
        this.resortIsDisneyOwned = z;
    }

    public void setResortItem(@Nullable ResortItem resortItem) {
        this.resortItem = resortItem;
        this.resortCardInfoManager.getResortCardStatus(resortItem, this.resortCardInfo, new Function3() { // from class: com.disney.wdpro.eservices_ui.resort.mvp.presenter.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return OlciWidgetPresenter._set_resortItem_$lambda$0(this.a, (String) obj, ((Integer) obj2).intValue(), (ResortItem) obj3);
            }
        });
    }

    public final void setView(@Nullable OlciWidgetView olciWidgetView) {
        this.view = olciWidgetView;
    }
}
