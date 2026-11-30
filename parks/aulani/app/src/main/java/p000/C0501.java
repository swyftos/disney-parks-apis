package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕόόόό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0501 extends BroadcastReceiver {

    /* JADX INFO: renamed from: щ0449044904490449щщ, reason: contains not printable characters */
    private final Context f23380449044904490449;

    /* JADX INFO: renamed from: щщ044904490449щщ, reason: contains not printable characters */
    private boolean f2339044904490449;

    /* JADX INFO: renamed from: щщщщщ0449щ, reason: contains not printable characters */
    private final InterfaceC0502 f23400449;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕόόόό$όϕϕόόόό, reason: contains not printable characters */
    public interface InterfaceC0502 {
        /* JADX INFO: renamed from: Ѥ0464ѤѤ046404640464 */
        void mo800464046404640464();

        /* JADX INFO: renamed from: ѤѤѤѤ046404640464 */
        void mo89046404640464();
    }

    public C0501(Context context, InterfaceC0502 interfaceC0502) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("w\u0003\u0001\u0006u\b\u0003", (char) (C0420.m1522046D046D() ^ 831683050), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        Intrinsics.checkParameterIsNotNull(interfaceC0502, C0441.m1557040F040F040F040F("PLUUEMCO", (char) (C0419.m1520046D046D046D() ^ 402053531), (char) (C0418.m1516046D046D046D() ^ 1672317456), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        this.f23380449044904490449 = context;
        this.f23400449 = interfaceC0502;
    }

    /* JADX INFO: renamed from: ѬѬѬѬѬ046CѬ, reason: contains not printable characters */
    private final IntentFilter m1914046C() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(C0441.m1557040F040F040F040F("0Dey\u001a\u001b@\u0011s\u0013\u001b\u0010Fn\u000b'OU?Y\u007f\u0007AL_\u0014+FJ]{\u0017T?nn\u001e\u001eGL", (char) (C0419.m1520046D046D046D() ^ 402053398), (char) (C0421.m1523046D046D046D046D() ^ (-2116079812)), (char) (C0420.m1522046D046D() ^ 831682823)));
        return intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkParameterIsNotNull(intent, C0441.m1559040F040F040F("\u0011fJ\u0018\u0001A", (char) (C0420.m1522046D046D() ^ 831682982), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        if (Intrinsics.areEqual(intent.getAction(), C0441.m1559040F040F040F("\b\u0014\t\u0016\u0012\u000b\u0005M\r\u0004\u007fI{|\r\u0001\u0006\u0004BTVR`cS_k^^J\\LeHLDPHEC", (char) (C0420.m1522046D046D() ^ 831682905), (char) (C0419.m1520046D046D046D() ^ 402053596)))) {
            int intExtra = intent.getIntExtra(C0441.m1559040F040F040F(",:1@>95\u007fA:8\u0004<PML<\n\u001e\" 05'5C8:(<.", (char) (C0420.m1522046D046D() ^ 831683017), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))), 1);
            if (intExtra == 1) {
                this.f23400449.mo89046404640464();
            } else {
                if (intExtra != 3) {
                    return;
                }
                this.f23400449.mo800464046404640464();
            }
        }
    }

    /* JADX INFO: renamed from: Ѭ046CѬѬѬ046CѬ, reason: contains not printable characters */
    public final void m1915046C046C() {
        if (this.f2339044904490449) {
            return;
        }
        try {
            this.f23380449044904490449.registerReceiver(this, m1914046C());
            this.f2339044904490449 = true;
        } catch (IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: renamed from: ѬѬ046CѬѬ046CѬ, reason: contains not printable characters */
    public final void m1916046C046C() {
        if (this.f2339044904490449) {
            try {
                this.f23380449044904490449.unregisterReceiver(this);
                this.f2339044904490449 = false;
            } catch (IllegalArgumentException unused) {
            }
        }
    }
}
