package S8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: DebugOpenState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"LS8/c;", "", "", "state", "", "isOpen", "<init>", "(Ljava/lang/String;IILjava/lang/Boolean;)V", "a", "I", "b", "()I", "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", "c", "d", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public enum c {
    NORMAL(0, null),
    OPEN(1, Boolean.TRUE),
    CLOSE(2, Boolean.FALSE);

    private static final /* synthetic */ Ea.a g = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Boolean isOpen;

    c(int i, Boolean bool) {
        this.state = i;
        this.isOpen = bool;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getIsOpen() {
        return this.isOpen;
    }
}
