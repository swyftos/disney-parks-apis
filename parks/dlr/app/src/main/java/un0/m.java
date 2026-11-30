package un0;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.altbeacon.beacon.Region;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Instrumented
public class m implements Serializable {
    private static final String l = "m";
    public static int m = 300000;
    private transient f b;
    private long e;
    private long f;
    private long g;
    private long h;
    private boolean i;
    private transient Context k;
    private Map<Region, g> a = new HashMap();
    private Set<org.altbeacon.beacon.b> c = new HashSet();
    private c d = new c();
    private long j = 0;

    public m(Context context) {
        this.k = context;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0084 A[Catch: all -> 0x001e, TRY_ENTER, TryCatch #17 {all -> 0x001e, blocks: (B:10:0x001a, B:14:0x0021, B:48:0x0084, B:49:0x0089, B:51:0x008d, B:52:0x0094, B:53:0x00d2, B:39:0x006b, B:44:0x007c, B:57:0x00d7, B:59:0x00dc, B:60:0x00df), top: B:85:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d A[Catch: all -> 0x001e, TryCatch #17 {all -> 0x001e, blocks: (B:10:0x001a, B:14:0x0021, B:48:0x0084, B:49:0x0089, B:51:0x008d, B:52:0x0094, B:53:0x00d2, B:39:0x006b, B:44:0x007c, B:57:0x00d7, B:59:0x00dc, B:60:0x00df), top: B:85:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[Catch: all -> 0x001e, SYNTHETIC, TRY_ENTER, TryCatch #17 {all -> 0x001e, blocks: (B:10:0x001a, B:14:0x0021, B:48:0x0084, B:49:0x0089, B:51:0x008d, B:52:0x0094, B:53:0x00d2, B:39:0x006b, B:44:0x007c, B:57:0x00d7, B:59:0x00dc, B:60:0x00df), top: B:85:0x0005 }] */
    public static m m(Context context) {
        ObjectInputStream objectInputStream;
        m mVar;
        Throwable e;
        FileInputStream fileInputStreamOpenFileInput;
        synchronized (m.class) {
            FileInputStream fileInputStream = null;
            try {
                try {
                    try {
                        fileInputStreamOpenFileInput = context.openFileInput("android-beacon-library-scan-state");
                        try {
                            objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
                            try {
                                mVar = (m) objectInputStream.readObject();
                                try {
                                    mVar.k = context;
                                    if (fileInputStreamOpenFileInput != null) {
                                        try {
                                            fileInputStreamOpenFileInput.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                } catch (FileNotFoundException unused2) {
                                    fileInputStream = fileInputStreamOpenFileInput;
                                    try {
                                        sn0.e.h(l, "Serialized ScanState does not exist.  This may be normal on first run.", new Object[0]);
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException unused3) {
                                            }
                                        }
                                        if (objectInputStream != null) {
                                        }
                                        if (mVar == null) {
                                            mVar = new m(context);
                                        }
                                        if (mVar.d == null) {
                                            mVar.d = new c();
                                        }
                                        mVar.b = f.e(context);
                                        sn0.e.a(l, "Scan state restore regions: monitored=" + mVar.i().k().size() + " ranged=" + mVar.j().keySet().size(), new Object[0]);
                                        return mVar;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException unused4) {
                                            }
                                        }
                                        if (objectInputStream == null) {
                                            throw th;
                                        }
                                        try {
                                            objectInputStream.close();
                                            throw th;
                                        } catch (IOException unused5) {
                                            throw th;
                                        }
                                    }
                                } catch (IOException | ClassCastException | ClassNotFoundException e2) {
                                    e = e2;
                                    if (e instanceof InvalidClassException) {
                                        sn0.e.a(l, "Serialized ScanState has wrong class. Just ignoring saved state...", new Object[0]);
                                    } else {
                                        String str = l;
                                        sn0.e.b(str, "Deserialization exception", new Object[0]);
                                        LogInstrumentation.e(str, "error: ", e);
                                    }
                                    if (fileInputStreamOpenFileInput != null) {
                                        try {
                                            fileInputStreamOpenFileInput.close();
                                        } catch (IOException unused6) {
                                        }
                                    }
                                    if (objectInputStream != null) {
                                    }
                                    if (mVar == null) {
                                        mVar = new m(context);
                                    }
                                    if (mVar.d == null) {
                                        mVar.d = new c();
                                    }
                                    mVar.b = f.e(context);
                                    sn0.e.a(l, "Scan state restore regions: monitored=" + mVar.i().k().size() + " ranged=" + mVar.j().keySet().size(), new Object[0]);
                                    return mVar;
                                }
                            } catch (FileNotFoundException unused7) {
                                mVar = null;
                            } catch (IOException | ClassCastException | ClassNotFoundException e3) {
                                mVar = null;
                                e = e3;
                            }
                        } catch (FileNotFoundException unused8) {
                            objectInputStream = null;
                            mVar = null;
                        } catch (IOException | ClassCastException | ClassNotFoundException e4) {
                            mVar = null;
                            e = e4;
                            objectInputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            objectInputStream = null;
                            fileInputStream = fileInputStreamOpenFileInput;
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (objectInputStream == null) {
                                throw th;
                            }
                            objectInputStream.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (FileNotFoundException unused9) {
                    objectInputStream = null;
                    mVar = null;
                } catch (IOException | ClassCastException | ClassNotFoundException e5) {
                    objectInputStream = null;
                    mVar = null;
                    e = e5;
                    fileInputStreamOpenFileInput = null;
                } catch (Throwable th4) {
                    th = th4;
                    objectInputStream = null;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (objectInputStream == null) {
                        throw th;
                    }
                    objectInputStream.close();
                    throw th;
                }
                try {
                    objectInputStream.close();
                } catch (IOException unused10) {
                }
                if (mVar == null) {
                    mVar = new m(context);
                }
                if (mVar.d == null) {
                    mVar.d = new c();
                }
                mVar.b = f.e(context);
                sn0.e.a(l, "Scan state restore regions: monitored=" + mVar.i().k().size() + " ranged=" + mVar.j().keySet().size(), new Object[0]);
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return mVar;
    }

    public void a(pn0.c cVar) {
        this.c = new HashSet(cVar.u());
        this.g = cVar.A();
        this.e = cVar.z();
        this.h = cVar.t();
        this.f = cVar.r();
        this.i = cVar.s();
        ArrayList arrayList = new ArrayList(this.b.k());
        ArrayList<Region> arrayList2 = new ArrayList(this.a.keySet());
        ArrayList arrayList3 = new ArrayList(cVar.F());
        ArrayList<Region> arrayList4 = new ArrayList(cVar.I());
        String str = l;
        sn0.e.a(str, "ranged regions: old=" + arrayList2.size() + " new=" + arrayList4.size(), new Object[0]);
        sn0.e.a(str, "monitored regions: old=" + arrayList.size() + " new=" + arrayList3.size(), new Object[0]);
        for (Region region : arrayList4) {
            if (arrayList2.contains(region)) {
                Region region2 = (Region) arrayList2.get(arrayList2.indexOf(region));
                if (region.f(region2)) {
                    this.a.remove(region2);
                    this.a.put(region, new g(new a(this.k.getPackageName())));
                }
            } else {
                sn0.e.a(l, "Starting ranging region: " + region, new Object[0]);
                this.a.put(region, new g(new a(this.k.getPackageName())));
            }
        }
        for (Region region3 : arrayList2) {
            if (!arrayList4.contains(region3)) {
                sn0.e.a(l, "Stopping ranging region: " + region3, new Object[0]);
                this.a.remove(region3);
            }
        }
        sn0.e.a(l, "Updated state with " + arrayList4.size() + " ranging regions and " + arrayList3.size() + " monitoring regions.", new Object[0]);
        n();
    }

    public Long b() {
        return Long.valueOf(this.f);
    }

    public Boolean c() {
        return Boolean.valueOf(this.i);
    }

    public Long d() {
        return Long.valueOf(this.h);
    }

    public Set<org.altbeacon.beacon.b> e() {
        return this.c;
    }

    public c f() {
        return this.d;
    }

    public Long g() {
        return Long.valueOf(this.e);
    }

    public Long h() {
        return Long.valueOf(this.g);
    }

    public f i() {
        return this.b;
    }

    public Map<Region, g> j() {
        return this.a;
    }

    public int k() {
        long jLongValue;
        long jLongValue2;
        if (c().booleanValue()) {
            jLongValue = d().longValue();
            jLongValue2 = b().longValue();
        } else {
            jLongValue = h().longValue();
            jLongValue2 = g().longValue();
        }
        long j = jLongValue + jLongValue2;
        int i = m;
        return j > ((long) i) ? (int) j : i;
    }

    public int l() {
        sn0.e.a(l, "ScanState says background mode for ScanJob is " + c(), new Object[0]);
        long jLongValue = c().booleanValue() ? d().longValue() : h().longValue();
        if (!c().booleanValue()) {
            int i = m;
            if (jLongValue < i) {
                return i;
            }
        }
        return (int) jLongValue;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[Catch: all -> 0x001b, SYNTHETIC, TRY_ENTER, TryCatch #8 {all -> 0x001b, blocks: (B:9:0x0017, B:13:0x001e, B:32:0x004f, B:34:0x00a5, B:35:0x00ac, B:37:0x00b2, B:38:0x00b9, B:39:0x00be, B:42:0x00c2, B:44:0x00c7, B:45:0x00ca, B:29:0x0049), top: B:64:0x0005 }] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004c, code lost:
    
        if (r4 != null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n() {
        ObjectOutputStream objectOutputStream;
        IOException e;
        FileOutputStream fileOutputStreamOpenFileOutput;
        synchronized (m.class) {
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    try {
                        fileOutputStreamOpenFileOutput = this.k.openFileOutput("android-beacon-library-scan-state-temp", 0);
                        try {
                            objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                            try {
                                objectOutputStream.writeObject(this);
                                if (fileOutputStreamOpenFileOutput != null) {
                                    try {
                                        fileOutputStreamOpenFileOutput.close();
                                    } catch (IOException unused) {
                                    }
                                }
                            } catch (IOException e2) {
                                e = e2;
                                sn0.e.b(l, "Error while saving scan status to file: ", e.getMessage());
                                if (fileOutputStreamOpenFileOutput != null) {
                                    try {
                                        fileOutputStreamOpenFileOutput.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                            }
                        } catch (IOException e3) {
                            objectOutputStream = null;
                            e = e3;
                        } catch (Throwable th) {
                            th = th;
                            objectOutputStream = null;
                            fileOutputStream = fileOutputStreamOpenFileOutput;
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
                    }
                } catch (IOException e4) {
                    objectOutputStream = null;
                    e = e4;
                    fileOutputStreamOpenFileOutput = null;
                } catch (Throwable th3) {
                    th = th3;
                    objectOutputStream = null;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (objectOutputStream != null) {
                        throw th;
                    }
                    objectOutputStream.close();
                    throw th;
                }
                try {
                    objectOutputStream.close();
                } catch (IOException unused5) {
                }
                File file = new File(this.k.getFilesDir(), "android-beacon-library-scan-state");
                File file2 = new File(this.k.getFilesDir(), "android-beacon-library-scan-state-temp");
                String str = l;
                sn0.e.a(str, "Temp file is " + file2.getAbsolutePath(), new Object[0]);
                sn0.e.a(str, "Perm file is " + file.getAbsolutePath(), new Object[0]);
                if (!file.delete()) {
                    sn0.e.b(str, "Error while saving scan status to file: Cannot delete existing file.", new Object[0]);
                }
                if (!file2.renameTo(file)) {
                    sn0.e.b(str, "Error while saving scan status to file: Cannot rename temp file.", new Object[0]);
                }
                this.b.r();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public void o(long j) {
        this.j = j;
    }
}
