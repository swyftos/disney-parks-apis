package p000;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααδδδδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class RunnableC0188 implements Runnable {

    /* JADX INFO: renamed from: Ѷ04760476Ѷ0476Ѷ0476, reason: contains not printable characters */
    private boolean f6700476047604760476 = false;

    /* JADX INFO: renamed from: Ѷ0476ѶѶ0476Ѷ0476, reason: contains not printable characters */
    private final Executor f671047604760476;

    /* JADX INFO: renamed from: ѶѶ0476Ѷ0476Ѷ0476, reason: contains not printable characters */
    private InterfaceC0195 f672047604760476;

    public RunnableC0188(InterfaceC0195 interfaceC0195, Executor executor) {
        this.f672047604760476 = interfaceC0195;
        this.f671047604760476 = executor;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f6700476047604760476) {
            throw new IllegalStateException(C0441.m1557040F040F040F040F("CO`W\u000bRJ[\u0007GQVHCEY~ALIKF>L<:u", (char) (C0419.m1520046D046D046D() ^ 402053449), (char) (C0420.m1522046D046D() ^ 831683068), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        }
        InterfaceC0208 interfaceC0208Mo562045704570457 = this.f672047604760476.mo562045704570457();
        this.f6700476047604760476 = true;
        this.f671047604760476.execute(new RunnableC0220(interfaceC0208Mo562045704570457));
        this.f672047604760476 = null;
    }

    /* JADX INFO: renamed from: їїї0457її0457, reason: contains not printable characters */
    public boolean m96604570457() {
        return this.f6700476047604760476;
    }
}
