package com.disney.hkdlar.unity.interfaces;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.models.responses.BaseServiceResponse;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\bJF\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0014\b\u0001\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u000bH§@¢\u0006\u0002\u0010\fJ:\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u0001H§@¢\u0006\u0002\u0010\u000eJ@\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H§@¢\u0006\u0002\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/hkdlar/unity/interfaces/HKDLARHttpAPI;", C4Constants.LogDomain.DEFAULT, "getRequest", "Lretrofit2/Response;", "Lcom/disney/hkdlcore/models/responses/BaseServiceResponse;", "a2sToken", C4Constants.LogDomain.DEFAULT, "url", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRequest", "params", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postGenericRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postArrayRequest", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface HKDLARHttpAPI {
    @GET
    Object getRequest(@Header("x-disney-hkdl-a2sAccessToken") String str, @Url String str2, Continuation<? super Response<BaseServiceResponse<Object>>> continuation);

    @POST
    Object postArrayRequest(@Header("x-disney-hkdl-a2sAccessToken") String str, @Url String str2, @Body List<String> list, Continuation<? super Response<BaseServiceResponse<Object>>> continuation);

    @POST
    Object postGenericRequest(@Header("x-disney-hkdl-a2sAccessToken") String str, @Url String str2, @Body Object obj, Continuation<? super Response<BaseServiceResponse<Object>>> continuation);

    @POST
    Object postRequest(@Header("x-disney-hkdl-a2sAccessToken") String str, @Url String str2, @Body Map<String, ? extends Object> map, Continuation<? super Response<BaseServiceResponse<Object>>> continuation);
}
