package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;
import com.disney.wdpro.virtualqueue.core.settings.VQSecretConfig;
import com.disney.wdpro.virtualqueue.service.model.VirtualQueueEnvironment;
import java.util.ArrayList;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/la;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/android/mdx/application/settings/e;", "wdwEnvironment", "Lcom/disney/wdpro/virtualqueue/service/model/VirtualQueueEnvironment;", "b", "(Lcom/disney/wdpro/android/mdx/application/settings/e;)Lcom/disney/wdpro/virtualqueue/service/model/VirtualQueueEnvironment;", "Lcom/disney/wdpro/android/mdx/application/di/c5;", "mdxSecretConfig", "Lcom/disney/wdpro/virtualqueue/core/settings/VQSecretConfig;", "a", "(Lcom/disney/wdpro/android/mdx/application/di/c5;)Lcom/disney/wdpro/virtualqueue/core/settings/VQSecretConfig;", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "Lcom/disney/wdpro/ticketsandpasses/TicketsAndPassesConfiguration;", "ticketsAndPassesConfiguration", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "c", "(Lcom/disney/wdpro/facilityui/fragments/y0;Lcom/disney/wdpro/ticketsandpasses/TicketsAndPassesConfiguration;)Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class la {

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"com/disney/wdpro/android/mdx/application/di/la$a", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", C4Constants.LogDomain.DEFAULT, "getLinkingRequestCode", "()I", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getLinkTicketsAndPassesNavigationEntry", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, C4Constants.LogDomain.DEFAULT, "facilityKey", C4Constants.LogDomain.DEFAULT, "asFoundation", "getWayFindingNavigationEntry", "(Landroid/content/Context;Ljava/lang/String;Z)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getFinderDetailEntry", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements VirtualQueueNavigationEntriesProvider {
        final /* synthetic */ com.disney.wdpro.facilityui.fragments.y0 $facilityConfig;
        final /* synthetic */ TicketsAndPassesConfiguration $ticketsAndPassesConfiguration;

        a(TicketsAndPassesConfiguration ticketsAndPassesConfiguration, com.disney.wdpro.facilityui.fragments.y0 y0Var) {
            this.$ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
            this.$facilityConfig = y0Var;
        }

        public IntentNavigationEntry getFinderDetailEntry(Context context, String facilityKey, boolean asFoundation) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(facilityKey, "facilityKey");
            return new IntentNavigationEntry.b(FinderDetailsActivity.a.n(FinderDetailsActivity.Companion, context, (gp.x) null, true, (gp.q) null, 0, facilityKey, (String) null, (com.disney.wdpro.aligator.d) null, (String) null, (ArrayList) null, (String) null, (String) null, (ArrayList) null, 8154, (Object) null)).m();
        }

        public IntentNavigationEntry getLinkTicketsAndPassesNavigationEntry() {
            return this.$ticketsAndPassesConfiguration.getLinkingNavigationEntry();
        }

        public int getLinkingRequestCode() {
            return 1;
        }

        public IntentNavigationEntry getWayFindingNavigationEntry(Context context, String facilityKey, boolean asFoundation) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(facilityKey, "facilityKey");
            IntentNavigationEntry intentNavigationEntryA = this.$facilityConfig.f().a().a(facilityKey, context, (gp.q) null, !asFoundation);
            Intrinsics.checkNotNull(intentNavigationEntryA, "null cannot be cast to non-null type com.disney.wdpro.aligator.IntentNavigationEntry");
            return intentNavigationEntryA;
        }
    }

    @NotNull
    public final VQSecretConfig a(@NotNull c5 mdxSecretConfig) {
        Intrinsics.checkNotNullParameter(mdxSecretConfig, "mdxSecretConfig");
        return mdxSecretConfig;
    }

    @Singleton
    @NotNull
    public final VirtualQueueEnvironment b(@NotNull com.disney.wdpro.android.mdx.application.settings.e wdwEnvironment) {
        Intrinsics.checkNotNullParameter(wdwEnvironment, "wdwEnvironment");
        return wdwEnvironment;
    }

    @Singleton
    @NotNull
    public final VirtualQueueNavigationEntriesProvider c(@NotNull com.disney.wdpro.facilityui.fragments.y0 facilityConfig, @NotNull TicketsAndPassesConfiguration ticketsAndPassesConfiguration) {
        Intrinsics.checkNotNullParameter(facilityConfig, "facilityConfig");
        Intrinsics.checkNotNullParameter(ticketsAndPassesConfiguration, "ticketsAndPassesConfiguration");
        return new a(ticketsAndPassesConfiguration, facilityConfig);
    }
}
