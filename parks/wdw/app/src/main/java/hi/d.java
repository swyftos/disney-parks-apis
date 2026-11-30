package hi;

import androidx.compose.foundation.w2;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0012"}, d2 = {"Lhi/d;", "Lsi/a;", "Landroidx/compose/foundation/w2;", f.KEY_TRACK_STATE, "Lgj/f;", "debouncer", "<init>", "(Landroidx/compose/foundation/w2;Lgj/f;)V", "i", "Landroidx/compose/foundation/w2;", ResidentOffersDataFactory.EMPTY_STRING, "j", "I", "e", "()I", "viewScrollX", "f", "viewScrollY", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d extends si.a {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final w2 state;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int viewScrollX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(w2 w2Var, gj.f fVar) {
        super(fVar);
        Intrinsics.checkNotNullParameter(w2Var, f.KEY_TRACK_STATE);
        Intrinsics.checkNotNullParameter(fVar, "debouncer");
        this.state = w2Var;
    }

    @Override // si.a
    /* JADX INFO: renamed from: e, reason: from getter */
    public int getViewScrollX() {
        return this.viewScrollX;
    }

    @Override // si.a
    public int f() {
        return this.state.p();
    }
}
