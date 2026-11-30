package fc;

import androidx.compose.runtime.d0;
import androidx.lifecycle.r1;
import com.adobe.marketing.mobile.assurance.internal.a0;
import com.adobe.marketing.mobile.assurance.internal.f;
import com.adobe.marketing.mobile.assurance.internal.g;
import com.adobe.marketing.mobile.assurance.internal.v0;
import com.adobe.marketing.mobile.assurance.internal.w0;
import k1.l3;
import k1.n3;
import k1.o1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005*\u0001\u001f\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lfc/d;", "Landroidx/lifecycle/r1;", "", "sessionId", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "environment", "<init>", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/assurance/internal/g;)V", "pin", "", "F", "(Ljava/lang/String;)V", "Lfc/a;", "action", "H", "(Lfc/a;)V", "a", "Ljava/lang/String;", "b", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "Lk1/o1;", "Lfc/c;", "c", "Lk1/o1;", "_state", "Lk1/n3;", "d", "Lk1/n3;", "G", "()Lk1/n3;", "state", "fc/d$a", "e", "Lfc/d$a;", "assuranceStatusListener", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d extends r1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String sessionId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final g environment;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final o1<PinScreenState> _state;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final n3<PinScreenState> state;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final a assuranceStatusListener;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"fc/d$a", "Lcom/adobe/marketing/mobile/assurance/internal/a0;", "", "a", "()V", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "error", "b", "(Lcom/adobe/marketing/mobile/assurance/internal/f;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements a0 {
        a() {
        }

        @Override // com.adobe.marketing.mobile.assurance.internal.a0
        public void a() {
            d.this._state.setValue(PinScreenState.b((PinScreenState) d.this.G().getValue(), null, cc.c.a.a, 1, null));
        }

        @Override // com.adobe.marketing.mobile.assurance.internal.a0
        public void b(f error) {
            d.this._state.setValue(PinScreenState.b((PinScreenState) d.this.G().getValue(), null, new cc.c.Disconnected(error), 1, null));
        }
    }

    public d(String str, g gVar) {
        Intrinsics.checkNotNullParameter(str, "sessionId");
        Intrinsics.checkNotNullParameter(gVar, "environment");
        this.sessionId = str;
        this.environment = gVar;
        o1<PinScreenState> o1VarI = d0.i(new PinScreenState(null, null, 3, null), (l3) null, 2, (Object) null);
        this._state = o1VarI;
        this.state = o1VarI;
        this.assuranceStatusListener = new a();
    }

    private final void F(String pin) {
        w0 w0VarB = com.adobe.marketing.mobile.assurance.internal.d.a.b();
        if (StringsKt.isBlank(this.sessionId)) {
            this._state.setValue(PinScreenState.b((PinScreenState) this.state.getValue(), null, new cc.c.Disconnected(f.UNEXPECTED_ERROR), 1, null));
            return;
        }
        if (w0VarB != null) {
            w0VarB.b(this.sessionId, pin, this.environment, this.assuranceStatusListener, v0.PIN);
        }
        this._state.setValue(PinScreenState.b((PinScreenState) this.state.getValue(), null, cc.c.b.a, 1, null));
    }

    public final n3<PinScreenState> G() {
        return this.state;
    }

    public final void H(fc.a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        String pin = ((PinScreenState) this.state.getValue()).getPin();
        if (action instanceof fc.a.Number) {
            if (pin.length() >= 4) {
                return;
            }
            this._state.setValue(PinScreenState.b((PinScreenState) this.state.getValue(), pin + ((fc.a.Number) action).getNumber(), null, 2, null));
            return;
        }
        if (action instanceof fc.a.c) {
            if (StringsKt.isBlank(pin)) {
                return;
            }
            this._state.setValue(PinScreenState.b((PinScreenState) this.state.getValue(), StringsKt.dropLast(pin, 1), null, 2, null));
        } else {
            if (action instanceof fc.a.Connect) {
                F(((fc.a.Connect) action).getNumber());
                return;
            }
            if (!(action instanceof fc.a.C0043a)) {
                if (action instanceof fc.a.e) {
                    this._state.setValue(new PinScreenState(null, null, 3, null));
                }
            } else {
                w0 w0VarB = com.adobe.marketing.mobile.assurance.internal.d.a.b();
                if (w0VarB != null) {
                    w0VarB.a();
                }
            }
        }
    }
}
