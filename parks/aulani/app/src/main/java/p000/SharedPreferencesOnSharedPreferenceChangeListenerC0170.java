package p000;

import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.MobileKeysListener;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααααααδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class SharedPreferencesOnSharedPreferenceChangeListenerC0170 extends C0172 implements SecureElementListener, SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: њ045A045A045Aњњ045A, reason: contains not printable characters */
    private static final Logger f617045A045A045A045A = LoggerFactory.getLogger((Class<?>) SharedPreferencesOnSharedPreferenceChangeListenerC0170.class);

    /* JADX INFO: renamed from: њ045A045Aњ045Aњ045A, reason: contains not printable characters */
    private EndpointInfo f618045A045A045A045A;

    /* JADX INFO: renamed from: њ045Aњњ045Aњ045A, reason: contains not printable characters */
    private final InterfaceC0583 f619045A045A045A;

    /* JADX INFO: renamed from: њњ045Aњ045Aњ045A, reason: contains not printable characters */
    private final Set<MobileKeysListener> f620045A045A045A;

    /* JADX INFO: renamed from: њњњ045A045Aњ045A, reason: contains not printable characters */
    private List<MobileKey> f621045A045A045A;

    /* JADX INFO: renamed from: њњњњ045Aњ045A, reason: contains not printable characters */
    private final Executor f622045A045A;

    public SharedPreferencesOnSharedPreferenceChangeListenerC0170(C0514 c0514, InterfaceC0212 interfaceC0212, ApiConfiguration apiConfiguration, Queue<C0582> queue, InterfaceC0305 interfaceC0305, InterfaceC0583 interfaceC0583, InterfaceC0568 interfaceC0568, InterfaceC0296 interfaceC0296, C0489 c0489, C0546 c0546, Executor executor, C0600 c0600, InterfaceC0559 interfaceC0559) {
        super(c0514, interfaceC0212, apiConfiguration, queue, interfaceC0305, interfaceC0583, interfaceC0568, interfaceC0296, c0489, c0546, c0600, interfaceC0559);
        this.f620045A045A045A = new HashSet();
        this.f619045A045A045A = interfaceC0583;
        this.f622045A045A = executor;
    }

    /* JADX INFO: renamed from: Й04190419Й04190419Й, reason: contains not printable characters */
    private void m8790419041904190419(final int i) {
        this.f622045A045A.execute(new Runnable() { // from class: νεββρλνλοϕγώγθθ.ααααααδ$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m881041904190419(i);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: renamed from: Й0419Й041904190419Й, reason: contains not printable characters */
    private boolean m8800419041904190419() throws MobileKeysException {
        try {
            List<MobileKey> list = this.f621045A045A045A;
            List<MobileKey> listListMobileKeys = super.listMobileKeys();
            this.f621045A045A045A = listListMobileKeys;
            return !listListMobileKeys.equals(list);
        } catch (Exception unused) {
            this.f621045A045A045A = null;
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ЙЙ0419Й04190419Й, reason: contains not printable characters */
    public /* synthetic */ void m881041904190419(int i) {
        synchronized (this.f620045A045A045A) {
            Iterator<MobileKeysListener> it = this.f620045A045A045A.iterator();
            while (it.hasNext()) {
                it.next().onMobileKeysChanged(i);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: renamed from: ЙЙЙ041904190419Й, reason: contains not printable characters */
    private boolean m882041904190419() throws MobileKeysException {
        try {
            EndpointInfo endpointInfo = this.f618045A045A045A045A;
            EndpointInfo endpointInfo2 = super.getEndpointInfo();
            this.f618045A045A045A045A = endpointInfo2;
            return (endpointInfo2 == null || endpointInfo2.equals(endpointInfo)) ? false : true;
        } catch (Exception unused) {
            this.f618045A045A045A045A = null;
            return false;
        }
    }

    @Override // p000.C0172
    public void addListener(MobileKeysListener mobileKeysListener) {
        synchronized (this.f620045A045A045A) {
            this.f620045A045A045A.add(mobileKeysListener);
        }
    }

    @Override // p000.C0172
    public synchronized EndpointInfo getEndpointInfo() throws MobileKeysException {
        if (this.f618045A045A045A045A == null) {
            this.f618045A045A045A045A = super.getEndpointInfo();
        }
        return this.f618045A045A045A045A;
    }

    @Override // p000.C0172
    public synchronized List<MobileKey> listMobileKeys() throws MobileKeysException {
        if (this.f621045A045A045A == null) {
            this.f621045A045A045A = super.listMobileKeys();
        }
        return this.f621045A045A045A;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001a A[Catch: all -> 0x001e, PHI: r0
  0x001a: PHI (r0v4 ??) = (r0v2 ??), (r0v6 ??) binds: [B:13:0x0018, B:7:0x000e] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {, blocks: (B:14:0x001a, B:11:0x0014, B:12:0x0017, B:4:0x0002), top: B:20:0x0002, inners: #3 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [νεββρλνλοϕγώγθθ.ααααααδ] */
    public synchronized void onSecureElementChange() {
        int i;
        ?? M882041904190419 = 0;
        M882041904190419 = 0;
        try {
            M882041904190419 = m882041904190419();
            M882041904190419 = M882041904190419;
            if (m8800419041904190419()) {
                i = (M882041904190419 == true ? 1 : 0) | 2;
            }
            if (M882041904190419 != 0) {
                M882041904190419 = i;
                m8790419041904190419(M882041904190419);
            }
        } catch (Exception unused) {
            if (M882041904190419 != 0) {
                M882041904190419 = i;
                m8790419041904190419(M882041904190419);
            }
        } catch (Throwable th) {
            if (M882041904190419 != 0) {
                m8790419041904190419(M882041904190419);
            }
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        EndpointInfo endpointInfo;
        if (!str.endsWith(C0441.m1559040F040F040F(".$35\u0019@2(\u001e45.", (char) (C0420.m1522046D046D() ^ 831683005), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835)))) || (endpointInfo = this.f618045A045A045A045A) == null) {
            return;
        }
        if (C0441.m1559040F040F040F("|", (char) (C0421.m1523046D046D046D046D() ^ (-2116079634)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))).equals(endpointInfo.getSeosId())) {
            return;
        }
        EndpointInfo endpointInfo2 = this.f618045A045A045A045A;
        endpointInfo2.m10330419041904190419(this.f619045A045A045A.mo22120445044504450445(endpointInfo2.getSeosId()));
    }

    @Override // p000.C0172
    public void removeListener(MobileKeysListener mobileKeysListener) {
        synchronized (this.f620045A045A045A) {
            this.f620045A045A045A.remove(mobileKeysListener);
        }
    }
}
