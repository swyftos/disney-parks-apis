package X1;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: compiled from: WindowIdApi18.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class J implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WindowId f4966a;

    J(View view) {
        this.f4966a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof J) && ((J) obj).f4966a.equals(this.f4966a);
    }

    public int hashCode() {
        return this.f4966a.hashCode();
    }
}
