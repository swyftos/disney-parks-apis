package com.snap.camerakit.internal;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d26 {
    public final wx2 a;
    public final g85 b;
    public final z82 c;
    public final di5 d;
    public final List e;
    public int f;
    public Object g;
    public final ArrayList h;

    public d26(wx2 wx2Var, g85 g85Var, z82 z82Var, di5 di5Var) {
        List listM;
        vc0.j(g85Var, "routeDatabase");
        vc0.j(z82Var, "call");
        vc0.j(di5Var, "eventListener");
        this.a = wx2Var;
        this.b = g85Var;
        this.c = z82Var;
        this.d = di5Var;
        y7 y7Var = y7.a;
        this.e = y7Var;
        this.g = y7Var;
        this.h = new ArrayList();
        g43 g43Var = wx2Var.h;
        vc0.j(g43Var, "url");
        URI uriF = g43Var.f();
        if (uriF.getHost() == null) {
            listM = bf3.m(Proxy.NO_PROXY);
        } else {
            List<Proxy> listSelect = wx2Var.g.select(uriF);
            if (listSelect == null || listSelect.isEmpty()) {
                listM = bf3.m(Proxy.NO_PROXY);
            } else {
                listM = Collections.unmodifiableList(new ArrayList(listSelect));
                vc0.i(listM, "unmodifiableList(toMutableList())");
            }
        }
        this.e = listM;
        this.f = 0;
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, java.util.List] */
    public final bs5 a() {
        String hostAddress;
        int port;
        List listSingletonList;
        boolean zContains;
        if (this.f >= this.e.size() && this.h.isEmpty()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.f < this.e.size()) {
            if (this.f >= this.e.size()) {
                throw new SocketException("No route to " + this.a.h.d + "; exhausted proxy configurations: " + this.e);
            }
            List list = this.e;
            int i = this.f;
            this.f = i + 1;
            Proxy proxy = (Proxy) list.get(i);
            ArrayList arrayList2 = new ArrayList();
            this.g = arrayList2;
            if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                g43 g43Var = this.a.h;
                hostAddress = g43Var.d;
                port = g43Var.e;
            } else {
                SocketAddress socketAddressAddress = proxy.address();
                if (!(socketAddressAddress instanceof InetSocketAddress)) {
                    throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
                }
                vc0.i(socketAddressAddress, "proxyAddress");
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                vc0.j(inetSocketAddress, "<this>");
                InetAddress address = inetSocketAddress.getAddress();
                if (address == null) {
                    hostAddress = inetSocketAddress.getHostName();
                    vc0.i(hostAddress, "hostName");
                } else {
                    hostAddress = address.getHostAddress();
                    vc0.i(hostAddress, "address.hostAddress");
                }
                port = inetSocketAddress.getPort();
            }
            if (1 > port || port >= 65536) {
                throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
            }
            if (proxy.type() == Proxy.Type.SOCKS) {
                arrayList2.add(InetSocketAddress.createUnresolved(hostAddress, port));
            } else {
                byte[] bArr = bf3.a;
                vc0.j(hostAddress, "<this>");
                qy3 qy3Var = bf3.e;
                qy3Var.getClass();
                if (qy3Var.a.matcher(hostAddress).matches()) {
                    listSingletonList = Collections.singletonList(InetAddress.getByName(hostAddress));
                    vc0.i(listSingletonList, "singletonList(element)");
                } else {
                    di5 di5Var = this.d;
                    z82 z82Var = this.c;
                    di5Var.getClass();
                    vc0.j(z82Var, "call");
                    this.a.a.getClass();
                    try {
                        InetAddress[] allByName = InetAddress.getAllByName(hostAddress);
                        vc0.i(allByName, "getAllByName(hostname)");
                        List listG = me2.g(allByName);
                        if (listG.isEmpty()) {
                            throw new UnknownHostException(this.a.a + " returned no addresses for " + hostAddress);
                        }
                        di5 di5Var2 = this.d;
                        z82 z82Var2 = this.c;
                        di5Var2.getClass();
                        vc0.j(z82Var2, "call");
                        listSingletonList = listG;
                    } catch (NullPointerException e) {
                        UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostAddress));
                        unknownHostException.initCause(e);
                        throw unknownHostException;
                    }
                }
                Iterator it = listSingletonList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new InetSocketAddress((InetAddress) it.next(), port));
                }
            }
            Iterator it2 = this.g.iterator();
            while (it2.hasNext()) {
                hy4 hy4Var = new hy4(this.a, proxy, (InetSocketAddress) it2.next());
                g85 g85Var = this.b;
                synchronized (g85Var) {
                    zContains = g85Var.a.contains(hy4Var);
                }
                if (zContains) {
                    this.h.add(hy4Var);
                } else {
                    arrayList.add(hy4Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            wt.f(this.h, arrayList);
            this.h.clear();
        }
        return new bs5(arrayList);
    }
}
