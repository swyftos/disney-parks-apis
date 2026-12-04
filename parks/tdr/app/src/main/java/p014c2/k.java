package p014c2;

import Rb.a;
import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: WebkitToCompatConverter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebkitToCompatConverterBoundaryInterface f13762a;

    public k(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f13762a = webkitToCompatConverterBoundaryInterface;
    }

    public e a(WebSettings webSettings) {
        return new e((WebSettingsBoundaryInterface) a.a(WebSettingsBoundaryInterface.class, this.f13762a.convertSettings(webSettings)));
    }
}
