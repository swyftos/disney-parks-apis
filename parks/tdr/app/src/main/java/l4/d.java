package l4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LogSourceMetrics.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f18179c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f18181b;

    /* JADX INFO: compiled from: LogSourceMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f18182a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<c> f18183b = new ArrayList();

        a() {
        }

        public d a() {
            return new d(this.f18182a, Collections.unmodifiableList(this.f18183b));
        }

        public a b(List<c> list) {
            this.f18183b = list;
            return this;
        }

        public a c(String str) {
            this.f18182a = str;
            return this;
        }
    }

    d(String str, List<c> list) {
        this.f18180a = str;
        this.f18181b = list;
    }

    public static a c() {
        return new a();
    }

    @Z5.d(tag = 2)
    public List<c> a() {
        return this.f18181b;
    }

    @Z5.d(tag = 1)
    public String b() {
        return this.f18180a;
    }
}
