package com.threatmetrix.TrustDefenderMobile;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class DNSLookup implements Runnable {
    private static final String TAG = "DNSLookup";
    private String domain;
    private InetAddress inetAddr;

    public DNSLookup(String str) {
        this.domain = str;
    }

    public synchronized InetAddress get() {
        return this.inetAddr;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            set(InetAddress.getByName(this.domain));
        } catch (UnknownHostException unused) {
        }
    }

    public synchronized void set(InetAddress inetAddress) {
        this.inetAddr = inetAddress;
    }
}
