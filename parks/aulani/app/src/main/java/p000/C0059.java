package p000;

import com.assaabloy.mobilekeys.api.ble.OpeningType;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άρρρράρ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0059 implements InterfaceC0164, InterfaceC0183 {

    /* JADX INFO: renamed from: ШШ0428ШШШ0428, reason: contains not printable characters */
    private final List<Integer> f35904280428;

    public C0059(List<Integer> list) {
        Intrinsics.checkParameterIsNotNull(list, C0441.m1559040F040F040F("\u001c\r\u0019\u001c\u000e\u0007\bd\u0010\u0004\u0004\u0011", (char) (C0419.m1520046D046D046D() ^ 402053516), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        this.f35904280428 = list;
    }

    @Override // p000.InterfaceC0183
    public boolean autoConnect() {
        return false;
    }

    @Override // p000.InterfaceC0183
    public int getApduFragmentTimeout() {
        return 100;
    }

    @Override // p000.InterfaceC0183
    public int getApduTimeout() {
        return 500;
    }

    @Override // p000.InterfaceC0183
    public int getConnectionPriority() {
        return 0;
    }

    @Override // p000.InterfaceC0183
    public int getConnectionTimeout() {
        return 2000;
    }

    @Override // p000.InterfaceC0183
    public int getDisconnectionTimeout() {
        return C0586.f2671043F043F043F043F;
    }

    @Override // p000.InterfaceC0183
    public byte[] getEotPayload() {
        return new byte[0];
    }

    @Override // p000.InterfaceC0183
    public int physicalFlags() {
        return 0;
    }

    @Override // p000.InterfaceC0183
    public boolean shouldNegotiateMtu() {
        return true;
    }

    @Override // p000.InterfaceC0183
    public int transportFlags() {
        return 0;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Д041404140414Д04140414, reason: contains not printable characters */
    public long mo51804140414041404140414() {
        return 1000L;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Д04140414Д041404140414, reason: contains not printable characters */
    public String mo51904140414041404140414() {
        return C0441.m1557040F040F040F040F("a\f\rdLlH>\\\u0016v\u0018dde+ct(j#_:8\u000e\\w1Vm", (char) (C0420.m1522046D046D() ^ 831682982), (char) (C0418.m1516046D046D046D() ^ 1672317513), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840)));
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Д0414Д0414041404140414, reason: contains not printable characters */
    public String mo52004140414041404140414() {
        return null;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Д0414ДД041404140414, reason: contains not printable characters */
    public boolean mo5210414041404140414() {
        return true;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: ДД04140414041404140414, reason: contains not printable characters */
    public String mo52204140414041404140414() {
        return null;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: ДД0414Д041404140414, reason: contains not printable characters */
    public int mo5230414041404140414() {
        return -75;
    }

    /* JADX INFO: renamed from: ДДД0414041404140414, reason: contains not printable characters */
    public final C0148 m5240414041404140414() {
        return new C0148(UUID.randomUUID(), new C0227((byte) 1, mo526047E047E047E047E(), mo539047E(), mo528047E047E047E(), mo5230414041404140414(), false, false, false, null, null, mo532047E047E()), "", 0);
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: ДДДД041404140414, reason: contains not printable characters */
    public int mo525041404140414() {
        return 2;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Ѿ047E047E047E047EѾѾ, reason: contains not printable characters */
    public int mo526047E047E047E047E() {
        return -39;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Ѿ047E047E047EѾѾѾ, reason: contains not printable characters */
    public int mo527047E047E047E() {
        return 0;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Ѿ047E047EѾ047EѾѾ, reason: contains not printable characters */
    public int mo528047E047E047E() {
        return -65;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Ѿ047E047EѾѾѾѾ, reason: contains not printable characters */
    public int mo529047E047E() {
        return 302;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Ѿ047EѾ047E047EѾѾ, reason: contains not printable characters */
    public String mo530047E047E047E() {
        return C0441.m1559040F040F040F("YXWV^\\SYNPONMILJIHDNEDC?A@@EDM", (char) (C0419.m1520046D046D046D() ^ 402053616), (char) (C0419.m1520046D046D046D() ^ 402053592));
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Ѿ047EѾ047EѾѾѾ, reason: contains not printable characters */
    public int mo531047E047E() {
        return 0;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Ѿ047EѾѾ047EѾѾ, reason: contains not printable characters */
    public Set<OpeningType> mo532047E047E() {
        return SetsKt.setOf(OpeningType.PROXIMITY);
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: Ѿ047EѾѾѾѾѾ, reason: contains not printable characters */
    public boolean mo533047E() {
        return false;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: ѾѾ047E047E047EѾѾ, reason: contains not printable characters */
    public String mo534047E047E047E() {
        return null;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: ѾѾ047E047EѾѾѾ, reason: contains not printable characters */
    public boolean mo535047E047E() {
        return false;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: ѾѾ047EѾ047EѾѾ, reason: contains not printable characters */
    public boolean mo536047E047E() {
        return true;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: ѾѾ047EѾѾѾѾ, reason: contains not printable characters */
    public String mo537047E() {
        return C0441.m1559040F040F040F("d\fyb<\u0010+=v~xZ\u0005\u007f \u0002.Di\rC{ef(Dj;V6-xi\u0011\u001cJ", (char) (C0418.m1516046D046D046D() ^ 1672317648), (char) (C0418.m1516046D046D046D() ^ 1672317500));
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: ѾѾѾ047E047EѾѾ, reason: contains not printable characters */
    public List<Integer> mo538047E047E() {
        return this.f35904280428;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: ѾѾѾ047EѾѾѾ, reason: contains not printable characters */
    public int mo539047E() {
        return -65;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: ѾѾѾѾ047EѾѾ, reason: contains not printable characters */
    public boolean mo540047E() {
        return false;
    }

    @Override // p000.InterfaceC0164
    /* JADX INFO: renamed from: ѾѾѾѾѾ047EѾ, reason: contains not printable characters */
    public int mo541047E() {
        return 2;
    }
}
