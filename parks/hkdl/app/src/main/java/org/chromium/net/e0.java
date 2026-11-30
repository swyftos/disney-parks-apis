package org.chromium.net;

import org.chromium.base.ApplicationStatus;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class e0 extends NetworkChangeNotifierAutoDetect.h implements ApplicationStatus.b {
    private boolean b;

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.h
    protected void a() {
        if (this.b) {
            return;
        }
        ApplicationStatus.g(this);
        this.b = true;
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.h
    protected void b(NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect) {
        super.b(networkChangeNotifierAutoDetect);
        ApplicationStatus.f(this);
        e(0);
    }

    public void e(int i) {
        if (ApplicationStatus.hasVisibleActivities()) {
            c();
        } else {
            d();
        }
    }
}
