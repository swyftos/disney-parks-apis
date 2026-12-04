package U7;

import Ea.a;
import Ea.b;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: ya.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassInfoExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lya/x;", "", "", "duration", "<init>", "(Ljava/lang/String;II)V", "a", "I", "b", "()I", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public enum EnumC1956x {
    TIME_LONG(60),
    TIME_SHORT(30);

    private static final /* synthetic */ a e = b.a(a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int duration;

    EnumC1956x(int i) {
        this.duration = i;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }
}
