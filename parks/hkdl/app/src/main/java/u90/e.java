package u90;

import com.disney.wdpro.service.business.dining.DiningApiClientImpl;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
abstract class e {
    static final e a = a().f(10485760).d(DiningApiClientImpl.STATUS_CODE_OK).b(10000).c(604800000).e(81920).a();

    static abstract class a {
        a() {
        }

        abstract e a();

        abstract a b(int i);

        abstract a c(long j);

        abstract a d(int i);

        abstract a e(int i);

        abstract a f(long j);
    }

    e() {
    }

    static a a() {
        return new u90.a.b();
    }

    abstract int b();

    abstract long c();

    abstract int d();

    abstract int e();

    abstract long f();
}
