package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.common.copy.CBDineCheckInCopyDAO;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyRepository;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulDebugConfiguration;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/t2;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "a", "(Landroid/content/Context;)Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;", "b", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class t2 {
    @Singleton
    @NotNull
    public final DineCheckInConfiguration a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        DineCheckInConfiguration.Builder builder = new DineCheckInConfiguration.Builder();
        CheckInWulDebugConfiguration.INSTANCE.mergeLocationIntoConfiguration(context, builder);
        return builder.build();
    }

    @Singleton
    @NotNull
    public final DineCheckInCopyRepository b(@Named("finderDB") @NotNull com.disney.wdpro.dash.couchbase.w database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return new CBDineCheckInCopyDAO(database, com.disney.wdpro.android.mdx.application.settings.d.FOOD_AND_BEVERAGE);
    }
}
