package p000;

import com.assaabloy.mobilekeys.api.ble.Device;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααδααδα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0190 implements InterfaceC0173, C0186.InterfaceC0187<EnumC0200> {

    /* JADX INFO: renamed from: с0441с04410441сс, reason: contains not printable characters */
    private static final Logger f678044104410441 = LoggerFactory.getLogger((Class<?>) AbstractC0190.class);

    /* JADX INFO: renamed from: с0441044104410441сс, reason: contains not printable characters */
    private final InterfaceC0599 f6790441044104410441;

    /* JADX INFO: renamed from: с044104410441с0441с, reason: contains not printable characters */
    private Device f6800441044104410441;

    /* JADX INFO: renamed from: с04410441сс0441с, reason: contains not printable characters */
    private final C0222 f681044104410441;

    /* JADX INFO: renamed from: с0441с0441с0441с, reason: contains not printable characters */
    private final C0186 f682044104410441;

    /* JADX INFO: renamed from: с0441ссс0441с, reason: contains not printable characters */
    private final InterfaceC0206 f68304410441;

    /* JADX INFO: renamed from: сс044104410441сс, reason: contains not printable characters */
    private final InterfaceC0225 f684044104410441;

    /* JADX INFO: renamed from: сс04410441с0441с, reason: contains not printable characters */
    private InterfaceC0199 f685044104410441;

    /* JADX INFO: renamed from: сс0441сс0441с, reason: contains not printable characters */
    private final C0197 f68604410441;

    /* JADX INFO: renamed from: ссс0441с0441с, reason: contains not printable characters */
    private final C0194 f68704410441;

    /* JADX INFO: renamed from: сссс04410441с, reason: contains not printable characters */
    private boolean f68804410441 = false;

    /* JADX INFO: renamed from: ссссс0441с, reason: contains not printable characters */
    private final InterfaceC0183 f6890441;

    public AbstractC0190(InterfaceC0206 interfaceC0206, C0197 c0197, InterfaceC0225 interfaceC0225, InterfaceC0599 interfaceC0599, InterfaceC0183 interfaceC0183, C0222 c0222, C0194 c0194, C0186 c0186) {
        this.f68304410441 = interfaceC0206;
        this.f68604410441 = c0197;
        this.f684044104410441 = interfaceC0225;
        this.f6790441044104410441 = interfaceC0599;
        this.f6890441 = interfaceC0183;
        this.f681044104410441 = c0222;
        this.f68704410441 = c0194;
        this.f682044104410441 = c0186;
    }

    /* JADX INFO: renamed from: ѓѓ0453ѓѓѓѓ, reason: contains not printable characters */
    private void m9690453() {
        byte[] bArrM1059045304530453 = this.f681044104410441.m1059045304530453();
        byte[] bArrMo10060426042604260426 = this.f685044104410441.mo10060426042604260426(bArrM1059045304530453);
        if (this.f685044104410441.mo10070426042604260426()) {
            mo8860426042604260426(bArrM1059045304530453, bArrMo10060426042604260426);
        } else {
            this.f68704410441.m98404530453045304530453(bArrMo10060426042604260426, m9740453());
        }
    }

    @Override // p000.InterfaceC0173
    /* JADX INFO: renamed from: Ц0426042604260426Ц0426 */
    public boolean mo90904260426042604260426() {
        return !this.f68704410441.m989045304530453();
    }

    /* JADX INFO: renamed from: Ц04260426Ц042604260426 */
    public abstract void mo88304260426042604260426();

    @Override // p000.InterfaceC0173
    /* JADX INFO: renamed from: Ц04260426Ц0426Ц0426 */
    public boolean mo9100426042604260426() {
        InterfaceC0199 interfaceC0199 = this.f685044104410441;
        return interfaceC0199 != null && interfaceC0199.mo100404260426042604260426();
    }

    /* JADX INFO: renamed from: Ц0426Ц0426042604260426 */
    public abstract void mo88404260426042604260426();

    @Override // p000.InterfaceC0173
    /* JADX INFO: renamed from: Ц0426Ц04260426Ц0426 */
    public boolean mo9110426042604260426(Device device) {
        if (f678044104410441.isTraceEnabled()) {
            device.address();
        }
        if (mo9100426042604260426()) {
            Device device2 = this.f6800441044104410441;
            return device2 != null && device2.address().equals(device.address()) && this.f68704410441.m990045304530453();
        }
        this.f6800441044104410441 = device;
        this.f68804410441 = this.f6890441.shouldNegotiateMtu();
        this.f682044104410441.m95604530453045304530453(this.f6790441044104410441, this, this.f6890441.getConnectionTimeout(), this.f6890441.getDisconnectionTimeout(), this.f6890441.getApduTimeout(), this.f6890441.getApduFragmentTimeout());
        this.f685044104410441 = this.f684044104410441.mo10640426042604260426();
        this.f682044104410441.m95704530453045304530453();
        if (mo88704260426()) {
            this.f68704410441.m98404530453045304530453(this.f685044104410441.mo1009042604260426(), this.f68604410441);
        }
        return true;
    }

    @Override // p000.InterfaceC0173
    /* JADX INFO: renamed from: Ц0426ЦЦ0426Ц0426 */
    public void mo912042604260426() {
        this.f682044104410441.m9580453045304530453();
    }

    /* JADX INFO: renamed from: ЦЦ04260426042604260426 */
    public abstract void mo88504260426042604260426(C0214 c0214);

    @Override // p000.InterfaceC0173
    /* JADX INFO: renamed from: ЦЦ042604260426Ц0426 */
    public void mo9130426042604260426(byte[] bArr) {
        if (!this.f685044104410441.mo100404260426042604260426()) {
            if (this.f685044104410441.mo10070426042604260426()) {
                if (f678044104410441.isTraceEnabled()) {
                    HexUtils.toHex(bArr);
                    return;
                }
                return;
            }
            this.f685044104410441.mo1009042604260426();
        }
        if (f678044104410441.isTraceEnabled()) {
            HexUtils.toHex(bArr);
        }
        this.f68304410441.mo700454045404540454(bArr);
        this.f682044104410441.m95504530453045304530453();
        C0214 c0214M998045304530453 = this.f68604410441.m998045304530453(bArr);
        if (c0214M998045304530453.m10390453045304530453()) {
            this.f682044104410441.m964045304530453();
            new C0210(c0214M998045304530453.m1040045304530453()).m103104530453(this.f6890441.getEotPayload());
            mo88404260426042604260426();
            this.f6800441044104410441 = null;
            this.f68304410441.mo710454(c0214M998045304530453.m1040045304530453());
            return;
        }
        this.f681044104410441.m1058045304530453(c0214M998045304530453);
        if (!this.f681044104410441.m106204530453()) {
            this.f682044104410441.m9540419();
        } else {
            this.f682044104410441.m964045304530453();
            m9690453();
        }
    }

    @Override // p000.InterfaceC0173
    /* JADX INFO: renamed from: ЦЦ0426Ц0426Ц0426 */
    public byte[] mo914042604260426() {
        if (!mo90904260426042604260426()) {
            return null;
        }
        boolean zM990045304530453 = this.f68704410441.m990045304530453();
        C0214 c0214M9860453045304530453 = this.f68704410441.m9860453045304530453();
        mo88504260426042604260426(c0214M9860453045304530453);
        if (zM990045304530453) {
            this.f682044104410441.m9630453045304530453();
        }
        byte[] bArrM10430453 = c0214M9860453045304530453.m10430453();
        this.f68304410441.mo730454(bArrM10430453);
        return bArrM10430453;
    }

    /* JADX INFO: renamed from: ЦЦЦ0426042604260426 */
    public abstract void mo8860426042604260426(byte[] bArr, byte[] bArr2);

    @Override // p000.InterfaceC0173
    /* JADX INFO: renamed from: ЦЦЦ04260426Ц0426 */
    public void mo915042604260426(int i) {
        if (this.f68804410441) {
            this.f68604410441.m9960453045304530453(i);
        }
    }

    @Override // p000.InterfaceC0173
    /* JADX INFO: renamed from: ЦЦЦЦ0426Ц0426 */
    public void mo91604260426() {
        this.f682044104410441.m9590453045304530453();
        this.f685044104410441.close();
        this.f681044104410441.m1060045304530453();
        this.f68704410441.m99104530453();
        this.f6800441044104410441 = null;
        this.f682044104410441.m9610453045304530453();
    }

    /* JADX INFO: renamed from: ѓ045304530453ѓѓѓ, reason: contains not printable characters */
    public InterfaceC0199 m970045304530453() {
        return this.f685044104410441;
    }

    @Override // p000.C0186.InterfaceC0187
    /* JADX INFO: renamed from: ѓ04530453ѓѓѓѓ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9650453(EnumC0200 enumC0200, long j) {
        String str = enumC0200.f718045A045A045A;
        Long.valueOf(j);
        this.f682044104410441.m9590453045304530453();
        mo88304260426042604260426();
        this.f68304410441.mo720454045404540454(enumC0200, j);
        this.f685044104410441.close();
    }

    /* JADX INFO: renamed from: ѓ0453ѓ0453ѓѓѓ, reason: contains not printable characters */
    public InterfaceC0206 m97204530453() {
        return this.f68304410441;
    }

    /* JADX INFO: renamed from: ѓ0453ѓѓ0453ѓѓ, reason: contains not printable characters */
    public C0194 m97304530453() {
        return this.f68704410441;
    }

    /* JADX INFO: renamed from: ѓ0453ѓѓѓѓѓ, reason: contains not printable characters */
    public C0197 m9740453() {
        return this.f68604410441;
    }

    /* JADX INFO: renamed from: ѓѓ04530453ѓѓѓ, reason: contains not printable characters */
    public InterfaceC0183 m97504530453() {
        return this.f6890441;
    }

    /* JADX INFO: renamed from: ѓѓѓѓ0453ѓѓ, reason: contains not printable characters */
    public C0186 m9760453() {
        return this.f682044104410441;
    }
}
