package ki0;

import com.salesforce.android.smi.network.data.domain.auth.Auth;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\u0005\u0010\tR\u0014\u0010\f\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"Lki0/g;", "Lki0/h;", "<init>", "()V", "", "b", "Ljava/lang/String;", "buildCapabilitiesVersion", "c", "()Ljava/lang/String;", "clientVersion", "getCapabilitiesVersion", Auth.CAPABILITIES_KEY, "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g implements h {

    @NotNull
    public static final g a = new g();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final String buildCapabilitiesVersion = "260";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final String clientVersion = "1.11.0";

    private g() {
    }

    @Override // ki0.h
    @NotNull
    public String b() {
        return clientVersion;
    }

    @Override // ki0.h
    @NotNull
    public String getCapabilitiesVersion() {
        return buildCapabilitiesVersion;
    }
}
