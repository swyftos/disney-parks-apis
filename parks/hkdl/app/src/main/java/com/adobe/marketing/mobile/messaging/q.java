package com.adobe.marketing.mobile.messaging;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class q {
    private final String c = "pathToFile";
    private final Map<String, String> d = new HashMap();
    private final fd.d a = ed.k0.f().b();
    private final String b = l.b();

    private boolean b(String str) {
        if (td.p.a(str)) {
            return str.startsWith("http") || str.startsWith("https");
        }
        return false;
    }

    private List<d0> e(List<k0> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            for (k0 k0Var : list) {
                for (b0 b0Var : k0Var.b) {
                    arrayList2.add(new j0(b0Var.a, n0.fromString(b0Var.b), b0Var.c));
                }
                f0 f0Var = k0Var.a;
                arrayList.add(new d0(f0Var.a, f0Var.b, f0Var.c, arrayList2));
            }
            return arrayList;
        } catch (p e) {
            ed.t.f("Messaging", "MessagingCacheUtilities", "Exception occurred creating Proposition: %s", e.getLocalizedMessage());
            return arrayList;
        }
    }

    boolean a() {
        return this.a.get("messaging", "propositions") != null;
    }

    void c(List<String> list) {
        if (td.m.a(this.b)) {
            ed.t.a("Messaging", "MessagingCacheUtilities", "Failed to cache asset, the asset cache location is not available.", new Object[0]);
            return;
        }
        if (this.a == null) {
            ed.t.e("Messaging", "MessagingCacheUtilities", "Failed to cache asset, the cache manager is not available.", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!y.d(list)) {
            for (String str : list) {
                if (b(str) && !arrayList.contains(str)) {
                    arrayList.add(str);
                    this.d.put(str, this.b);
                }
            }
        }
        new o(arrayList).f();
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fd A[Catch: IOException -> 0x00f9, TryCatch #0 {IOException -> 0x00f9, blocks: (B:59:0x00f5, B:63:0x00fd, B:65:0x0102), top: B:69:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0102 A[Catch: IOException -> 0x00f9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00f9, blocks: (B:59:0x00f5, B:63:0x00fd, B:65:0x0102), top: B:69:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    void d(Map<o0, List<d0>> map, List<o0> list) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Map<o0, List<d0>> mapG = g();
        if (mapG == null) {
            mapG = new HashMap<>();
        }
        mapG.putAll(map);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<o0, List<d0>> entry : mapG.entrySet()) {
            if (list.contains(entry.getKey())) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mapG.remove((o0) it.next());
        }
        HashMap map2 = new HashMap(mapG);
        if (td.h.a(map2)) {
            this.a.a("messaging", "propositions");
            ed.t.e("Messaging", "MessagingCacheUtilities", "In-app messaging cache has been deleted.", new Object[0]);
            return;
        }
        ed.t.a("Messaging", "MessagingCacheUtilities", "Creating new cached propositions", new Object[0]);
        ObjectOutputStream objectOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeObject(map2);
                    objectOutputStream2.flush();
                    byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    try {
                        this.a.b("messaging", "propositions", new fd.a(byteArrayInputStream, fd.b.e(), null));
                        try {
                            objectOutputStream2.close();
                            byteArrayOutputStream.close();
                            byteArrayInputStream.close();
                        } catch (IOException e) {
                            ed.t.f("Messaging", "MessagingCacheUtilities", "Unable to close the ObjectOutputStream (%s) ", e);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        objectOutputStream = objectOutputStream2;
                        try {
                            ed.t.f("Messaging", "MessagingCacheUtilities", "IOException while attempting to write remote file (%s)", e);
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                } catch (IOException e3) {
                                    ed.t.f("Messaging", "MessagingCacheUtilities", "Unable to close the ObjectOutputStream (%s) ", e3);
                                    return;
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    if (byteArrayInputStream != null) {
                                        byteArrayInputStream.close();
                                    }
                                } catch (IOException e4) {
                                    ed.t.f("Messaging", "MessagingCacheUtilities", "Unable to close the ObjectOutputStream (%s) ", e4);
                                    throw th;
                                }
                            } else {
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                if (byteArrayInputStream != null) {
                                    byteArrayInputStream.close();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objectOutputStream = objectOutputStream2;
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                        } else {
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    byteArrayInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayInputStream = null;
                }
            } catch (IOException e6) {
                e = e6;
                byteArrayInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayInputStream = null;
            }
        } catch (IOException e7) {
            e = e7;
            byteArrayInputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            byteArrayInputStream = null;
            byteArrayOutputStream = null;
        }
    }

    Map<String, String> f() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0158 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    Map<o0, List<d0>> g() throws Throwable {
        ?? r7;
        ObjectInputStream objectInputStream;
        boolean zIsEmpty;
        fd.c cVar = this.a.get("messaging", "propositions");
        ?? r3 = 0;
        if (cVar == null) {
            ed.t.e("Messaging", "MessagingCacheUtilities", "Unable to find a cached proposition.", new Object[0]);
            return null;
        }
        Map<String, String> metadata = cVar.getMetadata();
        if (metadata != null && !(zIsEmpty = metadata.isEmpty())) {
            r7 = zIsEmpty;
            ed.t.e("Messaging", "MessagingCacheUtilities", "Loading cached proposition from (%s)", metadata.get("pathToFile"));
            r7 = "Loading cached proposition from (%s)";
        }
        r7 = zIsEmpty;
        Map<o0, List<d0>> map = new HashMap<>();
        try {
            try {
                objectInputStream = new ObjectInputStream(cVar.getData());
                try {
                    Object object = objectInputStream.readObject();
                    if (object == null) {
                        ed.t.f("Messaging", "MessagingCacheUtilities", "Unable to read cached data into an object.", new Object[0]);
                        try {
                            objectInputStream.close();
                            return null;
                        } catch (IOException e) {
                            ed.t.f("Messaging", "MessagingCacheUtilities", "Exception occurred when closing the FileInputStream: %s", e.getMessage());
                            return null;
                        }
                    }
                    try {
                        Object obj = ((List) ((Map.Entry) ((Map) object).entrySet().iterator().next()).getValue()).get(0);
                        if (obj instanceof d0) {
                            map = (Map) object;
                        } else if (obj instanceof k0) {
                            for (Map.Entry entry : ((Map) object).entrySet()) {
                                map.put((o0) entry.getKey(), e((List) entry.getValue()));
                            }
                        }
                        try {
                            objectInputStream.close();
                            return map;
                        } catch (IOException e2) {
                            ed.t.f("Messaging", "MessagingCacheUtilities", "Exception occurred when closing the FileInputStream: %s", e2.getMessage());
                            return map;
                        }
                    } catch (NoSuchElementException unused) {
                        ed.t.f("Messaging", "MessagingCacheUtilities", "Unable to retrieve first element of cached data list.", new Object[0]);
                        try {
                            objectInputStream.close();
                        } catch (IOException e3) {
                            ed.t.f("Messaging", "MessagingCacheUtilities", "Exception occurred when closing the FileInputStream: %s", e3.getMessage());
                        }
                        return null;
                    }
                } catch (IOException e4) {
                    e = e4;
                    ed.t.f("Messaging", "MessagingCacheUtilities", "Exception occurred when reading from the cached file: %s", e.getMessage());
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e5) {
                            ed.t.f("Messaging", "MessagingCacheUtilities", "Exception occurred when closing the FileInputStream: %s", e5.getMessage());
                        }
                    }
                    return null;
                } catch (ClassNotFoundException e6) {
                    e = e6;
                    ed.t.f("Messaging", "MessagingCacheUtilities", "Class not found: %s", e.getMessage());
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e7) {
                            ed.t.f("Messaging", "MessagingCacheUtilities", "Exception occurred when closing the FileInputStream: %s", e7.getMessage());
                        }
                    }
                    return null;
                } catch (NullPointerException e8) {
                    e = e8;
                    ed.t.f("Messaging", "MessagingCacheUtilities", "Exception occurred when retrieving the cached proposition file: %s", e.getMessage());
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e9) {
                            ed.t.f("Messaging", "MessagingCacheUtilities", "Exception occurred when closing the FileInputStream: %s", e9.getMessage());
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r3 = r7;
                if (r3 != 0) {
                    try {
                        r3.close();
                    } catch (IOException e10) {
                        ed.t.f("Messaging", "MessagingCacheUtilities", "Exception occurred when closing the FileInputStream: %s", e10.getMessage());
                    }
                }
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            objectInputStream = null;
        } catch (ClassNotFoundException e12) {
            e = e12;
            objectInputStream = null;
        } catch (NullPointerException e13) {
            e = e13;
            objectInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (r3 != 0) {
                r3.close();
            }
            throw th;
        }
    }
}
