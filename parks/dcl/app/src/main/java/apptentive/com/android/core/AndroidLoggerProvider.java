package apptentive.com.android.core;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\u0002H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lapptentive/com/android/core/AndroidLoggerProvider;", "Lapptentive/com/android/core/Provider;", "Lapptentive/com/android/core/Logger;", "tag", "", "(Ljava/lang/String;)V", "logger", "Lapptentive/com/android/core/AndroidLogger;", "getLogger", "()Lapptentive/com/android/core/AndroidLogger;", "logger$delegate", "Lkotlin/Lazy;", "get", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AndroidLoggerProvider implements Provider<Logger> {

    /* JADX INFO: renamed from: logger$delegate, reason: from kotlin metadata */
    private final Lazy logger;

    public AndroidLoggerProvider(final String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.logger = LazyKt.lazy(new Function0<AndroidLogger>() { // from class: apptentive.com.android.core.AndroidLoggerProvider$logger$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AndroidLogger invoke() {
                return new AndroidLogger(tag);
            }
        });
    }

    private final AndroidLogger getLogger() {
        return (AndroidLogger) this.logger.getValue();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // apptentive.com.android.core.Provider
    public Logger get() {
        return getLogger();
    }
}
