package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import android.app.Activity;
import android.net.Uri;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.olci.mvp.model.ServiceYourWayModel;
import com.disney.wdpro.eservices_ui.olci.mvp.view.ServiceYourWayView;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.ServiceYourWayListener;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import gp.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J2\u0010\u0017\u001a\u0004\u0018\u00010\u00112!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00110\u0019H\u0002¢\u0006\u0002\u0010\u001cJ\r\u0010\u001d\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u001eJ\r\u0010\u001f\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u001eJ\u0012\u0010 \u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0014H\u0016J\u0015\u0010%\u001a\u0004\u0018\u00010\u00112\u0006\u0010&\u001a\u00020\"¢\u0006\u0002\u0010'J\u0010\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020*H\u0007J\u000e\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020\u00112\u0006\u0010,\u001a\u00020-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditServiceYourWayPresenter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/ServiceYourWayListener;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/ServiceYourWayModel;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/model/ServiceYourWayModel;)V", "getModel", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/model/ServiceYourWayModel;", "view", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/ServiceYourWayView;", "getView", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/view/ServiceYourWayView;", "setView", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/view/ServiceYourWayView;)V", "trackCategory", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils$SYWCategory;", "loadData", "", "updateDailyHousekeeping", "dailyHousekeeping", "", "activity", "Landroid/app/Activity;", "activityNotNull", "exec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "(Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;", "onStandardTap", "()Lkotlin/Unit;", "onNoHouseKeepingTap", "onLearnMoreAboutServiceYourWayTap", "url", "", "onAdditionalDetailsTap", "isExpanded", "onEditServiceYourWayVisible", "classSimpleName", "(Ljava/lang/String;)Lkotlin/Unit;", "onFinderItemRetrieved", MMEConstants.CUSTOM_INFO_LOG, "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$FinderItemEvent;", "register", "bus", "Lcom/squareup/otto/StickyEventBus;", "unregister", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditServiceYourWayPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditServiceYourWayPresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditServiceYourWayPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1#2:89\n*E\n"})
public final class EditServiceYourWayPresenter implements ServiceYourWayListener {
    public static final int $stable = 8;

    @NotNull
    private final ServiceYourWayModel model;

    @NotNull
    private final OlciAnalyticsUtils.SYWCategory trackCategory;

    @Nullable
    private ServiceYourWayView view;

    @Inject
    public EditServiceYourWayPresenter(@NotNull ServiceYourWayModel serviceYourWayModel) {
        Intrinsics.checkNotNullParameter(serviceYourWayModel, MMEConstants.ML_MODEL);
        this.model = serviceYourWayModel;
        this.trackCategory = OlciAnalyticsUtils.SYWCategory.EDIT;
    }

