package com.couchbase.lite.internal.core;

import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import com.couchbase.lite.AbstractReplicator;
import com.couchbase.lite.Collection;
import com.couchbase.lite.CollectionConfiguration;
import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.MaintenanceType;
import com.couchbase.lite.ReplicatorType;
import com.couchbase.lite.internal.QueryLanguage;
import com.couchbase.lite.internal.SocketFactory;
import com.couchbase.lite.internal.core.impl.NativeC4Database;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.FLSharedKeys;
import com.couchbase.lite.internal.sockets.MessageFraming;
import com.couchbase.lite.internal.utils.Fn;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.jivesoftware.smackx.message_fastening.element.FasteningElement;

/* JADX INFO: loaded from: classes3.dex */
public abstract class C4Database extends C4Peer {
    public static final String DB_EXTENSION = ".cblite2";
    static final int DB_FLAGS = 1;
    private static final Map<MaintenanceType, Integer> MAINTENANCE_TYPE_MAP;
    private static final NativeImpl NATIVE_IMPL = new NativeC4Database();
    public static final boolean VERSION_VECTORS_ENABLED = false;
    final AtomicReference<File> dbFile;
    private final NativeImpl impl;
    private final String name;

    public interface NativeImpl {
        void nBeginTransaction(long j) throws LiteCoreException;

        void nClose(long j) throws LiteCoreException;

        void nCopy(String str, String str2, String str3, int i, int i2, byte[] bArr) throws LiteCoreException;

        void nDelete(long j) throws LiteCoreException;

        void nDeleteCollection(long j, String str, String str2) throws LiteCoreException;

        void nDeleteNamed(String str, String str2) throws LiteCoreException;

        void nEndTransaction(long j, boolean z) throws LiteCoreException;

        void nFree(long j);

        Set<String> nGetCollectionNames(long j, String str) throws LiteCoreException;

        String nGetCookies(long j, String str) throws LiteCoreException;

        long nGetFLSharedKeys(long j);

        String nGetPath(long j);

        byte[] nGetPublicUUID(long j) throws LiteCoreException;

        Set<String> nGetScopeNames(long j) throws LiteCoreException;

        long nGetSharedFleeceEncoder(long j);

        boolean nHasScope(long j, String str);

        boolean nMaintenance(long j, int i) throws LiteCoreException;

        long nOpen(String str, String str2, int i, int i2, byte[] bArr) throws LiteCoreException;

        void nRekey(long j, int i, byte[] bArr) throws LiteCoreException;

        void nSetCookie(long j, String str, String str2, boolean z) throws LiteCoreException;
    }

    static final class UnmanagedC4Database extends C4Database {
        UnmanagedC4Database(NativeImpl nativeImpl, long j) {
            super(nativeImpl, FasteningElement.ATTR_SHELL, j, null);
        }
    }

    static final class ManagedC4Database extends C4Database {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ManagedC4Database(final NativeImpl nativeImpl, String str, long j) {
            super(nativeImpl, str, j, new C4Peer.PeerCleaner() { // from class: com.couchbase.lite.internal.core.C4Database$ManagedC4Database$$ExternalSyntheticLambda0
                @Override // com.couchbase.lite.internal.core.C4Peer.PeerCleaner
                public final void dispose(long j2) {
                    nativeImpl.nFree(j2);
                }
            });
            Objects.requireNonNull(nativeImpl);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(MaintenanceType.COMPACT, 0);
        map.put(MaintenanceType.REINDEX, 1);
        map.put(MaintenanceType.INTEGRITY_CHECK, 2);
        map.put(MaintenanceType.OPTIMIZE, 3);
        map.put(MaintenanceType.FULL_OPTIMIZE, 4);
        MAINTENANCE_TYPE_MAP = Collections.unmodifiableMap(map);
    }

    public static C4Database getUnmanagedDatabase(long j) {
        return new UnmanagedC4Database(NATIVE_IMPL, j);
    }

    public static C4Database getDatabase(String str, String str2, boolean z, boolean z2, int i, byte[] bArr) throws LiteCoreException {
        int i2 = z ? 129 : 1;
        if (!z2) {
            i2 |= 16;
        }
        return getDatabase(NATIVE_IMPL, str, str2, i2, i, bArr);
    }

    static C4Database getDatabase(String str, String str2, int i) throws LiteCoreException {
        return getDatabase(NATIVE_IMPL, str, str2, i, 0, (byte[]) null);
    }

