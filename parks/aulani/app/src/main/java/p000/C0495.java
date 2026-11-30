package p000;

import com.assaabloy.mobilekeys.api.MobileKey;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόόϕόόό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0495 {

    /* JADX INFO: renamed from: щ0449щщщ0449щ, reason: contains not printable characters */
    private static final Logger f230504490449 = LoggerFactory.getLogger((Class<?>) C0495.class);

    /* JADX INFO: renamed from: щщ0449щщ0449щ, reason: contains not printable characters */
    private final C0514 f230604490449;

    public C0495(C0514 c0514) {
        this.f230604490449 = c0514;
    }

    /* JADX INFO: renamed from: Ѭ046C046CѬѬ046CѬ, reason: contains not printable characters */
    private void m1907046C046C046C(List<MobileKey> list) throws Throwable {
        for (MobileKey mobileKey : list) {
            try {
                String readbackURL = mobileKey.getReadbackURL();
                if (readbackURL != null && readbackURL.length() > 0) {
                    new C0542(this.f230604490449, mobileKey.getExternalId(), mobileKey.getIdentifier().value()).m2111046C046C046C(readbackURL);
                }
            } catch (Exception unused) {
                mobileKey.getIdentifier().value();
            }
        }
    }

    /* JADX INFO: renamed from: ѬѬѬ046CѬ046CѬ, reason: contains not printable characters */
    public synchronized void m1908046C046C() {
        try {
            m1907046C046C046C(new C0489(this.f230604490449).m1875046C046C046C046C046C());
        } catch (Exception unused) {
        }
    }
}
