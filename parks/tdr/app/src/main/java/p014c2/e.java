package p014c2;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: WebSettingsAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebSettingsBoundaryInterface f13707a;

    public e(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f13707a = webSettingsBoundaryInterface;
    }

    public void a(int i5) {
        this.f13707a.setForceDark(i5);
    }

    public void b(int i5) {
        this.f13707a.setForceDarkBehavior(i5);
    }
}
