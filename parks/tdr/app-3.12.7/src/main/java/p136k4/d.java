package p136k4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LogSourceMetrics.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f47141c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f47142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f47143b;

    /* JADX INFO: compiled from: LogSourceMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f47144a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<c> f47145b = new ArrayList();

        a() {
        }

        public d a() {
            return new d(this.f47144a, Collections.unmodifiableList(this.f47145b));
        }

        public a b(List<c> list) {
            this.f47145b = list;
            return this;
        }

        public a c(String str) {
            this.f47144a = str;
            return this;
        }
    }

    d(String str, List<c> list) {
        this.f47142a = str;
        this.f47143b = list;
    }

    public static a c() {
        return new a();
    }

    @W5.d(tag = 2)
    public List<c> a() {
        return this.f47143b;
    }

    @W5.d(tag = 1)
    public String b() {
        return this.f47142a;
    }
}
