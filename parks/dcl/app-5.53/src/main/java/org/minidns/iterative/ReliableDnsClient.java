package org.minidns.iterative;

import java.io.IOException;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.minidns.AbstractDnsClient;
import org.minidns.DnsCache;
import org.minidns.DnsClient;
import org.minidns.dnsmessage.DnsMessage;
import org.minidns.dnsmessage.Question;
import org.minidns.dnsqueryresult.DnsQueryResult;
import org.minidns.util.MultipleIoException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ReliableDnsClient extends AbstractDnsClient {
    private final DnsClient dnsClient;
    private Mode mode;
    private final IterativeDnsClient recursiveDnsClient;

    public enum Mode {
        recursiveWithIterativeFallback,
        recursiveOnly,
        iterativeOnly
    }

    protected String isResponseAcceptable(DnsMessage dnsMessage) {
        return null;
    }

    protected DnsMessage.Builder newQuestion(DnsMessage.Builder builder) {
        return builder;
    }

    public ReliableDnsClient(DnsCache dnsCache) {
        super(dnsCache);
        this.mode = Mode.recursiveWithIterativeFallback;
        this.recursiveDnsClient = new IterativeDnsClient(dnsCache) { // from class: org.minidns.iterative.ReliableDnsClient.1
            @Override // org.minidns.iterative.IterativeDnsClient
            protected DnsMessage.Builder newQuestion(DnsMessage.Builder builder) {
                return ReliableDnsClient.this.newQuestion(super.newQuestion(builder));
            }

            @Override // org.minidns.iterative.IterativeDnsClient
            protected boolean isResponseCacheable(Question question, DnsQueryResult dnsQueryResult) {
                return ReliableDnsClient.this.isResponseCacheable(question, dnsQueryResult) && super.isResponseCacheable(question, dnsQueryResult);
            }
        };
        this.dnsClient = new DnsClient(dnsCache) { // from class: org.minidns.iterative.ReliableDnsClient.2
            protected DnsMessage.Builder newQuestion(DnsMessage.Builder builder) {
                return ReliableDnsClient.this.newQuestion(super.newQuestion(builder));
            }

            protected boolean isResponseCacheable(Question question, DnsQueryResult dnsQueryResult) {
                return ReliableDnsClient.this.isResponseCacheable(question, dnsQueryResult) && ReliableDnsClient.super.isResponseCacheable(question, dnsQueryResult);
            }
        };
    }

    public ReliableDnsClient() {
        this(AbstractDnsClient.DEFAULT_CACHE);
    }

    protected DnsQueryResult query(DnsMessage.Builder builder) throws IOException {
        DnsQueryResult dnsQueryResultQuery;
        String str;
        String str2;
        LinkedList linkedList = new LinkedList();
        String strIsResponseAcceptable = null;
        strIsResponseAcceptable = null;
        DnsQueryResult dnsQueryResultQuery2 = null;
        if (this.mode != Mode.iterativeOnly) {
            try {
                dnsQueryResultQuery = this.dnsClient.query(builder);
                if (dnsQueryResultQuery != null) {
                    try {
                        strIsResponseAcceptable = isResponseAcceptable(dnsQueryResultQuery.response);
                        if (strIsResponseAcceptable == null) {
                            return dnsQueryResultQuery;
                        }
                    } catch (IOException e) {
                        e = e;
                        linkedList.add(e);
                    }
                }
            } catch (IOException e2) {
                e = e2;
                dnsQueryResultQuery = null;
            }
            String str3 = strIsResponseAcceptable;
            dnsQueryResultQuery2 = dnsQueryResultQuery;
            str = str3;
        } else {
            str = null;
        }
        if (this.mode == Mode.recursiveOnly) {
            return dnsQueryResultQuery2;
        }
        Level level = Level.FINE;
        Logger logger = AbstractDnsClient.LOGGER;
        if (logger.isLoggable(level) && this.mode != Mode.iterativeOnly) {
            if (!linkedList.isEmpty()) {
                str2 = "Resolution fall back to iterative mode because: " + linkedList.get(0);
            } else if (dnsQueryResultQuery2 == null) {
                str2 = "Resolution fall back to iterative mode because:  DnsClient did not return a response";
            } else if (str != null) {
                str2 = "Resolution fall back to iterative mode because: " + str + ". Response:\n" + dnsQueryResultQuery2;
            } else {
                throw new AssertionError("This should never been reached");
            }
            logger.log(level, str2);
        }
        try {
            dnsQueryResultQuery2 = this.recursiveDnsClient.query(builder);
        } catch (IOException e3) {
            linkedList.add(e3);
        }
        if (dnsQueryResultQuery2 == null) {
            MultipleIoException.throwIfRequired(linkedList);
        }
        return dnsQueryResultQuery2;
    }

    protected boolean isResponseCacheable(Question question, DnsQueryResult dnsQueryResult) {
        return isResponseAcceptable(dnsQueryResult.response) == null;
    }

    public void setMode(Mode mode) {
        if (mode == null) {
            throw new IllegalArgumentException("Mode must not be null.");
        }
        this.mode = mode;
    }
}
