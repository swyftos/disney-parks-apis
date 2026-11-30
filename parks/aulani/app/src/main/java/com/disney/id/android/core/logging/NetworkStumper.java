package com.disney.id.android.core.logging;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.id.android.Identity;
import com.disney.id.android.dependencyinjection.DIDagger;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: compiled from: NetworkStumper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0017\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/core/logging/NetworkStumper;", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "<init>", "()V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "logLevel", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/core/logging/LogLevel;", "getLogLevel", "()Ljava/util/concurrent/atomic/AtomicReference;", "category", "Lcom/disney/id/android/core/logging/LogCategory;", "getCategory", AssuranceConstants.AssuranceEventType.LOG, "", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public class NetworkStumper implements HttpLoggingInterceptor.Logger {
    private static final String NETWORK_LOG_TAG = "HttpLoggingInterceptor";

    @Inject
    public Stumper stumper;
    public static final int $stable = 8;
    private final AtomicReference<LogLevel> logLevel = new AtomicReference<>(Identity.INSTANCE.getLogLevel());
    private final AtomicReference<LogCategory> category = new AtomicReference<>(LogCategory.DEFAULT);

    /* JADX INFO: compiled from: NetworkStumper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.TRACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel.INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevel.WARN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LogLevel.ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NetworkStumper() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final AtomicReference<LogLevel> getLogLevel() {
        return this.logLevel;
    }

    public final AtomicReference<LogCategory> getCategory() {
        return this.category;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void log(String message) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        LogCategory logCategory = this.category.get();
        LogLevel logLevel = this.logLevel.get();
        Intrinsics.checkNotNullExpressionValue(logLevel, "get(...)");
        switch (WhenMappings.$EnumSwitchMapping$0[logLevel.ordinal()]) {
            case 1:
                return;
            case 2:
                Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
                Intrinsics.checkNotNull(logCategory);
                Stumper.trace$default(stumper$IdentitySDK_release, NETWORK_LOG_TAG, message, logCategory, null, 8, null);
                return;
            case 3:
                Stumper stumper$IdentitySDK_release2 = getStumper$IdentitySDK_release();
                Intrinsics.checkNotNull(logCategory);
                Stumper.debug$default(stumper$IdentitySDK_release2, NETWORK_LOG_TAG, message, logCategory, null, 8, null);
                return;
            case 4:
                Stumper stumper$IdentitySDK_release3 = getStumper$IdentitySDK_release();
                Intrinsics.checkNotNull(logCategory);
                Stumper.info$default(stumper$IdentitySDK_release3, NETWORK_LOG_TAG, message, logCategory, null, 8, null);
                return;
            case 5:
                Stumper stumper$IdentitySDK_release4 = getStumper$IdentitySDK_release();
                Intrinsics.checkNotNull(logCategory);
                Stumper.warn$default(stumper$IdentitySDK_release4, NETWORK_LOG_TAG, message, logCategory, null, 8, null);
                return;
            case 6:
                Stumper stumper$IdentitySDK_release5 = getStumper$IdentitySDK_release();
                Intrinsics.checkNotNull(logCategory);
                Stumper.error$default(stumper$IdentitySDK_release5, NETWORK_LOG_TAG, message, logCategory, null, 8, null);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
