package io.realm.internal;

import io.realm.C;
import io.realm.InterfaceC3471d0;
import io.realm.RealmFieldType;
import io.realm.Z;
import io.realm.exceptions.RealmException;
import java.util.UUID;
import org.bson.types.ObjectId;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Keep
public class OsObject implements h {
    private static final long nativeFinalizerPtr = nativeGetFinalizerPtr();
    private final long nativePtr;
    private j<b> observerPairs = new j<>();

    private static class a implements j.a<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f34727a;

        a(String[] strArr) {
            this.f34727a = strArr;
        }

        private C b() {
            String[] strArr = this.f34727a;
            boolean z10 = strArr == null;
            if (z10) {
                strArr = new String[0];
            }
            return new c(strArr, z10);
        }

        @Override // io.realm.internal.j.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(b bVar, Object obj) {
            bVar.a((Z) obj, b());
        }
    }

    public static class b<T extends Z> extends j.b<T, InterfaceC3471d0<T>> {
        public b(T t10, InterfaceC3471d0<T> interfaceC3471d0) {
            super(t10, interfaceC3471d0);
        }

        public void a(T t10, C c10) {
            ((InterfaceC3471d0) this.f34841b).a(t10, c10);
        }
    }

    private static class c implements C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f34728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f34729b;

        c(String[] strArr, boolean z10) {
            this.f34728a = strArr;
            this.f34729b = z10;
        }
    }

    public OsObject(OsSharedRealm osSharedRealm, UncheckedRow uncheckedRow) {
        this.nativePtr = nativeCreate(osSharedRealm.getNativePtr(), uncheckedRow.getNativePtr());
        osSharedRealm.context.a(this);
    }

    public static UncheckedRow create(Table table) {
        return new UncheckedRow(table.t().context, table, nativeCreateNewObject(table.getNativePtr()));
    }

    public static long createEmbeddedObject(Table table, long j10, long j11) {
        return nativeCreateEmbeddedObject(table.getNativePtr(), j10, j11);
    }

    public static long createRow(Table table) {
        return nativeCreateRow(table.getNativePtr());
    }

    public static long createRowWithPrimaryKey(Table table, long j10, Object obj) {
        RealmFieldType realmFieldTypeQ = table.q(j10);
        OsSharedRealm osSharedRealmT = table.t();
        if (realmFieldTypeQ == RealmFieldType.STRING) {
            if (obj == null || (obj instanceof String)) {
                return nativeCreateRowWithStringPrimaryKey(osSharedRealmT.getNativePtr(), table.getNativePtr(), j10, (String) obj);
            }
            throw new IllegalArgumentException("Primary key value is not a String: " + obj);
        }
        if (realmFieldTypeQ == RealmFieldType.INTEGER) {
            return nativeCreateRowWithLongPrimaryKey(osSharedRealmT.getNativePtr(), table.getNativePtr(), j10, obj == null ? 0L : Long.parseLong(obj.toString()), obj == null);
        }
        if (realmFieldTypeQ == RealmFieldType.OBJECT_ID) {
            if (obj == null || (obj instanceof ObjectId)) {
                return nativeCreateRowWithObjectIdPrimaryKey(osSharedRealmT.getNativePtr(), table.getNativePtr(), j10, obj != null ? obj.toString() : null);
            }
            throw new IllegalArgumentException("Primary key value is not an ObjectId: " + obj);
        }
        if (realmFieldTypeQ != RealmFieldType.UUID) {
            throw new RealmException("Cannot check for duplicate rows for unsupported primary key type: " + realmFieldTypeQ);
        }
        if (obj == null || (obj instanceof UUID)) {
            return nativeCreateRowWithUUIDPrimaryKey(osSharedRealmT.getNativePtr(), table.getNativePtr(), j10, obj != null ? obj.toString() : null);
        }
        throw new IllegalArgumentException("Primary key value is not an UUID: " + obj);
    }

    public static UncheckedRow createWithPrimaryKey(Table table, Object obj) {
        long andVerifyPrimaryKeyColumnIndex = getAndVerifyPrimaryKeyColumnIndex(table);
        RealmFieldType realmFieldTypeQ = table.q(andVerifyPrimaryKeyColumnIndex);
        OsSharedRealm osSharedRealmT = table.t();
        if (realmFieldTypeQ == RealmFieldType.STRING) {
            if (obj == null || (obj instanceof String)) {
                return new UncheckedRow(osSharedRealmT.context, table, nativeCreateNewObjectWithStringPrimaryKey(osSharedRealmT.getNativePtr(), table.getNativePtr(), andVerifyPrimaryKeyColumnIndex, (String) obj));
            }
            throw new IllegalArgumentException("Primary key value is not a String: " + obj);
        }
        if (realmFieldTypeQ == RealmFieldType.INTEGER) {
            return new UncheckedRow(osSharedRealmT.context, table, nativeCreateNewObjectWithLongPrimaryKey(osSharedRealmT.getNativePtr(), table.getNativePtr(), andVerifyPrimaryKeyColumnIndex, obj == null ? 0L : Long.parseLong(obj.toString()), obj == null));
        }
        if (realmFieldTypeQ == RealmFieldType.OBJECT_ID) {
            return new UncheckedRow(osSharedRealmT.context, table, nativeCreateNewObjectWithObjectIdPrimaryKey(osSharedRealmT.getNativePtr(), table.getNativePtr(), andVerifyPrimaryKeyColumnIndex, obj != null ? obj.toString() : null));
        }
        if (realmFieldTypeQ == RealmFieldType.UUID) {
            return new UncheckedRow(osSharedRealmT.context, table, nativeCreateNewObjectWithUUIDPrimaryKey(osSharedRealmT.getNativePtr(), table.getNativePtr(), andVerifyPrimaryKeyColumnIndex, obj != null ? obj.toString() : null));
        }
        throw new RealmException("Cannot check for duplicate rows for unsupported primary key type: " + realmFieldTypeQ);
    }

    private static long getAndVerifyPrimaryKeyColumnIndex(Table table) {
        String strC = OsObjectStore.c(table.t(), table.k());
        if (strC != null) {
            return table.n(strC);
        }
        throw new IllegalStateException(table.s() + " has no primary key defined.");
    }

    private static native long nativeCreate(long j10, long j11);

    private static native long nativeCreateEmbeddedObject(long j10, long j11, long j12);

    private static native long nativeCreateNewObject(long j10);

    private static native long nativeCreateNewObjectWithLongPrimaryKey(long j10, long j11, long j12, long j13, boolean z10);

    private static native long nativeCreateNewObjectWithObjectIdPrimaryKey(long j10, long j11, long j12, String str);

    private static native long nativeCreateNewObjectWithStringPrimaryKey(long j10, long j11, long j12, String str);

    private static native long nativeCreateNewObjectWithUUIDPrimaryKey(long j10, long j11, long j12, String str);

    private static native long nativeCreateRow(long j10);

    private static native long nativeCreateRowWithLongPrimaryKey(long j10, long j11, long j12, long j13, boolean z10);

    private static native long nativeCreateRowWithObjectIdPrimaryKey(long j10, long j11, long j12, String str);

    private static native long nativeCreateRowWithStringPrimaryKey(long j10, long j11, long j12, String str);

    private static native long nativeCreateRowWithUUIDPrimaryKey(long j10, long j11, long j12, String str);

    private static native long nativeGetFinalizerPtr();

    private native void nativeStartListening(long j10);

    private native void nativeStopListening(long j10);

    private void notifyChangeListeners(String[] strArr) {
        this.observerPairs.c(new a(strArr));
    }

    public <T extends Z> void addListener(T t10, InterfaceC3471d0<T> interfaceC3471d0) {
        if (this.observerPairs.d()) {
            nativeStartListening(this.nativePtr);
        }
        this.observerPairs.a(new b(t10, interfaceC3471d0));
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return nativeFinalizerPtr;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.nativePtr;
    }

    public <T extends Z> void removeListener(T t10) {
        this.observerPairs.f(t10);
        if (this.observerPairs.d()) {
            nativeStopListening(this.nativePtr);
        }
    }

    public void setObserverPairs(j<b> jVar) {
        if (!this.observerPairs.d()) {
            throw new IllegalStateException("'observerPairs' is not empty. Listeners have been added before.");
        }
        this.observerPairs = jVar;
        if (jVar.d()) {
            return;
        }
        nativeStartListening(this.nativePtr);
    }

    public <T extends Z> void removeListener(T t10, InterfaceC3471d0<T> interfaceC3471d0) {
        this.observerPairs.e(t10, interfaceC3471d0);
        if (this.observerPairs.d()) {
            nativeStopListening(this.nativePtr);
        }
    }
}
