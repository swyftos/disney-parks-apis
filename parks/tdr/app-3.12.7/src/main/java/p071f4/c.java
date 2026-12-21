package p071f4;

/* JADX INFO: compiled from: Encoding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33360a;

    private c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f33360a = str;
    }

    public static c b(String str) {
        return new c(str);
    }

    public String a() {
        return this.f33360a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f33360a.equals(((c) obj).f33360a);
        }
        return false;
    }

    public int hashCode() {
        return this.f33360a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f33360a + "\"}";
    }
}
