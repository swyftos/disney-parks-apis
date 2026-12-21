package org.minidns.iterative;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import org.minidns.AbstractDnsClient;
import org.minidns.DnsCache;
import org.minidns.MiniDnsException;
import org.minidns.constants.DnsRootServer;
import org.minidns.dnsmessage.DnsMessage;
import org.minidns.dnsmessage.Question;
import org.minidns.dnsname.DnsName;
import org.minidns.dnsqueryresult.DnsQueryResult;
import org.minidns.record.A;
import org.minidns.record.AAAA;
import org.minidns.record.Data;
import org.minidns.record.InternetAddressRR;
import org.minidns.record.NS;
import org.minidns.record.RRWithTarget;
import org.minidns.record.Record;
import org.minidns.util.MultipleIoException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class IterativeDnsClient extends AbstractDnsClient {
    int maxSteps;

    public IterativeDnsClient() {
        this.maxSteps = 128;
    }

    public IterativeDnsClient(DnsCache dnsCache) {
        super(dnsCache);
        this.maxSteps = 128;
    }

    protected DnsQueryResult query(DnsMessage.Builder builder) throws IOException {
        return queryRecursive(new ResolutionState(this), builder.build());
    }

    private static InetAddress[] getTargets(Collection<? extends InternetAddressRR<? extends InetAddress>> collection, Collection<? extends InternetAddressRR<? extends InetAddress>> collection2) {
        InetAddress[] inetAddressArr = new InetAddress[2];
        Iterator<? extends InternetAddressRR<? extends InetAddress>> it = collection.iterator();
        while (true) {
            if (it.hasNext()) {
                InternetAddressRR<? extends InetAddress> next = it.next();
                if (inetAddressArr[0] == null) {
                    inetAddressArr[0] = next.getInetAddress();
                    if (collection2.isEmpty()) {
                    }
                }
                if (inetAddressArr[1] == null) {
                    inetAddressArr[1] = next.getInetAddress();
                }
            }
            for (InternetAddressRR<? extends InetAddress> internetAddressRR : collection2) {
                if (inetAddressArr[0] == null) {
                    inetAddressArr[0] = internetAddressRR.getInetAddress();
                } else {
                    if (inetAddressArr[1] != null) {
                        break;
                    }
                    inetAddressArr[1] = internetAddressRR.getInetAddress();
                    break;
                }
            }
            return inetAddressArr;
        }
    }

    private DnsQueryResult queryRecursive(ResolutionState resolutionState, DnsMessage dnsMessage) throws IOException {
        InetAddress inetAddress;
        InetAddress inetAddress2;
        DnsName parent = dnsMessage.getQuestion().name.getParent();
        int i = AnonymousClass1.$SwitchMap$org$minidns$AbstractDnsClient$IpVersionSetting[((AbstractDnsClient) this).ipVersionSetting.ordinal()];
        if (i == 1) {
            Iterator it = getCachedIPv4NameserverAddressesFor(parent).iterator();
            inetAddress = null;
            while (true) {
                if (!it.hasNext()) {
                    inetAddress2 = null;
                    break;
                }
                A a = (A) it.next();
                if (inetAddress == null) {
                    inetAddress = a.getInetAddress();
                } else {
                    inetAddress2 = a.getInetAddress();
                    break;
                }
            }
        } else if (i == 2) {
            Iterator it2 = getCachedIPv6NameserverAddressesFor(parent).iterator();
            inetAddress = null;
            while (true) {
                if (!it2.hasNext()) {
                    inetAddress2 = null;
                    break;
                }
                AAAA aaaa = (AAAA) it2.next();
                if (inetAddress == null) {
                    inetAddress = aaaa.getInetAddress();
                } else {
                    inetAddress2 = aaaa.getInetAddress();
                    break;
                }
            }
        } else if (i == 3) {
            InetAddress[] targets = getTargets(getCachedIPv4NameserverAddressesFor(parent), getCachedIPv6NameserverAddressesFor(parent));
            inetAddress = targets[0];
            inetAddress2 = targets[1];
        } else if (i == 4) {
            InetAddress[] targets2 = getTargets(getCachedIPv6NameserverAddressesFor(parent), getCachedIPv4NameserverAddressesFor(parent));
            inetAddress = targets2[0];
            inetAddress2 = targets2[1];
        } else {
            throw new AssertionError();
        }
        if (inetAddress == null) {
            parent = DnsName.ROOT;
            int i2 = AnonymousClass1.$SwitchMap$org$minidns$AbstractDnsClient$IpVersionSetting[((AbstractDnsClient) this).ipVersionSetting.ordinal()];
            if (i2 == 1) {
                inetAddress = DnsRootServer.getRandomIpv4RootServer(((AbstractDnsClient) this).insecureRandom);
            } else if (i2 == 2) {
                inetAddress = DnsRootServer.getRandomIpv6RootServer(((AbstractDnsClient) this).insecureRandom);
            } else if (i2 == 3) {
                inetAddress = DnsRootServer.getRandomIpv4RootServer(((AbstractDnsClient) this).insecureRandom);
                inetAddress2 = DnsRootServer.getRandomIpv6RootServer(((AbstractDnsClient) this).insecureRandom);
            } else if (i2 == 4) {
                inetAddress = DnsRootServer.getRandomIpv6RootServer(((AbstractDnsClient) this).insecureRandom);
                inetAddress2 = DnsRootServer.getRandomIpv4RootServer(((AbstractDnsClient) this).insecureRandom);
            }
        }
        LinkedList linkedList = new LinkedList();
        try {
            return queryRecursive(resolutionState, dnsMessage, inetAddress, parent);
        } catch (IOException e) {
            abortIfFatal(e);
            linkedList.add(e);
            if (inetAddress2 != null) {
                try {
                    return queryRecursive(resolutionState, dnsMessage, inetAddress2, parent);
                } catch (IOException e2) {
                    linkedList.add(e2);
                    MultipleIoException.throwIfRequired(linkedList);
                    return null;
                }
            }
            MultipleIoException.throwIfRequired(linkedList);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.minidns.MiniDnsException */
    private DnsQueryResult queryRecursive(ResolutionState resolutionState, DnsMessage dnsMessage, InetAddress inetAddress, DnsName dnsName) throws MiniDnsException, IOException {
        IpResultSet ipResultSetResolveIpRecursive;
        Record.TYPE type;
        resolutionState.recurse(inetAddress, dnsMessage);
        DnsQueryResult dnsQueryResultQuery = query(dnsMessage, inetAddress);
        DnsMessage dnsMessage2 = dnsQueryResultQuery.response;
        if (dnsMessage2.authoritativeAnswer) {
            return dnsQueryResultQuery;
        }
        DnsCache dnsCache = ((AbstractDnsClient) this).cache;
        if (dnsCache != null) {
            dnsCache.offer(dnsMessage, dnsQueryResultQuery, dnsName);
        }
        List<Record<? extends Data>> listCopyAuthority = dnsMessage2.copyAuthority();
        LinkedList linkedList = new LinkedList();
        Iterator<Record<? extends Data>> it = listCopyAuthority.iterator();
        while (it.hasNext()) {
            Record<E> recordIfPossibleAs = it.next().ifPossibleAs(NS.class);
            if (recordIfPossibleAs == 0) {
                it.remove();
            } else {
                Iterator<InetAddress> it2 = this.searchAdditional(dnsMessage2, ((NS) recordIfPossibleAs.payloadData).target).addresses.iterator();
                while (it2.hasNext()) {
                    try {
                        return this.queryRecursive(resolutionState, dnsMessage, it2.next(), recordIfPossibleAs.name);
                    } catch (IOException e) {
                        abortIfFatal(e);
                        AbstractDnsClient.LOGGER.log(Level.FINER, "Exception while recursing", (Throwable) e);
                        resolutionState.decrementSteps();
                        linkedList.add(e);
                        if (!it2.hasNext()) {
                            it.remove();
                        }
                    }
                }
            }
        }
        for (Record<? extends Data> record : listCopyAuthority) {
            Question question = dnsMessage.getQuestion();
            DnsName dnsName2 = ((NS) record.payloadData).target;
            if (!question.name.equals(dnsName2) || ((type = question.type) != Record.TYPE.A && type != Record.TYPE.AAAA)) {
                try {
                    ipResultSetResolveIpRecursive = this.resolveIpRecursive(resolutionState, dnsName2);
                } catch (IOException e2) {
                    resolutionState.decrementSteps();
                    linkedList.add(e2);
                    ipResultSetResolveIpRecursive = null;
                }
                if (ipResultSetResolveIpRecursive == null) {
                    continue;
                } else {
                    Iterator<InetAddress> it3 = ipResultSetResolveIpRecursive.addresses.iterator();
                    while (it3.hasNext()) {
                        try {
                            return this.queryRecursive(resolutionState, dnsMessage, it3.next(), record.name);
                        } catch (IOException e3) {
                            resolutionState.decrementSteps();
                            linkedList.add(e3);
                        }
                    }
                }
            }
        }
        MultipleIoException.throwIfRequired(linkedList);
        throw new IterativeClientException.NotAuthoritativeNorGlueRrFound(dnsMessage, dnsQueryResultQuery, dnsName);
    }

    private IpResultSet resolveIpRecursive(ResolutionState resolutionState, DnsName dnsName) throws IOException {
        IpResultSet.Builder builderNewIpResultSetBuilder = newIpResultSetBuilder();
        if (((AbstractDnsClient) this).ipVersionSetting.v4) {
            Question question = new Question(dnsName, Record.TYPE.A);
            DnsQueryResult dnsQueryResultQueryRecursive = queryRecursive(resolutionState, getQueryFor(question));
            DnsMessage dnsMessage = dnsQueryResultQueryRecursive != null ? dnsQueryResultQueryRecursive.response : null;
            if (dnsMessage != null) {
                for (Record<? extends Data> record : dnsMessage.answerSection) {
                    if (!record.isAnswer(question)) {
                        if (record.type == Record.TYPE.CNAME && record.name.equals(dnsName)) {
                            return resolveIpRecursive(resolutionState, ((RRWithTarget) record.payloadData).target);
                        }
                    } else {
                        builderNewIpResultSetBuilder.ipv4Addresses.add(inetAddressFromRecord(dnsName.ace, (A) record.payloadData));
                    }
                }
            }
        }
        if (((AbstractDnsClient) this).ipVersionSetting.v6) {
            Question question2 = new Question(dnsName, Record.TYPE.AAAA);
            DnsQueryResult dnsQueryResultQueryRecursive2 = queryRecursive(resolutionState, getQueryFor(question2));
            DnsMessage dnsMessage2 = dnsQueryResultQueryRecursive2 != null ? dnsQueryResultQueryRecursive2.response : null;
            if (dnsMessage2 != null) {
                for (Record<? extends Data> record2 : dnsMessage2.answerSection) {
                    if (!record2.isAnswer(question2)) {
                        if (record2.type == Record.TYPE.CNAME && record2.name.equals(dnsName)) {
                            return resolveIpRecursive(resolutionState, ((RRWithTarget) record2.payloadData).target);
                        }
                    } else {
                        builderNewIpResultSetBuilder.ipv6Addresses.add(inetAddressFromRecord(dnsName.ace, (AAAA) record2.payloadData));
                    }
                }
            }
        }
        return builderNewIpResultSetBuilder.build();
    }

    private IpResultSet searchAdditional(DnsMessage dnsMessage, DnsName dnsName) {
        IpResultSet.Builder builderNewIpResultSetBuilder = newIpResultSetBuilder();
        for (Record<? extends Data> record : dnsMessage.additionalSection) {
            if (record.name.equals(dnsName)) {
                int i = AnonymousClass1.$SwitchMap$org$minidns$record$Record$TYPE[record.type.ordinal()];
                if (i == 1) {
                    builderNewIpResultSetBuilder.ipv4Addresses.add(inetAddressFromRecord(dnsName.ace, (A) record.payloadData));
                } else if (i == 2) {
                    builderNewIpResultSetBuilder.ipv6Addresses.add(inetAddressFromRecord(dnsName.ace, (AAAA) record.payloadData));
                }
            }
        }
        return builderNewIpResultSetBuilder.build();
    }

    /* JADX INFO: renamed from: org.minidns.iterative.IterativeDnsClient$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$minidns$AbstractDnsClient$IpVersionSetting;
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
            int[] iArr2 = new int[AbstractDnsClient.IpVersionSetting.values().length];
            $SwitchMap$org$minidns$AbstractDnsClient$IpVersionSetting = iArr2;
            try {
                iArr2[AbstractDnsClient.IpVersionSetting.v4only.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$minidns$AbstractDnsClient$IpVersionSetting[AbstractDnsClient.IpVersionSetting.v6only.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$minidns$AbstractDnsClient$IpVersionSetting[AbstractDnsClient.IpVersionSetting.v4v6.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$minidns$AbstractDnsClient$IpVersionSetting[AbstractDnsClient.IpVersionSetting.v6v4.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static InetAddress inetAddressFromRecord(String str, A a) {
        try {
            return InetAddress.getByAddress(str, a.getIp());
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        }
    }

    private static InetAddress inetAddressFromRecord(String str, AAAA aaaa) {
        try {
            return InetAddress.getByAddress(str, aaaa.getIp());
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        }
    }

    protected boolean isResponseCacheable(Question question, DnsQueryResult dnsQueryResult) {
        return dnsQueryResult.response.authoritativeAnswer;
    }

    protected DnsMessage.Builder newQuestion(DnsMessage.Builder builder) {
        builder.setRecursionDesired(false);
        builder.getEdnsBuilder().setUdpPayloadSize(((AbstractDnsClient) this).dataSource.getUdpPayloadSize());
        return builder;
    }

    private IpResultSet.Builder newIpResultSetBuilder() {
        return new IpResultSet.Builder(((AbstractDnsClient) this).insecureRandom, null);
    }

    private static final class IpResultSet {
        final List<InetAddress> addresses;

        /* synthetic */ IpResultSet(List list, List list2, Random random, AnonymousClass1 anonymousClass1) {
            this(list, list2, random);
        }

        private IpResultSet(List<InetAddress> list, List<InetAddress> list2, Random random) {
            int size;
            int[] iArr = AnonymousClass1.$SwitchMap$org$minidns$AbstractDnsClient$IpVersionSetting;
            int i = iArr[AbstractDnsClient.DEFAULT_IP_VERSION_SETTING.ordinal()];
            if (i == 1) {
                size = list.size();
            } else if (i == 2) {
                size = list2.size();
            } else {
                size = list.size() + list2.size();
            }
            if (size != 0) {
                if (AbstractDnsClient.DEFAULT_IP_VERSION_SETTING.v4) {
                    Collections.shuffle(list, random);
                }
                if (AbstractDnsClient.DEFAULT_IP_VERSION_SETTING.v6) {
                    Collections.shuffle(list2, random);
                }
                ArrayList arrayList = new ArrayList(size);
                int i2 = iArr[AbstractDnsClient.DEFAULT_IP_VERSION_SETTING.ordinal()];
                if (i2 == 1) {
                    arrayList.addAll(list);
                } else if (i2 == 2) {
                    arrayList.addAll(list2);
                } else if (i2 == 3) {
                    arrayList.addAll(list);
                    arrayList.addAll(list2);
                } else if (i2 == 4) {
                    arrayList.addAll(list2);
                    arrayList.addAll(list);
                }
                this.addresses = Collections.unmodifiableList(arrayList);
                return;
            }
            this.addresses = Collections.EMPTY_LIST;
        }

        private static final class Builder {
            private final List<InetAddress> ipv4Addresses;
            private final List<InetAddress> ipv6Addresses;
            private final Random random;

            /* synthetic */ Builder(Random random, AnonymousClass1 anonymousClass1) {
                this(random);
            }

            private Builder(Random random) {
                this.ipv4Addresses = new ArrayList(8);
                this.ipv6Addresses = new ArrayList(8);
                this.random = random;
            }

            public IpResultSet build() {
                return new IpResultSet(this.ipv4Addresses, this.ipv6Addresses, this.random, null);
            }
        }
    }

    protected static void abortIfFatal(IOException iOException) throws IOException {
        if (iOException instanceof IterativeClientException.LoopDetected) {
            throw iOException;
        }
    }
}
