package xp;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\n8F¢\u0006\u0006\u001a\u0004\b#\u0010\r¨\u0006%"}, d2 = {"Lxp/c;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$a;", "Lxp/a;", "E", "()Lxp/a;", "", "H", "()V", "Landroidx/lifecycle/m0;", "Loq/a;", "F", "()Landroidx/lifecycle/m0;", "G", "", "sectionId", "u", "(Ljava/lang/String;)V", "name", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "nameType", "c", "(Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;)V", "g", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;)V", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Laq/a;", "Lxp/b;", "state", "Laq/a;", "buttonStateLiveData", "getStateLiveData", "stateLiveData", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends r1 implements CheckInCollapsibleSectionHeader.b, CheckInNameFloatLabelTextField.a {
    private final aq.a<oq.a> buttonStateLiveData;
    private final CheckInSession checkInSession;
    private final aq.a<b> state;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckInNameFloatLabelTextField.b.values().length];
            try {
                iArr[CheckInNameFloatLabelTextField.b.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckInNameFloatLabelTextField.b.LAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final xp.a E() {
        throw null;
    }

    private final void H() {
        if (this.checkInSession.getFirstName().length() > 0 && this.checkInSession.getLastName().length() > 0) {
            throw null;
        }
        throw null;
    }

    public final m0<oq.a> F() {
        return this.buttonStateLiveData;
    }

    public final void G() {
        this.state.setValue(new b.C0148b(E()));
        H();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField.a
    public void c(String name, CheckInNameFloatLabelTextField.b nameType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(nameType, "nameType");
        int i = a.$EnumSwitchMapping$0[nameType.ordinal()];
        if (i == 1) {
            CheckInSession checkInSession = this.checkInSession;
            if (name == null) {
                name = "";
            }
            checkInSession.c0(name);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            CheckInSession checkInSession2 = this.checkInSession;
            if (name == null) {
                name = "";
            }
            checkInSession2.d0(name);
        }
        H();
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField.a
    public void g(CheckInNameFloatLabelTextField.b nameType) {
        Intrinsics.checkNotNullParameter(nameType, "nameType");
        this.state.setValue(new b.d(nameType));
    }

    public final m0<b> getStateLiveData() {
        return this.state;
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader.b
    public void u(String sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        this.state.setValue(b.a.INSTANCE);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField.a
    public void v(CheckInNameFloatLabelTextField.b nameType) {
        Intrinsics.checkNotNullParameter(nameType, "nameType");
        this.state.setValue(new b.e(nameType));
    }
}
