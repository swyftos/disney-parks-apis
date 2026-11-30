package u70;

import com.google.common.collect.u0;
import j70.m;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class g extends e {

    public static final class a extends e.a<a> {

        /* JADX INFO: renamed from: u70.g$a$a, reason: collision with other inner class name */
        class C0058a extends com.disney.wdpro.support.calendar.a {
            C0058a() {
            }

            @Override // com.disney.wdpro.support.calendar.a
            public List<x70.e> b(x70.c cVar) {
                if (!cVar.equals(a.this.defaultCalendarCategory.b())) {
                    return u0.h();
                }
                a aVar = a.this;
                return u0.k(new x70.e[]{new x70.e(aVar.startDate, aVar.endDate)});
            }
        }

        public g f() {
            this.defaultCalendarCategory = new x70.a.C0071a().h(j70.c.white).k(m.CalendarDateRecommender).m(m.CalendarDateRecommenderSelected).o(true).n(j70.c.hyperion_violet_700).j(new x70.c.a().g()).i();
            if (this.adapter == null) {
                this.adapter = new C0058a();
            }
            this.calendarCategoryList.add(this.defaultCalendarCategory);
            return new g(this);
        }

        public a g(x70.c cVar) {
            this.calendarCategoryList.add(new x70.a.C0071a().h(-1).k(m.CalendarDateRecommenderDisabled).l(false).j(cVar).i());
            return this;
        }
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ Calendar A() {
        return super.A();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ List B() {
        return super.B();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ boolean C() {
        return super.C();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ com.disney.wdpro.support.calendar.internal.h D() {
        return super.D();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ int E() {
        return super.E();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ int F() {
        return super.F();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ String G() {
        return super.G();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ int H() {
        return super.H();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ t70.a I() {
        super.I();
        return null;
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ boolean J() {
        return super.J();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ void K(Calendar calendar) {
        super.K(calendar);
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ Calendar L() {
        return super.L();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ int a() {
        return super.a();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ String b() {
        return super.b();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ List c() {
        return super.c();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ com.disney.wdpro.support.calendar.a d() {
        return super.d();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ boolean e() {
        return super.e();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ int f() {
        return super.f();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ int g() {
        return super.g();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ Locale getLocale() {
        return super.getLocale();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ boolean h() {
        return super.h();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ f i() {
        super.i();
        return null;
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ boolean k() {
        return super.k();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ String l() {
        return super.l();
    }

    @Override // u70.e, u70.c
    public int m() {
        return m.RecommenderCalendarMonthYearHeader;
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ int n() {
        return super.n();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ TimeZone o() {
        return super.o();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ int p() {
        return super.p();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ boolean q() {
        return super.q();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ boolean r() {
        return super.r();
    }

    @Override // u70.e, u70.c
    public int s() {
        return m.RecommenderCalendarMonthYearHeader;
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ int t() {
        return super.t();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ x70.a u() {
        return super.u();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ d v() {
        super.v();
        return null;
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ String w() {
        return super.w();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ int x() {
        return super.x();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ int y() {
        return super.y();
    }

    @Override // u70.e, u70.c
    public /* bridge */ /* synthetic */ boolean z() {
        return super.z();
    }

    private g(a aVar) {
        super(aVar);
    }
}
