package com.go.disney.disneycruise.onboard.remote;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class DclApiCallback<T> implements Callback<T> {
    public abstract void onFailure(Throwable e);

    public abstract void onResponseError(int errorCode, ResponseBody responseBody);

    public abstract void onResponseSuccess(T t, boolean fromCache);

    /* JADX WARN: Multi-variable type inference failed */
    public void onResponse(Call<T> call, Response<T> response) {
        if (response.isSuccessful()) {
            onResponseSuccess(response.body(), response.raw().networkResponse() == null);
        } else {
            onResponseError(response.code(), response.errorBody());
        }
    }

    public void onFailure(Call<T> call, Throwable t) {
        onFailure(t);
    }
}
