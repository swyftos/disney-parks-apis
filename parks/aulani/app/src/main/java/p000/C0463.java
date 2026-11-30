package p000;

import com.licel.jcardsim.base.AppletFactory;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψϕϕψψϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0463 implements InterfaceC0483 {

    /* JADX INFO: renamed from: СС04210421ССС, reason: contains not printable characters */
    private final ExecutorService f213004210421;

    public C0463() {
        C0467.m17840430043004300430();
        this.f213004210421 = Executors.newSingleThreadExecutor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: И04180418И0418ИИ, reason: contains not printable characters */
    public C0366 m1717041804180418(C0366 c0366, AppletFactory appletFactory) throws C0396 {
        if (appletFactory == null) {
            C0396.m1434040F040F((short) 1);
        }
        C0467.m17870430043004300430().m165804300430(c0366, appletFactory);
        return c0366;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: И0418ИИ0418ИИ, reason: contains not printable characters */
    public C0366 m171804180418(C0366 c0366, byte[] bArr, short s, byte b) throws C0396 {
        C0366 c0366M166904500450045004500450 = C0467.m17870430043004300430().m166904500450045004500450();
        try {
            try {
                C0467.m17870430043004300430().m1661043004300430(c0366);
                AppletFactory appletFactoryM167004500450045004500450 = C0467.m17870430043004300430().m167004500450045004500450(c0366);
                if (appletFactoryM167004500450045004500450 == null) {
                    C0396.m1434040F040F((short) 4);
                }
                appletFactoryM167004500450045004500450.install(bArr, Short.valueOf(s), Byte.valueOf(b));
            } catch (Exception unused) {
                C0396.m1434040F040F(C0467.f2195047204720472);
            }
            return c0366;
        } finally {
            C0467.m17870430043004300430().m1661043004300430(c0366M166904500450045004500450);
        }
    }

    /* JADX INFO: renamed from: ИИ0418И0418ИИ, reason: contains not printable characters */
    public <T> T m172004180418(ExecutorService executorService, Callable<T> callable) {
        try {
            return executorService.submit(callable).get();
        } catch (InterruptedException unused) {
            throw new C0396(InterfaceC0400.f12520474047404740474);
        } catch (ExecutionException unused2) {
            throw new C0396(InterfaceC0400.f12520474047404740474);
        }
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐ0450045004500450ѐ0450 */
    public void mo156704500450045004500450() {
        m172004180418(this.f213004210421, new Callable<Void>() { // from class: νεββρλνλοϕγώγθθ.ψψϕϕψψϕ.6
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: И04180418ИИИИ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Void call() throws Exception {
                C0467.m17870430043004300430().m166304300430();
                return null;
            }
        });
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐ04500450ѐ0450ѐ0450 */
    public AbstractC0390 mo15680450045004500450(final C0366 c0366) {
        return (AbstractC0390) m172004180418(this.f213004210421, new Callable<AbstractC0390>() { // from class: νεββρλνλοϕγώγθθ.ψψϕϕψψϕ.9
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: ИИ04180418ИИИ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public AbstractC0390 call() throws Exception {
                return C0467.m17870430043004300430().m16720450045004500450(c0366);
            }
        });
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐ04500450ѐѐ04500450 */
    public InterfaceC0446 mo15690450045004500450(final InterfaceC0464 interfaceC0464) throws C0396 {
        return (InterfaceC0446) m172004180418(this.f213004210421, new Callable<InterfaceC0446>() { // from class: νεββρλνλοϕγώγθθ.ψψϕϕψψϕ.5
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: ИИ0418ИИИИ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public InterfaceC0446 call() throws Exception {
                return C0467.m1807043004300430(interfaceC0464);
            }
        });
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐ0450ѐ04500450ѐ0450 */
    public C0366 mo15700450045004500450(final C0366 c0366, final AppletFactory appletFactory, final byte[] bArr, final short s, final byte b) throws C0396 {
        return (C0366) m172004180418(this.f213004210421, new Callable<C0366>() { // from class: νεββρλνλοϕγώγθθ.ψψϕϕψψϕ.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: а0430а0430043004300430, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0366 call() throws Exception {
                C0463.this.m1717041804180418(c0366, appletFactory);
                return C0463.this.m171804180418(c0366, bArr, s, b);
            }
        });
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐ0450ѐѐѐ04500450 */
    public InterfaceC0446 mo1571045004500450(final C0366 c0366) throws C0396 {
        return (InterfaceC0446) m172004180418(this.f213004210421, new Callable<InterfaceC0446>() { // from class: νεββρλνλοϕγώγθθ.ψψϕϕψψϕ.3
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: аа04300430043004300430, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public InterfaceC0446 call() throws Exception {
                return C0467.m181204300430(c0366);
            }
        });
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐѐ045004500450ѐ0450 */
    public C0366 mo15720450045004500450(final byte[] bArr, final short s, final byte b) {
        return (C0366) m172004180418(this.f213004210421, new Callable<C0366>() { // from class: νεββρλνλοϕγώγθθ.ψψϕϕψψϕ.8
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: И0418И0418ИИИ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0366 call() throws Exception {
                return C0467.m1790043004300430(bArr, s, b);
            }
        });
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐѐ0450ѐѐ04500450 */
    public void mo1573045004500450(final byte b) {
        m172004180418(this.f213004210421, new Callable<Void>() { // from class: νεββρλνλοϕγώγθθ.ψψϕϕψψϕ.10
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: ааа0430043004300430, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Void call() throws Exception {
                C0467.m1802043004300430(b);
                return null;
            }
        });
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐѐѐ04500450ѐ0450 */
    public C0366 mo1574045004500450(final C0366 c0366, final AppletFactory appletFactory) throws C0396 {
        return (C0366) m172004180418(this.f213004210421, new Callable<C0366>() { // from class: νεββρλνλοϕγώγθθ.ψψϕϕψψϕ.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: а04300430а043004300430, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0366 call() throws Exception {
                return C0463.this.mo15700450045004500450(c0366, appletFactory, new byte[0], (short) 0, (byte) 0);
            }
        });
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐѐѐ0450ѐ04500450 */
    public void mo1575045004500450() {
        mo156704500450045004500450();
        m172004180418(this.f213004210421, new Callable<Void>() { // from class: νεββρλνλοϕγώγθθ.ψψϕϕψψϕ.7
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: ИИИ0418ИИИ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Void call() throws Exception {
                C0467.m17870430043004300430().m16680430();
                return null;
            }
        });
    }

    @Override // p000.InterfaceC0483
    /* JADX INFO: renamed from: ѐѐѐѐѐ04500450 */
    public InterfaceC0446 mo157604500450(final InterfaceC0464 interfaceC0464) {
        return (InterfaceC0446) m172004180418(this.f213004210421, new Callable<InterfaceC0446>() { // from class: νεββρλνλοϕγώγθθ.ψψϕϕψψϕ.4
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: И0418ИИИИИ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public InterfaceC0446 call() throws Exception {
                return C0467.m177904300430043004300430(interfaceC0464);
            }
        });
    }
}
