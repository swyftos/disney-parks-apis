package p049j2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p019d2.l;

/* JADX INFO: compiled from: BroadcastReceiverConstraintTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class c<T> extends d<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f17872h = l.f("BrdcstRcvrCnstrntTrckr");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f17873g;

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

    public c(Context context, p068n2.a aVar) {
        super(context, aVar);
        this.f17873g = new a();
    }

    @Override // p049j2.d
    public void e() {
        l.c().a(f17872h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f17877b.registerReceiver(this.f17873g, g());
    }

    @Override // p049j2.d
    public void f() {
        l.c().a(f17872h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f17877b.unregisterReceiver(this.f17873g);
    }

    public abstract IntentFilter g();

    public abstract void h(Context context, Intent intent);
}
