package p017b2;

import Rb.a;
import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: WebkitToCompatConverter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebkitToCompatConverterBoundaryInterface f22645a;

    public k(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f22645a = webkitToCompatConverterBoundaryInterface;
    }

    public e a(WebSettings webSettings) {
        return new e((WebSettingsBoundaryInterface) a.a(WebSettingsBoundaryInterface.class, this.f22645a.convertSettings(webSettings)));
    }
}
