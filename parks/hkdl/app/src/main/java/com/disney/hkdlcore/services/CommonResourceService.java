package com.disney.hkdlcore.services;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.DpepDatabasePlugin;
import com.disney.hkdlcore.constants.NetworkConstant;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Url;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlcore/services/CommonResourceService;", C4Constants.LogDomain.DEFAULT, "getS3File", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", DpepDatabasePlugin.HEADER_PROPERTY, C4Constants.LogDomain.DEFAULT, "url", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface CommonResourceService {
    @GET
    Object getS3File(@Header(NetworkConstant.HEADER_IF_MODIFIED_SINCE) String str, @Url String str2, Continuation<? super Response<ResponseBody>> continuation);
}
