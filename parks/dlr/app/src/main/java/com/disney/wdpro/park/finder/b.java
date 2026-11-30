package com.disney.wdpro.park.finder;

import androidx.lifecycle.d0;
import com.google.common.base.s;
import com.google.common.collect.n1;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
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
        private List<d0> finderActivityLifecycleObservers = n1.i();
        private Boolean skipTutorial;
        private Integer upgradeTutorialVersion;

        public a g(d0 d0Var) {
            this.finderActivityLifecycleObservers.add(d0Var);
            return this;
        }

        public b h() {
            s.t(this.upgradeTutorialVersion, "UpgradeTutorialVersion should not be null");
            s.t(this.skipTutorial, "SkipTutorial should not be null");
            s.t(this.appSupportEmailAddress, "AppSupportEmailAddress should not be null");
            s.t(this.contentAuthority, "ContentAuthority should not be null");
            s.t(this.accountType, "AccountType should not be null");
            return new b(this);
        }

        public a i(String str) {
            this.accountType = str;
            return this;
        }

        public a j(String str) {
            this.appSupportEmailAddress = str;
            return this;
        }

        public a k(String str) {
            this.contentAuthority = str;
            return this;
        }

        public a l(Boolean bool) {
            this.skipTutorial = bool;
            return this;
        }

        public a m(Integer num) {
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
