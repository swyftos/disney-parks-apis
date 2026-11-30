package com.disney.wdpro.dine.mvvm.common.di;

import android.content.Context;
import com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper;
import com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSummaryResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionResourceWrapper;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper;
import com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapperImpl;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceContextWrapper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapperImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u001bH\u0007¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/di/DineCommonActivityModule;", "", "<init>", "()V", "provideCallForAssistanceResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/assistance/resources/CallForAssistanceResourceWrapper;", "impl", "Lcom/disney/wdpro/dine/mvvm/assistance/resources/CallForAssistanceResourceWrapperImpl;", "provideAddOnSummaryResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSummaryResourceWrapperImpl;", "provideConfirmResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapperImpl;", "provideDineDateTimeResourceWrapper", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dineDateTimeResourceWrapperImpl", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapperImpl;", "provideDineDateTimeContextWrapper", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceContextWrapper;", "context", "Landroid/content/Context;", "provideSpecialRequestResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/SpecialRequestResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/SpecialRequestResourceWrapperImpl;", "provideConflictResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionResourceWrapperImpl;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCommonActivityModule {
    @NotNull
    public final AddOnSummaryResourceWrapper provideAddOnSummaryResourceWrapper(@NotNull AddOnSummaryResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CallForAssistanceResourceWrapper provideCallForAssistanceResourceWrapper(@NotNull CallForAssistanceResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ConfirmResourceWrapper provideConfirmResourceWrapper(@NotNull ConfirmResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ConflictResolutionResourceWrapper provideConflictResourceWrapper(@NotNull ConflictResolutionResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final DineDateTimeResourceContextWrapper provideDineDateTimeContextWrapper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DineDateTimeResourceContextWrapper(context);
    }

    @NotNull
    public final DineDateTimeResourceWrapper provideDineDateTimeResourceWrapper(@NotNull DineDateTimeResourceWrapperImpl dineDateTimeResourceWrapperImpl) {
        Intrinsics.checkNotNullParameter(dineDateTimeResourceWrapperImpl, "dineDateTimeResourceWrapperImpl");
        return dineDateTimeResourceWrapperImpl;
    }

    @NotNull
    public final SpecialRequestResourceWrapper provideSpecialRequestResourceWrapper(@NotNull SpecialRequestResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
