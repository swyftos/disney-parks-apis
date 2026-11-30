package com.disney.wdpro.dinecheckin.common.di;

import android.content.Context;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceContextWrapper;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapperImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/di/DineCheckInCommonActivityModule;", "", "<init>", "()V", "provideDateTimeResourceWrapper", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;", "dateTimeResourceWrapperImpl", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapperImpl;", "provideDateTimeContextWrapper", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceContextWrapper;", "context", "Landroid/content/Context;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInCommonActivityModule {
    public static final int $stable = 0;

    @NotNull
    public final DateTimeResourceContextWrapper provideDateTimeContextWrapper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DateTimeResourceContextWrapper(context);
    }

    @NotNull
    public final DateTimeResourceWrapper provideDateTimeResourceWrapper(@NotNull DateTimeResourceWrapperImpl dateTimeResourceWrapperImpl) {
        Intrinsics.checkNotNullParameter(dateTimeResourceWrapperImpl, "dateTimeResourceWrapperImpl");
        return dateTimeResourceWrapperImpl;
    }
}
