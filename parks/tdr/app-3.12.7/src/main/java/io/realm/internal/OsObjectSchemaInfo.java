package io.realm.internal;

import io.realm.RealmFieldType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class OsObjectSchemaInfo implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f34730b = nativeGetFinalizerPtr();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f34731a;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f34732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f34733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f34734c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f34735d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long[] f34737f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f34736e = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f34738g = 0;

        public b(String str, String str2, boolean z10, int i10, int i11) {
            this.f34733b = str;
            this.f34732a = str2;
            this.f34735d = z10;
            this.f34734c = new long[i10];
            this.f34737f = new long[i11];
        }

        public b a(String str, String str2, RealmFieldType realmFieldType, String str3) {
            long jNativeCreatePersistedLinkProperty = Property.nativeCreatePersistedLinkProperty(str2, str, Property.a(realmFieldType, false), str3);
            long[] jArr = this.f34734c;
            int i10 = this.f34736e;
            jArr[i10] = jNativeCreatePersistedLinkProperty;
            this.f34736e = i10 + 1;
            return this;
        }

        public b b(String str, String str2, RealmFieldType realmFieldType, boolean z10, boolean z11, boolean z12) {
            long jNativeCreatePersistedProperty = Property.nativeCreatePersistedProperty(str2, str, Property.a(realmFieldType, z12), z10, z11);
            long[] jArr = this.f34734c;
            int i10 = this.f34736e;
            jArr[i10] = jNativeCreatePersistedProperty;
            this.f34736e = i10 + 1;
            return this;
        }

        public b c(String str, String str2, RealmFieldType realmFieldType, boolean z10) {
            long jNativeCreatePersistedProperty = Property.nativeCreatePersistedProperty(str2, str, Property.a(realmFieldType, z10), false, false);
            long[] jArr = this.f34734c;
            int i10 = this.f34736e;
            jArr[i10] = jNativeCreatePersistedProperty;
            this.f34736e = i10 + 1;
            return this;
        }

        public OsObjectSchemaInfo d() {
            if (this.f34736e == -1 || this.f34738g == -1) {
                throw new IllegalStateException("'OsObjectSchemaInfo.build()' has been called before on this object.");
            }
            OsObjectSchemaInfo osObjectSchemaInfo = new OsObjectSchemaInfo(this.f34733b, this.f34732a, this.f34735d);
            OsObjectSchemaInfo.nativeAddProperties(osObjectSchemaInfo.f34731a, this.f34734c, this.f34737f);
            this.f34736e = -1;
            this.f34738g = -1;
            return osObjectSchemaInfo;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddProperties(long j10, long[] jArr, long[] jArr2);

    private static native long nativeCreateRealmObjectSchema(String str, String str2, boolean z10);

    private static native long nativeGetFinalizerPtr();

    private static native long nativeGetProperty(long j10, String str);

    public Property c(String str) {
        return new Property(nativeGetProperty(this.f34731a, str));
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34730b;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34731a;
    }

    private OsObjectSchemaInfo(String str, String str2, boolean z10) {
        this(nativeCreateRealmObjectSchema(str, str2, z10));
    }

    OsObjectSchemaInfo(long j10) {
        this.f34731a = j10;
        g.f34835c.a(this);
    }
}
