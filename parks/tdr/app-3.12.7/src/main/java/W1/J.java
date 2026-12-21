package W1;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: compiled from: WindowIdApi18.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class J implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WindowId f12461a;

    J(View view) {
        this.f12461a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof J) && ((J) obj).f12461a.equals(this.f12461a);
    }

    public int hashCode() {
        return this.f12461a.hashCode();
    }
}
