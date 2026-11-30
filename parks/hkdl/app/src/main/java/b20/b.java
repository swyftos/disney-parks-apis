package b20;

import androidx.lifecycle.d0;
import com.google.common.base.p;
import com.google.common.collect.u0;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class b {
    private final String accountType;
    private final String appSupportEmailAddress;
    private final String contentAuthority;
    private final List<d0> finderActivityLifecycleObservers;
    private final boolean skipTutorial;
    private final int upgradeTutorialVersion;

    public static class a {
        private String accountType;
        private String appSupportEmailAddress;
        private String contentAuthority;
        private List<d0> finderActivityLifecycleObservers = u0.h();
        private Boolean skipTutorial;
        private Integer upgradeTutorialVersion;

        public b g() {
            p.t(this.upgradeTutorialVersion, "UpgradeTutorialVersion should not be null");
            p.t(this.skipTutorial, "SkipTutorial should not be null");
            p.t(this.appSupportEmailAddress, "AppSupportEmailAddress should not be null");
            p.t(this.contentAuthority, "ContentAuthority should not be null");
            p.t(this.accountType, "AccountType should not be null");
            return new b(this);
        }

        public a h(String str) {
            this.accountType = str;
            return this;
        }

        public a i(String str) {
            this.appSupportEmailAddress = str;
            return this;
        }

        public a j(String str) {
            this.contentAuthority = str;
            return this;
        }

        public a k(Boolean bool) {
            this.skipTutorial = bool;
            return this;
        }

        public a l(Integer num) {
            this.upgradeTutorialVersion = num;
            return this;
        }
    }

    public String a() {
        return this.accountType;
    }

    public String b() {
        return this.appSupportEmailAddress;
    }

    public String c() {
        return this.contentAuthority;
    }

    public List<d0> d() {
        return this.finderActivityLifecycleObservers;
    }

    public int e() {
        return this.upgradeTutorialVersion;
    }

    public boolean f() {
        return this.skipTutorial;
    }

    private b(a aVar) {
        this.appSupportEmailAddress = aVar.appSupportEmailAddress;
        this.contentAuthority = aVar.contentAuthority;
        this.accountType = aVar.accountType;
        this.skipTutorial = aVar.skipTutorial.booleanValue();
        this.upgradeTutorialVersion = aVar.upgradeTutorialVersion.intValue();
        this.finderActivityLifecycleObservers = aVar.finderActivityLifecycleObservers;
    }
}
