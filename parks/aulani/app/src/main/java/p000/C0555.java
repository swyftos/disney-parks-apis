package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχχχϖχϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0555 extends BroadcastReceiver implements InterfaceC0568 {

    /* JADX INFO: renamed from: ЖЖЖЖЖЖ0416, reason: contains not printable characters */
    private static final Logger f25980416 = LoggerFactory.getLogger((Class<?>) C0555.class);

    /* JADX INFO: renamed from: Ж0416ЖЖЖЖ0416, reason: contains not printable characters */
    private final Context f259904160416;

    /* JADX INFO: renamed from: ЖЖ0416ЖЖЖ0416, reason: contains not printable characters */
    private InterfaceC0579 f260004160416;

    public C0555(Context context) {
        this.f259904160416 = context;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f260004160416 == null || !mo215004450445()) {
            return;
        }
        this.f260004160416.mo19630445044504450445();
    }

    @Override // p000.InterfaceC0568
    /* JADX INFO: renamed from: х0445х0445х0445х, reason: contains not printable characters */
    public void mo2148044504450445(InterfaceC0579 interfaceC0579) {
        interfaceC0579.getClass().getSimpleName();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(C0441.m1559040F040F040F("?|%NKp\f|vMZu`fqW:]!$M\u0010w\u0005C0\u0005[&\u001eaL\u001d\b\bK", (char) (C0420.m1522046D046D() ^ 831683036), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        this.f259904160416.registerReceiver(this, intentFilter);
        this.f260004160416 = interfaceC0579;
    }

    @Override // p000.InterfaceC0568
    /* JADX INFO: renamed from: хх04450445х0445х, reason: contains not printable characters */
    public void mo2149044504450445() {
        this.f259904160416.unregisterReceiver(this);
        this.f260004160416 = null;
    }

    @Override // p000.InterfaceC0568
    /* JADX INFO: renamed from: ххх0445х0445х, reason: contains not printable characters */
    public boolean mo215004450445() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f259904160416.getSystemService(C0441.m1559040F040F040F("+88910B8F:FL", (char) (C0419.m1520046D046D046D() ^ 402053402), (char) (C0419.m1520046D046D046D() ^ 402053586)))).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected();
    }
}
