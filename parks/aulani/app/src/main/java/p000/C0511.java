package p000;

import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕϕόόό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0511 implements InterfaceC0579, MobileKeysCallback {

    /* JADX INFO: renamed from: щ04490449щщ0449щ, reason: contains not printable characters */
    private static final Logger f2380044904490449 = LoggerFactory.getLogger((Class<?>) C0511.class);

    /* JADX INFO: renamed from: щщщ0449щ0449щ, reason: contains not printable characters */
    private static final long f238104490449 = 5000;

    /* JADX INFO: renamed from: щ044904490449щ0449щ, reason: contains not printable characters */
    private final C0514 f23820449044904490449;

    /* JADX INFO: renamed from: щ0449щ0449щ0449щ, reason: contains not printable characters */
    private final InterfaceC0212 f2383044904490449;

    /* JADX INFO: renamed from: щщ04490449щ0449щ, reason: contains not printable characters */
    private final InterfaceC0568 f2384044904490449;

    /* JADX INFO: renamed from: щщщщ04490449щ, reason: contains not printable characters */
    private long f238504490449 = 0;

    public C0511(InterfaceC0212 interfaceC0212, InterfaceC0568 interfaceC0568, C0514 c0514) {
        this.f2383044904490449 = interfaceC0212;
        this.f2384044904490449 = interfaceC0568;
        this.f23820449044904490449 = c0514;
    }

    /* JADX INFO: renamed from: Ѭ046C046C046CѬ046CѬ, reason: contains not printable characters */
    private void m1960046C046C046C046C() {
        try {
            this.f238504490449 = m1964046C046C046C();
            this.f2383044904490449.mo103804570457(new C0491(this.f23820449044904490449, this));
        } catch (Exception unused) {
            this.f238504490449 = 0L;
        }
    }

    /* JADX INFO: renamed from: ѬѬ046C046CѬ046CѬ, reason: contains not printable characters */
    private boolean m1961046C046C046C() {
        return m1964046C046C046C() - this.f238504490449 < f238104490449;
    }

    /* JADX INFO: renamed from: ѬѬ046CѬ046C046CѬ, reason: contains not printable characters */
    private void m1962046C046C046C() {
        if (this.f2384044904490449.mo215004450445()) {
            m1960046C046C046C046C();
        } else {
            this.f2384044904490449.mo2148044504450445(this);
        }
    }

    public void handleMobileKeysTransactionCompleted() {
    }

    public void handleMobileKeysTransactionFailed(MobileKeysException mobileKeysException) {
    }

    @Override // p000.InterfaceC0579
    /* JADX INFO: renamed from: х044504450445х0445х, reason: contains not printable characters */
    public void mo19630445044504450445() {
        m1960046C046C046C046C();
        this.f2384044904490449.mo2149044504450445();
    }

    /* JADX INFO: renamed from: Ѭ046CѬ046CѬ046CѬ, reason: contains not printable characters */
    public long m1964046C046C046C() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: Ѭ046CѬѬ046C046CѬ, reason: contains not printable characters */
    public void m1965046C046C046C() {
        m1962046C046C046C();
    }

    /* JADX INFO: renamed from: ѬѬѬѬ046C046CѬ, reason: contains not printable characters */
    public void m1966046C046C() {
        if (m1961046C046C046C()) {
            return;
        }
        m1962046C046C046C();
    }
}
