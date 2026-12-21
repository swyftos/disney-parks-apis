package com.go.disney.disneycruise.athome.um;

import com.disney.messaging.mobile.android.lib.model.guest.Subscription;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.squareup.otto.StickyEventBus;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclSubscriptionListsListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/athome/um/DclSubscriptionListsListener;", "", "bus", "Lcom/squareup/otto/StickyEventBus;", "<init>", "(Lcom/squareup/otto/StickyEventBus;)V", "onResult", "", "currentSubscriptionLists", "", "Lcom/disney/messaging/mobile/android/lib/model/guest/Subscription;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DclSubscriptionListsListener {
    public static final int $stable = 8;
    private final StickyEventBus bus;

    @Inject
    public DclSubscriptionListsListener(StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        this.bus = stickyEventBus;
        stickyEventBus.register(this);
    }

    public final void onResult(List<? extends Subscription> currentSubscriptionLists) {
        Intrinsics.checkNotNullParameter(currentSubscriptionLists, "currentSubscriptionLists");
        if (currentSubscriptionLists.isEmpty()) {
            return;
        }
        DclSubscriptionListsEvent dclSubscriptionListsEvent = new DclSubscriptionListsEvent();
        dclSubscriptionListsEvent.setResult(currentSubscriptionLists);
        this.bus.post(dclSubscriptionListsEvent);
    }
}
