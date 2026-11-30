package vq;

import android.telephony.PhoneNumberUtils;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ!\u0010\u0016\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010!\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00108F¢\u0006\u0006\u001a\u0004\b%\u0010\u0013¨\u0006'"}, d2 = {"Lvq/c;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInPhoneNumberFloatLabelTextField$b;", "Lvq/a;", "E", "()Lvq/a;", "", "K", "()V", "", "phoneNumber", "", "isValid", "G", "(Ljava/lang/String;Z)V", "J", "Landroidx/lifecycle/m0;", "Loq/a;", "F", "()Landroidx/lifecycle/m0;", "I", "H", "D", "n", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Laq/a;", "Lvq/b;", "state", "Laq/a;", "buttonStateLiveData", "isPhoneNumberValid", "Z", "modelWrapper", "Lvq/a;", "getStateLiveData", "stateLiveData", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends r1 implements CheckInPhoneNumberFloatLabelTextField.b {
    private final aq.a<oq.a> buttonStateLiveData;
    private final CheckInSession checkInSession;
    private boolean isPhoneNumberValid;
    private a modelWrapper;
    private final aq.a<b> state;

    private final a E() {
        throw null;
    }

    private final void G(String phoneNumber, boolean isValid) {
        if (isValid) {
            CheckInSession checkInSession = this.checkInSession;
            if (phoneNumber == null) {
                phoneNumber = "";
            }
            checkInSession.g0(phoneNumber);
        }
        J();
    }

    private final void J() {
        if (this.checkInSession.getIsTextMessageSelected() && !this.isPhoneNumberValid) {
            throw null;
        }
        throw null;
    }

    private final void K() {
        if (this.isPhoneNumberValid) {
            this.state.setValue(b.a.INSTANCE);
        } else {
            this.state.setValue(b.d.INSTANCE);
        }
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField.b
    public void D(String phoneNumber, boolean isValid) {
        this.isPhoneNumberValid = isValid;
        G(PhoneNumberUtils.stripSeparators(phoneNumber), isValid);
        this.state.setValue(b.a.INSTANCE);
    }

    public final m0<oq.a> F() {
        return this.buttonStateLiveData;
    }

    public final void H() {
        aq.a<b> aVar = this.state;
        a aVar2 = this.modelWrapper;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modelWrapper");
            aVar2 = null;
        }
        aVar.setValue(new b.e(aVar2));
        throw null;
    }

    public final void I() {
        this.modelWrapper = E();
        aq.a<b> aVar = this.state;
        a aVar2 = this.modelWrapper;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modelWrapper");
            aVar2 = null;
        }
        aVar.setValue(new b.C0140b(aVar2));
        throw null;
    }

    public final m0<b> getStateLiveData() {
        return this.state;
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField.b
    public void n(String phoneNumber) {
        K();
        G(PhoneNumberUtils.stripSeparators(phoneNumber), this.isPhoneNumberValid);
    }
}
