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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class OsRealmConfig implements h {
    private static final long j = nativeGetFinalizerPtr();
    private final Object a;
    private final Object b;
    private final U c;
    private final URI d;
    private final long e;
    private final g f;
    private final CompactOnLaunchCallback g;
    private final OsSharedRealm.MigrationCallback h;
    private final OsSharedRealm.InitializationCallback i;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            a = iArr;
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static class b {
        private U a;
        private OsSchemaInfo b = null;
        private OsSharedRealm.MigrationCallback c = null;
        private OsSharedRealm.InitializationCallback d = null;
        private boolean e = false;
        private String f = "";

        public b(U u) {
            this.a = u;
        }

        public b a(boolean z) {
            this.e = z;
            return this;
        }

        public OsRealmConfig b() {
            return new OsRealmConfig(this.a, this.f, this.e, this.b, this.c, this.d, null);
        }

        public b c(File file) {
            this.f = file.getAbsolutePath();
            return this;
        }

        public b d(OsSharedRealm.InitializationCallback initializationCallback) {
            this.d = initializationCallback;
            return this;
        }

        public b e(OsSharedRealm.MigrationCallback migrationCallback) {
            this.c = migrationCallback;
            return this;
        }

        public b f(OsSchemaInfo osSchemaInfo) {
            this.b = osSchemaInfo;
            return this;
        }
    }

    public enum c {
        FULL(0),
        MEM_ONLY(1);

        final int a;

        c(int i) {
            this.a = i;
        }
    }

    public enum d {
        SCHEMA_MODE_AUTOMATIC((byte) 0),
        SCHEMA_MODE_IMMUTABLE((byte) 1),
        SCHEMA_MODE_READONLY((byte) 2),
        SCHEMA_MODE_SOFT_RESET_FILE((byte) 3),
        SCHEMA_MODE_ADDITIVE_DISCOVERED((byte) 5),
        SCHEMA_MODE_MANUAL((byte) 7);

        final byte a;

        d(byte b) {
            this.a = b;
        }

        public byte a() {
            return this.a;
        }
    }

    /* synthetic */ OsRealmConfig(U u, String str, boolean z, OsSchemaInfo osSchemaInfo, OsSharedRealm.MigrationCallback migrationCallback, OsSharedRealm.InitializationCallback initializationCallback, a aVar) {
        this(u, str, z, osSchemaInfo, migrationCallback, initializationCallback);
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

    private static native long nativeCreate(String str, String str2, boolean z, long j2);

    private native String nativeCreateAndSetSyncConfig(long j2, long j3, String str, String str2, String str3, String str4, String str5, String str6, byte b2, String str7, String str8, String[] strArr, byte b3, Object obj, Object obj2, String str9, Object obj3);

    private static native void nativeEnableChangeNotification(long j2, boolean z);

    private static native long nativeGetFinalizerPtr();

    private static native void nativeSetCompactOnLaunchCallback(long j2, CompactOnLaunchCallback compactOnLaunchCallback);

    private static native void nativeSetEncryptionKey(long j2, byte[] bArr);

    private static native void nativeSetInMemory(long j2, boolean z);

    private native void nativeSetInitializationCallback(long j2, OsSharedRealm.InitializationCallback initializationCallback);

    private native void nativeSetSchemaConfig(long j2, byte b2, long j3, long j4, OsSharedRealm.MigrationCallback migrationCallback);

    private static native void nativeSetSyncConfigProxySettings(long j2, byte b2, String str, int i);

    private static native void nativeSetSyncConfigSslSettings(long j2, boolean z, String str);

    g a() {
        return this.f;
    }

    public U c() {
        return this.c;
    }

    public URI d() {
        return this.d;
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return j;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.e;
    }

    private OsRealmConfig(U u, String str, boolean z, OsSchemaInfo osSchemaInfo, OsSharedRealm.MigrationCallback migrationCallback, OsSharedRealm.InitializationCallback initializationCallback) {
        OsRealmConfig osRealmConfig;
        URI uri;
        String str2;
        String str3;
        int i;
        URI uri2;
        this.f = new g();
        this.c = u;
        this.e = nativeCreate(u.k(), str, true, u.h());
        g.c.a(this);
        Object[] objArrD = i.e().d(u);
        String str4 = (String) objArrD[0];
        String str5 = (String) objArrD[1];
        String str6 = (String) objArrD[2];
        String str7 = (String) objArrD[3];
        String str8 = (String) objArrD[4];
        String str9 = (String) objArrD[5];
        String str10 = (String) objArrD[6];
        Byte b2 = (Byte) objArrD[7];
        String str11 = (String) objArrD[8];
        String str12 = (String) objArrD[9];
        Map map = (Map) objArrD[10];
        Byte b3 = (Byte) objArrD[11];
        this.a = objArrD[12];
        this.b = objArrD[13];
        String str13 = (String) objArrD[14];
        Object obj = objArrD[15];
        Long l = (Long) objArrD[16];
        boolean zEquals = Boolean.TRUE.equals(objArrD[17]);
        String str14 = (String) objArrD[18];
        String[] strArr = new String[map != null ? map.size() * 2 : 0];
        if (map != null) {
            int i2 = 0;
            for (Map.Entry entry : map.entrySet()) {
                strArr[i2] = (String) entry.getKey();
                strArr[i2 + 1] = (String) entry.getValue();
                i2 += 2;
            }
        }
        byte[] bArrF = u.f();
        if (bArrF != null) {
            nativeSetEncryptionKey(this.e, bArrF);
        }
        nativeSetInMemory(this.e, u.e() == c.MEM_ONLY);
        nativeEnableChangeNotification(this.e, z);
        d dVar = d.SCHEMA_MODE_MANUAL;
        if (u.t()) {
            dVar = d.SCHEMA_MODE_IMMUTABLE;
        } else if (u.s()) {
            dVar = d.SCHEMA_MODE_READONLY;
        } else if (str6 != null) {
            dVar = d.SCHEMA_MODE_ADDITIVE_DISCOVERED;
        } else if (u.w()) {
            dVar = d.SCHEMA_MODE_SOFT_RESET_FILE;
        }
        long jO = u.o();
        long nativePtr = osSchemaInfo == null ? 0L : osSchemaInfo.getNativePtr();
        this.h = migrationCallback;
        nativeSetSchemaConfig(this.e, dVar.a(), jO, nativePtr, migrationCallback);
        CompactOnLaunchCallback compactOnLaunchCallbackD = u.d();
        this.g = compactOnLaunchCallbackD;
        if (compactOnLaunchCallbackD != null) {
            nativeSetCompactOnLaunchCallback(this.e, compactOnLaunchCallbackD);
        }
        this.i = initializationCallback;
        if (initializationCallback != null) {
            nativeSetInitializationCallback(this.e, initializationCallback);
        }
        if (str6 != null) {
            osRealmConfig = this;
            String strNativeCreateAndSetSyncConfig = osRealmConfig.nativeCreateAndSetSyncConfig(l.longValue(), this.e, str6, str4, str5, str8, str9, str10, b2.byteValue(), str11, str12, strArr, b3.byteValue(), this.a, this.b, str13, obj);
            try {
                strNativeCreateAndSetSyncConfig = str7 + str11.substring(1);
                uri = new URI(strNativeCreateAndSetSyncConfig);
                str3 = strNativeCreateAndSetSyncConfig;
                str2 = "Cannot create a URI from the Realm URL address";
            } catch (URISyntaxException e) {
                str2 = "Cannot create a URI from the Realm URL address";
                RealmLog.b(e, str2, new Object[0]);
                str3 = strNativeCreateAndSetSyncConfig;
                uri = null;
            }
            nativeSetSyncConfigSslSettings(osRealmConfig.e, zEquals, str14);
            ProxySelector proxySelector = ProxySelector.getDefault();
            if (uri != null && proxySelector != null) {
                try {
                    uri2 = new URI(str3.replaceFirst("ws", "http"));
                    i = 0;
                } catch (URISyntaxException e2) {
                    i = 0;
                    RealmLog.b(e2, str2, new Object[0]);
                    uri2 = null;
                }
                List<Proxy> listSelect = proxySelector.select(uri2);
                if (listSelect != null && !listSelect.isEmpty()) {
                    Proxy proxy = listSelect.get(i);
                    if (proxy.type() != Proxy.Type.DIRECT) {
                        byte b4 = a.a[proxy.type().ordinal()] != 1 ? (byte) -1 : (byte) 0;
                        if (proxy.type() == Proxy.Type.HTTP) {
                            SocketAddress socketAddressAddress = proxy.address();
                            if (socketAddressAddress instanceof InetSocketAddress) {
                                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                String strB = osRealmConfig.b(inetSocketAddress);
                                if (strB != null) {
                                    nativeSetSyncConfigProxySettings(osRealmConfig.e, b4, strB, inetSocketAddress.getPort());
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
        osRealmConfig.d = uri;
    }
}
