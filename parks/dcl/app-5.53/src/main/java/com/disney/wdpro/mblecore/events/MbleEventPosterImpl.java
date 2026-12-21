package com.disney.wdpro.mblecore.events;

import android.os.Handler;
import android.os.Looper;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MbleEventPosterImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mblecore/events/MbleEventPosterImpl;", "Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "Lcom/squareup/otto/StickyEventBus;", "bus", "<init>", "(Lcom/squareup/otto/StickyEventBus;)V", "", "event", "", "postEvent", "(Ljava/lang/Object;)V", "Lcom/squareup/otto/StickyEventBus;", "getBus", "()Lcom/squareup/otto/StickyEventBus;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "getHandler$magic_ble_core_lib_release", "()Landroid/os/Handler;", "setHandler$magic_ble_core_lib_release", "(Landroid/os/Handler;)V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleEventPosterImpl implements MbleEventPoster {
    private final StickyEventBus bus;
    private Handler handler;

    @Inject
    public MbleEventPosterImpl(StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.bus = bus;
        this.handler = new Handler(Looper.getMainLooper());
    }

    @Override // com.disney.wdpro.mblecore.events.MbleEventPoster
    public void postEvent(final Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.handler.post(new Runnable() { // from class: com.disney.wdpro.mblecore.events.MbleEventPosterImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MbleEventPosterImpl.postEvent$lambda$0(this.f$0, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postEvent$lambda$0(MbleEventPosterImpl mbleEventPosterImpl, Object obj) {
        mbleEventPosterImpl.bus.post(obj);
    }
}
