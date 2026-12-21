package Lb;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MonitoringStatus.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile f f7323d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f7324e = "f";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f7325f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<org.altbeacon.beacon.e, j> f7326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f7327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7328c = true;

    public f(Context context) {
        this.f7327b = context;
    }

    private j b(org.altbeacon.beacon.e eVar, a aVar) {
        if (f().containsKey(eVar)) {
            for (org.altbeacon.beacon.e eVar2 : f().keySet()) {
                if (eVar2.equals(eVar)) {
                    if (!eVar2.e(eVar)) {
                        String str = f7324e;
                        Jb.d.a(str, "Replacing region with unique identifier " + eVar.d(), new Object[0]);
                        Jb.d.a(str, "Old definition: " + eVar2, new Object[0]);
                        Jb.d.a(str, "New definition: " + eVar, new Object[0]);
                        Jb.d.a(str, "clearing state", new Object[0]);
                        f().remove(eVar);
                        break;
                    }
                    return f().get(eVar2);
                }
            }
        }
        j jVar = new j(aVar);
        f().put(eVar, jVar);
        return jVar;
    }

    public static f d(Context context) {
        f fVar;
        f fVar2 = f7323d;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f7325f) {
            try {
                fVar = f7323d;
                if (fVar == null) {
                    fVar = new f(context.getApplicationContext());
                    f7323d = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    private Map<org.altbeacon.beacon.e, j> f() throws Throwable {
        if (this.f7326a == null) {
            o();
        }
        return this.f7326a;
    }

    private List<org.altbeacon.beacon.e> k(org.altbeacon.beacon.c cVar) {
        ArrayList arrayList = new ArrayList();
        for (org.altbeacon.beacon.e eVar : i()) {
            if (eVar.f(cVar)) {
                arrayList.add(eVar);
            } else {
                Jb.d.a(f7324e, "This region (%s) does not match beacon: %s", eVar, cVar);
            }
        }
        return arrayList;
    }

    private void o() throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis() - e();
        this.f7326a = new ConcurrentHashMap();
        if (!this.f7328c) {
            Jb.d.a(f7324e, "Not restoring monitoring state because persistence is disabled", new Object[0]);
            return;
        }
        if (jCurrentTimeMillis <= 900000) {
            n();
            Jb.d.a(f7324e, "Done restoring monitoring status", new Object[0]);
            return;
        }
        Jb.d.a(f7324e, "Not restoring monitoring state because it was recorded too many milliseconds ago: " + jCurrentTimeMillis, new Object[0]);
    }

    public j a(org.altbeacon.beacon.e eVar) {
        return b(eVar, new a(null));
    }

    public synchronized void c(org.altbeacon.beacon.e eVar, a aVar) {
        b(eVar, aVar);
        p();
    }

    protected long e() {
        return this.f7327b.getFileStreamPath("org.altbeacon.beacon.service.monitoring_status_state").lastModified();
    }

    public synchronized boolean g() {
        Iterator<org.altbeacon.beacon.e> it = i().iterator();
        while (it.hasNext()) {
            j jVarR = r(it.next());
            if (jVarR != null && jVarR.b()) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return this.f7328c;
    }

    public synchronized Set<org.altbeacon.beacon.e> i() {
        return f().keySet();
    }

    public synchronized int j() {
        return i().size();
    }

    public void l(org.altbeacon.beacon.e eVar) {
        f().remove(eVar);
    }

    public synchronized void m(org.altbeacon.beacon.e eVar) {
        l(eVar);
        p();
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[SYNTHETIC] */
    protected void n() throws Throwable {
        ObjectInputStream objectInputStream;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStreamOpenFileInput = this.f7327b.openFileInput("org.altbeacon.beacon.service.monitoring_status_state");
            try {
                objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
                try {
                    Map<? extends org.altbeacon.beacon.e, ? extends j> map = (Map) objectInputStream.readObject();
                    Jb.d.a(f7324e, "Restored region monitoring state for " + map.size() + " regions.", new Object[0]);
                    for (org.altbeacon.beacon.e eVar : map.keySet()) {
                        Jb.d.a(f7324e, "Region  " + eVar + " uniqueId: " + eVar.d() + " state: " + map.get(eVar), new Object[0]);
                    }
                    for (j jVar : map.values()) {
                        if (jVar.b()) {
                            jVar.c();
                        }
                    }
                    this.f7326a.putAll(map);
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException | ClassCastException | ClassNotFoundException e10) {
                    e = e10;
                    fileInputStream = fileInputStreamOpenFileInput;
                    try {
                        if (e instanceof InvalidClassException) {
                            Jb.d.a(f7324e, "Serialized Monitoring State has wrong class. Just ignoring saved state...", new Object[0]);
                        } else {
                            Jb.d.b(f7324e, "Deserialization exception, message: %s", e.getMessage());
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        if (objectInputStream == null) {
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (objectInputStream != null) {
                            throw th;
                        }
                        try {
                            objectInputStream.close();
                            throw th;
                        } catch (IOException unused4) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStreamOpenFileInput;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (objectInputStream != null) {
                        throw th;
                    }
                    objectInputStream.close();
                    throw th;
                }
            } catch (IOException | ClassCastException | ClassNotFoundException e11) {
                e = e11;
                objectInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
            }
        } catch (IOException | ClassCastException | ClassNotFoundException e12) {
            e = e12;
            objectInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            objectInputStream = null;
        }
        try {
            objectInputStream.close();
        } catch (IOException unused5) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[SYNTHETIC] */
    protected void p() throws Throwable {
        ObjectOutputStream objectOutputStream;
        if (this.f7328c) {
            String str = f7324e;
            Jb.d.a(str, "saveMonitoringStatusIfOn()", new Object[0]);
            if (f().size() > 50) {
                Jb.d.f(str, "Too many regions being monitored.  Will not persist region state", new Object[0]);
                this.f7327b.deleteFile("org.altbeacon.beacon.service.monitoring_status_state");
                return;
            }
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = this.f7327b.openFileOutput("org.altbeacon.beacon.service.monitoring_status_state", 0);
                try {
                    objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                    try {
                        Map<org.altbeacon.beacon.e, j> mapF = f();
                        HashMap map = new HashMap();
                        for (org.altbeacon.beacon.e eVar : mapF.keySet()) {
                            map.put(eVar, mapF.get(eVar));
                        }
                        objectOutputStream.writeObject(map);
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException e10) {
                        e = e10;
                        fileOutputStream = fileOutputStreamOpenFileOutput;
                        try {
                            Jb.d.b(f7324e, "Error while saving monitored region states to file ", e);
                            e.printStackTrace(System.err);
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (objectOutputStream == null) {
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (objectOutputStream != null) {
                                throw th;
                            }
                            try {
                                objectOutputStream.close();
                                throw th;
                            } catch (IOException unused4) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStreamOpenFileOutput;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (objectOutputStream != null) {
                            throw th;
                        }
                        objectOutputStream.close();
                        throw th;
                    }
                } catch (IOException e11) {
                    e = e11;
                    objectOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    objectOutputStream = null;
                }
            } catch (IOException e12) {
                e = e12;
                objectOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                objectOutputStream = null;
            }
            try {
                objectOutputStream.close();
            } catch (IOException unused5) {
            }
        }
    }

    public synchronized void q() {
        if (!this.f7328c) {
            this.f7328c = true;
            p();
        }
    }

    public synchronized j r(org.altbeacon.beacon.e eVar) {
        return f().get(eVar);
    }

    public synchronized void s() {
        this.f7327b.deleteFile("org.altbeacon.beacon.service.monitoring_status_state");
        this.f7328c = false;
    }

    public void t(org.altbeacon.beacon.e eVar, Integer num) {
        j jVarA = f().get(eVar);
        if (jVarA == null) {
            jVarA = a(eVar);
        }
        if (num != null) {
            if (num.intValue() == 0) {
                jVarA.d();
            }
            if (num.intValue() == 1) {
                jVarA.c();
            }
        }
    }

    protected void u(long j10) {
        this.f7327b.getFileStreamPath("org.altbeacon.beacon.service.monitoring_status_state").setLastModified(j10);
    }

    public synchronized void v(org.altbeacon.beacon.c cVar) {
        try {
            boolean z10 = false;
            for (org.altbeacon.beacon.e eVar : k(cVar)) {
                j jVar = f().get(eVar);
                if (jVar != null && jVar.c()) {
                    jVar.a().a(this.f7327b, "monitoringData", new e(jVar.b(), eVar).d());
                    z10 = true;
                }
            }
            if (z10) {
                p();
            } else {
                u(System.currentTimeMillis());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void w() {
        try {
            boolean z10 = false;
            for (org.altbeacon.beacon.e eVar : i()) {
                j jVarR = r(eVar);
                if (jVarR.e()) {
                    Jb.d.a(f7324e, "found a monitor that expired: %s", eVar);
                    jVarR.a().a(this.f7327b, "monitoringData", new e(jVarR.b(), eVar).d());
                    z10 = true;
                }
            }
            if (z10) {
                p();
            } else {
                u(System.currentTimeMillis());
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
