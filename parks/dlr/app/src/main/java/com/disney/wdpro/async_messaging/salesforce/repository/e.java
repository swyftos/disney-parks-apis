package com.disney.wdpro.async_messaging.salesforce.repository;

import androidx.lifecycle.x;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.support.badging.u;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/repository/e;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/b;", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "<init>", "(Lcom/disney/wdpro/support/badging/u;)V", "", "", "types", "", "a", "([Ljava/lang/String;)V", "Lnl/a;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "Landroidx/lifecycle/x;", "scope", "b", "(Lnl/a;Landroidx/lifecycle/x;)V", "Lcom/disney/wdpro/support/badging/u;", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class e implements b {
    public static final int $stable = u.$stable;

    @NotNull
    private final u badgeCounterViewModel;

    @Inject
    public e(@NotNull u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "badgeCounterViewModel");
        this.badgeCounterViewModel = uVar;
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.b
    public void a(@NotNull String[] types) {
        Intrinsics.checkNotNullParameter(types, "types");
        this.badgeCounterViewModel.S(types);
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.b
    public void b(@NotNull nl.a source, @NotNull x scope) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        Intrinsics.checkNotNullParameter(scope, "scope");
        com.disney.wdpro.support.badging.u.c(this.badgeCounterViewModel, source, scope);
    }
}
