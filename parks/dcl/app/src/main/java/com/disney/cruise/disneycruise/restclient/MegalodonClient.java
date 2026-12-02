package com.disney.cruise.disneycruise.restclient;

import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.cache.ContentCache;
import com.disney.cruise.disneycruise.cache.ContentETagCache;
import com.disney.cruise.disneycruise.cache.VoyageData;
import com.disney.cruise.disneycruise.model.BookingOrderBody;
import com.disney.cruise.disneycruise.model.Content;
import com.disney.cruise.disneycruise.model.Favorite;
import com.disney.cruise.disneycruise.model.Favorites;
import com.disney.cruise.disneycruise.model.FavoritesBody;
import com.disney.cruise.disneycruise.model.MyPlans;
import com.disney.cruise.disneycruise.model.PositionInLine;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.network.ServiceResponseData;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseContent;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.RestUtils;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.DateUtils;
import com.google.gson.JsonObject;
import com.squareup.okhttp.ResponseBody;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import okhttp3.Cache;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class MegalodonClient {
    private static MegalodonClient instance;
    private final AppMetricsHelper appMetricsHelper;
    private final Cache cache;
    private final ConfigBaseProxy configBaseProxy;
    private final ContentCache contentCache;
    private final Callback<Content> contentCallback = new Callback<Content>() { // from class: com.disney.cruise.disneycruise.restclient.MegalodonClient.1
        @Override // retrofit2.Callback
        public void onResponse(Call<Content> call, Response<Content> response) {
            MegalodonClient.this.contentETag = response.headers().get("ETag");
            MegalodonClient.this.contentTime = System.currentTimeMillis();
            MegalodonClient.this.eTagCache.saveData(MegalodonClient.this.contentETag == null ? "" : MegalodonClient.this.contentETag);
            ServiceResponseData serviceResponseData = new ServiceResponseData((String) null, (String) null, DateUtils.formatLocalDateTime(new Date()), MegalodonClient.this.contentETag, Integer.valueOf(response.code()));
            if (response.code() == 200) {
                MegalodonClient.this.networkPreferences.putContentSuccessCall(serviceResponseData);
                MegalodonClient.this.contentCache.saveData(response.body() != null ? response.body() : new Content());
            } else {
                MegalodonClient.this.networkPreferences.putContentFailedCall(serviceResponseData);
            }
            MegalodonClient.this.contentMegalodonCallback.onResponse(call, response);
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<Content> call, Throwable t) {
            MegalodonClient.this.networkPreferences.putContentFailedCall(new ServiceResponseData((String) null, (String) null, DateUtils.formatLocalDateTime(new Date()), call.request().headers().get("ETag"), (Integer) null));
            MegalodonClient.this.contentMegalodonCallback.onFailure(call, t);
        }
    };
    private String contentETag;
    private MegalodonCallback<Content> contentMegalodonCallback;
    private long contentTime;
    private final ContentETagCache eTagCache;
    private final GtmConfig gtmConfig;
    private final NetworkPreferences networkPreferences;
    private final RemoteConfig remoteConfig;
    private final RetrofitHelper retrofitHelper;

    private MegalodonClient(RetrofitHelper retrofitHelper, GtmConfig gtmConfig, RemoteConfig remoteConfig, Cache okHttpCache, AppMetricsHelper appMetricsHelper, NetworkPreferences networkPreferences, ConfigBaseProxy configBaseProxy) {
        ContentETagCache contentETagCache = ContentETagCache.getInstance();
        this.eTagCache = contentETagCache;
        this.contentCache = ContentCache.getInstance();
        this.contentETag = contentETagCache.loadData();
        this.cache = okHttpCache;
        this.gtmConfig = gtmConfig;
        this.remoteConfig = remoteConfig;
        this.retrofitHelper = retrofitHelper;
        this.networkPreferences = networkPreferences;
        this.appMetricsHelper = appMetricsHelper;
        this.configBaseProxy = configBaseProxy;
    }

    public static MegalodonClient getInstance() {
        if (instance == null) {
            instance = new MegalodonClient(DclApplication.getInstance().getDclCommonsComponent().provideRetrofitHelper(), DclApplication.getInstance().getDclCommonsComponent().provideGtmConfig(), DclApplication.getInstance().getDclOnBoardCommonsComponent().provideRemoteConfig(), RetrofitHelper.getCache(DclApplication.getInstance().getApplicationContext()), DclApplication.getInstance().getDclCommonsComponent().provideAppMetricsHelper(), DclApplication.getInstance().getDclCommonsComponent().provideNetworkPreferences(), DclApplication.getInstance().getDclOnBoardCommonsComponent().provideConfigProxy());
        }
        return instance;
    }

    public String getContentETag() {
        return this.eTagCache.loadData();
    }

    public long getContentTime() {
        return this.contentTime;
    }

    public void clearCacheIfNeeded() {
        if (getCacheLastModifiedTime() > System.currentTimeMillis()) {
            clearCache();
        }
    }

    public long getCacheLastModifiedTime() {
        Cache cache = this.cache;
        if (cache == null || cache.directory() == null) {
            return 0L;
        }
        return this.cache.directory().lastModified();
    }

    public void clearCache() {
        try {
            this.cache.evictAll();
        } catch (IOException e) {
            this.appMetricsHelper.recordHandledException(e);
            e.printStackTrace();
        }
    }

    public void getContent(final MegalodonCallback<Content> callback) {
        getServiceForContent(callback).getContent(this.remoteConfig.getContentEndpointPath(), this.gtmConfig.getBaseImageUrl()).enqueue(this.contentCallback);
    }

    public void putContent(final MegalodonCallback<Content> callback, List<Favorite> favoriteList, boolean forceRefresh) {
        getServiceForContent(callback).putContent(this.remoteConfig.getContentEndpointPath(), RestUtils.getAuthenticatedGuestToken(), this.gtmConfig.getBaseImageUrl(), forceRefresh ? "" : this.eTagCache.loadData(), getContentBody(favoriteList)).enqueue(this.contentCallback);
    }

    private FavoritesBody getContentBody(List<Favorite> favoriteList) {
        if (favoriteList.size() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Favorites("app", favoriteList));
            return new FavoritesBody(arrayList);
        }
        return new FavoritesBody(new ArrayList());
    }

    private MegalodonService getServiceForContent(MegalodonCallback<Content> callback) {
        this.contentMegalodonCallback = callback;
        return (MegalodonService) this.retrofitHelper.createService(MegalodonService.class);
    }

    public void getFutureCruiseContent(final MegalodonCallback<FutureCruiseContent> callback) {
        ((MegalodonService) this.retrofitHelper.createService(this.configBaseProxy.getGuestBaseUrl(), MegalodonService.class)).getFutureCruiseContent(this.remoteConfig.getFutureCruiseContentEndpointPath(), RestUtils.getAuthenticatedGuestToken()).enqueue(new Callback<FutureCruiseContent>() { // from class: com.disney.cruise.disneycruise.restclient.MegalodonClient.2
            @Override // retrofit2.Callback
            public void onResponse(Call<FutureCruiseContent> call, Response<FutureCruiseContent> response) {
                ServiceResponseData serviceResponseData = new ServiceResponseData((String) null, (String) null, DateUtils.formatLocalDateTime(new Date()), response.headers().get("ETag"), Integer.valueOf(response.code()));
                if (response.isSuccessful()) {
                    MegalodonClient.this.networkPreferences.putFutureCruiseContentSuccessCall(serviceResponseData);
                } else {
                    MegalodonClient.this.networkPreferences.putFutureCruiseContentFailedCall(serviceResponseData);
                }
                callback.onResponse(call, response);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<FutureCruiseContent> call, Throwable t) {
                MegalodonClient.this.networkPreferences.putFutureCruiseContentFailedCall(new ServiceResponseData((String) null, (String) null, DateUtils.formatLocalDateTime(new Date()), call.request().headers().get("ETag"), (Integer) null));
                callback.onFailure(call, t);
            }
        });
    }

    public void getMyPlans(final MegalodonCallback<MyPlans> callback) {
        Call<MyPlans> myPlans = ((MegalodonService) this.retrofitHelper.createService(MegalodonService.class)).getMyPlans(this.remoteConfig.getMyPlansEndpointPath(), RestUtils.getAuthenticatedGuestToken());
        VoyageData voyageData = VoyageData.getInstance();
        if (OnBoardDateUtils.isValid(voyageData.getEmbarkationDate(), voyageData.getDebarkationDate())) {
            myPlans.enqueue(new Callback<MyPlans>() { // from class: com.disney.cruise.disneycruise.restclient.MegalodonClient.3
                @Override // retrofit2.Callback
                public void onResponse(Call<MyPlans> call, Response<MyPlans> response) {
                    callback.onResponse(call, response);
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<MyPlans> call, Throwable t) {
                    callback.onFailure(call, t);
                }
            });
        }
    }

    public void addToVacationPlanningDeskQueue(MegalodonCallback<PositionInLine> callback) {
        MegalodonService megalodonService = (MegalodonService) this.retrofitHelper.createService(this.gtmConfig.getBaseUrl(), MegalodonService.class);
        String strReplaceGuestIdPlaceholderWithActualId = RestUtils.replaceGuestIdPlaceholderWithActualId(this.remoteConfig.getFutureCruiseEndpointPath());
        if (strReplaceGuestIdPlaceholderWithActualId != null) {
            megalodonService.addToVacationPlanningDeskQueue(strReplaceGuestIdPlaceholderWithActualId, RestUtils.getAuthenticatedGuestToken()).enqueue(callback);
        } else {
            callback.onFailure(new IllegalStateException("There is no authenticated user"));
        }
    }

    public void removeMeFromQueue(final MegalodonCallback<ResponseBody> callback) {
        MegalodonService megalodonService = (MegalodonService) this.retrofitHelper.createService(this.gtmConfig.getBaseUrl(), MegalodonService.class);
        String strReplaceGuestIdPlaceholderWithActualId = RestUtils.replaceGuestIdPlaceholderWithActualId(this.remoteConfig.getFutureCruiseEndpointPath());
        if (strReplaceGuestIdPlaceholderWithActualId != null) {
            megalodonService.removeFromQueue(strReplaceGuestIdPlaceholderWithActualId, RestUtils.getAuthenticatedGuestToken()).enqueue(callback);
        } else {
            callback.onFailure(new IllegalStateException("There is no authenticated user"));
        }
    }

    public void getGuestPositionInLine(final MegalodonCallback<PositionInLine> callback) {
        MegalodonService megalodonService = (MegalodonService) this.retrofitHelper.createService(this.gtmConfig.getBaseUrl(), MegalodonService.class);
        String strReplaceGuestIdPlaceholderWithActualId = RestUtils.replaceGuestIdPlaceholderWithActualId(this.remoteConfig.getFutureCruiseEndpointPath());
        if (strReplaceGuestIdPlaceholderWithActualId != null) {
            megalodonService.getGuestPositionInLine(strReplaceGuestIdPlaceholderWithActualId, RestUtils.getAuthenticatedGuestToken()).enqueue(callback);
        } else {
            callback.onFailure(new IllegalStateException("There is no authenticated user"));
        }
    }

    public void createBookingOrder(BookingOrderBody bookingOrder, final MegalodonCallback<JsonObject> callback) {
        MegalodonService megalodonService = (MegalodonService) this.retrofitHelper.createService(this.configBaseProxy.getGuestBaseUrl(), MegalodonService.class);
        String strReplaceGuestIdPlaceholderWithActualId = RestUtils.replaceGuestIdPlaceholderWithActualId(this.remoteConfig.getBookPlaceholderEndpointPath());
        if (strReplaceGuestIdPlaceholderWithActualId != null) {
            megalodonService.createBookingOrder(strReplaceGuestIdPlaceholderWithActualId, RestUtils.getAuthenticatedGuestToken(), bookingOrder).enqueue(callback);
        } else {
            callback.onFailure(new IllegalStateException("There is no authenticated user"));
        }
    }
}
