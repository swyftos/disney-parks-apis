package org.jivesoftware.smack.util;

import org.jivesoftware.smack.util.dns.DNSResolver;
import org.jivesoftware.smack.util.dns.SmackDaneProvider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class DNSUtil {
    private static SmackDaneProvider daneProvider;
    private static DNSResolver dnsResolver;

    public static void setDNSResolver(DNSResolver dNSResolver) {
        dnsResolver = (DNSResolver) Objects.requireNonNull(dNSResolver);
    }

    public static DNSResolver getDNSResolver() {
        return dnsResolver;
    }

    public static void setDaneProvider(SmackDaneProvider smackDaneProvider) {
        daneProvider = (SmackDaneProvider) Objects.requireNonNull(smackDaneProvider);
    }

    public static SmackDaneProvider getDaneProvider() {
        return daneProvider;
    }
}
