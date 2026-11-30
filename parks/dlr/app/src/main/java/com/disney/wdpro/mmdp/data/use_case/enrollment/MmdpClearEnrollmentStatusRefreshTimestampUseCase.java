package com.disney.wdpro.mmdp.data.use_case.enrollment;

import android.content.SharedPreferences;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.di.MmdpPreferences;
import com.disney.wdpro.mmdp.data.task.di.MmdpEnrollmentStatusRefreshTimestampPreferenceKey;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpClearEnrollmentStatusRefreshTimestampUseCase;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "preferenceKey", "", "<init>", "(Landroid/content/SharedPreferences;Ljava/lang/String;)V", "clearTimestamp", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpClearEnrollmentStatusRefreshTimestampUseCase {

    @NotNull
    private final String preferenceKey;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @Inject
    public MmdpClearEnrollmentStatusRefreshTimestampUseCase(@MmdpPreferences @NotNull SharedPreferences sharedPreferences, @MmdpEnrollmentStatusRefreshTimestampPreferenceKey @NotNull String str) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(str, "preferenceKey");
        this.sharedPreferences = sharedPreferences;
        this.preferenceKey = str;
    }

    public final void clearTimestamp() {
        this.sharedPreferences.edit().remove(this.preferenceKey).apply();
    }
}
