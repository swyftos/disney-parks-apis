package p000;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδαααδδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0205<T extends Service> {

    /* JADX INFO: renamed from: ѶѶ0476Ѷ04760476Ѷ, reason: contains not printable characters */
    private static final int f729047604760476 = 60000;

    /* JADX INFO: renamed from: Ѷ04760476Ѷ04760476Ѷ, reason: contains not printable characters */
    private int f7300476047604760476;

    public C0205() {
        this.f7300476047604760476 = 99;
    }

    public C0205(int i) {
        this.f7300476047604760476 = i;
    }

    /* JADX INFO: renamed from: ї04570457ї0457її, reason: contains not printable characters */
    private void m1014045704570457(T t, Notification notification) throws Throwable {
        Intent intent = new Intent(t.getApplicationContext(), t.getClass());
        intent.setPackage(t.getPackageName());
        intent.setFlags(268435456);
        if (notification != null) {
            intent.putExtra(C0441.m1559040F040F040F("u[N oElpF\u0003pm?,\u001f~?i\"\u001d`\r", (char) (C0421.m1523046D046D046D046D() ^ (-2116079862)), (char) (C0420.m1522046D046D() ^ 831682821)), notification);
        }
        int i = this.f7300476047604760476;
        try {
            ((AlarmManager) t.getSystemService(C0441.m1557040F040F040F040F("\u0014\u001e\u0012\"\u001c", (char) (C0420.m1522046D046D() ^ 831682836), (char) (C0421.m1523046D046D046D046D() ^ (-2116079844)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))))).set(2, ((Long) Class.forName(C0441.m1557040F040F040F040F("\u007f\u001a\u001d&&\u001bNIk.F\u0001\u0016\u001e`OS\u0006]IW[", (char) (C0421.m1523046D046D046D046D() ^ (-2116079688)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079617)), (char) (C0418.m1516046D046D046D() ^ 1672317495))).getMethod(C0441.m1559040F040F040F("O$h]Ri\u0013*tbqQ2.(", (char) (C0418.m1516046D046D046D() ^ 1672317630), (char) (C0420.m1522046D046D() ^ 831682824)), new Class[0]).invoke(null, new Object[0])).longValue() + 60000, notification != null ? PendingIntent.getForegroundService(t, i, intent, 1107296256) : PendingIntent.getService(t, i, intent, 1107296256));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: ї0457її0457її, reason: contains not printable characters */
    public void m101504570457(T t, Notification notification) throws Throwable {
        m1014045704570457(t, notification);
    }

    /* JADX INFO: renamed from: її0457ї0457її, reason: contains not printable characters */
    public void m101604570457(T t, Notification notification) throws Throwable {
        m1014045704570457(t, notification);
    }
}
