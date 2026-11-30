package mc;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: mc.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lmc/c;", "", "", "pin", "Ljc/c;", "connectionState", "<init>", "(Ljava/lang/String;Ljc/c;)V", "a", "(Ljava/lang/String;Ljc/c;)Lmc/c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Ljc/c;", "c", "()Ljc/c;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class PinScreenState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String pin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final jc.c connectionState;

    /* JADX WARN: Multi-variable type inference failed */
    public PinScreenState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PinScreenState b(PinScreenState pinScreenState, String str, jc.c cVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pinScreenState.pin;
        }
        if ((i & 2) != 0) {
            cVar = pinScreenState.connectionState;
        }
        return pinScreenState.a(str, cVar);
    }

    @NotNull
    public final PinScreenState a(@NotNull String pin, @NotNull jc.c connectionState) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(connectionState, "connectionState");
        return new PinScreenState(pin, connectionState);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final jc.c getConnectionState() {
        return this.connectionState;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPin() {
        return this.pin;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinScreenState)) {
            return false;
        }
        PinScreenState pinScreenState = (PinScreenState) other;
        return Intrinsics.areEqual(this.pin, pinScreenState.pin) && Intrinsics.areEqual(this.connectionState, pinScreenState.connectionState);
    }

    public int hashCode() {
        return (this.pin.hashCode() * 31) + this.connectionState.hashCode();
    }

    @NotNull
    public String toString() {
        return "PinScreenState(pin=" + this.pin + ", connectionState=" + this.connectionState + ')';
    }

    public PinScreenState(@NotNull String str, @NotNull jc.c cVar) {
        Intrinsics.checkNotNullParameter(str, "pin");
        Intrinsics.checkNotNullParameter(cVar, "connectionState");
        this.pin = str;
        this.connectionState = cVar;
    }

    public /* synthetic */ PinScreenState(String str, jc.c cVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new jc.c.Disconnected(null) : cVar);
    }
}
