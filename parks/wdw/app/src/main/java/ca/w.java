package ca;

import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: loaded from: classes13.dex */
public class w {
    private final WebkitToCompatConverterBoundaryInterface a;

    public w(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.a = webkitToCompatConverterBoundaryInterface;
    }

    public p a(WebSettings webSettings) {
        return new p((WebSettingsBoundaryInterface) fq0.a.a(WebSettingsBoundaryInterface.class, this.a.convertSettings(webSettings)));
    }
}
