package com.disney.wdpro.mmdp.data.task.delegate;

import android.content.SharedPreferences;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.di.MmdpPreferences;
import com.disney.wdpro.mmdp.data.task.di.MmdpEnrollmentStatusRefreshTimestampPreferenceKey;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0086\u0002J'\u0010\r\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u00012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000f\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mmdp/data/task/delegate/EnrollmentStatusRefreshTimeStampDelegate;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "preferenceKey", "", "<init>", "(Landroid/content/SharedPreferences;Ljava/lang/String;)V", "getValue", "", "thisRef", "property", "Lkotlin/reflect/KProperty;", "setValue", "", "value", "Companion", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class EnrollmentStatusRefreshTimeStampDelegate {
    public static final long DEFAULT_LONG = 0;

    @NotNull
    private final String preferenceKey;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @Inject
    public EnrollmentStatusRefreshTimeStampDelegate(@MmdpPreferences @NotNull SharedPreferences sharedPreferences, @MmdpEnrollmentStatusRefreshTimestampPreferenceKey @NotNull String str) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(str, "preferenceKey");
        this.sharedPreferences = sharedPreferences;
        this.preferenceKey = str;
    }

    public final long getValue(@Nullable Object thisRef, @NotNull KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.sharedPreferences.getLong(this.preferenceKey, 0L);
    }

    public final void setValue(@Nullable Object thisRef, @NotNull KProperty<?> property, long value) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.sharedPreferences.edit().putLong(this.preferenceKey, value).apply();
    }
}
