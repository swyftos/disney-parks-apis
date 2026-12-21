package Lb;

import android.content.Context;
import android.util.Log;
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
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.BeaconParser;

/* JADX INFO: compiled from: ScanState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class m implements Serializable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f7351l = "m";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f7352m = 300000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient f f7354b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f7357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f7358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f7359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f7360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7361i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient Context f7363k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<org.altbeacon.beacon.e, g> f7353a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<BeaconParser> f7355c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f7356d = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f7362j = 0;

    public m(Context context) {
        this.f7363k = context;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0084 A[Catch: all -> 0x001e, TRY_ENTER, TryCatch #17 {all -> 0x001e, blocks: (B:10:0x001a, B:14:0x0021, B:48:0x0084, B:49:0x0089, B:51:0x008d, B:52:0x0094, B:53:0x00d2, B:39:0x006b, B:44:0x007c, B:57:0x00d7, B:59:0x00dc, B:60:0x00df), top: B:85:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d A[Catch: all -> 0x001e, TryCatch #17 {all -> 0x001e, blocks: (B:10:0x001a, B:14:0x0021, B:48:0x0084, B:49:0x0089, B:51:0x008d, B:52:0x0094, B:53:0x00d2, B:39:0x006b, B:44:0x007c, B:57:0x00d7, B:59:0x00dc, B:60:0x00df), top: B:85:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[Catch: all -> 0x001e, SYNTHETIC, TRY_ENTER, TryCatch #17 {all -> 0x001e, blocks: (B:10:0x001a, B:14:0x0021, B:48:0x0084, B:49:0x0089, B:51:0x008d, B:52:0x0094, B:53:0x00d2, B:39:0x006b, B:44:0x007c, B:57:0x00d7, B:59:0x00dc, B:60:0x00df), top: B:85:0x0005 }] */
    public static m m(Context context) {
        ObjectInputStream objectInputStream;
        m mVar;
        Throwable e10;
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
                                    mVar.f7363k = context;
                                    if (fileInputStreamOpenFileInput != null) {
                                        try {
                                            fileInputStreamOpenFileInput.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                } catch (FileNotFoundException unused2) {
                                    fileInputStream = fileInputStreamOpenFileInput;
                                    try {
                                        Jb.d.f(f7351l, "Serialized ScanState does not exist.  This may be normal on first run.", new Object[0]);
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
                                        if (mVar.f7356d == null) {
                                            mVar.f7356d = new c();
                                        }
                                        mVar.f7354b = f.d(context);
                                        Jb.d.a(f7351l, "Scan state restore regions: monitored=" + mVar.i().i().size() + " ranged=" + mVar.j().keySet().size(), new Object[0]);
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
                                } catch (IOException | ClassCastException | ClassNotFoundException e11) {
                                    e10 = e11;
                                    if (e10 instanceof InvalidClassException) {
                                        Jb.d.a(f7351l, "Serialized ScanState has wrong class. Just ignoring saved state...", new Object[0]);
                                    } else {
                                        String str = f7351l;
                                        Jb.d.b(str, "Deserialization exception", new Object[0]);
                                        Log.e(str, "error: ", e10);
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
                                    if (mVar.f7356d == null) {
                                        mVar.f7356d = new c();
                                    }
                                    mVar.f7354b = f.d(context);
                                    Jb.d.a(f7351l, "Scan state restore regions: monitored=" + mVar.i().i().size() + " ranged=" + mVar.j().keySet().size(), new Object[0]);
                                    return mVar;
                                }
                            } catch (FileNotFoundException unused7) {
                                mVar = null;
                            } catch (IOException | ClassCastException | ClassNotFoundException e12) {
                                mVar = null;
                                e10 = e12;
                            }
                        } catch (FileNotFoundException unused8) {
                            objectInputStream = null;
                            mVar = null;
                        } catch (IOException | ClassCastException | ClassNotFoundException e13) {
                            mVar = null;
                            e10 = e13;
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
                } catch (IOException | ClassCastException | ClassNotFoundException e14) {
                    objectInputStream = null;
                    mVar = null;
                    e10 = e14;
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
                if (mVar.f7356d == null) {
                    mVar.f7356d = new c();
                }
                mVar.f7354b = f.d(context);
                Jb.d.a(f7351l, "Scan state restore regions: monitored=" + mVar.i().i().size() + " ranged=" + mVar.j().keySet().size(), new Object[0]);
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return mVar;
    }

    public void a(BeaconManager beaconManager) {
        this.f7355c = new HashSet(beaconManager.v());
        this.f7359g = beaconManager.B();
        this.f7357e = beaconManager.A();
        this.f7360h = beaconManager.u();
        this.f7358f = beaconManager.s();
        this.f7361i = beaconManager.t();
        ArrayList arrayList = new ArrayList(this.f7354b.i());
        ArrayList<org.altbeacon.beacon.e> arrayList2 = new ArrayList(this.f7353a.keySet());
        ArrayList arrayList3 = new ArrayList(beaconManager.G());
        ArrayList<org.altbeacon.beacon.e> arrayList4 = new ArrayList(beaconManager.J());
        String str = f7351l;
        Jb.d.a(str, "ranged regions: old=" + arrayList2.size() + " new=" + arrayList4.size(), new Object[0]);
        Jb.d.a(str, "monitored regions: old=" + arrayList.size() + " new=" + arrayList3.size(), new Object[0]);
        for (org.altbeacon.beacon.e eVar : arrayList4) {
            if (!arrayList2.contains(eVar)) {
                Jb.d.a(f7351l, "Starting ranging region: " + eVar, new Object[0]);
                this.f7353a.put(eVar, new g(new a(this.f7363k.getPackageName())));
            }
        }
        for (org.altbeacon.beacon.e eVar2 : arrayList2) {
            if (!arrayList4.contains(eVar2)) {
                Jb.d.a(f7351l, "Stopping ranging region: " + eVar2, new Object[0]);
                this.f7353a.remove(eVar2);
            }
        }
        Jb.d.a(f7351l, "Updated state with " + arrayList4.size() + " ranging regions and " + arrayList3.size() + " monitoring regions.", new Object[0]);
        n();
    }

    public Long b() {
        return Long.valueOf(this.f7358f);
    }

    public Boolean c() {
        return Boolean.valueOf(this.f7361i);
    }

    public Long d() {
        return Long.valueOf(this.f7360h);
    }

    public Set<BeaconParser> e() {
        return this.f7355c;
    }

    public c f() {
        return this.f7356d;
    }

    public Long g() {
        return Long.valueOf(this.f7357e);
    }

    public Long h() {
        return Long.valueOf(this.f7359g);
    }

    public f i() {
        return this.f7354b;
    }

    public Map<org.altbeacon.beacon.e, g> j() {
        return this.f7353a;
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
        long j10 = jLongValue + jLongValue2;
        int i10 = f7352m;
        return j10 > ((long) i10) ? (int) j10 : i10;
    }

    public int l() {
        Jb.d.a(f7351l, "ScanState says background mode for ScanJob is " + c(), new Object[0]);
        long jLongValue = c().booleanValue() ? d().longValue() : h().longValue();
        if (!c().booleanValue()) {
            int i10 = f7352m;
            if (jLongValue < i10) {
                return i10;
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
        IOException e10;
        FileOutputStream fileOutputStreamOpenFileOutput;
        synchronized (m.class) {
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    try {
                        fileOutputStreamOpenFileOutput = this.f7363k.openFileOutput("android-beacon-library-scan-state-temp", 0);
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
                            } catch (IOException e11) {
                                e10 = e11;
                                Jb.d.b(f7351l, "Error while saving scan status to file: ", e10.getMessage());
                                if (fileOutputStreamOpenFileOutput != null) {
                                    try {
                                        fileOutputStreamOpenFileOutput.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                            }
                        } catch (IOException e12) {
                            objectOutputStream = null;
                            e10 = e12;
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
                } catch (IOException e13) {
                    objectOutputStream = null;
                    e10 = e13;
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
                File file = new File(this.f7363k.getFilesDir(), "android-beacon-library-scan-state");
                File file2 = new File(this.f7363k.getFilesDir(), "android-beacon-library-scan-state-temp");
                String str = f7351l;
                Jb.d.a(str, "Temp file is " + file2.getAbsolutePath(), new Object[0]);
                Jb.d.a(str, "Perm file is " + file.getAbsolutePath(), new Object[0]);
                if (!file.delete()) {
                    Jb.d.b(str, "Error while saving scan status to file: Cannot delete existing file.", new Object[0]);
                }
                if (!file2.renameTo(file)) {
                    Jb.d.b(str, "Error while saving scan status to file: Cannot rename temp file.", new Object[0]);
                }
                this.f7354b.p();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public void o(long j10) {
        this.f7362j = j10;
    }
}
