package org.minidns;

import java.io.IOException;
import java.net.InetAddress;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.minidns.cache.LruCache;
import org.minidns.dnsmessage.DnsMessage;
import org.minidns.dnsmessage.Question;
import org.minidns.dnsname.DnsName;
import org.minidns.dnsqueryresult.CachedDnsQueryResult;
import org.minidns.dnsqueryresult.DnsQueryResult;
import org.minidns.record.A;
import org.minidns.record.AAAA;
import org.minidns.record.Data;
import org.minidns.record.NS;
import org.minidns.record.RRWithTarget;
import org.minidns.record.Record;
import org.minidns.source.DnsDataSource;
import org.minidns.source.NetworkDataSource;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class AbstractDnsClient {
    protected final DnsCache cache;
    protected DnsDataSource dataSource;
    protected final Random insecureRandom;
    protected IpVersionSetting ipVersionSetting;
    private final DnsDataSource.OnResponseCallback onResponseCallback;
    protected final Random random;
    protected static final LruCache DEFAULT_CACHE = new LruCache();
    protected static final Logger LOGGER = Logger.getLogger(AbstractDnsClient.class.getName());
    protected static IpVersionSetting DEFAULT_IP_VERSION_SETTING = IpVersionSetting.v4v6;

    protected abstract DnsMessage.Builder newQuestion(DnsMessage.Builder builder);

    protected abstract DnsQueryResult query(DnsMessage.Builder builder) throws IOException;

    public enum IpVersionSetting {
        v4only(true, false),
        v6only(false, true),
        v4v6(true, true),
        v6v4(true, true);

        public final boolean v4;
        public final boolean v6;

        IpVersionSetting(boolean z, boolean z2) {
            this.v4 = z;
            this.v6 = z2;
        }
    }

    public IpVersionSetting getPreferedIpVersion() {
        return this.ipVersionSetting;
    }

    protected AbstractDnsClient(DnsCache dnsCache) {
        SecureRandom secureRandom;
        this.onResponseCallback = new DnsDataSource.OnResponseCallback() { // from class: org.minidns.AbstractDnsClient.1
            public void onResponse(DnsMessage dnsMessage, DnsQueryResult dnsQueryResult) {
                Question question = dnsMessage.getQuestion();
                AbstractDnsClient abstractDnsClient = AbstractDnsClient.this;
                if (abstractDnsClient.cache == null || !abstractDnsClient.isResponseCacheable(question, dnsQueryResult)) {
                    return;
                }
                AbstractDnsClient.this.cache.put(dnsMessage.asNormalizedVersion(), dnsQueryResult);
            }
        };
        this.insecureRandom = new Random();
        this.dataSource = new NetworkDataSource();
        this.ipVersionSetting = DEFAULT_IP_VERSION_SETTING;
        try {
            secureRandom = SecureRandom.getInstance("SHA1PRNG");
        } catch (NoSuchAlgorithmException unused) {
            secureRandom = new SecureRandom();
        }
        this.random = secureRandom;
        this.cache = dnsCache;
    }

    protected AbstractDnsClient() {
        this(DEFAULT_CACHE);
    }

    public DnsQueryResult query(Question question) throws IOException {
        return query(buildMessage(question));
    }

    public final DnsQueryResult query(DnsMessage dnsMessage, InetAddress inetAddress, int i) throws IOException {
        DnsCache dnsCache = this.cache;
        DnsQueryResult dnsQueryResult = dnsCache == null ? null : dnsCache.get(dnsMessage);
        if (dnsQueryResult != null) {
            return dnsQueryResult;
        }
        Question question = dnsMessage.getQuestion();
        Level level = Level.FINE;
        Logger logger = LOGGER;
        logger.log(level, "Asking {0} on {1} for {2} with:\n{3}", new Object[]{inetAddress, Integer.valueOf(i), question, dnsMessage});
        try {
            DnsQueryResult dnsQueryResultQuery = this.dataSource.query(dnsMessage, inetAddress, i);
            logger.log(level, "Response from {0} on {1} for {2}:\n{3}", new Object[]{inetAddress, Integer.valueOf(i), question, dnsQueryResultQuery});
            this.onResponseCallback.onResponse(dnsMessage, dnsQueryResultQuery);
            return dnsQueryResultQuery;
        } catch (IOException e) {
            LOGGER.log(level, "IOException {0} on {1} while resolving {2}: {3}", new Object[]{inetAddress, Integer.valueOf(i), question, e});
            throw e;
        }
    }

    protected boolean isResponseCacheable(Question question, DnsQueryResult dnsQueryResult) {
        Iterator it = dnsQueryResult.response.answerSection.iterator();
        while (it.hasNext()) {
            if (((Record) it.next()).isAnswer(question)) {
                return true;
            }
        }
        return false;
    }

    final DnsMessage.Builder buildMessage(Question question) {
        DnsMessage.Builder builder = DnsMessage.builder();
        builder.setQuestion(question);
        builder.setId(this.random.nextInt());
        return newQuestion(builder);
    }

    public final DnsQueryResult query(DnsMessage dnsMessage, InetAddress inetAddress) throws IOException {
        return query(dnsMessage, inetAddress, 53);
    }

    protected DnsMessage getQueryFor(Question question) {
        return buildMessage(question).build();
    }

    private <D extends Data> Set<D> getCachedRecordsFor(DnsName dnsName, Record.TYPE type) {
        if (this.cache == null) {
            return Collections.EMPTY_SET;
        }
        Question question = new Question(dnsName, type);
        CachedDnsQueryResult cachedDnsQueryResult = this.cache.get(getQueryFor(question));
        if (cachedDnsQueryResult == null) {
            return Collections.EMPTY_SET;
        }
        return ((DnsQueryResult) cachedDnsQueryResult).response.getAnswersFor(question);
    }

    public Set<NS> getCachedNameserverRecordsFor(DnsName dnsName) {
        return getCachedRecordsFor(dnsName, Record.TYPE.NS);
    }

    public Set<A> getCachedIPv4AddressesFor(DnsName dnsName) {
        return getCachedRecordsFor(dnsName, Record.TYPE.A);
    }

    public Set<AAAA> getCachedIPv6AddressesFor(DnsName dnsName) {
        return getCachedRecordsFor(dnsName, Record.TYPE.AAAA);
    }

    private <D extends Data> Set<D> getCachedIPNameserverAddressesFor(DnsName dnsName, Record.TYPE type) {
        Set<AAAA> cachedIPv4AddressesFor;
        Set<NS> cachedNameserverRecordsFor = getCachedNameserverRecordsFor(dnsName);
        if (cachedNameserverRecordsFor.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(cachedNameserverRecordsFor.size() * 3);
        for (NS ns : cachedNameserverRecordsFor) {
            int i = AnonymousClass2.$SwitchMap$org$minidns$record$Record$TYPE[type.ordinal()];
            if (i == 1) {
                cachedIPv4AddressesFor = getCachedIPv4AddressesFor(((RRWithTarget) ns).target);
            } else if (i == 2) {
                cachedIPv4AddressesFor = getCachedIPv6AddressesFor(((RRWithTarget) ns).target);
            } else {
                throw new AssertionError();
            }
            hashSet.addAll(cachedIPv4AddressesFor);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: org.minidns.AbstractDnsClient$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$org$minidns$record$Record$TYPE;

        static {
            int[] iArr = new int[Record.TYPE.values().length];
            $SwitchMap$org$minidns$record$Record$TYPE = iArr;
            try {
                iArr[Record.TYPE.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$minidns$record$Record$TYPE[Record.TYPE.AAAA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public Set<A> getCachedIPv4NameserverAddressesFor(DnsName dnsName) {
        return getCachedIPNameserverAddressesFor(dnsName, Record.TYPE.A);
    }

    public Set<AAAA> getCachedIPv6NameserverAddressesFor(DnsName dnsName) {
        return getCachedIPNameserverAddressesFor(dnsName, Record.TYPE.AAAA);
    }
}
