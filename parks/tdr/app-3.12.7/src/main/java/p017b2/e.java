package p017b2;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: WebSettingsAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebSettingsBoundaryInterface f22590a;

    public e(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f22590a = webSettingsBoundaryInterface;
    }

    public void a(int i10) {
        this.f22590a.setForceDark(i10);
    }

    public void b(int i10) {
        this.f22590a.setForceDarkBehavior(i10);
    }
}
