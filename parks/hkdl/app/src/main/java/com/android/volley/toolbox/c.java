package com.android.volley.toolbox;

import android.os.SystemClock;
import apptentive.com.android.feedback.utils.StreamSearcher;
import com.android.volley.n;
import com.android.volley.r;
import com.android.volley.s;
import com.android.volley.t;
import com.android.volley.u;
import com.android.volley.v;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class c implements com.android.volley.h {
    protected static final boolean d = v.b;

    @Deprecated
    protected final h a;
    private final b b;
    protected final d c;

    @Deprecated
    public c(h hVar) {
        this(hVar, new d(4096));
    }

    private static void b(String str, n<?> nVar, u uVar) throws u {
        r retryPolicy = nVar.getRetryPolicy();
        int timeoutMs = nVar.getTimeoutMs();
        try {
            retryPolicy.b(uVar);
            nVar.addMarker(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(timeoutMs)));
        } catch (u e) {
            nVar.addMarker(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(timeoutMs)));
            throw e;
        }
    }

    private static List<com.android.volley.g> c(List<com.android.volley.g> list, com.android.volley.b.a aVar) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator<com.android.volley.g> it = list.iterator();
            while (it.hasNext()) {
                treeSet.add(it.next().a());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List<com.android.volley.g> list2 = aVar.h;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (com.android.volley.g gVar : aVar.h) {
                    if (!treeSet.contains(gVar.a())) {
                        arrayList.add(gVar);
                    }
                }
            }
        } else if (!aVar.g.isEmpty()) {
            for (Map.Entry<String, String> entry : aVar.g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new com.android.volley.g(entry.getKey(), entry.getValue()));
                }
            }
        }
        return arrayList;
    }

    private Map<String, String> d(com.android.volley.b.a aVar) {
        if (aVar == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        String str = aVar.b;
        if (str != null) {
            map.put("If-None-Match", str);
        }
        long j = aVar.d;
        if (j > 0) {
            map.put("If-Modified-Since", f.a(j));
        }
        return map;
    }

    private byte[] e(InputStream inputStream, int i) throws s, IOException {
        l lVar = new l(this.c, i);
        try {
            if (inputStream == null) {
                throw new s();
            }
            byte[] bArrA = this.c.a(StreamSearcher.MAX_PATTERN_LENGTH);
            while (true) {
                int i2 = inputStream.read(bArrA);
                if (i2 == -1) {
                    break;
                }
                lVar.write(bArrA, 0, i2);
            }
            byte[] byteArray = lVar.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused) {
                v.e("Error occurred when closing InputStream", new Object[0]);
            }
            this.c.b(bArrA);
            lVar.close();
            return byteArray;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    v.e("Error occurred when closing InputStream", new Object[0]);
                }
            }
            this.c.b(null);
            lVar.close();
            throw th;
        }
    }

    private void f(long j, n<?> nVar, byte[] bArr, int i) {
        if (d || j > 3000) {
            v.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", nVar, Long.valueOf(j), bArr != null ? Integer.valueOf(bArr.length) : "null", Integer.valueOf(i), Integer.valueOf(nVar.getRetryPolicy().a()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x011a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0125  */
    @Override // com.android.volley.h
    public com.android.volley.k a(n<?> nVar) throws u {
        List<com.android.volley.g> list;
        byte[] bArr;
        int iD;
        com.android.volley.k kVar;
        List<com.android.volley.g> list2;
        List<com.android.volley.g> list3;
        byte[] bArrE;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            List<com.android.volley.g> list4 = Collections.EMPTY_LIST;
            g gVar = null;
            try {
                try {
                    g gVarB = this.b.b(nVar, d(nVar.getCacheEntry()));
                    try {
                        int iD2 = gVarB.d();
                        List<com.android.volley.g> listC = gVarB.c();
                        if (iD2 == 304) {
                            try {
                                com.android.volley.b.a cacheEntry = nVar.getCacheEntry();
                                if (cacheEntry == null) {
                                    return new com.android.volley.k(304, (byte[]) null, true, SystemClock.elapsedRealtime() - jElapsedRealtime, listC);
                                }
                                list2 = listC;
                                return new com.android.volley.k(304, cacheEntry.a, true, SystemClock.elapsedRealtime() - jElapsedRealtime, c(list2, cacheEntry));
                            } catch (IOException e) {
                                e = e;
                                list2 = listC;
                            }
                        } else {
                            list2 = listC;
                            try {
                                InputStream inputStreamA = gVarB.a();
                                if (inputStreamA != null) {
                                    try {
                                        bArrE = e(inputStreamA, gVarB.b());
                                    } catch (IOException e2) {
                                        e = e2;
                                    }
                                } else {
                                    bArrE = new byte[0];
                                }
                                byte[] bArr2 = bArrE;
                                try {
                                    f(SystemClock.elapsedRealtime() - jElapsedRealtime, nVar, bArr2, iD2);
                                    if (iD2 < 200 || iD2 > 299) {
                                        list3 = list2;
                                        throw new IOException();
                                    }
                                    list3 = list2;
                                    try {
                                        try {
                                            return new com.android.volley.k(iD2, bArr2, false, SystemClock.elapsedRealtime() - jElapsedRealtime, list3);
                                        } catch (IOException e3) {
                                            e = e3;
                                            bArr2 = bArr2;
                                        }
                                    } catch (IOException e4) {
                                        e = e4;
                                    }
                                    e = e4;
                                } catch (IOException e5) {
                                    e = e5;
                                    list3 = list2;
                                }
                                bArr = bArr2;
                            } catch (IOException e6) {
                                e = e6;
                                list3 = list2;
                                bArr = null;
                            }
                            gVar = gVarB;
                            list = list3;
                            if (gVar != null) {
                                throw new com.android.volley.l(e);
                            }
                            iD = gVar.d();
                            v.c("Unexpected response code %d for %s", Integer.valueOf(iD), nVar.getUrl());
                            if (bArr != null) {
                                kVar = new com.android.volley.k(iD, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, list);
                                if (iD != 401 || iD == 403) {
                                    b("auth", nVar, new com.android.volley.a(kVar));
                                } else {
                                    if (iD >= 400 && iD <= 499) {
                                        throw new com.android.volley.d(kVar);
                                    }
                                    if (iD < 500 || iD > 599) {
                                        throw new s(kVar);
                                    }
                                    if (!nVar.shouldRetryServerErrors()) {
                                        throw new s(kVar);
                                    }
                                    b("server", nVar, new s(kVar));
                                }
                            } else {
                                b("network", nVar, new com.android.volley.j());
                            }
                        }
                        e = e2;
                        bArr = null;
                        gVar = gVarB;
                        list = list2;
                    } catch (IOException e7) {
                        e = e7;
                        list = list4;
                        bArr = null;
                        gVar = gVarB;
                    }
                } catch (IOException e8) {
                    e = e8;
                    list = list4;
                    bArr = null;
                }
            } catch (MalformedURLException e9) {
                throw new RuntimeException("Bad URL " + nVar.getUrl(), e9);
            } catch (SocketTimeoutException unused) {
                b("socket", nVar, new t());
            }
            if (gVar != null) {
                throw new com.android.volley.l(e);
            }
            iD = gVar.d();
            v.c("Unexpected response code %d for %s", Integer.valueOf(iD), nVar.getUrl());
            if (bArr != null) {
                kVar = new com.android.volley.k(iD, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, list);
                if (iD != 401) {
                    b("auth", nVar, new com.android.volley.a(kVar));
                } else {
                    b("auth", nVar, new com.android.volley.a(kVar));
                }
            } else {
                b("network", nVar, new com.android.volley.j());
            }
        }
    }

    @Deprecated
    public c(h hVar, d dVar) {
        this.a = hVar;
        this.b = new a(hVar);
        this.c = dVar;
    }
}
