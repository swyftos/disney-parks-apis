package ra;

import androidx.p000work.a0;
import androidx.p000work.b0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p003qa.NetworkState;
import ua.u;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0014X\u0094D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lra/g;", "Lra/a;", "Lqa/e;", "Lsa/h;", "tracker", "<init>", "(Lsa/h;)V", "Lua/u;", "workSpec", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lua/u;)Z", "value", "g", "(Lqa/e;)Z", ResidentOffersDataFactory.EMPTY_STRING, "b", "I", "e", "()I", "reason", "a", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g extends a<NetworkState> {

    @NotNull
    private static final String d;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int reason;

    static {
        String strI = a0.i("NetworkNotRoamingCtrlr");
        Intrinsics.checkNotNullExpressionValue(strI, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        d = strI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull sa.h<NetworkState> hVar) {
        super(hVar);
        Intrinsics.checkNotNullParameter(hVar, "tracker");
        this.reason = 7;
    }

    @Override // ra.d
    public boolean c(@NotNull u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec.constraints.getRequiredNetworkType() == b0.NOT_ROAMING;
    }

    @Override // ra.a
    /* JADX INFO: renamed from: e, reason: from getter */
    protected int getReason() {
        return this.reason;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ra.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean f(@NotNull NetworkState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (value.getIsConnected() && value.getIsNotRoaming()) ? false : true;
    }
}
