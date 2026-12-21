package io.realm;

import io.realm.internal.CheckedRow;
import io.realm.internal.OsObjectStore;
import io.realm.internal.OsResults;
import io.realm.internal.Table;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: io.realm.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MutableRealmObjectSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C3616z extends AbstractC3477e0 {

    /* JADX INFO: renamed from: io.realm.z$a */
    /* JADX INFO: compiled from: MutableRealmObjectSchema.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37511a;

        static {
            int[] iArr = new int[RealmFieldType.values().length];
            f37511a = iArr;
            try {
                iArr[RealmFieldType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37511a[RealmFieldType.DATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    C3616z(AbstractC3452a abstractC3452a, AbstractC3489g0 abstractC3489g0, Table table) {
        super(abstractC3452a, abstractC3489g0, table, new AbstractC3477e0.a(table));
    }

    private void A(String str) {
        if (this.f34682c.n(str) == -1) {
            return;
        }
        throw new IllegalArgumentException("Field already exists in '" + h() + "': " + str);
    }

    private void B(String str, RealmFieldType realmFieldType) {
        int i10 = a.f37511a[realmFieldType.ordinal()];
        if (i10 == 1) {
            throw new IllegalArgumentException("Boolean fields cannot be marked as primary keys: " + str);
        }
        if (i10 != 2) {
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
        AbstractC3477e0.g(str);
        A(str);
    }

    static boolean E(EnumC3561p[] enumC3561pArr, EnumC3561p enumC3561p) {
        if (enumC3561pArr != null && enumC3561pArr.length != 0) {
            for (EnumC3561p enumC3561p2 : enumC3561pArr) {
                if (enumC3561p2 == enumC3561p) {
                    return true;
                }
            }
        }
        return false;
    }

    private void y(String str, EnumC3561p[] enumC3561pArr) {
        if (enumC3561pArr != null) {
            boolean z10 = false;
            try {
                if (enumC3561pArr.length > 0) {
                    if (E(enumC3561pArr, EnumC3561p.INDEXED)) {
                        x(str);
                        z10 = true;
                    }
                    if (E(enumC3561pArr, EnumC3561p.PRIMARY_KEY)) {
                        b(str);
                    }
                }
            } catch (Exception e10) {
                long jI = i(str);
                if (z10) {
                    this.f34682c.F(jI);
                }
                throw ((RuntimeException) e10);
            }
        }
    }

    private void z() {
        if (this.f34681b.f34659c.u()) {
            throw new UnsupportedOperationException("'addPrimaryKey' is not supported by synced Realms.");
        }
    }

    @Override // io.realm.AbstractC3477e0
    public AbstractC3477e0 a(String str, Class<?> cls, EnumC3561p... enumC3561pArr) throws Exception {
        AbstractC3477e0.b bVar = AbstractC3477e0.f34676e.get(cls);
        if (bVar == null) {
            if (!AbstractC3477e0.f34679h.containsKey(cls)) {
                if (Z.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Use 'addRealmObjectField()' instead to add fields that link to other RealmObjects: %s(%s)", str, cls));
                }
                throw new IllegalArgumentException(String.format(Locale.US, "Realm doesn't support this field type: %s(%s)", str, cls));
            }
            throw new IllegalArgumentException("Use addRealmObjectField() instead to add fields that link to other RealmObjects: " + str);
        }
        if (E(enumC3561pArr, EnumC3561p.PRIMARY_KEY)) {
            z();
            C(str, cls);
        }
        D(str);
        boolean z10 = bVar.f34687c;
        if (E(enumC3561pArr, EnumC3561p.REQUIRED)) {
            z10 = false;
        }
        long jA = this.f34682c.a(bVar.f34685a, str, z10);
        try {
            y(str, enumC3561pArr);
            return this;
        } catch (Exception e10) {
            this.f34682c.E(jA);
            throw e10;
        }
    }

    @Override // io.realm.AbstractC3477e0
    public AbstractC3477e0 b(String str) {
        z();
        AbstractC3477e0.g(str);
        f(str);
        String strC = OsObjectStore.c(this.f34681b.f34661e, h());
        if (strC != null) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "Field '%s' has been already defined as primary key.", strC));
        }
        long jI = i(str);
        RealmFieldType realmFieldTypeK = k(str);
        B(str, realmFieldTypeK);
        if (realmFieldTypeK != RealmFieldType.STRING && !this.f34682c.x(jI)) {
            this.f34682c.c(jI);
        }
        OsObjectStore.e(this.f34681b.f34661e, h(), str);
        return this;
    }

    @Override // io.realm.AbstractC3477e0
    public AbstractC3477e0 c(String str, AbstractC3477e0 abstractC3477e0) {
        AbstractC3477e0.g(str);
        A(str);
        this.f34682c.b(RealmFieldType.LIST, str, this.f34681b.f34661e.getTable(Table.u(abstractC3477e0.h())));
        return this;
    }

    @Override // io.realm.AbstractC3477e0
    public AbstractC3477e0 d(String str, Class<?> cls) {
        AbstractC3477e0.g(str);
        A(str);
        AbstractC3477e0.b bVar = AbstractC3477e0.f34676e.get(cls);
        if (bVar != null) {
            this.f34682c.a(bVar.f34686b, str, bVar.f34687c);
            return this;
        }
        if (!cls.equals(AbstractC3477e0.class) && !Z.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException(String.format(Locale.US, "RealmList does not support lists with this type: %s(%s)", str, cls));
        }
        throw new IllegalArgumentException("Use 'addRealmListField(String name, RealmObjectSchema schema)' instead to add lists that link to other RealmObjects: " + str);
    }

    @Override // io.realm.AbstractC3477e0
    public AbstractC3477e0 e(String str, AbstractC3477e0 abstractC3477e0) {
        AbstractC3477e0.g(str);
        A(str);
        this.f34682c.b(RealmFieldType.OBJECT, str, this.f34681b.f34661e.getTable(Table.u(abstractC3477e0.h())));
        return this;
    }

    @Override // io.realm.AbstractC3477e0
    public AbstractC3477e0 r(String str) {
        this.f34681b.D();
        AbstractC3477e0.g(str);
        if (!n(str)) {
            throw new IllegalStateException(str + " does not exist.");
        }
        long jI = i(str);
        String strH = h();
        if (str.equals(OsObjectStore.c(this.f34681b.f34661e, strH))) {
            OsObjectStore.e(this.f34681b.f34661e, strH, str);
        }
        this.f34682c.E(jI);
        return this;
    }

    @Override // io.realm.AbstractC3477e0
    public AbstractC3477e0 s() {
        this.f34681b.D();
        String strC = OsObjectStore.c(this.f34681b.f34661e, h());
        if (strC == null) {
            throw new IllegalStateException(h() + " doesn't have a primary key.");
        }
        long jN = this.f34682c.n(strC);
        if (this.f34682c.x(jN)) {
            this.f34682c.F(jN);
        }
        OsObjectStore.e(this.f34681b.f34661e, h(), null);
        return this;
    }

    @Override // io.realm.AbstractC3477e0
    public AbstractC3477e0 t(String str, String str2) {
        this.f34681b.D();
        AbstractC3477e0.g(str);
        f(str);
        AbstractC3477e0.g(str2);
        A(str2);
        this.f34682c.G(i(str), str2);
        return this;
    }

    @Override // io.realm.AbstractC3477e0
    public AbstractC3477e0 u(String str, boolean z10) {
        v(str, !z10);
        return this;
    }

    @Override // io.realm.AbstractC3477e0
    public AbstractC3477e0 v(String str, boolean z10) {
        long jN = this.f34682c.n(str);
        boolean zQ = q(str);
        RealmFieldType realmFieldTypeQ = this.f34682c.q(jN);
        if (realmFieldTypeQ == RealmFieldType.OBJECT) {
            throw new IllegalArgumentException("Cannot modify the required state for RealmObject references: " + str);
        }
        if (realmFieldTypeQ == RealmFieldType.LIST) {
            throw new IllegalArgumentException("Cannot modify the required state for RealmList references: " + str);
        }
        if (z10 && zQ) {
            throw new IllegalStateException("Field is already required: " + str);
        }
        if (!z10 && !zQ) {
            throw new IllegalStateException("Field is already nullable: " + str);
        }
        if (!z10) {
            this.f34682c.f(jN);
            return this;
        }
        try {
            this.f34682c.e(jN);
            return this;
        } catch (RuntimeException e10) {
            if (e10.getMessage().contains("has null value(s) in property")) {
                throw new IllegalStateException(e10.getMessage());
            }
            throw e10;
        }
    }

    @Override // io.realm.AbstractC3477e0
    public AbstractC3477e0 w(AbstractC3477e0.c cVar) {
        if (cVar != null) {
            OsResults osResultsF = OsResults.e(this.f34681b.f34661e, this.f34682c.T()).f();
            long jQ = osResultsF.q();
            if (jQ > 2147483647L) {
                throw new UnsupportedOperationException("Too many results to iterate: " + jQ);
            }
            int iQ = (int) osResultsF.q();
            for (int i10 = 0; i10 < iQ; i10++) {
                DynamicRealmObject dynamicRealmObject = new DynamicRealmObject(this.f34681b, new CheckedRow(osResultsF.i(i10)));
                if (dynamicRealmObject.Dn()) {
                    cVar.a(dynamicRealmObject);
                }
            }
        }
        return this;
    }

    public AbstractC3477e0 x(String str) {
        AbstractC3477e0.g(str);
        f(str);
        long jI = i(str);
        if (!this.f34682c.x(jI)) {
            this.f34682c.c(jI);
            return this;
        }
        throw new IllegalStateException(str + " already has an index.");
    }
}
