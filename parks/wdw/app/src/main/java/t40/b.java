package t40;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.park.activities.AccountabilityActActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lt40/b;", "Lt40/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "messageId", "Lcom/disney/wdpro/aligator/NavigationEntry;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/aligator/NavigationEntry;", "Landroid/content/Context;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // t40.a
    @NotNull
    public NavigationEntry<?> a(@NotNull String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(AccountabilityActActivity.INSTANCE.a(this.context, messageId)).w(d.STACK).o().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }
}
