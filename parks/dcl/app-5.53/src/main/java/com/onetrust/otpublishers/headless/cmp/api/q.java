package com.onetrust.otpublishers.headless.cmp.api;

import com.twilio.voice.EventKeys;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J1\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00052\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00052\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0006\u0010\bJ%\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00052\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/api/q;", "", "", EventKeys.URL, EventKeys.PAYLOAD, "Lretrofit2/Call;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "(Ljava/lang/String;)Lretrofit2/Call;", "b", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface q {
    @Headers({"Content-Type: application/json"})
    @GET
    Call<String> a(@Url String url);

    @Headers({"Content-Type: application/json"})
    @POST
    Call<String> a(@Url String url, @Body String payload);

    @Headers({"Content-Type: application/json"})
    @GET
    Call<String> b(@Url String url);
}
