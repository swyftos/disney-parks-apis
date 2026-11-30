package kl;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.async_messaging.salesforce.repository.n;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0016B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001c"}, d2 = {"Lkl/f;", "Lkl/g;", "Lkl/a;", "dynamicChatActivity", "Lcom/disney/wdpro/async_messaging/salesforce/repository/n;", "salesForceRepository", "Lll/c;", "intentFactory", "<init>", "(Lkl/a;Lcom/disney/wdpro/async_messaging/salesforce/repository/n;Lll/c;)V", "", "intentConversationId", "", "b", "(Ljava/lang/String;)Z", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Intent;", "intent", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "a", "(Landroid/content/Context;Landroid/content/Intent;Lcom/disney/wdpro/aligator/c;)V", "Lkl/a;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/n;", "Lll/c;", "Companion", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class f implements g {

    @NotNull
    private static final String CONVERSATION_ID = "conversation_id";

    @NotNull
    private final a dynamicChatActivity;

    @NotNull
    private final ll.c intentFactory;

    @NotNull
    private final n salesForceRepository;
    public static final int $stable = 8;

    @Inject
    public f(@NotNull a aVar, @NotNull n nVar, @NotNull ll.c cVar) {
        Intrinsics.checkNotNullParameter(aVar, "dynamicChatActivity");
        Intrinsics.checkNotNullParameter(nVar, "salesForceRepository");
        Intrinsics.checkNotNullParameter(cVar, "intentFactory");
        this.dynamicChatActivity = aVar;
        this.salesForceRepository = nVar;
        this.intentFactory = cVar;
    }

    private final boolean b(String intentConversationId) {
        if (this.salesForceRepository.y()) {
            return Intrinsics.areEqual(intentConversationId, this.salesForceRepository.u());
        }
        return false;
    }

    @Override // kl.g
    public void a(@NotNull Context context, @NotNull Intent intent, @NotNull com.disney.wdpro.aligator.c navigator) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String string = extras.getString("conversation_id");
            if (string == null) {
                extras.toString();
            } else if (b(string)) {
                IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(this.intentFactory.a(context, this.dynamicChatActivity.a())).x(il.c.tabContainer, context.getString(il.e.foundationTransitionName)).q().o().m();
                intent.replaceExtras(new Bundle());
                navigator.o(intentNavigationEntryM);
            }
        }
    }
}
