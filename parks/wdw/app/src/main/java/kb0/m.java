package kb0;

import java.util.Date;

/* JADX INFO: loaded from: classes30.dex */
final class m extends e.a {
    private Integer a;
    private Integer b;
    private Integer c;
    private Date d;
    private Integer e;
    private String f;

    m() {
    }

    @Override // kb0.e.a
    public final e a() {
        return new o(this.a, this.b, this.c, this.d, this.e, this.f, null);
    }

    @Override // kb0.e.a
    public final e.a b(Integer num) {
        this.b = num;
        return this;
    }

    @Override // kb0.e.a
    public final e.a c(Integer num) {
        this.a = num;
        return this;
    }

    @Override // kb0.e.a
    public final e.a d(Integer num) {
        this.c = num;
        return this;
    }

    @Override // kb0.e.a
    public final e.a e(String str) {
        this.f = str;
        return this;
    }

    @Override // kb0.e.a
    public final e.a f(Date date) {
        this.d = date;
        return this;
    }

    @Override // kb0.e.a
    public final e.a g(Integer num) {
        this.e = num;
        return this;
    }
}
