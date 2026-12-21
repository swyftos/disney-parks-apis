package apptentive.com.android.feedback.backend;

import apptentive.com.android.core.TypeAliasesKt;
import apptentive.com.android.feedback.model.Configuration;
import apptentive.com.android.network.CacheControl;
import apptentive.com.android.network.HttpHeader;
import apptentive.com.android.network.HttpJsonResponseReader;
import apptentive.com.android.network.HttpNetworkResponse;
import apptentive.com.android.network.HttpResponseReader;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultConversationService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/backend/ConfigurationReader;", "Lapptentive/com/android/network/HttpResponseReader;", "Lapptentive/com/android/feedback/model/Configuration;", "()V", "parseCacheControl", "Lapptentive/com/android/network/CacheControl;", "value", "", "read", "response", "Lapptentive/com/android/network/HttpNetworkResponse;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class ConfigurationReader implements HttpResponseReader<Configuration> {
    public static final ConfigurationReader INSTANCE = new ConfigurationReader();

    private ConfigurationReader() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // apptentive.com.android.network.HttpResponseReader
    public Configuration read(HttpNetworkResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        HttpHeader httpHeader = response.getHeaders().get("Cache-Control");
        return Configuration.copy$default((Configuration) new HttpJsonResponseReader(Configuration.class).read(response), TypeAliasesKt.getTimeSeconds() + ((double) parseCacheControl(httpHeader != null ? httpHeader.getValue() : null).getMaxAgeSeconds()), null, 2, null);
    }

    private final CacheControl parseCacheControl(String value) {
        if (value != null) {
            try {
                return CacheControl.INSTANCE.parse(value);
            } catch (Exception e) {
                Log.e(LogTags.INSTANCE.getCONVERSATION(), "Unable to parse cache control value: " + value, e);
            }
        }
        return new CacheControl(0, 1, null);
    }
}
