package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nNetworkRequestMetricEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkRequestMetricEvent.kt\ncom/contentsquare/android/analytics/internal/model/data/NetworkRequestMetricEvent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,100:1\n1855#2,2:101\n215#3,2:103\n*S KotlinDebug\n*F\n+ 1 NetworkRequestMetricEvent.kt\ncom/contentsquare/android/analytics/internal/model/data/NetworkRequestMetricEvent\n*L\n43#1:101,2\n54#1:103,2\n*E\n"})
public final class a4 extends ti.a {

    @NotNull
    public final String n;

    @NotNull
    public final String o;
    public final long p;
    public final long q;
    public final int r;

    @Nullable
    public final String s;

    @Nullable
    public final List<String> t;

    @Nullable
    public final Map<String, String> u;

    public static final class a extends ti.a.AbstractC0313a<a4> {

        @Nullable
        public String k;

        @Nullable
        public String l;
        public long m;
        public long n;
        public int o;

        @Nullable
        public String p;

        @Nullable
        public List<String> q;

        @Nullable
        public Map<String, String> r;

        public a() {
            super(21);
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new a4(this);
        }
    }

    public a4(a aVar) {
        super(aVar);
        String str = aVar.k;
        String str2 = ResidentOffersDataFactory.EMPTY_STRING;
        this.n = str == null ? ResidentOffersDataFactory.EMPTY_STRING : str;
        String str3 = aVar.l;
        this.o = str3 != null ? str3 : str2;
        this.p = aVar.m;
        this.q = aVar.n;
        this.r = aVar.o;
        this.s = aVar.p;
        this.t = aVar.q;
        this.u = aVar.r;
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("API Error (from " + this.s + ") - " + this.o + ' ' + this.r + ' ' + this.n);
    }
}
