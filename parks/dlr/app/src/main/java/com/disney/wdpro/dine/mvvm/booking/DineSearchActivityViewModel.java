package com.disney.wdpro.dine.mvvm.booking;

import android.content.Intent;
import androidx.lifecycle.r0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.dine.di.DineBookingModule;
import com.disney.wdpro.dine.mvvm.booking.search.SearchFilterState;
import com.disney.wdpro.dine.mvvm.booking.search.WalkUpState;
import com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.n;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;
import ro.q;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0016\u001a\u00020\u0010\"\n\b\u0000\u0010\u0014\u0018\u0001*\u00020\u00132\u0006\u0010\u0015\u001a\u00028\u0000H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0012J\r\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0012J\u0015\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u0012J\r\u0010\u001f\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010\u0012J'\u0010%\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0010H\u0007¢\u0006\u0004\b'\u0010\u0012J\u0015\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\u00102\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020(¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020(2\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020(2\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u00020(2\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b7\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010;R \u0010=\u001a\b\u0012\u0004\u0012\u00020\u00130<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R \u0010B\u001a\b\u0012\u0004\u0012\u00020A0<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\bC\u0010@¨\u0006D"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/DineSearchActivityViewModel;", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/BaseViewModel;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/booking/BookingFlowNavigator;", "navigator", "Lcom/disney/wdpro/facilityui/manager/n;", "syncFacilityManager", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;Lcom/disney/wdpro/dine/mvvm/booking/BookingFlowNavigator;Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)V", "", "passBackPress", "()V", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;", "T", "newFilterState", "changeFilterState", "(Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;)V", "onOpenFilter", "onCloseFilter", "Lro/q;", "filter", "onApplyFilter", "(Lro/q;)V", "onClearFilter", "closeFilterOrNavigateBack", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onUserInteraction", "", "isEnableInputWidgets", "onLoadingState", "(Z)V", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "item", "onResultCardSelected", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "isDineEnabled", "()Z", "", "facilityId", "isPrepaidDineTSREnabled", "(Ljava/lang/String;)Z", "isDinePackageEnabled", "isDineShowEnabled", "Lcom/disney/wdpro/dine/mvvm/booking/BookingFlowNavigator;", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Landroidx/lifecycle/r0;", "filterStateLiveData", "Landroidx/lifecycle/r0;", "getFilterStateLiveData$dine_ui_release", "()Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/dine/mvvm/booking/search/WalkUpState;", "walkUpStateLiveData", "getWalkUpStateLiveData$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineSearchActivityViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineSearchActivityViewModel.kt\ncom/disney/wdpro/dine/mvvm/booking/DineSearchActivityViewModel\n*L\n1#1,150:1\n64#1,4:151\n64#1,4:155\n64#1,4:159\n*S KotlinDebug\n*F\n+ 1 DineSearchActivityViewModel.kt\ncom/disney/wdpro/dine/mvvm/booking/DineSearchActivityViewModel\n*L\n44#1:151,4\n48#1:155,4\n56#1:159,4\n*E\n"})
public final class DineSearchActivityViewModel extends BaseViewModel {

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final r0<SearchFilterState> filterStateLiveData;

    @NotNull
    private final BookingFlowNavigator navigator;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final n syncFacilityManager;

