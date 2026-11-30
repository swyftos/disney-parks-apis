package com.disney.id.android.network.interceptors;

import android.os.Build;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: UserAgentInterceptor.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/id/android/network/interceptors/UserAgentInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class UserAgentInterceptor implements Interceptor {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String userAgent;

    /* JADX INFO: compiled from: UserAgentInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/id/android/network/interceptors/UserAgentInterceptor$Companion;", "", "<init>", "()V", "safeValue", "", "value", "userAgent", "getUserAgent", "()Ljava/lang/String;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getUserAgent() {
            return UserAgentInterceptor.userAgent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String safeValue(String value) throws IOException {
            String str = value;
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '\t' || (' ' <= cCharAt && cCharAt < 127)) {
                    sb.append(cCharAt);
                }
            }
            return sb.toString();
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        String strSafeValue = companion.safeValue("5.0.1");
        String str = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(str, "RELEASE");
        String strSafeValue2 = companion.safeValue(str);
        String str2 = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(str2, "MANUFACTURER");
        String strSafeValue3 = companion.safeValue(str2);
        String str3 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str3, "MODEL");
        userAgent = "IdentitySDK/" + strSafeValue + " (Build 2024; Android " + strSafeValue2 + "; " + strSafeValue3 + " " + companion.safeValue(str3) + ")";
    }

    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.addHeader("User-Agent", userAgent);
        return chain.proceed(!(builderNewBuilder instanceof Request.Builder) ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
    }
}
