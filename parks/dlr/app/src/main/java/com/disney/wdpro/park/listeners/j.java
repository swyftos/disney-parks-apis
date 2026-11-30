package com.disney.wdpro.park.listeners;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B,\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0011\u0010\t\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u001f\u0010\t\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/park/listeners/j;", "", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/park/braze/c;", "brazeHelper", "", "Lc60/b;", "Lkotlin/jvm/JvmSuppressWildcards;", "subscriptionListsListeners", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/park/braze/c;Ljava/util/Set;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CreateAccountDataEvent;", "event", "", "a", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CreateAccountDataEvent;)V", "Lcom/disney/wdpro/park/braze/c;", "Ljava/util/Set;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.braze.c brazeHelper;

    @NotNull
    private final Set<c60.b> subscriptionListsListeners;

    @Inject
    public j(@NotNull StickyEventBus stickyEventBus, @NotNull com.disney.wdpro.park.braze.c cVar, @NotNull Set<c60.b> set) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        Intrinsics.checkNotNullParameter(set, "subscriptionListsListeners");
        this.brazeHelper = cVar;
        this.subscriptionListsListeners = set;
        stickyEventBus.register(this);
    }

    @Subscribe
    public final void a(@NotNull ProfileManager.CreateAccountDataEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            com.disney.wdpro.park.braze.c cVar = this.brazeHelper;
            Object payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            cVar.changeUser((String) payload);
        }
    }
}
