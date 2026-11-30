package com.disney.wdpro.virtualqueue.core.manager;

import android.app.Activity;
import com.disney.wdpro.commons.u;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueTakeOverAction;", "Lcom/disney/wdpro/commons/u;", "<init>", "()V", "", "getId", "()Ljava/lang/String;", "Landroid/app/Activity;", "activity", "", "onShow", "(Landroid/app/Activity;)V", "onHide", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueTakeOverAction implements u {
    public static final int $stable = 0;

    @NotNull
    public static final String VIRTUAL_QUEUE_TAKEOVER_ACTION = "virtualQueueTakeOverAction";

    @Inject
    public VirtualQueueTakeOverAction() {
    }

    @NotNull
    public String getId() {
        return VIRTUAL_QUEUE_TAKEOVER_ACTION;
    }

    public void onHide(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public void onShow(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
