package un0;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.Region;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class f {
    private static volatile f e = null;
    private static final String f = "f";
    private static final Object g = new Object();
    private Map<Region, j> b;
    private Context c;
    private boolean a = false;
    private boolean d = true;

    public f(Context context) {
        this.c = context;
    }

    private j b(Region region, a aVar) {
        if (g().containsKey(region)) {
            for (Region region2 : g().keySet()) {
                if (region2.equals(region)) {
                    if (!region2.f(region)) {
                        String str = f;
                        sn0.e.a(str, "Replacing region with unique identifier " + region.e(), new Object[0]);
                        sn0.e.a(str, "Old definition: " + region2, new Object[0]);
                        sn0.e.a(str, "New definition: " + region, new Object[0]);
                        sn0.e.a(str, "clearing state", new Object[0]);
                        g().remove(region);
                        break;
                    }
                    if (this.a) {
                        break;
                    }
                    return g().get(region2);
                }
            }
        }
        j jVar = new j(aVar);
        sn0.e.a(f, "Region marked as active: " + region, new Object[0]);
        jVar.g(true);
        g().put(region, jVar);
        return jVar;
    }

    public static f e(Context context) {
        f fVar;
        f fVar2 = e;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (g) {
            try {
                fVar = e;
                if (fVar == null) {
                    fVar = new f(context.getApplicationContext());
                    e = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    private Map<Region, j> g() throws Throwable {
        if (this.b == null) {
            q();
        }
        return this.b;
    }

    private List<Region> m(Beacon beacon) {
        ArrayList arrayList = new ArrayList();
        for (Region region : k()) {
            if (region.g(beacon)) {
                arrayList.add(region);
            } else {
                sn0.e.a(f, "This region (%s) does not match beacon: %s", region, beacon);
            }
        }
        return arrayList;
    }

    private void q() throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis() - f();
        this.b = new ConcurrentHashMap();
        if (!this.d) {
            sn0.e.a(f, "Not restoring monitoring state because persistence is disabled", new Object[0]);
            return;
        }
        if (jCurrentTimeMillis <= 900000) {
            p();
            sn0.e.a(f, "Done restoring monitoring status", new Object[0]);
            return;
        }
        sn0.e.a(f, "Not restoring monitoring state because it was recorded too many milliseconds ago: " + jCurrentTimeMillis, new Object[0]);
    }

    public j a(Region region) {
        return b(region, new a(null));
    }

    public synchronized void c(Region region, a aVar) {
        b(region, aVar);
        r();
    }

    public synchronized Set<Region> d() {
        HashSet hashSet;
        hashSet = new HashSet();
        for (Region region : g().keySet()) {
            if (g().get(region).a()) {
                hashSet.add(region);
            }
        }
        return hashSet;
    }

    protected long f() {
        return this.c.getFileStreamPath("org.altbeacon.beacon.service.monitoring_status_state").lastModified();
    }

    public synchronized boolean h() {
        Iterator<Region> it = k().iterator();
        while (it.hasNext()) {
            j jVarT = t(it.next());
            if (jVarT != null && jVarT.c()) {
                return true;
            }
        }
        return false;
    }

    public boolean i() {
        return this.d;
    }

    public synchronized void j() {
        try {
            if (this.a) {
                sn0.e.a(f, "Time to purge inactive regions.", new Object[0]);
                HashMap map = new HashMap();
                boolean z = false;
                for (Region region : g().keySet()) {
                    j jVar = g().get(region);
                    if (jVar.a()) {
                        map.put(region, jVar);
                    } else {
                        sn0.e.a(f, "We will purge this inactive region: " + region, new Object[0]);
                        z = true;
                    }
                }
                if (z) {
                    this.b = map;
                    r();
                }
                this.a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Set<Region> k() {
        return g().keySet();
    }

    public synchronized int l() {
        return k().size();
    }

    public void n(Region region) {
        g().remove(region);
    }

    public synchronized void o(Region region) {
        n(region);
        r();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[SYNTHETIC] */
    protected void p() throws Throwable {
        ObjectInputStream objectInputStream;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStreamOpenFileInput = this.c.openFileInput("org.altbeacon.beacon.service.monitoring_status_state");
            try {
                objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
                try {
                    Map<? extends Region, ? extends j> map = (Map) objectInputStream.readObject();
                    sn0.e.a(f, "Restored region monitoring state for " + map.size() + " regions.", new Object[0]);
                    for (Region region : map.keySet()) {
                        sn0.e.a(f, "Region  " + region + " uniqueId: " + region.e() + " state: " + map.get(region), new Object[0]);
                    }
                    for (j jVar : map.values()) {
                        this.a = true;
                        if (jVar.c()) {
                            jVar.d();
                        }
                    }
                    this.b.putAll(map);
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
                            sn0.e.a(f, "Serialized Monitoring State has wrong class. Just ignoring saved state...", new Object[0]);
                        } else {
                            sn0.e.b(f, "Deserialization exception, message: %s", e.getMessage());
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
    protected void r() throws Throwable {
        ObjectOutputStream objectOutputStream;
        if (this.d) {
            String str = f;
            sn0.e.a(str, "saveMonitoringStatusIfOn()", new Object[0]);
            if (g().size() > 50) {
                sn0.e.h(str, "Too many regions being monitored.  Will not persist region state", new Object[0]);
                this.c.deleteFile("org.altbeacon.beacon.service.monitoring_status_state");
                return;
            }
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = this.c.openFileOutput("org.altbeacon.beacon.service.monitoring_status_state", 0);
                try {
                    objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                    try {
                        Map<Region, j> mapG = g();
                        HashMap map = new HashMap();
                        for (Region region : mapG.keySet()) {
                            map.put(region, mapG.get(region));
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
                            sn0.e.b(f, "Error while saving monitored region states to file ", e);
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

    public synchronized void s() {
        if (!this.d) {
            this.d = true;
            r();
        }
    }

    public synchronized j t(Region region) {
        return g().get(region);
    }

    public synchronized void u() {
        this.c.deleteFile("org.altbeacon.beacon.service.monitoring_status_state");
        this.d = false;
    }

    public void v(Region region, Integer num) {
        j jVarA = g().get(region);
        if (jVarA == null) {
            jVarA = a(region);
        }
        if (num != null) {
            if (num.intValue() == 0) {
                jVarA.e();
            }
            if (num.intValue() == 1) {
                jVarA.d();
            }
        }
    }

    protected void w(long j) {
        this.c.getFileStreamPath("org.altbeacon.beacon.service.monitoring_status_state").setLastModified(j);
    }

    public synchronized void x(Beacon beacon) {
        try {
            boolean z = false;
            for (Region region : m(beacon)) {
                j jVar = g().get(region);
                if (jVar != null && jVar.d()) {
                    if (jVar.a()) {
                        jVar.b().a(this.c, "monitoringData", new e(jVar.c(), region).d());
                    } else {
                        sn0.e.a(f, "Not sending region update for region not active since last launch.", new Object[0]);
                    }
                    z = true;
                }
            }
            if (z) {
                r();
            } else {
                w(System.currentTimeMillis());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void y() {
        try {
            if (this.a) {
                j();
            }
            boolean z = false;
            for (Region region : k()) {
                j jVarT = t(region);
                if (jVarT.f()) {
                    sn0.e.a(f, "found a monitor that expired: %s", region);
                    jVarT.b().a(this.c, "monitoringData", new e(jVarT.c(), region).d());
                    z = true;
                }
            }
            if (z) {
                r();
            } else {
                w(System.currentTimeMillis());
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
