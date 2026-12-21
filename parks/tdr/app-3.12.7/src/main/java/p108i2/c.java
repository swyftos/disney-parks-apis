package p108i2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p030c2.l;

/* JADX INFO: compiled from: BroadcastReceiverConstraintTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class c<T> extends d<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f34370h = l.f("BrdcstRcvrCnstrntTrckr");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f34371g;

    /* JADX INFO: compiled from: BroadcastReceiverConstraintTracker.java */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                c.this.h(context, intent);
            }
        }
    }

    public c(Context context, p161m2.a aVar) {
        super(context, aVar);
        this.f34371g = new a();
    }

    @Override // p108i2.d
    public void e() {
        l.c().a(f34370h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f34375b.registerReceiver(this.f34371g, g());
    }

    @Override // p108i2.d
    public void f() {
        l.c().a(f34370h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f34375b.unregisterReceiver(this.f34371g);
    }

    public abstract IntentFilter g();

    public abstract void h(Context context, Intent intent);
}
