package X1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TransitionValues.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f5103b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f5102a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<m> f5104c = new ArrayList<>();

    @Deprecated
    public s() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f5103b == sVar.f5103b && this.f5102a.equals(sVar.f5102a);
    }

    public int hashCode() {
        return (this.f5103b.hashCode() * 31) + this.f5102a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f5103b + "\n") + "    values:";
        for (String str2 : this.f5102a.keySet()) {
            str = str + "    " + str2 + ": " + this.f5102a.get(str2) + "\n";
        }
        return str;
    }

    public s(View view) {
        this.f5103b = view;
    }
}
