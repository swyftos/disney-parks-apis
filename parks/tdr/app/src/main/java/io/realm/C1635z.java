package io.realm;

import io.realm.internal.CheckedRow;
import io.realm.internal.OsObjectStore;
import io.realm.internal.OsResults;
import io.realm.internal.Table;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: io.realm.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MutableRealmObjectSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class C1635z extends AbstractC1502e0 {

    /* JADX INFO: renamed from: io.realm.z$a */
    /* JADX INFO: compiled from: MutableRealmObjectSchema.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RealmFieldType.values().length];
            a = iArr;
            try {
                iArr[RealmFieldType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RealmFieldType.DATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    C1635z(AbstractC1477a abstractC1477a, AbstractC1514g0 abstractC1514g0, Table table) {
        super(abstractC1477a, abstractC1514g0, table, new AbstractC1502e0.a(table));
    }

    private void A(String str) {
        if (this.c.n(str) == -1) {
            return;
        }
        throw new IllegalArgumentException("Field already exists in '" + h() + "': " + str);
    }

    private void B(String str, RealmFieldType realmFieldType) {
        int i = a.a[realmFieldType.ordinal()];
        if (i == 1) {
            throw new IllegalArgumentException("Boolean fields cannot be marked as primary keys: " + str);
        }
        if (i != 2) {
            return;
        }
        throw new IllegalArgumentException("Date fields cannot be marked as primary keys: " + str);
    }

    private void C(String str, Class<?> cls) {
        if (cls == Boolean.TYPE || cls == Boolean.class) {
            B(str, RealmFieldType.BOOLEAN);
        }
        if (cls == Date.class) {
            B(str, RealmFieldType.DATE);
        }
    }

    private void D(String str) {
        AbstractC1502e0.g(str);
        A(str);
    }

    static boolean E(EnumC1586p[] enumC1586pArr, EnumC1586p enumC1586p) {
        if (enumC1586pArr != null && enumC1586pArr.length != 0) {
            for (EnumC1586p enumC1586p2 : enumC1586pArr) {
                if (enumC1586p2 == enumC1586p) {
                    return true;
                }
            }
        }
        return false;
    }

    private void y(String str, EnumC1586p[] enumC1586pArr) {
        if (enumC1586pArr != null) {
            boolean z = false;
            try {
                if (enumC1586pArr.length > 0) {
                    if (E(enumC1586pArr, EnumC1586p.INDEXED)) {
                        x(str);
                        z = true;
                    }
                    if (E(enumC1586pArr, EnumC1586p.PRIMARY_KEY)) {
                        b(str);
                    }
                }
            } catch (Exception e) {
                long jI = i(str);
                if (z) {
                    this.c.F(jI);
                }
                throw ((RuntimeException) e);
            }
        }
    }

    private void z() {
        if (this.b.c.u()) {
            throw new UnsupportedOperationException("'addPrimaryKey' is not supported by synced Realms.");
        }
    }

    @Override // io.realm.AbstractC1502e0
    public AbstractC1502e0 a(String str, Class<?> cls, EnumC1586p... enumC1586pArr) throws Exception {
        AbstractC1502e0.b bVar = AbstractC1502e0.e.get(cls);
        if (bVar == null) {
            if (!AbstractC1502e0.h.containsKey(cls)) {
                if (Z.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Use 'addRealmObjectField()' instead to add fields that link to other RealmObjects: %s(%s)", str, cls));
                }
                throw new IllegalArgumentException(String.format(Locale.US, "Realm doesn't support this field type: %s(%s)", str, cls));
            }
            throw new IllegalArgumentException("Use addRealmObjectField() instead to add fields that link to other RealmObjects: " + str);
        }
        if (E(enumC1586pArr, EnumC1586p.PRIMARY_KEY)) {
            z();
            C(str, cls);
        }
        D(str);
        boolean z = bVar.c;
        if (E(enumC1586pArr, EnumC1586p.REQUIRED)) {
            z = false;
        }
        long jA = this.c.a(bVar.a, str, z);
        try {
            y(str, enumC1586pArr);
            return this;
        } catch (Exception e) {
            this.c.E(jA);
            throw e;
        }
    }

    @Override // io.realm.AbstractC1502e0
    public AbstractC1502e0 b(String str) {
        z();
        AbstractC1502e0.g(str);
        f(str);
        String strC = OsObjectStore.c(this.b.e, h());
        if (strC != null) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "Field '%s' has been already defined as primary key.", strC));
        }
        long jI = i(str);
        RealmFieldType realmFieldTypeK = k(str);
        B(str, realmFieldTypeK);
        if (realmFieldTypeK != RealmFieldType.STRING && !this.c.x(jI)) {
            this.c.c(jI);
        }
        OsObjectStore.e(this.b.e, h(), str);
        return this;
    }

    @Override // io.realm.AbstractC1502e0
    public AbstractC1502e0 c(String str, AbstractC1502e0 abstractC1502e0) {
        AbstractC1502e0.g(str);
        A(str);
        this.c.b(RealmFieldType.LIST, str, this.b.e.getTable(Table.u(abstractC1502e0.h())));
        return this;
    }

    @Override // io.realm.AbstractC1502e0
    public AbstractC1502e0 d(String str, Class<?> cls) {
        AbstractC1502e0.g(str);
        A(str);
        AbstractC1502e0.b bVar = AbstractC1502e0.e.get(cls);
        if (bVar != null) {
            this.c.a(bVar.b, str, bVar.c);
            return this;
        }
        if (!cls.equals(AbstractC1502e0.class) && !Z.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException(String.format(Locale.US, "RealmList does not support lists with this type: %s(%s)", str, cls));
        }
        throw new IllegalArgumentException("Use 'addRealmListField(String name, RealmObjectSchema schema)' instead to add lists that link to other RealmObjects: " + str);
    }

    @Override // io.realm.AbstractC1502e0
    public AbstractC1502e0 e(String str, AbstractC1502e0 abstractC1502e0) {
        AbstractC1502e0.g(str);
        A(str);
        this.c.b(RealmFieldType.OBJECT, str, this.b.e.getTable(Table.u(abstractC1502e0.h())));
        return this;
    }

    @Override // io.realm.AbstractC1502e0
    public AbstractC1502e0 r(String str) {
        this.b.E();
        AbstractC1502e0.g(str);
        if (!n(str)) {
            throw new IllegalStateException(str + " does not exist.");
        }
        long jI = i(str);
        String strH = h();
        if (str.equals(OsObjectStore.c(this.b.e, strH))) {
            OsObjectStore.e(this.b.e, strH, str);
        }
        this.c.E(jI);
        return this;
    }

    @Override // io.realm.AbstractC1502e0
    public AbstractC1502e0 s() {
        this.b.E();
        String strC = OsObjectStore.c(this.b.e, h());
        if (strC == null) {
            throw new IllegalStateException(h() + " doesn't have a primary key.");
        }
        long jN = this.c.n(strC);
        if (this.c.x(jN)) {
            this.c.F(jN);
        }
        OsObjectStore.e(this.b.e, h(), null);
        return this;
    }

    @Override // io.realm.AbstractC1502e0
    public AbstractC1502e0 t(String str, String str2) {
        this.b.E();
        AbstractC1502e0.g(str);
        f(str);
        AbstractC1502e0.g(str2);
        A(str2);
        this.c.G(i(str), str2);
        return this;
    }

    @Override // io.realm.AbstractC1502e0
    public AbstractC1502e0 u(String str, boolean z) {
        v(str, !z);
        return this;
    }

    @Override // io.realm.AbstractC1502e0
    public AbstractC1502e0 v(String str, boolean z) {
        long jN = this.c.n(str);
        boolean zQ = q(str);
        RealmFieldType realmFieldTypeQ = this.c.q(jN);
        if (realmFieldTypeQ == RealmFieldType.OBJECT) {
            throw new IllegalArgumentException("Cannot modify the required state for RealmObject references: " + str);
        }
        if (realmFieldTypeQ == RealmFieldType.LIST) {
            throw new IllegalArgumentException("Cannot modify the required state for RealmList references: " + str);
        }
        if (z && zQ) {
            throw new IllegalStateException("Field is already required: " + str);
        }
        if (!z && !zQ) {
            throw new IllegalStateException("Field is already nullable: " + str);
        }
        if (!z) {
            this.c.f(jN);
            return this;
        }
        try {
            this.c.e(jN);
            return this;
        } catch (RuntimeException e) {
            if (e.getMessage().contains("has null value(s) in property")) {
                throw new IllegalStateException(e.getMessage());
            }
            throw e;
        }
    }

    @Override // io.realm.AbstractC1502e0
    public AbstractC1502e0 w(AbstractC1502e0.c cVar) {
        if (cVar != null) {
            OsResults osResultsF = OsResults.e(this.b.e, this.c.T()).f();
            long jQ = osResultsF.q();
            if (jQ > 2147483647L) {
                throw new UnsupportedOperationException("Too many results to iterate: " + jQ);
            }
            int iQ = (int) osResultsF.q();
            for (int i = 0; i < iQ; i++) {
                DynamicRealmObject dynamicRealmObject = new DynamicRealmObject(this.b, new CheckedRow(osResultsF.i(i)));
                if (dynamicRealmObject.Xm()) {
                    cVar.a(dynamicRealmObject);
                }
            }
        }
        return this;
    }

    public AbstractC1502e0 x(String str) {
        AbstractC1502e0.g(str);
        f(str);
        long jI = i(str);
        if (!this.c.x(jI)) {
            this.c.c(jI);
            return this;
        }
        throw new IllegalStateException(str + " already has an index.");
    }
}
