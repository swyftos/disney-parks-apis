package W1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TransitionValues.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f12598b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f12597a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<m> f12599c = new ArrayList<>();

    @Deprecated
    public s() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f12598b == sVar.f12598b && this.f12597a.equals(sVar.f12597a);
    }

    public int hashCode() {
        return (this.f12598b.hashCode() * 31) + this.f12597a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f12598b + "\n") + "    values:";
        for (String str2 : this.f12597a.keySet()) {
            str = str + "    " + str2 + ": " + this.f12597a.get(str2) + "\n";
        }
        return str;
    }

    public s(View view) {
        this.f12598b = view;
    }
}
