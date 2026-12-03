package N4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K4 {
    private String a;
    private String b;
    private String c;
    private String d;
    private N5 e;
    private String f;
    private Boolean g;
    private Boolean h;
    private Boolean i;
    private Integer j;
    private Integer k;

    public final K4 b(String str) {
        this.a = str;
        return this;
    }

    public final K4 c(String str) {
        this.b = str;
        return this;
    }

    public final K4 d(Integer num) {
        this.j = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final K4 e(Boolean bool) {
        this.g = bool;
        return this;
    }

    public final K4 f(Boolean bool) {
        this.i = bool;
        return this;
    }

    public final K4 g(Boolean bool) {
        this.h = bool;
        return this;
    }

    public final K4 h(N5 n9) {
        this.e = n9;
        return this;
    }

    public final K4 i(String str) {
        this.f = str;
        return this;
    }

    public final K4 j(String str) {
        this.c = str;
        return this;
    }

    public final K4 k(Integer num) {
        this.k = num;
        return this;
    }

    public final K4 l(String str) {
        this.d = str;
        return this;
    }

    public final N4 m() {
        return new N4(this, null);
    }
}
