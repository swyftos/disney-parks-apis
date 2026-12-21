package org.jivesoftware.smack.util;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.minidns.dnslabel.DnsLabel;
import org.minidns.dnsname.DnsName;
import org.minidns.dnsname.InvalidDnsNameException;
import org.minidns.util.InetAddressUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class InternetAddress implements CharSequence {
    protected final String originalString;

    public abstract InetAddress asInetAddress() throws UnknownHostException;

    protected InternetAddress(String str) {
        this.originalString = (String) Objects.requireNonNull(str, "The 'originalString' argument must not be null");
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.originalString;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.originalString.length();
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.originalString.charAt(i);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.originalString.subSequence(i, i2);
    }

    public String getRaw() {
        return this.originalString;
    }

    public static InternetAddress fromIgnoringZoneId(String str) {
        return from(str, true);
    }

    public static InternetAddress from(String str) {
        return from(str, false);
    }

    private static InternetAddress from(String str, boolean z) {
        int iIndexOf;
        String strSubstring = (!z || (iIndexOf = str.indexOf(37)) <= 1) ? str : str.substring(0, iIndexOf);
        if (InetAddressUtil.isIpV4Address(strSubstring)) {
            return new Ipv4(strSubstring, str);
        }
        if (InetAddressUtil.isIpV6Address(strSubstring)) {
            return new Ipv6(strSubstring, str);
        }
        if (strSubstring.contains(".")) {
            try {
                return new DomainName(strSubstring, DnsName.from(strSubstring));
            } catch (InvalidDnsNameException e) {
                return new InvalidDomainName(strSubstring, e);
            }
        }
        return new DomainNameLabel(strSubstring, DnsLabel.from(strSubstring));
    }

    public static InternetAddress from(InetAddress inetAddress) {
        if (inetAddress instanceof Inet4Address) {
            return new Ipv4(inetAddress.getHostAddress(), (Inet4Address) inetAddress);
        }
        if (inetAddress instanceof Inet6Address) {
            return new Ipv6(inetAddress.getHostAddress(), (Inet6Address) inetAddress);
        }
        throw new IllegalArgumentException("Unknown type " + inetAddress.getClass() + " of " + inetAddress);
    }

    private static class InetAddressInternetAddress extends InternetAddress {
        private final InetAddress inetAddress;
        private final String raw;

        protected InetAddressInternetAddress(String str, String str2, InetAddress inetAddress) {
            super(str);
            this.raw = str2;
            this.inetAddress = inetAddress;
        }

        @Override // org.jivesoftware.smack.util.InternetAddress
        public InetAddress asInetAddress() {
            return this.inetAddress;
        }

        @Override // org.jivesoftware.smack.util.InternetAddress
        public final String getRaw() {
            return this.raw;
        }
    }

    public static final class Ipv4 extends InetAddressInternetAddress {
        private final Inet4Address inet4Address;

        @Override // org.jivesoftware.smack.util.InternetAddress.InetAddressInternetAddress, org.jivesoftware.smack.util.InternetAddress
        public /* bridge */ /* synthetic */ InetAddress asInetAddress() {
            return super.asInetAddress();
        }

        private Ipv4(String str, String str2) {
            this(str, str2, InetAddressUtil.ipv4From(str));
        }

        private Ipv4(String str, Inet4Address inet4Address) {
            this(str, str, inet4Address);
        }

        private Ipv4(String str, String str2, Inet4Address inet4Address) {
            super(str, str2, inet4Address);
            this.inet4Address = inet4Address;
        }

        public Inet4Address getInet4Address() {
            return this.inet4Address;
        }
    }

    public static final class Ipv6 extends InetAddressInternetAddress {
        private Inet6Address inet6Address;

        @Override // org.jivesoftware.smack.util.InternetAddress.InetAddressInternetAddress, org.jivesoftware.smack.util.InternetAddress
        public /* bridge */ /* synthetic */ InetAddress asInetAddress() {
            return super.asInetAddress();
        }

        private Ipv6(String str, String str2) {
            this(str, str2, InetAddressUtil.ipv6From(str));
        }

        private Ipv6(String str, Inet6Address inet6Address) {
            this(str, str, inet6Address);
        }

        private Ipv6(String str, String str2, Inet6Address inet6Address) {
            super(str, str2, inet6Address);
            this.inet6Address = inet6Address;
        }

        public Inet6Address getInet6Address() {
            return this.inet6Address;
        }
    }

    private static class NonNumericInternetAddress extends InternetAddress {
        private boolean attemptedToResolveInetAddress;
        private InetAddress inetAddress;

        protected NonNumericInternetAddress(String str) {
            super(str);
        }

        @Override // org.jivesoftware.smack.util.InternetAddress
        public InetAddress asInetAddress() throws UnknownHostException {
            InetAddress inetAddress = this.inetAddress;
            if (inetAddress != null || this.attemptedToResolveInetAddress) {
                return inetAddress;
            }
            this.attemptedToResolveInetAddress = true;
            InetAddress byName = InetAddress.getByName(this.originalString);
            this.inetAddress = byName;
            return byName;
        }
    }

    public static final class DomainName extends NonNumericInternetAddress {
        private final DnsName dnsName;

        @Override // org.jivesoftware.smack.util.InternetAddress.NonNumericInternetAddress, org.jivesoftware.smack.util.InternetAddress
        public /* bridge */ /* synthetic */ InetAddress asInetAddress() throws UnknownHostException {
            return super.asInetAddress();
        }

        private DomainName(String str, DnsName dnsName) {
            super(str);
            this.dnsName = dnsName;
        }

        public DnsName getDnsName() {
            return this.dnsName;
        }
    }

    public static final class DomainNameLabel extends NonNumericInternetAddress {
        private final DnsLabel dnsLabel;

        @Override // org.jivesoftware.smack.util.InternetAddress.NonNumericInternetAddress, org.jivesoftware.smack.util.InternetAddress
        public /* bridge */ /* synthetic */ InetAddress asInetAddress() throws UnknownHostException {
            return super.asInetAddress();
        }

        private DomainNameLabel(String str, DnsLabel dnsLabel) {
            super(str);
            this.dnsLabel = dnsLabel;
        }

        public DnsLabel getDnsLabel() {
            return this.dnsLabel;
        }
    }

    public static final class InvalidDomainName extends NonNumericInternetAddress {
        private final InvalidDnsNameException invalidDnsNameException;

        @Override // org.jivesoftware.smack.util.InternetAddress.NonNumericInternetAddress, org.jivesoftware.smack.util.InternetAddress
        public /* bridge */ /* synthetic */ InetAddress asInetAddress() throws UnknownHostException {
            return super.asInetAddress();
        }

        private InvalidDomainName(String str, InvalidDnsNameException invalidDnsNameException) {
            super(str);
            this.invalidDnsNameException = invalidDnsNameException;
        }

        public InvalidDnsNameException getInvalidDnsNameException() {
            return this.invalidDnsNameException;
        }
    }
}
