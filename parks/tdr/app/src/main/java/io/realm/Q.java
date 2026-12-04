package io.realm;

import io.realm.exceptions.RealmException;
import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class Q {
    private NativeRealmAny a;
    private N.a b;

    /* JADX INFO: compiled from: RealmAnyOperator.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[N.a.values().length];
            a = iArr;
            try {
                iArr[N.a.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[N.a.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[N.a.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[N.a.BINARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[N.a.DATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[N.a.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[N.a.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[N.a.DECIMAL128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[N.a.OBJECT_ID.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[N.a.UUID.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[N.a.OBJECT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[N.a.NULL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    protected Q(N.a aVar) {
        this.b = aVar;
    }

    static Q b(AbstractC1477a abstractC1477a, NativeRealmAny nativeRealmAny) {
        N.a type = nativeRealmAny.getType();
        switch (a.a[type.ordinal()]) {
            case 1:
                return new C1615v(nativeRealmAny);
            case 2:
                return new C1501e(nativeRealmAny);
            case 3:
                return new C1557k0(nativeRealmAny);
            case 4:
                return new C1489c(nativeRealmAny);
            case 5:
                return new C1525i(nativeRealmAny);
            case 6:
                return new r(nativeRealmAny);
            case 7:
                return new C1568m(nativeRealmAny);
            case 8:
                return new C1556k(nativeRealmAny);
            case 9:
                return new E(nativeRealmAny);
            case 10:
                return new C1569m0(nativeRealmAny);
            case 11:
                if (abstractC1477a instanceof M) {
                    try {
                        return new C1484b0(abstractC1477a, nativeRealmAny, nativeRealmAny.getModelClass(abstractC1477a.e, abstractC1477a.c.n()));
                    } catch (RealmException unused) {
                    }
                }
                return new C1580o(abstractC1477a, nativeRealmAny);
            case 12:
                return new B(nativeRealmAny);
            default:
                throw new ClassCastException("Couldn't cast to " + type);
        }
    }

    private synchronized NativeRealmAny d() {
        try {
            if (this.a == null) {
                this.a = a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }

    protected abstract NativeRealmAny a();

    long c() {
        return d().getNativePtr();
    }

    N.a e() {
        return this.b;
    }

    Class<?> f() {
        return this.b.b();
    }

    abstract <T> T g(Class<T> cls);

    protected Q(N.a aVar, NativeRealmAny nativeRealmAny) {
        this.b = aVar;
        this.a = nativeRealmAny;
    }
}
