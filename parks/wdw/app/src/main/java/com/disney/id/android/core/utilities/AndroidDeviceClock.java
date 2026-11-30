package com.disney.id.android.core.utilities;

import android.content.Context;
import android.os.SystemClock;
import android.provider.Settings;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u000f\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/core/utilities/AndroidDeviceClock;", "Lcom/disney/id/android/core/utilities/DeviceClock;", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "elapsedRealtimeMillis", C4Constants.LogDomain.DEFAULT, "wallClockMillis", "cachedBootCount", C4Constants.LogDomain.DEFAULT, "getCachedBootCount", "()Ljava/lang/Integer;", "cachedBootCount$delegate", "Lkotlin/Lazy;", "bootCount", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDeviceClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceClock.kt\ncom/disney/id/android/core/utilities/AndroidDeviceClock\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
public final class AndroidDeviceClock implements DeviceClock {

    @Deprecated
    public static final int UNKNOWN_BOOT_COUNT = -1;

    @NotNull
    private final Context appContext;

    /* JADX INFO: renamed from: cachedBootCount$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cachedBootCount;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/id/android/core/utilities/AndroidDeviceClock$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "UNKNOWN_BOOT_COUNT", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AndroidDeviceClock(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.appContext = context;
        this.cachedBootCount = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.core.utilities.a
            public final Object invoke() {
                return AndroidDeviceClock.cachedBootCount_delegate$lambda$2(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer cachedBootCount_delegate$lambda$2(AndroidDeviceClock androidDeviceClock) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Integer.valueOf(Settings.Global.getInt(androidDeviceClock.appContext.getContentResolver(), "boot_count", -1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null || num.intValue() == -1) {
            return null;
        }
        return num;
    }

    private final Integer getCachedBootCount() {
        return (Integer) this.cachedBootCount.getValue();
    }

    @Override // com.disney.id.android.core.utilities.DeviceClock
    @Nullable
    public Integer bootCount() {
        return getCachedBootCount();
    }

    @Override // com.disney.id.android.core.utilities.DeviceClock
    public long elapsedRealtimeMillis() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.disney.id.android.core.utilities.DeviceClock
    public long wallClockMillis() {
        return System.currentTimeMillis();
    }
}
