package org.jivesoftware.smack.compression;

import org.jivesoftware.smack.ConnectionConfiguration;
import org.jivesoftware.smack.XmppInputOutputFilter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class XmppCompressionFactory implements Comparable<XmppCompressionFactory> {
    private final String method;
    private final int priority;

    public abstract XmppInputOutputFilter fabricate(ConnectionConfiguration connectionConfiguration);

    protected XmppCompressionFactory(String str, int i) {
        this.method = str;
        this.priority = i;
    }

    public final String getCompressionMethod() {
        return this.method;
    }

    public final int getPriority() {
        return this.priority;
    }

    @Override // java.lang.Comparable
    public final int compareTo(XmppCompressionFactory xmppCompressionFactory) {
        return Integer.compare(getPriority(), xmppCompressionFactory.getPriority());
    }
}
