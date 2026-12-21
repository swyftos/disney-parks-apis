package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di.DclOnBoardDisneyPortMapScope;
import com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import javax.inject.Inject;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardDisneyPortMapScope
public class DisneyPortMapRepository {
    private final ContentDatabase contentDatabase;
    private final RequestManager glideRequestManager;
    private final PortImageDownloader portImageDownloader;

    @Inject
    public DisneyPortMapRepository(ContentDatabase contentDatabase, RequestManager glideRequestManager, PortImageDownloader portImageDownloader) {
        this.contentDatabase = contentDatabase;
        this.glideRequestManager = glideRequestManager;
        this.portImageDownloader = portImageDownloader;
    }

    public LiveData<Resource<Drawable>> getDisneyPortMapLiveData(final String portId) {
        LiveData<String> disneyPortMapImageUrlLiveData = this.contentDatabase.disneyPortMapDao().getDisneyPortMapImageUrlLiveData(portId);
        if (isPortImageDownloaded(portId).booleanValue()) {
            return fetchLocalMapImage(this.portImageDownloader.getImagePortShopping(portId), portId);
        }
        return Transformations.switchMap(disneyPortMapImageUrlLiveData, new Function1() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.DisneyPortMapRepository$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return this.f$0.lambda$getDisneyPortMapLiveData$0(portId, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fetchMapImage, reason: merged with bridge method [inline-methods] */
    public LiveData<Resource<Drawable>> lambda$getDisneyPortMapLiveData$0(String mapImageUrl, String portId) {
        MutableLiveData<Resource<Drawable>> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new Resource.Loading());
        return handleMapImage(this.glideRequestManager.load(mapImageUrl), mutableLiveData, portId);
    }

    private LiveData<Resource<Drawable>> fetchLocalMapImage(Uri image, String portId) {
        MutableLiveData<Resource<Drawable>> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new Resource.Loading());
        return handleMapImage(this.glideRequestManager.load(image), mutableLiveData, portId);
    }

    private LiveData<Resource<Drawable>> handleMapImage(RequestBuilder<Drawable> requestBuilder, final MutableLiveData<Resource<Drawable>> result, final String portId) {
        requestBuilder.listener(new RequestListener<Drawable>() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.DisneyPortMapRepository.1
            public /* bridge */ /* synthetic */ boolean onResourceReady(Object resource, Object model, Target target, DataSource dataSource, boolean isFirstResource) {
                return onResourceReady((Drawable) resource, model, (Target<Drawable>) target, dataSource, isFirstResource);
            }

            public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                result.postValue(new Resource.Error("Failed to load map"));
                return false;
            }

            public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                result.postValue(new Resource.Success(resource));
                DisneyPortMapRepository.this.portImageDownloader.savePortImage(resource, portId);
                return false;
            }
        }).submit();
        return result;
    }

    public Boolean isPortImageDownloaded(String portId) {
        return Boolean.valueOf(this.portImageDownloader.isPortImageDownloaded(portId));
    }

    public LiveData<String> getPortNameLiveData(String portId) {
        return this.contentDatabase.disneyPortMapDao().getPortNameUrlLiveData(portId);
    }

    public LiveData<Port> getPortLiveData(String portId) {
        return this.contentDatabase.disneyPortMapDao().getPortDataLiveData(portId);
    }
}
