package org.minidns.dnsserverlookup;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class AbstractDnsServerLookupMechanism implements DnsServerLookupMechanism {
    protected static final Logger LOGGER = Logger.getLogger(AbstractDnsServerLookupMechanism.class.getName());
    private final String name;
    private final int priority;

    protected AbstractDnsServerLookupMechanism(String str, int i) {
        this.name = str;
        this.priority = i;
    }

    @Override // org.minidns.dnsserverlookup.DnsServerLookupMechanism
    public final String getName() {
        return this.name;
    }

    @Override // org.minidns.dnsserverlookup.DnsServerLookupMechanism
    public final int getPriority() {
        return this.priority;
    }

    @Override // java.lang.Comparable
    public final int compareTo(DnsServerLookupMechanism dnsServerLookupMechanism) {
        return Integer.compare(getPriority(), dnsServerLookupMechanism.getPriority());
    }

    protected static List<String> toListOfStrings(Collection<? extends InetAddress> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<? extends InetAddress> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getHostAddress());
        }
        return arrayList;
    }
}