    static C4Database getDatabase(NativeImpl nativeImpl, String str, String str2, int i, int i2, byte[] bArr) throws LiteCoreException {
        boolean z = false;
        try {
            File file = new File(str);
            str = file.getCanonicalPath();
            if (file.exists() && file.isDirectory()) {
                z = true;
            }
        } catch (IOException unused) {
        }
        String str3 = str;
        if (!z) {
            throw new LiteCoreException(1, 21, "Parent directory does not exist or is not a directory: " + str3);
        }
        return new ManagedC4Database(nativeImpl, str2, nativeImpl.nOpen(str3, str2, i, i2, bArr));
    }

    public static void copyDb(String str, String str2, String str3, int i, byte[] bArr) throws LiteCoreException {
        copyDb(NATIVE_IMPL, str, str2, str3, 1, i, bArr);
    }

    static void copyDb(String str, String str2, String str3, int i) throws LiteCoreException {
        copyDb(NATIVE_IMPL, str, str2, str3, i, 0, null);
    }

    static void copyDb(NativeImpl nativeImpl, String str, String str2, String str3, int i, int i2, byte[] bArr) throws LiteCoreException {
        char cCharAt = str.charAt(str.length() - 1);
        char c = File.separatorChar;
        if (cCharAt != c) {
            str = str + File.separator;
        }
        String str4 = str;
        if (str2.charAt(str2.length() - 1) != c) {
            str2 = str2 + File.separator;
        }
        nativeImpl.nCopy(str4, str2, str3, i, i2, bArr);
    }

    public static void deleteNamedDb(String str, String str2) throws LiteCoreException {
        NATIVE_IMPL.nDeleteNamed(str2, str);
    }

    public static File getDatabaseFile(File file, String str) {
        return new File(file, str + DB_EXTENSION);
    }

    protected C4Database(NativeImpl nativeImpl, String str, long j, C4Peer.PeerCleaner peerCleaner) {
        super(j, peerCleaner);
        this.dbFile = new AtomicReference<>();
        this.name = str;
        this.impl = nativeImpl;
    }

    @Override // com.couchbase.lite.internal.core.C4Peer
    public String toString() {
        return this.name + "@" + super.toString();
    }

    @Override // com.couchbase.lite.internal.core.C4Peer, java.lang.AutoCloseable
    public void close() {
        super.close();
    }

