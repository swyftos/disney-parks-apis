package lr;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Llr/c;", "Llr/b;", "<init>", "()V", "", "countryCode", "Llr/a;", "getCountryConfigByCode", "(Ljava/lang/String;)Llr/a;", "", "configs", "Ljava/util/Map;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements b {
    private final Map<String, a> configs;

    public c() {
        String countryCode = a.EnumC0098a.US.getCountryCode();
        a.Companion companion = a.INSTANCE;
        Pair pair = TuplesKt.to(countryCode, companion.d().a());
        Pair pair2 = TuplesKt.to(a.EnumC0098a.CA.getCountryCode(), companion.a().a());
        a.EnumC0098a enumC0098a = a.EnumC0098a.UK;
        this.configs = MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(enumC0098a.getCountryCode(), companion.c().n(enumC0098a).a()), TuplesKt.to(a.EnumC0098a.GB.getCountryCode(), companion.c().a()), TuplesKt.to(a.EnumC0098a.REST_OF_WORLD.getCountryCode(), companion.b().a())});
    }

    @Override // lr.b
    public a getCountryConfigByCode(String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        a aVar = this.configs.get(countryCode);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = this.configs.get(a.EnumC0098a.REST_OF_WORLD.getCountryCode());
        Intrinsics.checkNotNull(aVar2);
        return aVar2;
    }
}
