package com.go.disney.disneycruise.onboard.content.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.ServiceResponseData;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.data.model.ContentTmp;
import com.go.disney.disneycruise.onboard.content.data.remote.ContentApiClient;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.vo.Resource;
import java.util.Date;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class ContentRepository {
    private final ContentApiClient contentApiClient;
    private final ContentDatabase contentDatabase;
    private final NetworkPreferences networkPreferences;

    @Inject
    public ContentRepository(ContentApiClient contentApiClient, ContentDatabase contentDatabase, NetworkPreferences networkPreferences) {
        this.contentApiClient = contentApiClient;
        this.contentDatabase = contentDatabase;
        this.networkPreferences = networkPreferences;
    }

    public LiveData<Resource<ContentTmp>> getContentTmpFromRemote() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Resource.loading(null));
        this.contentApiClient.getContentTmp(new MegalodonCallback<ContentTmp>() { // from class: com.go.disney.disneycruise.onboard.content.data.ContentRepository.1
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(ContentTmp contentTmp, boolean fromCache) {
                if (!fromCache) {
                    ContentRepository.this.storeContentTmp(contentTmp);
                }
                mutableLiveData.setValue(Resource.success(contentTmp));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                mutableLiveData.setValue(Resource.error("Error code: " + errorCode, null));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                mutableLiveData.setValue(Resource.error(e.toString(), null));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponse(Call<ContentTmp> call, Response<ContentTmp> response) {
                ServiceResponseData serviceResponseData = new ServiceResponseData(null, null, DateUtils.formatLocalDateTime(new Date()), response.headers().get("ETag"), Integer.valueOf(response.code()));
                if (response.isSuccessful()) {
                    ContentRepository.this.networkPreferences.putContentSuccessCall(serviceResponseData);
                } else {
                    ContentRepository.this.networkPreferences.putContentFailedCall(serviceResponseData);
                }
                super.onResponse(call, response);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Call<ContentTmp> call, Throwable t) {
                ContentRepository.this.networkPreferences.putContentFailedCall(new ServiceResponseData(null, null, DateUtils.formatLocalDateTime(new Date()), call.request().headers().get("ETag"), null));
                super.onFailure(call, t);
            }
        });
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeContentTmp(final ContentTmp contentTmp) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.onboard.content.data.ContentRepository.2
            @Override // java.lang.Runnable
            public void run() {
                ContentRepository.this.contentDatabase.contentDao().update(contentTmp);
            }
        });
    }
}
