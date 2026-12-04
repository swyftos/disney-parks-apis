package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.C0659k;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: MainCoroutineDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"LXa/F0;", "LXa/I;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "parallelism", "name", "W0", "(ILjava/lang/String;)LXa/I;", "Z0", "Y0", "()LXa/F0;", "immediate", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class F0 extends I {
    @Override // Xa.I
    public I W0(int parallelism, String name) {
        C0659k.a(parallelism);
        return C0659k.b(this, name);
    }

    public abstract F0 Y0();

    protected final String Z0() {
        F0 f0Y0;
        F0 f0C = C0525a0.c();
        if (this == f0C) {
            return "Dispatchers.Main";
        }
        try {
            f0Y0 = f0C.Y0();
        } catch (UnsupportedOperationException unused) {
            f0Y0 = null;
        }
        if (this == f0Y0) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // Xa.I
    public String toString() {
        String strZ0 = Z0();
        if (strZ0 != null) {
            return strZ0;
        }
        return N.a(this) + '@' + N.b(this);
    }
}
