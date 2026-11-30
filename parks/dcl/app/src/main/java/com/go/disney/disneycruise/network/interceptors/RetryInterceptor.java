package com.go.disney.disneycruise.network.interceptors;

import com.google.common.base.Preconditions;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public class RetryInterceptor implements Interceptor {
    private final int maxRetryNumber;
    private final long retryDelay;

    public RetryInterceptor(int i, long j) {
        this.maxRetryNumber = i;
        this.retryDelay = j;
        Preconditions.checkArgument(i >= 1, "Retry number must be at least 1");
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        for (int i = 0; shouldRetry(responseProceed) && i < this.maxRetryNumber - 1; i++) {
            try {
                Thread.sleep(this.retryDelay);
                responseProceed.close();
                responseProceed = chain.proceed(request);
            } catch (InterruptedException e) {
                e.printStackTrace();
                return responseProceed;
            }
        }
        return responseProceed;
    }

    private boolean shouldRetry(Response response) {
        return response.code() == 500;
    }
}
