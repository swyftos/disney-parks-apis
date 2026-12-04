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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class f {
    private static volatile f d = null;
    private static final String e = "f";
    private static final Object f = new Object();
    private Map<org.altbeacon.beacon.e, j> a;
    private Context b;
    private boolean c = true;

    public f(Context context) {
        this.b = context;
    }

    private j b(org.altbeacon.beacon.e eVar, a aVar) {
        if (f().containsKey(eVar)) {
            for (org.altbeacon.beacon.e eVar2 : f().keySet()) {
                if (eVar2.equals(eVar)) {
                    if (!eVar2.e(eVar)) {
                        String str = e;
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
        f fVar2 = d;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f) {
            try {
                fVar = d;
                if (fVar == null) {
                    fVar = new f(context.getApplicationContext());
                    d = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    private Map<org.altbeacon.beacon.e, j> f() throws Throwable {
        if (this.a == null) {
            o();
        }
        return this.a;
    }

    private List<org.altbeacon.beacon.e> k(org.altbeacon.beacon.c cVar) {
        ArrayList arrayList = new ArrayList();
        for (org.altbeacon.beacon.e eVar : i()) {
            if (eVar.f(cVar)) {
                arrayList.add(eVar);
            } else {
                Jb.d.a(e, "This region (%s) does not match beacon: %s", eVar, cVar);
            }
        }
        return arrayList;
    }

    private void o() throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis() - e();
        this.a = new ConcurrentHashMap();
        if (!this.c) {
            Jb.d.a(e, "Not restoring monitoring state because persistence is disabled", new Object[0]);
            return;
        }
        if (jCurrentTimeMillis <= 900000) {
            n();
            Jb.d.a(e, "Done restoring monitoring status", new Object[0]);
            return;
        }
        Jb.d.a(e, "Not restoring monitoring state because it was recorded too many milliseconds ago: " + jCurrentTimeMillis, new Object[0]);
    }

    public j a(org.altbeacon.beacon.e eVar) {
        return b(eVar, new a(null));
    }

    public synchronized void c(org.altbeacon.beacon.e eVar, a aVar) {
        b(eVar, aVar);
        p();
    }

    protected long e() {
        return this.b.getFileStreamPath("org.altbeacon.beacon.service.monitoring_status_state").lastModified();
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
        return this.c;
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
            FileInputStream fileInputStreamOpenFileInput = this.b.openFileInput("org.altbeacon.beacon.service.monitoring_status_state");
            try {
                objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
                try {
                    Map<? extends org.altbeacon.beacon.e, ? extends j> map = (Map) objectInputStream.readObject();
                    Jb.d.a(e, "Restored region monitoring state for " + map.size() + " regions.", new Object[0]);
                    for (org.altbeacon.beacon.e eVar : map.keySet()) {
                        Jb.d.a(e, "Region  " + eVar + " uniqueId: " + eVar.d() + " state: " + map.get(eVar), new Object[0]);
                    }
                    for (j jVar : map.values()) {
                        if (jVar.b()) {
                            jVar.c();
                        }
                    }
                    this.a.putAll(map);
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException | ClassCastException | ClassNotFoundException e2) {
                    e = e2;
                    fileInputStream = fileInputStreamOpenFileInput;
                    try {
                        if (e instanceof InvalidClassException) {
                            Jb.d.a(e, "Serialized Monitoring State has wrong class. Just ignoring saved state...", new Object[0]);
                        } else {
                            Jb.d.b(e, "Deserialization exception, message: %s", e.getMessage());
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
            } catch (IOException | ClassCastException | ClassNotFoundException e3) {
                e = e3;
                objectInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
            }
        } catch (IOException | ClassCastException | ClassNotFoundException e4) {
            e = e4;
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
        if (this.c) {
            String str = e;
            Jb.d.a(str, "saveMonitoringStatusIfOn()", new Object[0]);
            if (f().size() > 50) {
                Jb.d.f(str, "Too many regions being monitored.  Will not persist region state", new Object[0]);
                this.b.deleteFile("org.altbeacon.beacon.service.monitoring_status_state");
                return;
            }
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = this.b.openFileOutput("org.altbeacon.beacon.service.monitoring_status_state", 0);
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
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream = fileOutputStreamOpenFileOutput;
                        try {
                            Jb.d.b(e, "Error while saving monitored region states to file ", e);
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
                } catch (IOException e3) {
                    e = e3;
                    objectOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    objectOutputStream = null;
                }
            } catch (IOException e4) {
                e = e4;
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
        if (!this.c) {
            this.c = true;
            p();
        }
    }

    public synchronized j r(org.altbeacon.beacon.e eVar) {
        return f().get(eVar);
    }

    public synchronized void s() {
        this.b.deleteFile("org.altbeacon.beacon.service.monitoring_status_state");
        this.c = false;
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

    protected void u(long j) {
        this.b.getFileStreamPath("org.altbeacon.beacon.service.monitoring_status_state").setLastModified(j);
    }

    public synchronized void v(org.altbeacon.beacon.c cVar) {
        try {
            boolean z = false;
            for (org.altbeacon.beacon.e eVar : k(cVar)) {
                j jVar = f().get(eVar);
                if (jVar != null && jVar.c()) {
                    jVar.a().a(this.b, "monitoringData", new e(jVar.b(), eVar).d());
                    z = true;
                }
            }
            if (z) {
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
            boolean z = false;
            for (org.altbeacon.beacon.e eVar : i()) {
                j jVarR = r(eVar);
                if (jVarR.e()) {
                    Jb.d.a(e, "found a monitor that expired: %s", eVar);
                    jVarR.a().a(this.b, "monitoringData", new e(jVarR.b(), eVar).d());
                    z = true;
                }
            }
            if (z) {
                p();
            } else {
                u(System.currentTimeMillis());
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