    private final Unit activityNotNull(Function1<? super Activity, Unit> exec) {
        Activity activity;
        ServiceYourWayView serviceYourWayView = this.view;
        if (serviceYourWayView == null || (activity = serviceYourWayView.getActivity()) == null) {
            return null;
        }
        exec.invoke(activity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAdditionalDetailsTap$lambda$0(EditServiceYourWayPresenter editServiceYourWayPresenter, boolean z, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        editServiceYourWayPresenter.model.trackServiceYourWayEvent(activity, z ? OlciAnalyticsUtils.SYWEvent.ADDITIONAL_COL_TAP : OlciAnalyticsUtils.SYWEvent.ADDITIONAL_EXP_TAP, editServiceYourWayPresenter.trackCategory);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onEditServiceYourWayVisible$lambda$0(EditServiceYourWayPresenter editServiceYourWayPresenter, String str, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        editServiceYourWayPresenter.model.trackServiceYourWayStateEdit(str, activity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onLearnMoreAboutServiceYourWayTap$lambda$0(EditServiceYourWayPresenter editServiceYourWayPresenter, String str, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ServiceYourWayView serviceYourWayView = editServiceYourWayPresenter.view;
        if (serviceYourWayView != null) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            serviceYourWayView.openWebPage(uri);
        }
        editServiceYourWayPresenter.model.trackServiceYourWayEvent(activity, OlciAnalyticsUtils.SYWEvent.LEARN_MORE_TAP, editServiceYourWayPresenter.trackCategory);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onNoHouseKeepingTap$lambda$0(EditServiceYourWayPresenter editServiceYourWayPresenter, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        editServiceYourWayPresenter.model.trackServiceYourWayEvent(activity, OlciAnalyticsUtils.SYWEvent.EDIT_REDUCED_TAP, editServiceYourWayPresenter.trackCategory);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onStandardTap$lambda$0(EditServiceYourWayPresenter editServiceYourWayPresenter, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        editServiceYourWayPresenter.model.trackServiceYourWayEvent(activity, OlciAnalyticsUtils.SYWEvent.EDIT_STANDARD_TAP, editServiceYourWayPresenter.trackCategory);
        return Unit.INSTANCE;
    }

    @NotNull
    public final ServiceYourWayModel getModel() {
        return this.model;
    }

    @Nullable
    public final ServiceYourWayView getView() {
        return this.view;
    }

    public final void loadData() {
        ServiceYourWayView serviceYourWayView = this.view;
        if (serviceYourWayView != null) {
            serviceYourWayView.setViewModel(this.model.getServiceYourWayModel(serviceYourWayView.getActivity()));
            serviceYourWayView.setContent();
            serviceYourWayView.setServiceYourWayOptIn();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.ServiceYourWayListener
    public void onAdditionalDetailsTap(final boolean isExpanded) {
        activityNotNull(new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.mvp.presenter.e
            public final Object invoke(Object obj) {
                return EditServiceYourWayPresenter.onAdditionalDetailsTap$lambda$0(this.a, isExpanded, (Activity) obj);
            }
        });
    }

    @Nullable
    public final Unit onEditServiceYourWayVisible(@NotNull final String classSimpleName) {
        Intrinsics.checkNotNullParameter(classSimpleName, "classSimpleName");
        return activityNotNull(new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.mvp.presenter.b
            public final Object invoke(Object obj) {
                return EditServiceYourWayPresenter.onEditServiceYourWayVisible$lambda$0(this.a, classSimpleName, (Activity) obj);
            }
        });
    }

    @Subscribe
    public final void onFinderItemRetrieved(@NotNull CommonsManager.FinderItemEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        ServiceYourWayView serviceYourWayView = this.view;
        if (serviceYourWayView != null) {
            Object payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            serviceYourWayView.navigateToFinderDetailWithFacility((x) payload);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.ServiceYourWayListener
    public void onLearnMoreAboutServiceYourWayTap(@Nullable final String url) {
        activityNotNull(new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.mvp.presenter.a
            public final Object invoke(Object obj) {
                return EditServiceYourWayPresenter.onLearnMoreAboutServiceYourWayTap$lambda$0(this.a, url, (Activity) obj);
            }
        });
    }

    @Nullable
    public final Unit onNoHouseKeepingTap() {
        return activityNotNull(new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.mvp.presenter.d
            public final Object invoke(Object obj) {
                return EditServiceYourWayPresenter.onNoHouseKeepingTap$lambda$0(this.a, (Activity) obj);
            }
        });
    }

    @Nullable
    public final Unit onStandardTap() {
        return activityNotNull(new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.mvp.presenter.c
            public final Object invoke(Object obj) {
                return EditServiceYourWayPresenter.onStandardTap$lambda$0(this.a, (Activity) obj);
            }
        });
    }

    public final void register(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.register(this);
    }

    public final void setView(@Nullable ServiceYourWayView serviceYourWayView) {
        this.view = serviceYourWayView;
    }

    public final void unregister(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.unregister(this);
    }

    public final void updateDailyHousekeeping(boolean dailyHousekeeping, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ServiceYourWayView serviceYourWayView = this.view;
        if (serviceYourWayView != null) {
            this.model.saveDailyHousekeeping(dailyHousekeeping, activity);
            serviceYourWayView.goBack();
        }
    }
}
