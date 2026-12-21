package com.deploygate.sdk;

import android.util.Pair;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: LogcatProcess.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f25606d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f25607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f25608b = Executors.newFixedThreadPool(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f25609c;

    /* JADX INFO: compiled from: LogcatProcess.java */
    interface a {
        void a(String str, ArrayList<String> arrayList);

        void b(String str);

        void c(String str);
    }

    /* JADX INFO: compiled from: LogcatProcess.java */
    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f25610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f25611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WeakReference<a> f25612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicReference<Process> f25613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicInteger f25614e;

        b(String str, a aVar) {
            this.f25610a = str != null ? str : com.deploygate.sdk.a.a();
            this.f25611b = str == null;
            this.f25612c = new WeakReference<>(aVar);
            this.f25613d = new AtomicReference<>();
            this.f25614e = new AtomicInteger(0);
        }

        private static String[] b(boolean z10) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("logcat");
            if (z10) {
                arrayList.add("-d");
                arrayList.add("-t");
                arrayList.add(String.valueOf(500));
            }
            arrayList.add("-v");
            arrayList.add("threadtime");
            arrayList.add("*:V");
            return (String[]) arrayList.toArray(new String[0]);
        }

        private Collection<String> c(int i10) {
            return this.f25611b ? new ArrayDeque(i10) : new ArrayList(i10);
        }

        static Process d(boolean z10) throws IOException {
            return Runtime.getRuntime().exec(b(z10));
        }

        static ArrayList<String> g(Collection<String> collection) {
            return collection instanceof ArrayList ? (ArrayList) collection : new ArrayList<>(collection);
        }

        void e() {
            Process andSet;
            if ((this.f25614e.compareAndSet(0, 2) || this.f25614e.compareAndSet(1, 2)) && (andSet = this.f25613d.getAndSet(null)) != null) {
                try {
                    andSet.destroy();
                } catch (Throwable unused) {
                }
            }
        }

        synchronized boolean f() {
            boolean z10;
            int i10 = this.f25614e.get();
            z10 = true;
            if (i10 != 0 && i10 != 1) {
                z10 = false;
            }
            return z10;
        }

        /* JADX WARN: Code duplicated, block: B:115:0x0206  */
        /* JADX WARN: Code duplicated, block: B:132:0x01f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:159:0x01f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:185:? A[SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            BufferedReader bufferedReader;
            Process andSet;
            a aVar;
            a aVar2;
            a aVar3;
            if (this.f25614e.compareAndSet(0, 1)) {
                BufferedReader bufferedReader2 = null;
                try {
                    try {
                        a aVar4 = this.f25612c.get();
                        if (aVar4 != null) {
                            aVar4.c(this.f25610a);
                            Collection<String> collectionC = c(500);
                            Process processD = d(this.f25611b);
                            this.f25613d.set(processD);
                            bufferedReader = new BufferedReader(new InputStreamReader(processD.getInputStream()), 8192);
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        if (!collectionC.isEmpty() && (aVar3 = this.f25612c.get()) != null) {
                                            aVar3.a(this.f25610a, g(collectionC));
                                        }
                                        this.f25614e.compareAndSet(1, 3);
                                        Process andSet2 = this.f25613d.getAndSet(null);
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException unused) {
                                        }
                                        if (andSet2 != null) {
                                            try {
                                                andSet2.destroy();
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                        aVar2 = this.f25612c.get();
                                        if (aVar2 != null) {
                                            break;
                                        } else {
                                            return;
                                        }
                                    }
                                    a aVar5 = this.f25612c.get();
                                    if (aVar5 == null) {
                                        this.f25614e.compareAndSet(1, 3);
                                        Process andSet3 = this.f25613d.getAndSet(null);
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException unused3) {
                                        }
                                        if (andSet3 != null) {
                                            try {
                                                andSet3.destroy();
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        aVar2 = this.f25612c.get();
                                        if (aVar2 != null) {
                                            break;
                                        } else {
                                            return;
                                        }
                                    }
                                    if (this.f25611b && collectionC.size() >= 500) {
                                        if (collectionC instanceof Deque) {
                                            ((Deque) collectionC).removeFirst();
                                        } else {
                                            if (!(collectionC instanceof List)) {
                                                throw new IllegalStateException("non-allowed collection class");
                                            }
                                            ((List) collectionC).remove(0);
                                        }
                                    }
                                    collectionC.add(line + "\n");
                                    if (this.f25614e.get() != 1) {
                                        this.f25614e.compareAndSet(1, 3);
                                        Process andSet4 = this.f25613d.getAndSet(null);
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException unused5) {
                                        }
                                        if (andSet4 != null) {
                                            try {
                                                andSet4.destroy();
                                            } catch (Throwable unused6) {
                                            }
                                        }
                                        aVar2 = this.f25612c.get();
                                        if (aVar2 != null) {
                                            break;
                                        } else {
                                            return;
                                        }
                                    }
                                    if (!this.f25611b) {
                                        if (collectionC.size() >= 500) {
                                            aVar5.a(this.f25610a, g(collectionC));
                                            collectionC = c(500);
                                        } else if (bufferedReader.ready()) {
                                            continue;
                                        } else {
                                            aVar5.a(this.f25610a, g(collectionC));
                                            collectionC = c(500);
                                        }
                                        if (this.f25614e.get() != 1) {
                                            this.f25614e.compareAndSet(1, 3);
                                            Process andSet5 = this.f25613d.getAndSet(null);
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException unused7) {
                                            }
                                            if (andSet5 != null) {
                                                try {
                                                    andSet5.destroy();
                                                } catch (Throwable unused8) {
                                                }
                                            }
                                            aVar2 = this.f25612c.get();
                                            if (aVar2 != null) {
                                                break;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                } catch (IOException e10) {
                                    e = e10;
                                    e.getMessage();
                                    this.f25614e.compareAndSet(1, 3);
                                    Process andSet6 = this.f25613d.getAndSet(null);
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException unused9) {
                                        }
                                    }
                                    if (andSet6 != null) {
                                        try {
                                            andSet6.destroy();
                                        } catch (Throwable unused10) {
                                        }
                                    }
                                    aVar2 = this.f25612c.get();
                                    if (aVar2 == null) {
                                        return;
                                    }
                                } catch (SecurityException e11) {
                                    e = e11;
                                    e.getMessage();
                                    this.f25614e.compareAndSet(1, 3);
                                    Process andSet7 = this.f25613d.getAndSet(null);
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException unused11) {
                                        }
                                    }
                                    if (andSet7 != null) {
                                        try {
                                            andSet7.destroy();
                                        } catch (Throwable unused12) {
                                        }
                                    }
                                    aVar2 = this.f25612c.get();
                                    if (aVar2 == null) {
                                        return;
                                    }
                                }
                            }
                        } else {
                            this.f25614e.compareAndSet(1, 3);
                            Process andSet8 = this.f25613d.getAndSet(null);
                            if (andSet8 != null) {
                                try {
                                    andSet8.destroy();
                                } catch (Throwable unused13) {
                                }
                            }
                            aVar2 = this.f25612c.get();
                            if (aVar2 == null) {
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        this.f25614e.compareAndSet(1, 3);
                        andSet = this.f25613d.getAndSet(null);
                        if (0 != 0) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException unused14) {
                            }
                        }
                        if (andSet != null) {
                            try {
                                andSet.destroy();
                            } catch (Throwable unused15) {
                            }
                        }
                        aVar = this.f25612c.get();
                        if (aVar != null) {
                            throw th;
                        }
                        aVar.b(this.f25610a);
                        throw th;
                    }
                } catch (IOException e12) {
                    e = e12;
                    bufferedReader = null;
                } catch (SecurityException e13) {
                    e = e13;
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    this.f25614e.compareAndSet(1, 3);
                    andSet = this.f25613d.getAndSet(null);
                    if (0 != 0) {
                        bufferedReader2.close();
                    }
                    if (andSet != null) {
                        andSet.destroy();
                    }
                    aVar = this.f25612c.get();
                    if (aVar != null) {
                        throw th;
                    }
                    aVar.b(this.f25610a);
                    throw th;
                }
                aVar2.b(this.f25610a);
            }
        }
    }

    m(a aVar) {
        this.f25607a = aVar;
    }

    Pair<String, String> a(String str) {
        Pair<String, String> pairCreate;
        synchronized (f25606d) {
            try {
                b bVar = this.f25609c;
                String str2 = bVar != null ? bVar.f25610a : "UNKNOWN";
                if (bVar != null && bVar.f()) {
                    return Pair.create(str2, str2);
                }
                b bVar2 = new b(str, this.f25607a);
                try {
                    this.f25609c = bVar2;
                    this.f25608b.submit(bVar2);
                    pairCreate = Pair.create(str2, bVar2.f25610a);
                } catch (RejectedExecutionException unused) {
                    this.f25609c = bVar;
                    pairCreate = Pair.create(str2, str2);
                }
                if (pairCreate == null || pairCreate.first == null || pairCreate.second == null) {
                    throw new IllegalStateException("execution ids must not be null");
                }
                return pairCreate;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    String b() {
        synchronized (f25606d) {
            try {
                b bVar = this.f25609c;
                if (bVar != null && bVar.f()) {
                    this.f25609c.e();
                    return this.f25609c.f25610a;
                }
                return "UNKNOWN";
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
