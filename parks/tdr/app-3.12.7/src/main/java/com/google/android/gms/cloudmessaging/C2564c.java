package com.google.android.gms.cloudmessaging;

import W4.AbstractC2002j;
import W4.C2003k;
import W4.C2005m;
import W4.InterfaceC1995c;
import W4.InterfaceC1997e;
import W4.InterfaceC2001i;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2564c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f26291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static PendingIntent f26292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Executor f26293j = new Executor() { // from class: com.google.android.gms.cloudmessaging.F
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f26294k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f26296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D f26297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f26298d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Messenger f26300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l f26301g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S.k f26295a = new S.k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Messenger f26299e = new Messenger(new i(this, Looper.getMainLooper()));

    public C2564c(Context context) {
        this.f26296b = context;
        this.f26297c = new D(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f26298d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ AbstractC2002j e(Bundle bundle) throws Exception {
        return m(bundle) ? C2005m.f(null) : C2005m.f(bundle);
    }

    static /* bridge */ /* synthetic */ void g(C2564c c2564c, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new k());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof l) {
                        c2564c.f26301g = (l) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        c2564c.f26300f = (Messenger) parcelableExtra;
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
                    Matcher matcher = f26294k.matcher(stringExtra);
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
                        c2564c.l(strGroup, extras);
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
                    synchronized (c2564c.f26295a) {
                        for (int i10 = 0; i10 < c2564c.f26295a.getSize(); i10++) {
                            try {
                                c2564c.l((String) c2564c.f26295a.f(i10), intent2.getExtras());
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
                c2564c.l(str, intent2.putExtra("error", strSubstring).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    private final AbstractC2002j i(Bundle bundle) {
        final String strJ = j();
        final C2003k c2003k = new C2003k();
        synchronized (this.f26295a) {
            this.f26295a.put(strJ, c2003k);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f26297c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        k(this.f26296b, intent);
        intent.putExtra("kid", "|ID|" + strJ + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f26299e);
        if (this.f26300f != null || this.f26301g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f26300f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f26301g.b(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                if (this.f26297c.b() == 2) {
                    this.f26296b.sendBroadcast(intent);
                } else {
                    this.f26296b.startService(intent);
                }
            }
        } else if (this.f26297c.b() == 2) {
            this.f26296b.sendBroadcast(intent);
        } else {
            this.f26296b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f26298d.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.g
            @Override // java.lang.Runnable
            public final void run() {
                if (c2003k.d(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        c2003k.a().c(f26293j, new InterfaceC1997e() { // from class: com.google.android.gms.cloudmessaging.h
            @Override // W4.InterfaceC1997e
            public final void a(AbstractC2002j abstractC2002j) {
                this.f26305a.h(strJ, scheduledFutureSchedule, abstractC2002j);
            }
        });
        return c2003k.a();
    }

    private static synchronized String j() {
        int i10;
        i10 = f26291h;
        f26291h = i10 + 1;
        return Integer.toString(i10);
    }

    private static synchronized void k(Context context, Intent intent) {
        try {
            if (f26292i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                f26292i = PendingIntent.getBroadcast(context, 0, intent2, H4.a.f2493a);
            }
            intent.putExtra("app", f26292i);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void l(String str, Bundle bundle) {
        synchronized (this.f26295a) {
            try {
                C2003k c2003k = (C2003k) this.f26295a.remove(str);
                if (c2003k != null) {
                    c2003k.c(bundle);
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

    public AbstractC2002j<C2562a> a() {
        return this.f26297c.a() >= 241100000 ? C.b(this.f26296b).d(5, Bundle.EMPTY).k(f26293j, new InterfaceC1995c() { // from class: com.google.android.gms.cloudmessaging.f
            @Override // W4.InterfaceC1995c
            public final Object a(AbstractC2002j abstractC2002j) {
                Intent intent = (Intent) ((Bundle) abstractC2002j.n()).getParcelable("notification_data");
                if (intent != null) {
                    return new C2562a(intent);
                }
                return null;
            }
        }) : C2005m.e(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public AbstractC2002j<Void> b(C2562a c2562a) {
        if (this.f26297c.a() < 233700000) {
            return C2005m.e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", c2562a.X());
        Integer numY = c2562a.Y();
        if (numY != null) {
            bundle.putInt("google.product_id", numY.intValue());
        }
        return C.b(this.f26296b).c(3, bundle);
    }

    public AbstractC2002j<Bundle> c(final Bundle bundle) {
        if (this.f26297c.a() < 12000000) {
            return this.f26297c.b() != 0 ? i(bundle).l(f26293j, new InterfaceC1995c() { // from class: com.google.android.gms.cloudmessaging.G
                @Override // W4.InterfaceC1995c
                public final Object a(AbstractC2002j abstractC2002j) {
                    return this.f26285a.f(bundle, abstractC2002j);
                }
            }) : C2005m.e(new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        return C.b(this.f26296b).d(1, bundle).k(f26293j, new InterfaceC1995c() { // from class: com.google.android.gms.cloudmessaging.e
            @Override // W4.InterfaceC1995c
            public final Object a(AbstractC2002j abstractC2002j) throws IOException {
                if (abstractC2002j.r()) {
                    return (Bundle) abstractC2002j.n();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(abstractC2002j.m())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", abstractC2002j.m());
            }
        });
    }

    public AbstractC2002j<Void> d(boolean z10) {
        if (this.f26297c.a() < 241100000) {
            return C2005m.e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z10);
        return C.b(this.f26296b).c(4, bundle);
    }

    final /* synthetic */ AbstractC2002j f(Bundle bundle, AbstractC2002j abstractC2002j) throws Exception {
        return (abstractC2002j.r() && m((Bundle) abstractC2002j.n())) ? i(bundle).t(f26293j, new InterfaceC2001i() { // from class: com.google.android.gms.cloudmessaging.E
            @Override // W4.InterfaceC2001i
            public final AbstractC2002j a(Object obj) {
                return C2564c.e((Bundle) obj);
            }
        }) : abstractC2002j;
    }

    final /* synthetic */ void h(String str, ScheduledFuture scheduledFuture, AbstractC2002j abstractC2002j) {
        synchronized (this.f26295a) {
            this.f26295a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
