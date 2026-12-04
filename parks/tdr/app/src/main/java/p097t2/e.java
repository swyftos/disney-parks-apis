package p097t2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: KeyPath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f19882c = new e("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f19883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f19884b;

    public e(String... strArr) {
        this.f19883a = Arrays.asList(strArr);
    }

    private boolean b() {
        List<String> list = this.f19883a;
        return list.get(list.size() - 1).equals("**");
    }

    private boolean f(String str) {
        return "__container".equals(str);
    }

    public e a(String str) {
        e eVar = new e(this);
        eVar.f19883a.add(str);
        return eVar;
    }

    public boolean c(String str, int i5) {
        if (i5 >= this.f19883a.size()) {
            return false;
        }
        boolean z4 = i5 == this.f19883a.size() - 1;
        String str2 = this.f19883a.get(i5);
        if (!str2.equals("**")) {
            return (z4 || (i5 == this.f19883a.size() + (-2) && b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z4 && this.f19883a.get(i5 + 1).equals(str)) {
            return i5 == this.f19883a.size() + (-2) || (i5 == this.f19883a.size() + (-3) && b());
        }
        if (z4) {
            return true;
        }
        int i6 = i5 + 1;
        if (i6 < this.f19883a.size() - 1) {
            return false;
        }
        return this.f19883a.get(i6).equals(str);
    }

    public f d() {
        return this.f19884b;
    }

    public int e(String str, int i5) {
        if (f(str)) {
            return 0;
        }
        if (this.f19883a.get(i5).equals("**")) {
            return (i5 != this.f19883a.size() - 1 && this.f19883a.get(i5 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean g(String str, int i5) {
        if (f(str)) {
            return true;
        }
        if (i5 >= this.f19883a.size()) {
            return false;
        }
        return this.f19883a.get(i5).equals(str) || this.f19883a.get(i5).equals("**") || this.f19883a.get(i5).equals("*");
    }

    public boolean h(String str, int i5) {
        return "__container".equals(str) || i5 < this.f19883a.size() - 1 || this.f19883a.get(i5).equals("**");
    }

    public e i(f fVar) {
        e eVar = new e(this);
        eVar.f19884b = fVar;
        return eVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.f19883a);
        sb.append(",resolved=");
        sb.append(this.f19884b != null);
        sb.append('}');
        return sb.toString();
    }

    private e(e eVar) {
        this.f19883a = new ArrayList(eVar.f19883a);
        this.f19884b = eVar.f19884b;
    }
}
