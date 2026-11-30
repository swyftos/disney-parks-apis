package p000;

import com.assaabloy.mobilekeys.api.ble.Movement;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.ble.profile.CommunicationProfileVersion;
import java.util.Collection;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐϐϐϐκϐ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0354 extends Reader {
    public C0354(String str, String str2, C0148 c0148) {
        super(str, str2, c0148);
    }

    public C0354(String str, String str2, C0148 c0148, SignalFilter signalFilter) {
        super(str, str2, c0148, signalFilter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Movement getMovement() {
        return m1178045B045B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long lastScanTimeStamp() {
        return m1175045B045B045B().m817041A041A041A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int rawRssi() {
        return m1175045B045B045B().m816041A041A041A041A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int rssi() {
        return m1175045B045B045B().m818041A041A041A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Collection<Long> scanHistory() {
        return m1175045B045B045B().m820041A041A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Н041D041DНН041D041D, reason: contains not printable characters */
    public CommunicationProfileVersion m1301041D041D041D041D() {
        return this.f92904480448.m806041A041A().m108904190419();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: НН041DНН041D041D, reason: contains not printable characters */
    public C0278 m1302041D041D041D() {
        return new C0278(m1175045B045B045B().m818041A041A041A(), m1175045B045B045B().m816041A041A041A041A(), m1175045B045B045B().m817041A041A041A(), address(), getName(), this.f92904480448, m1178045B045B(), m1175045B045B045B().m820041A041A());
    }
}
