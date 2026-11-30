package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.telemetry.LogsRequest;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/network/FEETService;", C4Constants.LogDomain.DEFAULT, "sendEvent", "Lretrofit2/Call;", "Ljava/lang/Void;", "args", "Lcom/disney/id/android/telemetry/LogsRequest;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface FEETService {
    @POST("v5/log")
    @NotNull
    Call<Void> sendEvent(@Body @NotNull LogsRequest args);
}
