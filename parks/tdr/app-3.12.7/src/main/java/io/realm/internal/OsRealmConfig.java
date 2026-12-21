package io.realm.internal;

import io.realm.CompactOnLaunchCallback;
import io.realm.U;
import io.realm.log.RealmLog;
import java.io.File;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class OsRealmConfig implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f34739j = nativeGetFinalizerPtr();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f34740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f34741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final U f34742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final URI f34743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f34744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f34745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CompactOnLaunchCallback f34746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final OsSharedRealm.MigrationCallback f34747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final OsSharedRealm.InitializationCallback f34748i;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34749a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            f34749a = iArr;
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private U f34750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private OsSchemaInfo f34751b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private OsSharedRealm.MigrationCallback f34752c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private OsSharedRealm.InitializationCallback f34753d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f34754e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f34755f = "";

        public b(U u10) {
            this.f34750a = u10;
        }

        public b a(boolean z10) {
            this.f34754e = z10;
            return this;
        }

        public OsRealmConfig b() {
            return new OsRealmConfig(this.f34750a, this.f34755f, this.f34754e, this.f34751b, this.f34752c, this.f34753d, null);
        }

        public b c(File file) {
            this.f34755f = file.getAbsolutePath();
            return this;
        }

        public b d(OsSharedRealm.InitializationCallback initializationCallback) {
            this.f34753d = initializationCallback;
            return this;
        }

        public b e(OsSharedRealm.MigrationCallback migrationCallback) {
            this.f34752c = migrationCallback;
            return this;
        }

        public b f(OsSchemaInfo osSchemaInfo) {
            this.f34751b = osSchemaInfo;
            return this;
        }
    }

    public enum c {
        FULL(0),
        MEM_ONLY(1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f34759a;

        c(int i10) {
            this.f34759a = i10;
        }
    }

    public enum d {
        SCHEMA_MODE_AUTOMATIC((byte) 0),
        SCHEMA_MODE_IMMUTABLE((byte) 1),
        SCHEMA_MODE_READONLY((byte) 2),
        SCHEMA_MODE_SOFT_RESET_FILE((byte) 3),
        SCHEMA_MODE_ADDITIVE_DISCOVERED((byte) 5),
        SCHEMA_MODE_MANUAL((byte) 7);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final byte f34767a;

        d(byte b10) {
            this.f34767a = b10;
        }

        public byte a() {
            return this.f34767a;
        }
    }

    /* synthetic */ OsRealmConfig(U u10, String str, boolean z10, OsSchemaInfo osSchemaInfo, OsSharedRealm.MigrationCallback migrationCallback, OsSharedRealm.InitializationCallback initializationCallback, a aVar) {
        this(u10, str, z10, osSchemaInfo, migrationCallback, initializationCallback);
    }

    private String b(InetSocketAddress inetSocketAddress) {
        if (inetSocketAddress.getHostName() != null) {
            return inetSocketAddress.getHostName();
        }
        if (inetSocketAddress.getAddress() == null) {
            return null;
        }
        InetAddress address = inetSocketAddress.getAddress();
        return address.getHostName() != null ? address.getHostName() : address.getHostAddress();
    }

    private static native long nativeCreate(String str, String str2, boolean z10, long j10);

    private native String nativeCreateAndSetSyncConfig(long j10, long j11, String str, String str2, String str3, String str4, String str5, String str6, byte b10, String str7, String str8, String[] strArr, byte b11, Object obj, Object obj2, String str9, Object obj3);

    private static native void nativeEnableChangeNotification(long j10, boolean z10);

    private static native long nativeGetFinalizerPtr();

    private static native void nativeSetCompactOnLaunchCallback(long j10, CompactOnLaunchCallback compactOnLaunchCallback);

    private static native void nativeSetEncryptionKey(long j10, byte[] bArr);

    private static native void nativeSetInMemory(long j10, boolean z10);

    private native void nativeSetInitializationCallback(long j10, OsSharedRealm.InitializationCallback initializationCallback);

    private native void nativeSetSchemaConfig(long j10, byte b10, long j11, long j12, OsSharedRealm.MigrationCallback migrationCallback);

    private static native void nativeSetSyncConfigProxySettings(long j10, byte b10, String str, int i10);

    private static native void nativeSetSyncConfigSslSettings(long j10, boolean z10, String str);

    g a() {
        return this.f34745f;
    }

    public U c() {
        return this.f34742c;
    }

    public URI d() {
        return this.f34743d;
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34739j;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34744e;
    }

    private OsRealmConfig(U u10, String str, boolean z10, OsSchemaInfo osSchemaInfo, OsSharedRealm.MigrationCallback migrationCallback, OsSharedRealm.InitializationCallback initializationCallback) {
        OsRealmConfig osRealmConfig;
        URI uri;
        String str2;
        String str3;
        int i10;
        URI uri2;
        this.f34745f = new g();
        this.f34742c = u10;
        this.f34744e = nativeCreate(u10.k(), str, true, u10.h());
        g.f34835c.a(this);
        Object[] objArrD = i.e().d(u10);
        String str4 = (String) objArrD[0];
        String str5 = (String) objArrD[1];
        String str6 = (String) objArrD[2];
        String str7 = (String) objArrD[3];
        String str8 = (String) objArrD[4];
        String str9 = (String) objArrD[5];
        String str10 = (String) objArrD[6];
        Byte b10 = (Byte) objArrD[7];
        String str11 = (String) objArrD[8];
        String str12 = (String) objArrD[9];
        Map map = (Map) objArrD[10];
        Byte b11 = (Byte) objArrD[11];
        this.f34740a = objArrD[12];
        this.f34741b = objArrD[13];
        String str13 = (String) objArrD[14];
        Object obj = objArrD[15];
        Long l10 = (Long) objArrD[16];
        boolean zEquals = Boolean.TRUE.equals(objArrD[17]);
        String str14 = (String) objArrD[18];
        String[] strArr = new String[map != null ? map.size() * 2 : 0];
        if (map != null) {
            int i11 = 0;
            for (Map.Entry entry : map.entrySet()) {
                strArr[i11] = (String) entry.getKey();
                strArr[i11 + 1] = (String) entry.getValue();
                i11 += 2;
            }
        }
        byte[] bArrF = u10.f();
        if (bArrF != null) {
            nativeSetEncryptionKey(this.f34744e, bArrF);
        }
        nativeSetInMemory(this.f34744e, u10.e() == c.MEM_ONLY);
        nativeEnableChangeNotification(this.f34744e, z10);
        d dVar = d.SCHEMA_MODE_MANUAL;
        if (u10.t()) {
            dVar = d.SCHEMA_MODE_IMMUTABLE;
        } else if (u10.s()) {
            dVar = d.SCHEMA_MODE_READONLY;
        } else if (str6 != null) {
            dVar = d.SCHEMA_MODE_ADDITIVE_DISCOVERED;
        } else if (u10.w()) {
            dVar = d.SCHEMA_MODE_SOFT_RESET_FILE;
        }
        long jO = u10.o();
        long nativePtr = osSchemaInfo == null ? 0L : osSchemaInfo.getNativePtr();
        this.f34747h = migrationCallback;
        nativeSetSchemaConfig(this.f34744e, dVar.a(), jO, nativePtr, migrationCallback);
        CompactOnLaunchCallback compactOnLaunchCallbackD = u10.d();
        this.f34746g = compactOnLaunchCallbackD;
        if (compactOnLaunchCallbackD != null) {
            nativeSetCompactOnLaunchCallback(this.f34744e, compactOnLaunchCallbackD);
        }
        this.f34748i = initializationCallback;
        if (initializationCallback != null) {
            nativeSetInitializationCallback(this.f34744e, initializationCallback);
        }
        if (str6 != null) {
            osRealmConfig = this;
            String strNativeCreateAndSetSyncConfig = osRealmConfig.nativeCreateAndSetSyncConfig(l10.longValue(), this.f34744e, str6, str4, str5, str8, str9, str10, b10.byteValue(), str11, str12, strArr, b11.byteValue(), this.f34740a, this.f34741b, str13, obj);
            try {
                strNativeCreateAndSetSyncConfig = str7 + str11.substring(1);
                uri = new URI(strNativeCreateAndSetSyncConfig);
                str3 = strNativeCreateAndSetSyncConfig;
                str2 = "Cannot create a URI from the Realm URL address";
            } catch (URISyntaxException e10) {
                str2 = "Cannot create a URI from the Realm URL address";
                RealmLog.b(e10, str2, new Object[0]);
                str3 = strNativeCreateAndSetSyncConfig;
                uri = null;
            }
            nativeSetSyncConfigSslSettings(osRealmConfig.f34744e, zEquals, str14);
            ProxySelector proxySelector = ProxySelector.getDefault();
            if (uri != null && proxySelector != null) {
                try {
                    uri2 = new URI(str3.replaceFirst("ws", "http"));
                    i10 = 0;
                } catch (URISyntaxException e11) {
                    i10 = 0;
                    RealmLog.b(e11, str2, new Object[0]);
                    uri2 = null;
                }
                List<Proxy> listSelect = proxySelector.select(uri2);
                if (listSelect != null && !listSelect.isEmpty()) {
                    Proxy proxy = listSelect.get(i10);
                    if (proxy.type() != Proxy.Type.DIRECT) {
                        byte b12 = a.f34749a[proxy.type().ordinal()] != 1 ? (byte) -1 : (byte) 0;
                        if (proxy.type() == Proxy.Type.HTTP) {
                            SocketAddress socketAddressAddress = proxy.address();
                            if (socketAddressAddress instanceof InetSocketAddress) {
                                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                String strB = osRealmConfig.b(inetSocketAddress);
                                if (strB != null) {
                                    nativeSetSyncConfigProxySettings(osRealmConfig.f34744e, b12, strB, inetSocketAddress.getPort());
                                } else {
                                    RealmLog.a("Could not retrieve proxy's hostname.", new Object[0]);
                                }
                            } else {
                                RealmLog.a("Unsupported proxy socket address type: " + socketAddressAddress.getClass().getName(), new Object[0]);
                            }
                        } else {
                            RealmLog.a("SOCKS proxies are not supported.", new Object[0]);
                        }
                    }
                }
            }
        } else {
            osRealmConfig = this;
            uri = null;
        }
        osRealmConfig.f34743d = uri;
    }
}
