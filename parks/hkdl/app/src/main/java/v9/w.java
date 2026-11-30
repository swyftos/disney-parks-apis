package v9;

import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class w {
    private final WebkitToCompatConverterBoundaryInterface a;

    public w(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.a = webkitToCompatConverterBoundaryInterface;
    }

    public p a(WebSettings webSettings) {
        return new p((WebSettingsBoundaryInterface) mo0.a.a(WebSettingsBoundaryInterface.class, this.a.convertSettings(webSettings)));
    }
}
