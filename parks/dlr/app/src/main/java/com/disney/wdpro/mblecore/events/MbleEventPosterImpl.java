package com.disney.wdpro.mblecore.events;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.mblecore.events.MbleEventPosterImpl;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mblecore/events/MbleEventPosterImpl;", "Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "bus", "Lcom/squareup/otto/StickyEventBus;", "<init>", "(Lcom/squareup/otto/StickyEventBus;)V", "getBus", "()Lcom/squareup/otto/StickyEventBus;", "handler", "Landroid/os/Handler;", "getHandler$magic_ble_core_lib_release", "()Landroid/os/Handler;", "setHandler$magic_ble_core_lib_release", "(Landroid/os/Handler;)V", "postEvent", "", "event", "", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleEventPosterImpl implements MbleEventPoster {

    @NotNull
    private final StickyEventBus bus;

    @NotNull
    private Handler handler;

    @Inject
    public MbleEventPosterImpl(@NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        this.bus = stickyEventBus;
        this.handler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postEvent$lambda$0(MbleEventPosterImpl mbleEventPosterImpl, Object obj) {
        mbleEventPosterImpl.bus.post(obj);
    }

    @NotNull
    public final StickyEventBus getBus() {
        return this.bus;
    }

    @NotNull
    /* JADX INFO: renamed from: getHandler$magic_ble_core_lib_release, reason: from getter */
    public final Handler getHandler() {
        return this.handler;
    }

    @Override // com.disney.wdpro.mblecore.events.MbleEventPoster
    public void postEvent(@NotNull final Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.handler.post(new Runnable() { // from class: l20.a
            @Override // java.lang.Runnable
            public final void run() {
                MbleEventPosterImpl.postEvent$lambda$0(this.a, event);
            }
        });
    }

    public final void setHandler$magic_ble_core_lib_release(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.handler = handler;
    }
}
