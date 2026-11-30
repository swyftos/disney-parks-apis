package co.ujet.android.common.log;

import co.ujet.android.UjetVersion;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.twilio.voice.Constants;
import com.twilio.voice.EventKeys;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\bR&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lco/ujet/android/common/log/UjetLogEntity;", "", "Ljava/util/HashMap;", "", "logData", "Ljava/util/HashMap;", "a", "()Ljava/util/HashMap;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetLogEntity {
    public static final SimpleDateFormat a;

    @SerializedName("logData")
    private final HashMap<String, Object> logData;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/log/UjetLogEntity$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(WebConstants.TIME_ZONE));
        a = simpleDateFormat;
    }

    public UjetLogEntity(String logLevel, String message) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(message, "message");
        HashMap<String, Object> map = new HashMap<>();
        map.put("message", message);
        map.put("application", Constants.PLATFORM_ANDROID);
        map.put("orig_timestamp", a.format(new Date()));
        map.put("loglevel", logLevel);
        map.put(EventKeys.SDK_VERSION_KEY, UjetVersion.BUILD);
        this.logData = map;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final HashMap getLogData() {
        return this.logData;
    }

    public final UjetLogEntity a(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.logData.put(key, obj);
        }
        return this;
    }
}
