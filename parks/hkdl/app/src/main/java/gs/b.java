package gs;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class b {
    private String actionName;
    private String analyticsActionName;
    private List<a> extraContext;
    private String minAppVersion;

    public static class a {
        private String analyticsContextKey;
        private String analyticsContextValue;

        public String a() {
            return this.analyticsContextKey;
        }

        public String b() {
            return this.analyticsContextValue;
        }
    }

    public String a() {
        return this.actionName;
    }

    public String b() {
        return this.analyticsActionName;
    }

    public List<a> c() {
        return this.extraContext;
    }

    public String d() {
        return this.minAppVersion;
    }
}
