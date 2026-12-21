package com.go.disney.disneycruise.onboard.data.muster;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.model.RecognitionModel;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: DownloadModelManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u001e\u0010\r\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/muster/DownloadModelManager;", "", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;)V", "downloadModel", "", "modelUrl", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/onboard/data/muster/OnMusterDrillListener;", "Lokhttp3/ResponseBody;", "fetchDownloadModelInfo", "Lcom/go/disney/disneycruise/onboard/model/RecognitionModel;", "etag", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DownloadModelManager {
    private static final String NETWORK_ERROR = "Network";
    private final AssemblyServiceApiClient assemblyServiceApiClient;

    @Inject
    public DownloadModelManager(AssemblyServiceApiClient assemblyServiceApiClient) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
    }

    public final void downloadModel(String modelUrl, final OnMusterDrillListener<ResponseBody> listener) {
        Intrinsics.checkNotNullParameter(modelUrl, "modelUrl");
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.assemblyServiceApiClient.downloadAssemblyModel(modelUrl, new Callback<ResponseBody>() { // from class: com.go.disney.disneycruise.onboard.data.muster.DownloadModelManager.downloadModel.1
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                listener.onSuccess((ResponseBody) response.body(), response.headers());
            }

            public void onFailure(Call<ResponseBody> call, Throwable p1) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(p1, "p1");
                OnMusterDrillListener.onFailed$default(listener, null, null, 3, null);
            }
        });
    }

    public final void fetchDownloadModelInfo(final OnMusterDrillListener<RecognitionModel> listener, String etag) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.assemblyServiceApiClient.fetchDownloadModelInfo(new Callback<RecognitionModel>() { // from class: com.go.disney.disneycruise.onboard.data.muster.DownloadModelManager.fetchDownloadModelInfo.1
            public void onResponse(Call<RecognitionModel> call, Response<RecognitionModel> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful()) {
                    listener.onSuccess((RecognitionModel) response.body(), response.headers());
                    return;
                }
                if (response.code() >= 400) {
                    listener.onFailed(String.valueOf(response.code()), response.raw().request().url().toString());
                }
            }

            public void onFailure(Call<RecognitionModel> call, Throwable t) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t, "t");
                OnMusterDrillListener.onFailed$default(listener, DownloadModelManager.NETWORK_ERROR, null, 2, null);
            }
        }, etag);
    }
}
