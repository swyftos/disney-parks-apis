package io.realm;

import io.realm.exceptions.RealmException;
import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NativeRealmAny f34572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private N.a f34573b;

    /* JADX INFO: compiled from: RealmAnyOperator.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34574a;

        static {
            int[] iArr = new int[N.a.values().length];
            f34574a = iArr;
            try {
                iArr[N.a.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34574a[N.a.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34574a[N.a.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34574a[N.a.BINARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34574a[N.a.DATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34574a[N.a.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34574a[N.a.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f34574a[N.a.DECIMAL128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f34574a[N.a.OBJECT_ID.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f34574a[N.a.UUID.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f34574a[N.a.OBJECT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f34574a[N.a.NULL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    protected Q(N.a aVar) {
        this.f34573b = aVar;
    }

    static Q b(AbstractC3452a abstractC3452a, NativeRealmAny nativeRealmAny) {
        N.a type = nativeRealmAny.getType();
        switch (a.f34574a[type.ordinal()]) {
            case 1:
                return new C3596v(nativeRealmAny);
            case 2:
                return new C3476e(nativeRealmAny);
            case 3:
                return new C3532k0(nativeRealmAny);
            case 4:
                return new C3464c(nativeRealmAny);
            case 5:
                return new C3500i(nativeRealmAny);
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return new r(nativeRealmAny);
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C3543m(nativeRealmAny);
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                return new C3531k(nativeRealmAny);
            case 9:
                return new E(nativeRealmAny);
            case 10:
                return new C3544m0(nativeRealmAny);
            case 11:
                if (abstractC3452a instanceof M) {
                    try {
                        return new C3459b0(abstractC3452a, nativeRealmAny, nativeRealmAny.getModelClass(abstractC3452a.f34661e, abstractC3452a.f34659c.n()));
                    } catch (RealmException unused) {
                    }
                }
                return new C3555o(abstractC3452a, nativeRealmAny);
            case 12:
                return new B(nativeRealmAny);
            default:
                throw new ClassCastException("Couldn't cast to " + type);
        }
    }

    private synchronized NativeRealmAny d() {
        try {
            if (this.f34572a == null) {
                this.f34572a = a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f34572a;
    }

    protected abstract NativeRealmAny a();

    long c() {
        return d().getNativePtr();
    }

    N.a e() {
        return this.f34573b;
    }

    Class<?> f() {
        return this.f34573b.b();
    }

    abstract <T> T g(Class<T> cls);

    protected Q(N.a aVar, NativeRealmAny nativeRealmAny) {
        this.f34573b = aVar;
        this.f34572a = nativeRealmAny;
    }
}
