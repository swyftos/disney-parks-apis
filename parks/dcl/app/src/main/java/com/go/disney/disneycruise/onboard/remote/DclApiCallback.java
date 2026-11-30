package com.go.disney.disneycruise.onboard.remote;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DclApiCallback<T> implements Callback<T> {
    public abstract void onFailure(Throwable e);

    public abstract void onResponseError(int errorCode, ResponseBody responseBody);

    public abstract void onResponseSuccess(T t, boolean fromCache);

    @Override // retrofit2.Callback
    public void onResponse(Call<T> call, Response<T> response) {
        if (response.isSuccessful()) {
            onResponseSuccess(response.body(), response.raw().networkResponse() == null);
        } else {
            onResponseError(response.code(), response.errorBody());
        }
    }

    @Override // retrofit2.Callback
    public void onFailure(Call<T> call, Throwable t) {
        onFailure(t);
    }
}
