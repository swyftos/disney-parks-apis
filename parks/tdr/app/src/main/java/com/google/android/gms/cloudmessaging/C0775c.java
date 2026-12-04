package com.google.android.gms.cloudmessaging;

import X4.AbstractC0766j;
import X4.C0767k;
import X4.C0769m;
import X4.InterfaceC0759c;
import X4.InterfaceC0761e;
import X4.InterfaceC0765i;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.cloudmessaging.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0775c {
    private static int h;
    private static PendingIntent i;
    private static final Executor j = new Executor() { // from class: com.google.android.gms.cloudmessaging.F
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };
    private static final Pattern k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    private final Context b;
    private final D c;
    private final ScheduledExecutorService d;
    private Messenger f;
    private l g;
    private final S.k a = new S.k();
    private final Messenger e = new Messenger(new i(this, Looper.getMainLooper()));

    public C0775c(Context context) {
        this.b = context;
        this.c = new D(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ AbstractC0766j e(Bundle bundle) throws Exception {
        return m(bundle) ? C0769m.f(null) : C0769m.f(bundle);
    }

    static /* bridge */ /* synthetic */ void g(C0775c c0775c, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new k());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof l) {
                        c0775c.g = (l) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        c0775c.f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (Log.isLoggable("Rpc", 3)) {
                        Log.d("Rpc", "Unexpected response action: ".concat(String.valueOf(action)));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", "Unexpected response string: ".concat(stringExtra));
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        c0775c.l(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    Log.w("Rpc", "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras())));
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Received InstanceID error ".concat(stringExtra2));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (c0775c.a) {
                        for (int i2 = 0; i2 < c0775c.a.size(); i2++) {
                            try {
                                c0775c.l((String) c0775c.a.f(i2), intent2.getExtras());
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split("\\|");
                if (strArrSplit.length <= 2 || !Objects.equals(strArrSplit[1], "ID")) {
                    Log.w("Rpc", "Unexpected structured response ".concat(stringExtra2));
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
                c0775c.l(str, intent2.putExtra("error", strSubstring).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    private final AbstractC0766j i(Bundle bundle) {
        final String strJ = j();
        final C0767k c0767k = new C0767k();
        synchronized (this.a) {
            this.a.put(strJ, c0767k);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        k(this.b, intent);
        intent.putExtra("kid", "|ID|" + strJ + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.e);
        if (this.f != null || this.g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.g.b(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                if (this.c.b() == 2) {
                    this.b.sendBroadcast(intent);
                } else {
                    this.b.startService(intent);
                }
            }
        } else if (this.c.b() == 2) {
            this.b.sendBroadcast(intent);
        } else {
            this.b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.d.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.g
            @Override // java.lang.Runnable
            public final void run() {
                if (c0767k.d(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        c0767k.a().c(j, new InterfaceC0761e() { // from class: com.google.android.gms.cloudmessaging.h
            @Override // X4.InterfaceC0761e
            public final void a(AbstractC0766j abstractC0766j) {
                this.a.h(strJ, scheduledFutureSchedule, abstractC0766j);
            }
        });
        return c0767k.a();
    }

    private static synchronized String j() {
        int i2;
        i2 = h;
        h = i2 + 1;
        return Integer.toString(i2);
    }

    private static synchronized void k(Context context, Intent intent) {
        try {
            if (i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                i = PendingIntent.getBroadcast(context, 0, intent2, I4.a.a);
            }
            intent.putExtra("app", i);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void l(String str, Bundle bundle) {
        synchronized (this.a) {
            try {
                C0767k c0767k = (C0767k) this.a.remove(str);
                if (c0767k != null) {
                    c0767k.c(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean m(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    public AbstractC0766j<C0773a> a() {
        return this.c.a() >= 241100000 ? C.b(this.b).d(5, Bundle.EMPTY).k(j, new InterfaceC0759c() { // from class: com.google.android.gms.cloudmessaging.f
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j) {
                Intent intent = (Intent) ((Bundle) abstractC0766j.n()).getParcelable("notification_data");
                if (intent != null) {
                    return new C0773a(intent);
                }
                return null;
            }
        }) : C0769m.e(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public AbstractC0766j<Void> b(C0773a c0773a) {
        if (this.c.a() < 233700000) {
            return C0769m.e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", c0773a.X());
        Integer numY = c0773a.Y();
        if (numY != null) {
            bundle.putInt("google.product_id", numY.intValue());
        }
        return C.b(this.b).c(3, bundle);
    }

    public AbstractC0766j<Bundle> c(final Bundle bundle) {
        if (this.c.a() < 12000000) {
            return this.c.b() != 0 ? i(bundle).l(j, new InterfaceC0759c() { // from class: com.google.android.gms.cloudmessaging.G
                @Override // X4.InterfaceC0759c
                public final Object a(AbstractC0766j abstractC0766j) {
                    return this.a.f(bundle, abstractC0766j);
                }
            }) : C0769m.e(new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        return C.b(this.b).d(1, bundle).k(j, new InterfaceC0759c() { // from class: com.google.android.gms.cloudmessaging.e
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j) throws IOException {
                if (abstractC0766j.r()) {
                    return (Bundle) abstractC0766j.n();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(abstractC0766j.m())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", abstractC0766j.m());
            }
        });
    }

    public AbstractC0766j<Void> d(boolean z) {
        if (this.c.a() < 241100000) {
            return C0769m.e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z);
        return C.b(this.b).c(4, bundle);
    }

    final /* synthetic */ AbstractC0766j f(Bundle bundle, AbstractC0766j abstractC0766j) throws Exception {
        return (abstractC0766j.r() && m((Bundle) abstractC0766j.n())) ? i(bundle).t(j, new InterfaceC0765i() { // from class: com.google.android.gms.cloudmessaging.E
            @Override // X4.InterfaceC0765i
            public final AbstractC0766j a(Object obj) {
                return C0775c.e((Bundle) obj);
            }
        }) : abstractC0766j;
    }

    final /* synthetic */ void h(String str, ScheduledFuture scheduledFuture, AbstractC0766j abstractC0766j) {
        synchronized (this.a) {
            this.a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
