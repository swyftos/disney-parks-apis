package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.common.copy.CBDineCheckInCopyDAO;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyRepository;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulDebugConfiguration;
import com.disney.wdpro.dlr.settings.DLRCouchBaseChannel;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dlr/di/v5;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "a", "(Landroid/content/Context;)Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;", "b", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class v5 {
    @Singleton
    @NotNull
    public final DineCheckInConfiguration a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DineCheckInConfiguration.Builder builder = new DineCheckInConfiguration.Builder();
        CheckInWulDebugConfiguration.INSTANCE.mergeLocationIntoConfiguration(context, builder);
        return builder.build();
    }

    @Singleton
    @NotNull
    public final DineCheckInCopyRepository b(@Named("finderDB") @NotNull com.disney.wdpro.dash.couchbase.w database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return new CBDineCheckInCopyDAO(database, DLRCouchBaseChannel.FOOD_AND_BEVERAGE);
    }
}