    @NotNull
    private final r0<WalkUpState> walkUpStateLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public DineSearchActivityViewModel(@NotNull StickyEventBus stickyEventBus, @NotNull DineDateTimeResourceWrapper dineDateTimeResourceWrapper, @NotNull BookingFlowNavigator bookingFlowNavigator, @Named(DineBookingModule.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull n nVar, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        super(stickyEventBus, dineDateTimeResourceWrapper);
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(dineDateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(bookingFlowNavigator, "navigator");
        Intrinsics.checkNotNullParameter(nVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.navigator = bookingFlowNavigator;
        this.syncFacilityManager = nVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.filterStateLiveData = new r0<>();
        this.walkUpStateLiveData = new r0<>();
    }

    private final /* synthetic */ <T extends SearchFilterState> void changeFilterState(T newFilterState) {
        Object value = this.filterStateLiveData.getValue();
        Intrinsics.reifiedOperationMarker(3, "T");
        if (value instanceof SearchFilterState) {
            return;
        }
        this.filterStateLiveData.setValue(newFilterState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onUserInteraction$lambda$0(DineSearchActivityViewModel dineSearchActivityViewModel) {
        dineSearchActivityViewModel.navigator.exitFlow();
        return Unit.INSTANCE;
    }

    private final void passBackPress() {
        this.filterStateLiveData.setValue(SearchFilterState.PassBackPress.INSTANCE);
    }

    public final void closeFilterOrNavigateBack() {
        SearchFilterState searchFilterState = (SearchFilterState) this.filterStateLiveData.getValue();
        if (searchFilterState == null || Intrinsics.areEqual(searchFilterState, SearchFilterState.FilterClose.INSTANCE) || Intrinsics.areEqual(searchFilterState, SearchFilterState.PassBackPress.INSTANCE)) {
            passBackPress();
        } else {
            onCloseFilter();
        }
    }

    @NotNull
    public final r0<SearchFilterState> getFilterStateLiveData$dine_ui_release() {
        return this.filterStateLiveData;
    }

    @NotNull
    public final r0<WalkUpState> getWalkUpStateLiveData$dine_ui_release() {
        return this.walkUpStateLiveData;
    }

    public final boolean isDineEnabled() {
        return Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableDineBooking"), Boolean.TRUE) && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDineBooking"), false);
    }

    public final boolean isDinePackageEnabled(@Nullable String facilityId) {
        if (facilityId == null || !StringsKt.contains((CharSequence) facilityId, (CharSequence) DineConstants.DINING_EVENT_ENTITY_TYPE, true)) {
            return true;
        }
        return this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDinePackage"), false);
    }

    public final boolean isDineShowEnabled(@Nullable String facilityId) {
        if (facilityId == null || !StringsKt.contains((CharSequence) facilityId, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
            return true;
        }
        return this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDineShow"), false);
    }

    public final boolean isPrepaidDineTSREnabled(@Nullable String facilityId) {
        Facility facility;
        if (facilityId == null || !StringsKt.contains$default((CharSequence) facilityId, (CharSequence) DineConstants.RESTAURANT_ENTITY_TYPE, false, 2, (Object) null)) {
            return true;
        }
        n.e eVarJ = this.syncFacilityManager.j(facilityId);
        if (eVarJ.isSuccess() && (facility = (Facility) eVarJ.getPayload()) != null && facility.isPrePaid()) {
            return facility.isPrePaid() && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForPrepaidDine"), false);
        }
        return true;
    }

    public final void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 1110) {
            if (resultCode == -1) {
                this.navigator.exitFlow();
            } else {
                this.navigator.navigateBackToBeginning();
            }
        }
    }

    public final void onApplyFilter(@NotNull q filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.filterStateLiveData.setValue(new SearchFilterState.FilterApply(filter));
    }

    public final void onClearFilter() {
        SearchFilterState.FilterClear filterClear = SearchFilterState.FilterClear.INSTANCE;
        if (this.filterStateLiveData.getValue() instanceof SearchFilterState.FilterClear) {
            return;
        }
        this.filterStateLiveData.setValue(filterClear);
    }

    public final void onCloseFilter() {
        SearchFilterState.FilterClose filterClose = SearchFilterState.FilterClose.INSTANCE;
        if (this.filterStateLiveData.getValue() instanceof SearchFilterState.FilterClose) {
            return;
        }
        this.filterStateLiveData.setValue(filterClose);
    }

    public final void onLoadingState(boolean isEnableInputWidgets) {
        this.walkUpStateLiveData.setValue(new WalkUpState.LoadingState(isEnableInputWidgets));
    }

    public final void onOpenFilter() {
        SearchFilterState.FilterOpen filterOpen = SearchFilterState.FilterOpen.INSTANCE;
        if (this.filterStateLiveData.getValue() instanceof SearchFilterState.FilterOpen) {
            return;
        }
        this.filterStateLiveData.setValue(filterOpen);
    }

    public final void onResultCardSelected(@NotNull WalkUpSearchResultDA.Model item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.walkUpStateLiveData.setValue(new WalkUpState.ResultCardSelected(item));
    }

    @t0(u.a.ON_RESUME)
    public final void onUserInteraction() {
        onUserIdleMaxReached$dine_ui_release(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.e
            public final Object invoke() {
                return DineSearchActivityViewModel.onUserInteraction$lambda$0(this.a);
            }
        });
    }
}
