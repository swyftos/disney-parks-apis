package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import android.content.Context;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfo;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetExternalView;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u001a\u001a\u00020\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J$\u0010\u001b\u001a\u00020\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ$\u0010\u001f\u001a\u00020\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u000e\u0010 \u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0011R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/OlciWidgetExternalPresenter;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/OlciWidgetPresenter;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "context", "Landroid/content/Context;", "resortAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "resortCardInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfoManager;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfoManager;)V", "_view", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/OlciWidgetExternalView;", "value", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "setResortItem", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "setExternalView", "", "view", "init", "trackOlciCtaAnalytics", uy.c.CATEGORY, "", "action", "trackDoorUnlockButton", "getResortCardState", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOlciWidgetExternalPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OlciWidgetExternalPresenter.kt\ncom/disney/wdpro/eservices_ui/resort/mvp/presenter/OlciWidgetExternalPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
public final class OlciWidgetExternalPresenter extends OlciWidgetPresenter {

    @Nullable
    private OlciWidgetExternalView _view;

    @Nullable
    private ResortItem resortItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OlciWidgetExternalPresenter(@NotNull AccessManager accessManager, @NotNull DateTimeUtils dateTimeUtils, @NotNull Context context, @NotNull ResortAnalyticsUtils resortAnalyticsUtils, @NotNull ResortCardInfoManager resortCardInfoManager) {
        super(dateTimeUtils, context, accessManager, resortAnalyticsUtils, resortCardInfoManager);
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "resortAnalyticsUtils");
        Intrinsics.checkNotNullParameter(resortCardInfoManager, "resortCardInfoManager");
        setResortCardInfoManager(resortCardInfoManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getResortCardState$lambda$0(final OlciWidgetExternalPresenter olciWidgetExternalPresenter, final ResortItem resortItem, String str, ResortCardInfo resortCardInfo) {
        String strAsEServicesGlueText;
        String mainCtaAnalyticsAction;
        Intrinsics.checkNotNullParameter(str, "state");
        olciWidgetExternalPresenter.setResortCardInfo(resortCardInfo);
        if (Intrinsics.areEqual(str, "roomAssigned")) {
            ResortCardInfo resortCardInfo2 = olciWidgetExternalPresenter.getResortCardInfo();
            if (resortCardInfo2 == null || (strAsEServicesGlueText = resortCardInfo2.getMainCtaText()) == null) {
                strAsEServicesGlueText = GlueTextUtilKt.asEServicesGlueText(olciWidgetExternalPresenter.getContext().getString(R.string.unlock_door));
            }
            ResortCardInfo resortCardInfo3 = olciWidgetExternalPresenter.getResortCardInfo();
            if (resortCardInfo3 == null || (mainCtaAnalyticsAction = resortCardInfo3.getMainCtaAnalyticsAction()) == null) {
                mainCtaAnalyticsAction = "UnlockDoor";
            }
            OlciWidgetExternalView olciWidgetExternalView = olciWidgetExternalPresenter._view;
            if (olciWidgetExternalView != null) {
                olciWidgetExternalView.showUnlockDoorWidget(strAsEServicesGlueText, mainCtaAnalyticsAction);
                olciWidgetExternalView.hideLoading();
            }
        } else if (Intrinsics.areEqual(str, "olci_error")) {
            OlciWidgetExternalView olciWidgetExternalView2 = olciWidgetExternalPresenter._view;
            if (olciWidgetExternalView2 != null) {
                olciWidgetExternalView2.showError(new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.mvp.presenter.b
                    public final Object invoke() {
                        return OlciWidgetExternalPresenter.getResortCardState$lambda$0$1(this.a, resortItem);
                    }
                });
            }
        } else {
            olciWidgetExternalPresenter.setResortItem(null);
            super.setView(olciWidgetExternalPresenter._view);
            super.setResortCardInfo(olciWidgetExternalPresenter.getResortCardInfo());
            super.setResortItem(resortItem);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getResortCardState$lambda$0$1(OlciWidgetExternalPresenter olciWidgetExternalPresenter, ResortItem resortItem) {
        olciWidgetExternalPresenter.init(resortItem);
        return Unit.INSTANCE;
    }

    public final void getResortCardState(@NotNull final ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        getResortCardInfoManager().getResortCardState(resortItem, new Function2() { // from class: com.disney.wdpro.eservices_ui.resort.mvp.presenter.a
            public final Object invoke(Object obj, Object obj2) {
                return OlciWidgetExternalPresenter.getResortCardState$lambda$0(this.a, resortItem, (String) obj, (ResortCardInfo) obj2);
            }
        });
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.presenter.OlciWidgetPresenter
    @Nullable
    public ResortItem getResortItem() {
        return this.resortItem;
    }

    public final void init(@Nullable ResortItem resortItem) {
        OlciWidgetExternalView olciWidgetExternalView = this._view;
        if (olciWidgetExternalView != null) {
            olciWidgetExternalView.showLoading();
        }
        if (resortItem != null) {
            getResortCardState(resortItem);
        }
    }

    public final void setExternalView(@Nullable OlciWidgetExternalView view) {
        this._view = view;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.presenter.OlciWidgetPresenter
    public void setResortItem(@Nullable ResortItem resortItem) {
        if (resortItem != null) {
            this.resortItem = resortItem;
            init(resortItem);
        }
    }

    public final void trackDoorUnlockButton(@Nullable ResortItem resortItem, @Nullable String category, @Nullable String action) {
        getResortAnalyticsUtils().trackDigitalKeyCTAButton(resortItem, category, action);
    }

    public final void trackOlciCtaAnalytics(@Nullable ResortItem resortItem, @Nullable String category, @Nullable String action) {
        getResortAnalyticsUtils().trackOlciCtaAnalytics(resortItem, category, action);
    }
}
