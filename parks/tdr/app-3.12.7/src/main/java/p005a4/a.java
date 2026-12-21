package p005a4;

import Ia.b;
import U3.C1869d;
import Ua.s;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: CircularEventTrackingQueue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\nJ\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\nR\"\u0010\u001f\u001a\u00020\u00198\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0014\u0010/\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010.R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f008F¢\u0006\u0006\u001a\u0004\b!\u00101¨\u00063"}, d2 = {"La4/a;", "", "Landroid/content/Context;", "context", "", "loggingFilePrefix", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Lza/G;", "i", "()V", "", "current", "g", "(I)I", "La4/k;", "event", "a", "(La4/k;)V", "h", "()La4/k;", "j", "()I", "e", "f", "LX3/a;", "LX3/a;", "c", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Ljava/util/Queue;", "b", "Ljava/util/Queue;", "getEvents$OneID_release", "()Ljava/util/Queue;", "events", "Landroid/content/Context;", "appContext", "Landroid/content/SharedPreferences;", "d", "Landroid/content/SharedPreferences;", "filePointerStorage", "Ljava/lang/String;", "", "()Z", "isQueueFull", "", "()Ljava/util/List;", "allStoredRequests", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f14617g = a.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Queue<k> events;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context appContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final SharedPreferences filePointerStorage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String loggingFilePrefix;

    public a(Context context, String loggingFilePrefix) {
        C4448t.f(context, "context");
        C4448t.f(loggingFilePrefix, "loggingFilePrefix");
        Context applicationContext = context.getApplicationContext();
        C4448t.e(applicationContext, "context.applicationContext");
        this.appContext = applicationContext;
        if (!s.y(loggingFilePrefix, "_", false, 2, null)) {
            loggingFilePrefix = loggingFilePrefix + "_";
        }
        this.loggingFilePrefix = loggingFilePrefix;
        C1869d.a().n(this);
        LinkedList linkedList = new LinkedList();
        this.events = linkedList;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("filePointerStorage", 0);
        C4448t.e(sharedPreferences, "appContext.getSharedPref…ME, Context.MODE_PRIVATE)");
        this.filePointerStorage = sharedPreferences;
        linkedList.addAll(b());
        if (linkedList.isEmpty()) {
            sharedPreferences.edit().putInt("oldestFile", 0).putInt("currentFile", 0).apply();
        }
    }

    private final boolean d() {
        return this.events.size() == 256;
    }

    private final int g(int current) {
        return (current + 1) % 256;
    }

    private final void i() {
        this.events.remove();
        int i10 = this.filePointerStorage.getInt("oldestFile", 0);
        this.appContext.deleteFile(this.loggingFilePrefix + i10);
        SharedPreferences.Editor editorEdit = this.filePointerStorage.edit();
        editorEdit.putInt("oldestFile", g(i10));
        editorEdit.apply();
    }

    public final void a(k event) {
        C4448t.f(event, "event");
        if (d()) {
            i();
        }
        int i10 = this.filePointerStorage.getInt("currentFile", 0);
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(this.appContext.openFileOutput(this.loggingFilePrefix + i10, 0));
            try {
                objectOutputStream.writeObject(event);
                G g10 = G.f62060a;
                b.a(objectOutputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.a(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            X3.a aVarC = c();
            String TAG = f14617g;
            C4448t.e(TAG, "TAG");
            aVarC.c(TAG, "Error writing event file", e10);
        }
        SharedPreferences.Editor editorEdit = this.filePointerStorage.edit();
        editorEdit.putInt("currentFile", g(i10));
        editorEdit.apply();
        this.events.add(event);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070 A[SYNTHETIC] */
    public final List<k> b() {
        k kVar;
        int i10 = this.filePointerStorage.getInt("oldestFile", 0);
        int i11 = this.filePointerStorage.getInt("currentFile", 0);
        ArrayList arrayList = new ArrayList(Math.abs(i11 - i10));
        int iG = i10;
        while (iG != i11) {
            k kVar2 = null;
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(this.appContext.openFileInput(this.loggingFilePrefix + iG));
                try {
                    kVar = (k) objectInputStream.readObject();
                    try {
                        G g10 = G.f62060a;
                        try {
                            b.a(objectInputStream, null);
                        } catch (Exception unused) {
                            kVar2 = kVar;
                            X3.a aVarC = c();
                            String TAG = f14617g;
                            C4448t.e(TAG, "TAG");
                            X3.a.C0149a.d(aVarC, TAG, "Error reading event object", null, 4, null);
                            kVar = kVar2;
                            if (kVar != null) {
                                arrayList.add(kVar);
                            }
                            iG = g(iG);
                        }
                        if (kVar != null) {
                            arrayList.add(kVar);
                        }
                        iG = g(iG);
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            b.a(objectInputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    kVar = null;
                }
            } catch (Exception unused2) {
            }
        }
        return arrayList;
    }

    public final X3.a c() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final void e() {
        i();
    }

    public final void f() {
        i();
    }

    public final k h() {
        return this.events.peek();
    }

    public final int j() {
        return this.events.size();
    }
}
