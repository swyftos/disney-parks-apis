package com.go.disney.disneycruise.onboard.settings;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.model.VirtualGuestServicesInfo;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: VirtualGuestServicesManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/settings/VirtualGuestServicesManager;", "", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "settings", "Lcom/go/disney/disneycruise/onboard/settings/VirtualGuestServicesChatSettings;", "<init>", "(Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;Lcom/go/disney/disneycruise/onboard/settings/VirtualGuestServicesChatSettings;)V", "getSettings", "()Lcom/go/disney/disneycruise/onboard/settings/VirtualGuestServicesChatSettings;", "getDeskContacts", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/onboard/settings/OnVirtualGuestServicesListener;", "isEnabled", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualGuestServicesManager {
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final GuestData guestData;
    private final VirtualGuestServicesChatSettings settings;

    public VirtualGuestServicesManager(GuestData guestData, AssemblyServiceApiClient assemblyServiceApiClient, VirtualGuestServicesChatSettings virtualGuestServicesChatSettings) {
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(virtualGuestServicesChatSettings, "settings");
        this.guestData = guestData;
        this.assemblyServiceApiClient = assemblyServiceApiClient;
        this.settings = virtualGuestServicesChatSettings;
    }

    public final VirtualGuestServicesChatSettings getSettings() {
        return this.settings;
    }

    public final void getDeskContacts(final OnVirtualGuestServicesListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (isEnabled()) {
            this.assemblyServiceApiClient.fetchVirtualGuestServicesContacts(new Callback<VirtualGuestServicesInfo>() { // from class: com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesManager.getDeskContacts.1
                public void onFailure(Call<VirtualGuestServicesInfo> call, Throwable t) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t, "t");
                    listener.onFailed();
                }

                public void onResponse(Call<VirtualGuestServicesInfo> call, Response<VirtualGuestServicesInfo> response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (!response.isSuccessful() || response.body() == null) {
                        response = null;
                    }
                    if (response != null) {
                        listener.onSuccess((VirtualGuestServicesInfo) response.body());
                    } else {
                        listener.onFailed();
                    }
                }
            });
        }
    }

    public final boolean isEnabled() {
        return this.guestData.isAuthenticated() && this.settings.isFeatureEnabled() && this.guestData.canChatWithCrewMember();
    }
}
