package ca;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: classes13.dex */
public class p {
    private final WebSettingsBoundaryInterface a;

    public p(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.a = webSettingsBoundaryInterface;
    }

    public void a(int i) {
        this.a.setForceDark(i);
    }

    public void b(int i) {
        this.a.setForceDarkBehavior(i);
    }

    public void c(boolean z) {
        this.a.setPaymentRequestEnabled(z);
    }
}
