package com.disney.wdpro.opp.dine.data.services.util.venuenext;

import com.android.volley.k;
import com.android.volley.t;
import com.android.volley.u;
import com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiException;
import com.disney.wdpro.opp.dine.data.services.order.ServerResponseException;
import com.disney.wdpro.opp.dine.data.services.order.TimeoutException;
import com.venuenext.vncore.error.VNError;
import com.venuenext.vnfmdata.facade.FMCallback;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class SyncFMCallback<T> {
    private VNError error;
    private T result;
    private final CountDownLatch countDownLatch = new CountDownLatch(1);
    private final FMCallback fmCallback = new FMCallback(new FMCallback.SuccessListener<T>() { // from class: com.disney.wdpro.opp.dine.data.services.util.venuenext.SyncFMCallback.1
        public void onResult(T t) {
            SyncFMCallback.this.result = t;
            SyncFMCallback.this.countDownLatch.countDown();
        }
    }, new FMCallback.ErrorListener() { // from class: com.disney.wdpro.opp.dine.data.services.util.venuenext.SyncFMCallback.2
        public void onError(VNError vNError) {
            SyncFMCallback.this.error = vNError;
            SyncFMCallback.this.countDownLatch.countDown();
        }
    });

    public FMCallback getFMCallback() {
        return this.fmCallback;
    }

    public T getResult() {
        k kVar;
        try {
            this.countDownLatch.await();
            VNError vNError = this.error;
            if (vNError == null) {
                return this.result;
            }
            u cause = vNError.getCause();
            if (cause instanceof t) {
                throw new TimeoutException();
            }
            if (this.error.getCode() == null) {
                throw new OrderPlatformApiException();
            }
            if (cause == null || !(cause.getCause() instanceof JSONException)) {
                throw new ServerResponseException(this.error.getCode().ordinal(), this.error.getCategories(), this.error.getDescription(), (!(cause instanceof u) || (kVar = cause.a) == null) ? 0 : kVar.a);
            }
            throw new IllegalStateException("Unable to parse JSONObject in cart upsell", this.error);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
