package w5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Deprecated
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f22743f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static a f22744g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<BroadcastReceiver, ArrayList<c>> f22746b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, ArrayList<c>> f22747c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<b> f22748d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f22749e;

    /* JADX INFO: renamed from: w5.a$a, reason: collision with other inner class name */
    class HandlerC0297a extends Handler {
        HandlerC0297a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                a.this.a();
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f22751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<c> f22752b;

        b(Intent intent, ArrayList<c> arrayList) {
            this.f22751a = intent;
            this.f22752b = arrayList;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final IntentFilter f22753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final BroadcastReceiver f22754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f22755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f22756d;

        c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f22753a = intentFilter;
            this.f22754b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f22754b);
            sb.append(" filter=");
            sb.append(this.f22753a);
            if (this.f22756d) {
                sb.append(" DEAD");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    private a(Context context) {
        this.f22745a = context;
        this.f22749e = new HandlerC0297a(context.getMainLooper());
    }

    public static a b(Context context) {
        a aVar;
        synchronized (f22743f) {
            try {
                if (f22744g == null) {
                    f22744g = new a(context.getApplicationContext());
                }
                aVar = f22744g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    void a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f22746b) {
                try {
                    size = this.f22748d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f22748d.toArray(bVarArr);
                    this.f22748d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i6 = 0; i6 < size; i6++) {
                b bVar = bVarArr[i6];
                int size2 = bVar.f22752b.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    c cVar = bVar.f22752b.get(i7);
                    if (!cVar.f22756d) {
                        cVar.f22754b.onReceive(this.f22745a, bVar.f22751a);
                    }
                }
            }
        }
    }

    public void c(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f22746b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList<c> arrayList = this.f22746b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f22746b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i6 = 0; i6 < intentFilter.countActions(); i6++) {
                    String action = intentFilter.getAction(i6);
                    ArrayList<c> arrayList2 = this.f22747c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f22747c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean d(Intent intent) {
        int iMatch;
        synchronized (this.f22746b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f22745a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z6 = (intent.getFlags() & 8) != 0;
                if (z6) {
                    intent.toString();
                }
                ArrayList<c> arrayList = this.f22747c.get(intent.getAction());
                if (arrayList != null) {
                    if (z6) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        c cVar = arrayList.get(i6);
                        if (z6) {
                            Objects.toString(cVar.f22753a);
                        }
                        if (!cVar.f22755c && (iMatch = cVar.f22753a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z6) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(cVar);
                            cVar.f22755c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                            ((c) arrayList2.get(i7)).f22755c = false;
                        }
                        this.f22748d.add(new b(intent, arrayList2));
                        if (!this.f22749e.hasMessages(1)) {
                            this.f22749e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f22746b) {
            try {
                ArrayList<c> arrayListRemove = this.f22746b.remove(broadcastReceiver);
                if (arrayListRemove == null) {
                    return;
                }
                for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                    c cVar = arrayListRemove.get(size);
                    cVar.f22756d = true;
                    for (int i6 = 0; i6 < cVar.f22753a.countActions(); i6++) {
                        String action = cVar.f22753a.getAction(i6);
                        ArrayList<c> arrayList = this.f22747c.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = arrayList.get(size2);
                                if (cVar2.f22754b == broadcastReceiver) {
                                    cVar2.f22756d = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.f22747c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
