package com.go.disney.disneycruise.onboard.data.muster;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.model.MusterDrillLandingPageResponse;
import com.go.disney.disneycruise.onboard.model.MusterDrillStation;
import com.go.disney.disneycruise.onboard.settings.MusterDrillSettings;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.net.SocketTimeoutException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: MusterDrillManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0014\u0010\u000f\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00100\rJ\u0016\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/muster/MusterDrillManager;", "", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "musterDrillSettings", "Lcom/go/disney/disneycruise/onboard/settings/MusterDrillSettings;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/onboard/settings/MusterDrillSettings;)V", "fetchMusterDrillStation", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/onboard/data/muster/OnMusterDrillListener;", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillStation;", "fetchMusterDrillLanding", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse;", "checkIn", "stationCode", "", "Lcom/go/disney/disneycruise/onboard/data/muster/OnMusterDrillCheckInListener;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MusterDrillManager {
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final GuestData guestData;
    private final MusterDrillSettings musterDrillSettings;

    @Inject
    public MusterDrillManager(AssemblyServiceApiClient assemblyServiceApiClient, GuestData guestData, MusterDrillSettings musterDrillSettings) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(musterDrillSettings, "musterDrillSettings");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
        this.guestData = guestData;
        this.musterDrillSettings = musterDrillSettings;
    }

    public final void fetchMusterDrillStation(final OnMusterDrillListener<MusterDrillStation> listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (this.guestData.isAuthenticated() && this.musterDrillSettings.isMusterDrillStationEnabled()) {
            this.assemblyServiceApiClient.fetchMusterDrillContent(new Callback<MusterDrillStation>() { // from class: com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager.fetchMusterDrillStation.1
                public void onFailure(Call<MusterDrillStation> call, Throwable t) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t, "t");
                    OnMusterDrillListener.onFailed$default(listener, null, null, 3, null);
                }

                public void onResponse(Call<MusterDrillStation> call, Response<MusterDrillStation> response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    OnMusterDrillListener<MusterDrillStation> onMusterDrillListener = listener;
                    int iCode = response.code();
                    if (iCode == 200) {
                        if (response.body() != null) {
                            OnMusterDrillListener.onSuccess$default(onMusterDrillListener, response.body(), null, 2, null);
                            return;
                        } else {
                            OnMusterDrillListener.onFailed$default(onMusterDrillListener, null, null, 3, null);
                            return;
                        }
                    }
                    if (iCode == 204) {
                        onMusterDrillListener.onNoContent();
                    } else if (iCode == 401) {
                        onMusterDrillListener.onUnauthorized();
                    } else {
                        if (iCode != 500) {
                            return;
                        }
                        onMusterDrillListener.onInternalServerError();
                    }
                }
            });
        }
    }

    public final void fetchMusterDrillLanding(final OnMusterDrillListener<MusterDrillLandingPageResponse> listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (this.guestData.isAuthenticated() && this.musterDrillSettings.isMusterDrillLandingEnabled()) {
            this.assemblyServiceApiClient.fetchAssemblyDrillContent(new Callback<MusterDrillLandingPageResponse>() { // from class: com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager.fetchMusterDrillLanding.1
                public void onFailure(Call<MusterDrillLandingPageResponse> call, Throwable t) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t, "t");
                    OnMusterDrillListener.onFailed$default(listener, null, null, 3, null);
                }

                public void onResponse(Call<MusterDrillLandingPageResponse> call, Response<MusterDrillLandingPageResponse> response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    OnMusterDrillListener<MusterDrillLandingPageResponse> onMusterDrillListener = listener;
                    int iCode = response.code();
                    if (iCode != 200) {
                        if (iCode == 401) {
                            onMusterDrillListener.onUnauthorized();
                            return;
                        } else {
                            OnMusterDrillListener.onFailed$default(onMusterDrillListener, null, null, 3, null);
                            return;
                        }
                    }
                    MusterDrillLandingPageResponse musterDrillLandingPageResponse = (MusterDrillLandingPageResponse) response.body();
                    if (musterDrillLandingPageResponse != null) {
                        OnMusterDrillListener.onSuccess$default(onMusterDrillListener, musterDrillLandingPageResponse, null, 2, null);
                    } else {
                        OnMusterDrillListener.onFailed$default(onMusterDrillListener, null, null, 3, null);
                    }
                }
            });
        }
    }

    public final void checkIn(String stationCode, final OnMusterDrillCheckInListener listener) {
        Intrinsics.checkNotNullParameter(stationCode, "stationCode");
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.assemblyServiceApiClient.checkInMusterDrill(stationCode, new Callback<Unit>() { // from class: com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager.checkIn.1
            public void onFailure(Call<Unit> call, Throwable throwable) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                if (throwable instanceof SocketTimeoutException) {
                    listener.onTimeout();
                } else {
                    listener.onCommunicationError();
                }
            }

            public void onResponse(Call<Unit> call, Response<Unit> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                OnMusterDrillCheckInListener onMusterDrillCheckInListener = listener;
                int iCode = response.code();
                if (iCode != 200) {
                    if (iCode == 409) {
                        onMusterDrillCheckInListener.onConflict();
                        return;
                    } else {
                        onMusterDrillCheckInListener.onFailed(String.valueOf(response.code()));
                        return;
                    }
                }
                if (((Unit) response.body()) != null) {
                    onMusterDrillCheckInListener.onSuccess();
                } else {
                    onMusterDrillCheckInListener.onCommunicationError();
                }
            }
        });
    }
}