    public void closeDb() throws Exception {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda19
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                nativeImpl.nClose(((Long) obj).longValue());
            }
        });
        close();
    }

    public String getDbPath() {
        File dbFile = getDbFile();
        if (dbFile == null) {
            return null;
        }
        return dbFile.getPath() + File.separator;
    }

    public String getDbDirectory() {
        File dbFile = getDbFile();
        if (dbFile == null) {
            return null;
        }
        return dbFile.getParent();
    }

    public String getDbFileName() {
        File dbFile = getDbFile();
        if (dbFile == null) {
            return null;
        }
        return dbFile.getName();
    }

    public String getDbName() {
        String dbFileName = getDbFileName();
        if (dbFileName == null) {
            return null;
        }
        return dbFileName.endsWith(DB_EXTENSION) ? dbFileName.substring(0, dbFileName.length() - 8) : dbFileName;
    }

    public void deleteDb() throws Exception {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda12
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                nativeImpl.nDelete(((Long) obj).longValue());
            }
        });
        close();
    }

    public byte[] getPublicUUID() throws LiteCoreException {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return (byte[]) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda6
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return nativeImpl.nGetPublicUUID(((Long) obj).longValue());
            }
        });
    }

    public C4BlobStore getBlobStore() throws LiteCoreException {
        return (C4BlobStore) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda18
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4BlobStore.create(((Long) obj).longValue());
            }
        });
    }

    public void beginTransaction() throws Exception {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                nativeImpl.nBeginTransaction(((Long) obj).longValue());
            }
        });
    }

    public void endTransaction(final boolean z) throws Exception {
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda8
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nEndTransaction(((Long) obj).longValue(), z);
            }
        });
    }

    public void rekey(final int i, final byte[] bArr) throws Exception {
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda9
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nRekey(((Long) obj).longValue(), i, bArr);
            }
        });
    }

    public boolean performMaintenance(MaintenanceType maintenanceType) throws LiteCoreException {
        final Integer num = MAINTENANCE_TYPE_MAP.get(maintenanceType);
        if (num == null) {
            throw new IllegalArgumentException("Unknown maintenance type: " + maintenanceType);
        }
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.f$0.impl.nMaintenance(((Long) obj).longValue(), num.intValue()));
            }
        })).booleanValue();
    }

    public void setCookie(URI uri, final String str, final boolean z) throws Exception {
        final String string = uri.toString();
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda4
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nSetCookie(((Long) obj).longValue(), string, str, z);
            }
        });
    }

    public String getCookies(URI uri) throws LiteCoreException {
        final String string = uri.toString();
        return (String) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda15
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return this.f$0.impl.nGetCookies(((Long) obj).longValue(), string);
            }
        });
    }

    public FLEncoder getSharedFleeceEncoder() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return FLEncoder.getUnmanagedEncoder(((Long) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda5
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetSharedFleeceEncoder(((Long) obj).longValue()));
            }
        })).longValue());
    }

    public FLSharedKeys getFLSharedKeys() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return new FLSharedKeys(((Long) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda7
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetFLSharedKeys(((Long) obj).longValue()));
            }
        })).longValue());
    }

    public Set<String> getScopeNames() throws LiteCoreException {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return (Set) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return nativeImpl.nGetScopeNames(((Long) obj).longValue());
            }
        });
    }

    public boolean hasScope(final String str) {
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda14
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.f$0.impl.nHasScope(((Long) obj).longValue(), str));
            }
        })).booleanValue();
    }

    public Set<String> getCollectionNames(final String str) throws LiteCoreException {
        return (Set) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return this.f$0.impl.nGetCollectionNames(((Long) obj).longValue(), str);
            }
        });
    }

    public C4Collection addCollection(String str, String str2) throws LiteCoreException {
        return C4Collection.create(this, str, str2);
    }

    public C4Collection getCollection(String str, String str2) throws LiteCoreException {
        return C4Collection.get(this, str, str2);
    }

    public final C4Collection getDefaultCollection() throws LiteCoreException {
        return C4Collection.getDefault(this);
    }

    public void deleteCollection(final String str, final String str2) throws Exception {
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda11
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nDeleteCollection(((Long) obj).longValue(), str, str2);
            }
        });
    }

    public C4Replicator createRemoteReplicator(final Map<Collection, CollectionConfiguration> map, final String str, final String str2, final int i, final String str3, final String str4, final MessageFraming messageFraming, final ReplicatorType replicatorType, final boolean z, final Map<String, Object> map2, final C4Replicator.StatusListener statusListener, final C4Replicator.DocEndsListener docEndsListener, final AbstractReplicator abstractReplicator, final SocketFactory socketFactory) throws LiteCoreException {
        return (C4Replicator) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda13
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4Replicator.createRemoteReplicator(map, ((Long) obj).longValue(), str, str2, i, str3, str4, messageFraming, replicatorType, z, map2, statusListener, docEndsListener, abstractReplicator, socketFactory);
            }
        });
    }

    public C4Replicator createLocalReplicator(final Map<Collection, CollectionConfiguration> map, final C4Database c4Database, final ReplicatorType replicatorType, final boolean z, final Map<String, Object> map2, final C4Replicator.StatusListener statusListener, final C4Replicator.DocEndsListener docEndsListener, final AbstractReplicator abstractReplicator) throws LiteCoreException {
        return (C4Replicator) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda10
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4Replicator.createLocalReplicator(map, ((Long) obj).longValue(), c4Database, replicatorType, z, map2, statusListener, docEndsListener, abstractReplicator);
            }
        });
    }

    public C4Replicator createMessageEndpointReplicator(final Set<Collection> set, final C4Socket c4Socket, final Map<String, Object> map, final C4Replicator.StatusListener statusListener) throws LiteCoreException {
        return (C4Replicator) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda17
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4Replicator.createMessageEndpointReplicator(set, ((Long) obj).longValue(), c4Socket, map, statusListener);
            }
        });
    }

    public C4Query createJsonQuery(String str) throws LiteCoreException {
        return C4Query.create(this, QueryLanguage.JSON, str);
    }

    public C4Query createN1qlQuery(String str) throws LiteCoreException {
        return C4Query.create(this, QueryLanguage.N1QL, str);
    }

    private File getDbFile() {
        File file = this.dbFile.get();
        if (file != null) {
            return file;
        }
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        String str = (String) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Database$$ExternalSyntheticLambda16
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return nativeImpl.nGetPath(((Long) obj).longValue());
            }
        });
        if (str == null) {
            return null;
        }
        try {
            MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.dbFile, null, new File(str).getCanonicalFile());
        } catch (IOException unused) {
        }
        return this.dbFile.get();
    }
}
