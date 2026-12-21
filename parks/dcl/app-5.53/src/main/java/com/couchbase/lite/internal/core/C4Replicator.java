package com.couchbase.lite.internal.core;

import com.couchbase.lite.AbstractReplicator;
import com.couchbase.lite.Collection;
import com.couchbase.lite.CollectionConfiguration;
import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.ReplicatorType;
import com.couchbase.lite.internal.BaseSocketFactory;
import com.couchbase.lite.internal.ReplicationCollection;
import com.couchbase.lite.internal.SocketFactory;
import com.couchbase.lite.internal.core.impl.NativeC4Replicator;
import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.sockets.MessageFraming;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class C4Replicator extends C4NativePeer {
    public static final String AUTH_TYPE_BASIC = "Basic";
    public static final String AUTH_TYPE_CLIENT_CERT = "Client Cert";
    public static final String AUTH_TYPE_FACEBOOK = "Facebook";
    public static final String AUTH_TYPE_OPEN_ID_CONNECT = "OpenID Connect";
    public static final String AUTH_TYPE_SESSION = "Session";
    public static final String C4_REPLICATOR_SCHEME_2 = "blip";
    public static final String C4_REPLICATOR_TLS_SCHEME_2 = "blips";
    private static final String ID = "JRepl@";
    public static final String MESSAGE_SCHEME = "x-msg-endpt";
    public static final int PROGRESS_OVERALL = 0;
    public static final int PROGRESS_PER_ATTACHMENT = 2;
    public static final int PROGRESS_PER_DOC = 1;
    public static final String REPLICATOR_AUTH_CLIENT_CERT = "clientCert";
    public static final String REPLICATOR_AUTH_CLIENT_CERT_KEY = "clientCertKey";
    public static final String REPLICATOR_AUTH_PASSWORD = "password";
    public static final String REPLICATOR_AUTH_TOKEN = "token";
    public static final String REPLICATOR_AUTH_TYPE = "type";
    public static final String REPLICATOR_AUTH_USER_NAME = "username";
    public static final String REPLICATOR_CHECKPOINT_INTERVAL = "checkpointInterval";
    public static final String REPLICATOR_COMPRESSION_LEVEL = "BLIPCompressionLevel";
    public static final String REPLICATOR_HEARTBEAT_INTERVAL = "heartbeat";
    public static final String REPLICATOR_OPTION_ACCEPT_PARENT_COOKIES = "acceptParentDomainCookies";
    public static final String REPLICATOR_OPTION_AUTHENTICATION = "auth";
    public static final String REPLICATOR_OPTION_CHANNELS = "channels";
    public static final String REPLICATOR_OPTION_COOKIES = "cookies";
    public static final String REPLICATOR_OPTION_DISABLE_DELTAS = "noDeltas";
    public static final String REPLICATOR_OPTION_DISABLE_PROPERTY_DECRYPTION = "noDecryption";
    public static final String REPLICATOR_OPTION_DOC_IDS = "docIDs";
    public static final String REPLICATOR_OPTION_ENABLE_AUTO_PURGE = "autoPurge";
    public static final String REPLICATOR_OPTION_EXTRA_HEADERS = "headers";
    public static final String REPLICATOR_OPTION_FILTER = "filter";
    public static final String REPLICATOR_OPTION_FILTER_PARAMS = "filterParams";
    public static final String REPLICATOR_OPTION_MAX_RETRIES = "maxRetries";
    public static final String REPLICATOR_OPTION_MAX_RETRY_INTERVAL = "maxRetryInterval";
    public static final String REPLICATOR_OPTION_NO_INCOMING_CONFLICTS = "noIncomingConflicts";
    public static final String REPLICATOR_OPTION_OUTGOING_CONFLICTS = "outgoingConflicts";
    public static final String REPLICATOR_OPTION_PINNED_SERVER_CERT = "pinnedCert";
    public static final String REPLICATOR_OPTION_PROXY_PASS = "proxyPassword";
    public static final String REPLICATOR_OPTION_PROXY_USER = "proxyUser";
    public static final String REPLICATOR_OPTION_REMOTE_DB_UNIQUE_ID = "remoteDBUniqueID";
    public static final String REPLICATOR_OPTION_ROOT_CERTS = "rootCerts";
    public static final String REPLICATOR_OPTION_SELF_SIGNED_SERVER_CERT = "onlySelfSignedServer";
    public static final String REPLICATOR_OPTION_SKIP_DELETED = "skipDeleted";
    public static final String SOCKET_OPTIONS_NETWORK_INTERFACE = "networkInterface";
    public static final String SOCKET_OPTION_WS_PROTOCOLS = "WS-Protocols";
    public static final String WEBSOCKET_SCHEME = "ws";
    public static final String WEBSOCKET_SECURE_CONNECTION_SCHEME = "wss";
    final List<ReplicationCollection> colls;
    private final NativeImpl impl;
    protected final StatusListener statusListener;
    final long token;
    public static final LogDomain LOG_DOMAIN = LogDomain.REPLICATOR;
    private static final NativeImpl NATIVE_IMPL = new NativeC4Replicator();
    static final TaggedWeakPeerBinding<C4Replicator> BOUND_REPLICATORS = new TaggedWeakPeerBinding<>();

    @FunctionalInterface
    public interface DocEndsListener {
        void documentsEnded(List<C4DocumentEnded> list, boolean z);
    }

    public interface NativeImpl {
        long nCreate(String str, ReplicationCollection[] replicationCollectionArr, long j, String str2, String str3, int i, String str4, String str5, int i2, boolean z, boolean z2, boolean z3, byte[] bArr, long j2, long j3) throws LiteCoreException;

        long nCreateLocal(String str, ReplicationCollection[] replicationCollectionArr, long j, long j2, boolean z, boolean z2, boolean z3, byte[] bArr, long j3) throws LiteCoreException;

        long nCreateWithSocket(String str, ReplicationCollection[] replicationCollectionArr, long j, long j2, byte[] bArr, long j3) throws LiteCoreException;

        void nFree(long j);

        FLSliceResult nGetPendingDocIds(long j, String str, String str2) throws LiteCoreException;

        C4ReplicatorStatus nGetStatus(long j);

        boolean nIsDocumentPending(long j, String str, String str2, String str3) throws LiteCoreException;

        void nSetHostReachable(long j, boolean z);

        void nSetOptions(long j, byte[] bArr);

        void nSetProgressLevel(long j, int i) throws LiteCoreException;

        void nStart(long j, boolean z);

        void nStop(long j);
    }

    @FunctionalInterface
    public interface StatusListener {
        void statusChanged(C4Replicator c4Replicator, C4ReplicatorStatus c4ReplicatorStatus);
    }

    protected abstract void documentsEnded(List<C4DocumentEnded> list, boolean z);

    protected abstract void releaseResources();

    static final class C4MessageEndpointReplicator extends C4Replicator {
        private final C4Socket c4Socket;

        @Override // com.couchbase.lite.internal.core.C4Replicator
        protected void releaseResources() {
        }

        C4MessageEndpointReplicator(NativeImpl nativeImpl, long j, long j2, C4Socket c4Socket, List<ReplicationCollection> list, StatusListener statusListener) {
            super(nativeImpl, j, j2, list, statusListener);
            this.c4Socket = c4Socket;
        }

        @Override // com.couchbase.lite.internal.core.C4Replicator
        protected void documentsEnded(List<C4DocumentEnded> list, boolean z) {
            Log.d(C4Replicator.LOG_DOMAIN, "%s: Unsupported call to doc ended for MessageEndpoint", getReplId());
        }

        @Override // com.couchbase.lite.internal.core.C4NativePeer
        public String toString() {
            return "C4MessageEndpointRepl{" + getReplId() + "/" + super.toString() + ", " + this.statusListener + "'}";
        }
    }

    static final class C4CommonReplicator extends C4Replicator {
        private final DocEndsListener docEndsListener;
        private final AbstractReplicator replicator;
        private final SocketFactory socketFactory;
        private final long socketFactoryToken;

        C4CommonReplicator(NativeImpl nativeImpl, long j, long j2, List<ReplicationCollection> list, StatusListener statusListener, DocEndsListener docEndsListener, AbstractReplicator abstractReplicator, SocketFactory socketFactory, long j3) {
            super(nativeImpl, j, j2, list, statusListener);
            this.docEndsListener = docEndsListener;
            this.replicator = (AbstractReplicator) Preconditions.assertNotNull(abstractReplicator, "replicator");
            this.socketFactory = socketFactory;
            this.socketFactoryToken = j3;
        }

        @Override // com.couchbase.lite.internal.core.C4Replicator
        protected void documentsEnded(List<C4DocumentEnded> list, boolean z) {
            this.docEndsListener.documentsEnded(list, z);
        }

        @Override // com.couchbase.lite.internal.core.C4Replicator
        protected void releaseResources() {
            BaseSocketFactory.unbindSocketFactory(this.socketFactoryToken);
        }

        @Override // com.couchbase.lite.internal.core.C4NativePeer
        public String toString() {
            return "C4CommonRepl{" + ClassUtils.objId(this) + "/" + super.toString() + ", " + ClassUtils.objId(this.replicator) + ", " + this.socketFactory + "'}";
        }
    }

    static void statusChangedCallback(long j, C4ReplicatorStatus c4ReplicatorStatus) {
        String replId;
        C4Replicator binding = BOUND_REPLICATORS.getBinding(j);
        if (binding == null) {
            replId = "???@" + j;
        } else {
            replId = binding.getReplId();
        }
        Log.d(LOG_DOMAIN, "C4Replicator(%s).statusChangedCallback: %s", replId, c4ReplicatorStatus);
        if (binding == null || c4ReplicatorStatus == null) {
            return;
        }
        binding.statusChanged(binding, c4ReplicatorStatus);
    }

    static void documentEndedCallback(long j, boolean z, C4DocumentEnded... c4DocumentEndedArr) {
        String replId;
        C4Replicator binding = BOUND_REPLICATORS.getBinding(j);
        if (binding == null) {
            replId = "???@" + j;
        } else {
            replId = binding.getReplId();
        }
        int length = c4DocumentEndedArr == null ? 0 : c4DocumentEndedArr.length;
        Log.d(LOG_DOMAIN, "C4Replicator(%s).documentEndedCallback: %d (%s)", replId, Integer.valueOf(length), Boolean.valueOf(z));
        if (binding == null || length <= 0) {
            return;
        }
        binding.documentsEnded(Arrays.asList(c4DocumentEndedArr), z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static C4Replicator createRemoteReplicator(Map<Collection, CollectionConfiguration> map, long j, String str, String str2, int i, String str3, String str4, MessageFraming messageFraming, ReplicatorType replicatorType, boolean z, Map<String, Object> map2, StatusListener statusListener, DocEndsListener docEndsListener, AbstractReplicator abstractReplicator, SocketFactory socketFactory) throws LiteCoreException {
        return createRemoteReplicator(NATIVE_IMPL, map, j, str, str2, i, str3, str4, messageFraming, replicatorType, z, map2, statusListener, docEndsListener, abstractReplicator, socketFactory);
    }

    static C4Replicator createRemoteReplicator(NativeImpl nativeImpl, Map<Collection, CollectionConfiguration> map, long j, String str, String str2, int i, String str3, String str4, MessageFraming messageFraming, ReplicatorType replicatorType, boolean z, Map<String, Object> map2, StatusListener statusListener, DocEndsListener docEndsListener, AbstractReplicator abstractReplicator, SocketFactory socketFactory) throws LiteCoreException {
        TaggedWeakPeerBinding<C4Replicator> taggedWeakPeerBinding = BOUND_REPLICATORS;
        long jReserveKey = taggedWeakPeerBinding.reserveKey();
        long jBindSocketFactory = socketFactory == null ? 0L : BaseSocketFactory.bindSocketFactory(socketFactory);
        ReplicationCollection[] replicationCollectionArrCreateAll = ReplicationCollection.createAll(map);
        String str5 = ID + jReserveKey;
        int c4Framing = MessageFraming.getC4Framing(messageFraming);
        ReplicatorType replicatorType2 = ReplicatorType.PUSH_AND_PULL;
        C4CommonReplicator c4CommonReplicator = new C4CommonReplicator(nativeImpl, nativeImpl.nCreate(str5, replicationCollectionArrCreateAll, j, str, str2, i, str3, str4, c4Framing, replicatorType == replicatorType2 || replicatorType == ReplicatorType.PUSH, replicatorType == replicatorType2 || replicatorType == ReplicatorType.PULL, z, (map2 == null || map2.isEmpty()) ? null : FLEncoder.encodeMap(map2), jReserveKey, jBindSocketFactory), jReserveKey, Arrays.asList(replicationCollectionArrCreateAll), statusListener, docEndsListener, abstractReplicator, socketFactory, jBindSocketFactory);
        taggedWeakPeerBinding.bind(jReserveKey, c4CommonReplicator);
        return c4CommonReplicator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static C4Replicator createLocalReplicator(Map<Collection, CollectionConfiguration> map, long j, C4Database c4Database, ReplicatorType replicatorType, boolean z, Map<String, Object> map2, StatusListener statusListener, DocEndsListener docEndsListener, AbstractReplicator abstractReplicator) throws LiteCoreException {
        return createLocalReplicator(NATIVE_IMPL, map, j, c4Database, replicatorType, z, map2, statusListener, docEndsListener, abstractReplicator);
    }

    static C4Replicator createLocalReplicator(final NativeImpl nativeImpl, Map<Collection, CollectionConfiguration> map, final long j, C4Database c4Database, final ReplicatorType replicatorType, final boolean z, final Map<String, Object> map2, StatusListener statusListener, DocEndsListener docEndsListener, AbstractReplicator abstractReplicator) throws LiteCoreException {
        TaggedWeakPeerBinding<C4Replicator> taggedWeakPeerBinding = BOUND_REPLICATORS;
        final long jReserveKey = taggedWeakPeerBinding.reserveKey();
        final ReplicationCollection[] replicationCollectionArrCreateAll = ReplicationCollection.createAll(map);
        C4CommonReplicator c4CommonReplicator = new C4CommonReplicator(nativeImpl, ((Long) c4Database.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Replicator$$ExternalSyntheticLambda7
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4Replicator.$r8$lambda$8oiUCXG0TC3i_pzHIlziwTAoLgs(nativeImpl, jReserveKey, replicationCollectionArrCreateAll, j, replicatorType, z, map2, (Long) obj);
            }
        })).longValue(), jReserveKey, Arrays.asList(replicationCollectionArrCreateAll), statusListener, docEndsListener, abstractReplicator, null, 0L);
        taggedWeakPeerBinding.bind(jReserveKey, c4CommonReplicator);
        return c4CommonReplicator;
    }

    public static /* synthetic */ Long $r8$lambda$8oiUCXG0TC3i_pzHIlziwTAoLgs(NativeImpl nativeImpl, long j, ReplicationCollection[] replicationCollectionArr, long j2, ReplicatorType replicatorType, boolean z, Map map, Long l) {
        String str = ID + j;
        long jLongValue = l.longValue();
        ReplicatorType replicatorType2 = ReplicatorType.PUSH_AND_PULL;
        return Long.valueOf(nativeImpl.nCreateLocal(str, replicationCollectionArr, j2, jLongValue, replicatorType == replicatorType2 || replicatorType == ReplicatorType.PUSH, replicatorType == replicatorType2 || replicatorType == ReplicatorType.PULL, z, (map == null || map.isEmpty()) ? null : FLEncoder.encodeMap(map), j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static C4Replicator createMessageEndpointReplicator(Set<Collection> set, long j, C4Socket c4Socket, Map<String, Object> map, StatusListener statusListener) throws LiteCoreException {
        return createMessageEndpointReplicator(NATIVE_IMPL, set, j, c4Socket, map, statusListener);
    }

    static C4Replicator createMessageEndpointReplicator(NativeImpl nativeImpl, Set<Collection> set, long j, C4Socket c4Socket, Map<String, Object> map, StatusListener statusListener) throws LiteCoreException {
        TaggedWeakPeerBinding<C4Replicator> taggedWeakPeerBinding = BOUND_REPLICATORS;
        long jReserveKey = taggedWeakPeerBinding.reserveKey();
        ReplicationCollection[] replicationCollectionArrCreateAll = ReplicationCollection.createAll(set);
        C4MessageEndpointReplicator c4MessageEndpointReplicator = new C4MessageEndpointReplicator(nativeImpl, nativeImpl.nCreateWithSocket(ID + jReserveKey, replicationCollectionArrCreateAll, j, c4Socket.getPeerHandle(), (map == null || map.isEmpty()) ? null : FLEncoder.encodeMap(map), jReserveKey), jReserveKey, c4Socket, Arrays.asList(replicationCollectionArrCreateAll), statusListener);
        taggedWeakPeerBinding.bind(jReserveKey, c4MessageEndpointReplicator);
        return c4MessageEndpointReplicator;
    }

    C4Replicator(NativeImpl nativeImpl, long j, long j2, List<ReplicationCollection> list, StatusListener statusListener) {
        super(j);
        this.impl = nativeImpl;
        this.token = Preconditions.assertNotZero(j2, REPLICATOR_AUTH_TOKEN);
        this.colls = (List) Preconditions.assertNotNull(list, "collections");
        this.statusListener = (StatusListener) Preconditions.assertNotNull(statusListener, "status listener");
    }

    public void start(final boolean z) throws Exception {
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Replicator$$ExternalSyntheticLambda8
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                this.f$0.impl.nStart(((Long) obj).longValue(), z);
            }
        });
    }

    public void stop() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Replicator$$ExternalSyntheticLambda4
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                nativeImpl.nStop(((Long) obj).longValue());
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        Iterator<ReplicationCollection> it = this.colls.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        closePeer(null);
    }

    public String getReplId() {
        return ID + this.token;
    }

    public void setOptions(final byte[] bArr) throws Exception {
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Replicator$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                this.f$0.impl.nSetOptions(((Long) obj).longValue(), bArr);
            }
        });
    }

    public C4ReplicatorStatus getStatus() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return (C4ReplicatorStatus) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Replicator$$ExternalSyntheticLambda5
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return nativeImpl.nGetStatus(((Long) obj).longValue());
            }
        });
    }

    public boolean isDocumentPending(final String str, final String str2, final String str3) throws LiteCoreException {
        return ((Boolean) withPeerOrDefault(Boolean.FALSE, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Replicator$$ExternalSyntheticLambda6
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.f$0.impl.nIsDocumentPending(((Long) obj).longValue(), str, str2, str3));
            }
        })).booleanValue();
    }

    public Set<String> getPendingDocIDs(final String str, final String str2) throws LiteCoreException {
        FLValue fLValueFromData = FLValue.fromData((FLSliceResult) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Replicator$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return this.f$0.impl.nGetPendingDocIds(((Long) obj).longValue(), str, str2);
            }
        }));
        return fLValueFromData == null ? Collections.EMPTY_SET : new HashSet(fLValueFromData.asTypedArray());
    }

    public void setProgressLevel(final int i) throws LiteCoreException {
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Replicator$$ExternalSyntheticLambda9
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nSetProgressLevel(((Long) obj).longValue(), i);
            }
        });
    }

    public void setHostReachable(final boolean z) throws Exception {
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Replicator$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                this.f$0.impl.nSetHostReachable(((Long) obj).longValue(), z);
            }
        });
    }

    protected void finalize() throws Throwable {
        try {
            closePeer(LOG_DOMAIN);
        } finally {
            super.finalize();
        }
    }

    void statusChanged(C4Replicator c4Replicator, C4ReplicatorStatus c4ReplicatorStatus) {
        this.statusListener.statusChanged(c4Replicator, c4ReplicatorStatus);
    }

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Replicator$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4Replicator.$r8$lambda$MclfhjfcJq4vqE9bvcoBu9y2fn8(this.f$0, (Long) obj);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$MclfhjfcJq4vqE9bvcoBu9y2fn8(C4Replicator c4Replicator, Long l) {
        c4Replicator.releaseResources();
        BOUND_REPLICATORS.unbind(c4Replicator.token);
        NativeImpl nativeImpl = c4Replicator.impl;
        if (nativeImpl != null) {
            nativeImpl.nStop(l.longValue());
            nativeImpl.nFree(l.longValue());
        }
    }
}
