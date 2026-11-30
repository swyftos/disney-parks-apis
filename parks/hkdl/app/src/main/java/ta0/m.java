package ta0;

import java.util.Date;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class m extends e.a {
    private Integer a;
    private Integer b;
    private Integer c;
    private Date d;
    private Integer e;
    private String f;

    m() {
    }

    @Override // ta0.e.a
    public final e a() {
        return new o(this.a, this.b, this.c, this.d, this.e, this.f, null);
    }

    @Override // ta0.e.a
    public final e.a b(Integer num) {
        this.b = num;
        return this;
    }

    @Override // ta0.e.a
    public final e.a c(Integer num) {
        this.a = num;
        return this;
    }

    @Override // ta0.e.a
    public final e.a d(Integer num) {
        this.c = num;
        return this;
    }

    @Override // ta0.e.a
    public final e.a e(String str) {
        this.f = str;
        return this;
    }

    @Override // ta0.e.a
    public final e.a f(Date date) {
        this.d = date;
        return this;
    }

    @Override // ta0.e.a
    public final e.a g(Integer num) {
        this.e = num;
        return this;
    }
}
