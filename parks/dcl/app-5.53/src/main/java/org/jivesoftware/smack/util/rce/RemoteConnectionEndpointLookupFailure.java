package org.jivesoftware.smack.util.rce;

import org.jivesoftware.smack.util.ToStringUtil;
import org.jivesoftware.smackx.jingle.element.JingleContentDescription;
import org.minidns.dnsname.DnsName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class RemoteConnectionEndpointLookupFailure {
    private final String description;
    private final Exception exception;
    private transient String toStringCache;

    public RemoteConnectionEndpointLookupFailure(String str, Exception exc) {
        this.description = str;
        this.exception = exc;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Exception getException() {
        return this.exception;
    }

    public String getErrorMessage() {
        return this.description + " because: " + this.exception;
    }

    public String toString() {
        if (this.toStringCache == null) {
            this.toStringCache = ToStringUtil.builderFor(RemoteConnectionEndpointLookupFailure.class).addValue(JingleContentDescription.ELEMENT, this.description).addValue("exception", this.exception).build();
        }
        return this.toStringCache;
    }

    public static class DnsLookupFailure extends RemoteConnectionEndpointLookupFailure {
        private final DnsName dnsName;

        public DnsLookupFailure(DnsName dnsName, Exception exc) {
            super("DNS lookup exception for " + dnsName, exc);
            this.dnsName = dnsName;
        }

        public DnsName getDnsName() {
            return this.dnsName;
        }
    }
}
