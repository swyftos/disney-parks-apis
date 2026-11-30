package com.disney.wdpro.support.interceptors;

import com.disney.wdpro.httpclient.InterceptException;
import com.disney.wdpro.httpclient.Request;
import com.disney.wdpro.httpclient.RequestInterceptor;
import com.disney.wdpro.support.util.AliyunTigerTallyHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/interceptors/SHDRAliyunTigerTallyRequestInterceptor;", "Lcom/disney/wdpro/httpclient/RequestInterceptor;", "url", "", "<init>", "(Ljava/lang/String;)V", "intercept", "", "request", "Lcom/disney/wdpro/httpclient/Request;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRAliyunTigerTallyRequestInterceptor implements RequestInterceptor {
    private static final String KEY_ALI_SIGN_WHASH = "ali_sign_whash";
    private static final String KEY_W_TOKEN = "wToken";
    private final String url;

    public SHDRAliyunTigerTallyRequestInterceptor(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
    }

    @Override // com.disney.wdpro.httpclient.RequestInterceptor
    public void intercept(Request request) throws InterceptException {
        Intrinsics.checkNotNullParameter(request, "request");
        AliyunTigerTallyHelper aliyunTigerTallyHelper = AliyunTigerTallyHelper.INSTANCE;
        String strGenerateWHashValue = aliyunTigerTallyHelper.generateWHashValue(this.url);
        request.putHeader(KEY_W_TOKEN, aliyunTigerTallyHelper.generateWTokenValue(strGenerateWHashValue));
        request.putHeader(KEY_ALI_SIGN_WHASH, strGenerateWHashValue);
    }
}
