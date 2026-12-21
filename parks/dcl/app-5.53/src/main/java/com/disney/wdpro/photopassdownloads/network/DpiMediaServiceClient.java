package com.disney.wdpro.photopassdownloads.network;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: DpiMediaServiceClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/network/DpiMediaServiceClient;", "", "baseUrl", "", "okHttpClient", "Lokhttp3/OkHttpClient;", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "service", "Lcom/disney/wdpro/photopassdownloads/network/DpiMediaService;", "getService", "()Lcom/disney/wdpro/photopassdownloads/network/DpiMediaService;", "service$delegate", "Lkotlin/Lazy;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DpiMediaServiceClient {

    /* JADX INFO: renamed from: service$delegate, reason: from kotlin metadata */
    private final Lazy service;

    public DpiMediaServiceClient(final String baseUrl, final OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        this.service = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopassdownloads.network.DpiMediaServiceClient$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DpiMediaServiceClient.service_delegate$lambda$0(baseUrl, okHttpClient);
            }
        });
    }

    public final DpiMediaService getService() {
        Object value = this.service.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DpiMediaService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DpiMediaService service_delegate$lambda$0(String str, OkHttpClient okHttpClient) {
        return (DpiMediaService) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create()).client(okHttpClient).build().create(DpiMediaService.class);
    }
}
