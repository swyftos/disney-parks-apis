package org.minidns.dnsserverlookup;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.minidns.util.PlatformDetection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class UnixUsingEtcResolvConf extends AbstractDnsServerLookupMechanism {
    public static final DnsServerLookupMechanism INSTANCE = new UnixUsingEtcResolvConf();
    private static final Logger LOGGER = Logger.getLogger(UnixUsingEtcResolvConf.class.getName());
    private static final Pattern NAMESERVER_PATTERN = Pattern.compile("^nameserver\\s+(.*)$");
    private static List<String> cached;
    private static long lastModified;

    private UnixUsingEtcResolvConf() {
        super(UnixUsingEtcResolvConf.class.getSimpleName(), 2000);
    }

    @Override // org.minidns.dnsserverlookup.DnsServerLookupMechanism
    public List<String> getDnsServerAddresses() throws Throwable {
        BufferedReader bufferedReader;
        List<String> list;
        File file = new File("/etc/resolv.conf");
        BufferedReader bufferedReader2 = null;
        if (!file.exists()) {
            return null;
        }
        long jLastModified = file.lastModified();
        if (jLastModified == lastModified && (list = cached) != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            try {
                                break;
                            } catch (IOException e) {
                                LOGGER.log(Level.WARNING, "Could not close reader", (Throwable) e);
                            }
                        } else {
                            Matcher matcher = NAMESERVER_PATTERN.matcher(line);
                            if (matcher.matches()) {
                                arrayList.add(matcher.group(1).trim());
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        LOGGER.log(Level.WARNING, "Could not read from /etc/resolv.conf", (Throwable) e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                LOGGER.log(Level.WARNING, "Could not close reader", (Throwable) e3);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                }
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e4) {
                        LOGGER.log(Level.WARNING, "Could not close reader", (Throwable) e4);
                    }
                }
                throw th;
            }
            bufferedReader.close();
            if (arrayList.isEmpty()) {
                LOGGER.fine("Could not find any nameservers in /etc/resolv.conf");
                return null;
            }
            cached = arrayList;
            lastModified = jLastModified;
            return arrayList;
        } catch (IOException e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // org.minidns.dnsserverlookup.DnsServerLookupMechanism
    public boolean isAvailable() {
        if (PlatformDetection.isAndroid()) {
            return false;
        }
        try {
            return new File("/etc/resolv.conf").exists();
        } catch (SecurityException e) {
            LOGGER.log(Level.FINE, "Access to /etc/resolv.conf not possible", (Throwable) e);
            return false;
        }
    }
}
