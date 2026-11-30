package ml;

import android.app.PendingIntent;
import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.support.badging.u;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 +2\u00020\u0001:\u0001,B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u000f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lml/a;", "Lml/c;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/p0;)V", "", "d", "()I", "", "from", "", "data", "", "b", "(Ljava/lang/String;Ljava/util/Map;)Z", "g", "(Ljava/util/Map;)Z", "Landroid/content/Context;", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Lcom/disney/wdpro/support/badging/u;", "e", "()Lcom/disney/wdpro/support/badging/u;", "setBadgeCounterViewModel", "(Lcom/disney/wdpro/support/badging/u;)V", "Lnl/a;", "repository", "Lnl/a;", "getRepository", "()Lnl/a;", "setRepository", "(Lnl/a;)V", "Landroid/app/PendingIntent;", "pendingIntent", "Landroid/app/PendingIntent;", "f", "()Landroid/app/PendingIntent;", "h", "(Landroid/app/PendingIntent;)V", "Companion", "a", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class a implements c {

    @NotNull
    private static final String ASYNC_CHANNEL_ID = "async_channel_id";

    @NotNull
    private static final String ASYNC_CHANNEL_NAME = "async_channel_name";

    @NotNull
    public static final String KEY_CONVERSATION_ID = "conversation_id";

    @NotNull
    public static final String KEY_NOTIFICATION_ID = "notification_id";

    @Inject
    public u badgeCounterViewModel;

    @NotNull
    private final Context context;
    public PendingIntent pendingIntent;

    @Inject
    public nl.a repository;

    @NotNull
    private final p0 scope;
    public static final int $stable = 8;
    private static int notificationId = new Random().nextInt();

    public a(@NotNull Context context, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.context = context;
        this.scope = p0Var;
    }

    @Override // ml.c
    public boolean b(@Nullable String from, @Nullable Map<String, String> data) {
        Objects.toString(data);
        if (data != null) {
            return g(data);
        }
        return false;
    }

    @Override // ml.c
    public int d() {
        return notificationId;
    }

    @NotNull
    public final u e() {
        u uVar = this.badgeCounterViewModel;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("badgeCounterViewModel");
        return null;
    }

    @NotNull
    public final PendingIntent f() {
        PendingIntent pendingIntent = this.pendingIntent;
        if (pendingIntent != null) {
            return pendingIntent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pendingIntent");
        return null;
    }

    public final boolean g(@NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String str = data.get(KEY_NOTIFICATION_ID);
        String str2 = data.get("conversation_id");
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            data.toString();
            return false;
        }
        com.disney.wdpro.support.badging.u.a(e(), "BADGE_IN_LIVE_CHAT", this.scope);
        return true;
    }

    public final void h(@NotNull PendingIntent pendingIntent) {
        Intrinsics.checkNotNullParameter(pendingIntent, "<set-?>");
        this.pendingIntent = pendingIntent;
    }
}
