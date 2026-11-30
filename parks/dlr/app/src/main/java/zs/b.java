package zs;

import com.disney.wdpro.hawkeye.headless.agt.directive.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lzs/b;", StringUtils.EMPTY, "<init>", "()V", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$m;", "interactiveResponse", "Lzs/a;", "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$m;)Lzs/a;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {
    @Nullable
    public final HawkeyeInteractiveEvent a(@NotNull i.m interactiveResponse) {
        Intrinsics.checkNotNullParameter(interactiveResponse, "interactiveResponse");
        if (interactiveResponse instanceof i.InteractiveWasCompleted) {
            return new HawkeyeInteractiveEvent(c.INTERACTIVE_WAS_COMPLETED, 0, null, 4, null);
        }
        if (interactiveResponse instanceof i.InteractiveWasPrompted) {
            return new HawkeyeInteractiveEvent(c.INTERACTIVE_WAS_PROMPTED, ((i.InteractiveWasPrompted) interactiveResponse).getInteractivePayload().getInteractiveId(), null, 4, null);
        }
        return null;
    }
}
