package p238s2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: KeyPath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f51323c = new e("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f51324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f51325b;

    public e(String... strArr) {
        this.f51324a = Arrays.asList(strArr);
    }

    private boolean b() {
        List<String> list = this.f51324a;
        return list.get(list.size() - 1).equals("**");
    }

    private boolean f(String str) {
        return "__container".equals(str);
    }

    public e a(String str) {
        e eVar = new e(this);
        eVar.f51324a.add(str);
        return eVar;
    }

    public boolean c(String str, int i10) {
        if (i10 >= this.f51324a.size()) {
            return false;
        }
        boolean z10 = i10 == this.f51324a.size() - 1;
        String str2 = this.f51324a.get(i10);
        if (!str2.equals("**")) {
            return (z10 || (i10 == this.f51324a.size() + (-2) && b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z10 && this.f51324a.get(i10 + 1).equals(str)) {
            return i10 == this.f51324a.size() + (-2) || (i10 == this.f51324a.size() + (-3) && b());
        }
        if (z10) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < this.f51324a.size() - 1) {
            return false;
        }
        return this.f51324a.get(i11).equals(str);
    }

    public f d() {
        return this.f51325b;
    }

    public int e(String str, int i10) {
        if (f(str)) {
            return 0;
        }
        if (this.f51324a.get(i10).equals("**")) {
            return (i10 != this.f51324a.size() - 1 && this.f51324a.get(i10 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean g(String str, int i10) {
        if (f(str)) {
            return true;
        }
        if (i10 >= this.f51324a.size()) {
            return false;
        }
        return this.f51324a.get(i10).equals(str) || this.f51324a.get(i10).equals("**") || this.f51324a.get(i10).equals("*");
    }

    public boolean h(String str, int i10) {
        return "__container".equals(str) || i10 < this.f51324a.size() - 1 || this.f51324a.get(i10).equals("**");
    }

    public e i(f fVar) {
        e eVar = new e(this);
        eVar.f51325b = fVar;
        return eVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.f51324a);
        sb2.append(",resolved=");
        sb2.append(this.f51325b != null);
        sb2.append('}');
        return sb2.toString();
    }

    private e(e eVar) {
        this.f51324a = new ArrayList(eVar.f51324a);
        this.f51325b = eVar.f51325b;
    }
}
