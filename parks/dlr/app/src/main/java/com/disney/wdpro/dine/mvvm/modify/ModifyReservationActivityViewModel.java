package com.disney.wdpro.dine.mvvm.modify;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.dine.di.DineBookingModule;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.n;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001a\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;", "Lcom/disney/wdpro/facilityui/manager/n;", "syncFacilityManager", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "getModifySession", "()Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifySession", "", "startFlow", "(Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;)V", "", "isDineEnabled", "()Z", "", "facilityId", "isPrepaidDineTSREnabled", "(Ljava/lang/String;)Z", "isDinePackageEnabled", "isDineShowEnabled", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyReservationActivityViewModel extends r1 implements ModifySession.ModifySessionProvider {

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private ModifySession modifySession;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final n syncFacilityManager;

    @Inject
    public ModifyReservationActivityViewModel(@Named(DineBookingModule.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull n nVar, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(nVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.syncFacilityManager = nVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.model.ModifySession.ModifySessionProvider
    @NotNull
    public ModifySession getModifySession() {
        ModifySession modifySession = this.modifySession;
        if (modifySession != null) {
            return modifySession;
        }
        Intrinsics.throwUninitializedPropertyAccessException("modifySession");
        return null;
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

    public final void startFlow(@NotNull ModifySession modifySession) {
        Intrinsics.checkNotNullParameter(modifySession, "modifySession");
        this.modifySession = modifySession;
    }
}
