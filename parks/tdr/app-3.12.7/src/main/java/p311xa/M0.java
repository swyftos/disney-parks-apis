package p311xa;

import L7.N;
import io.realm.M;
import io.realm.W;
import io.realm.Z;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: RealmListExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001a9\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/realm/Z;", "E", "Lio/realm/W;", "Lio/realm/M;", "realm", "LL7/N;", "parkType", "", "a", "(Lio/realm/W;Lio/realm/M;LL7/N;)Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class M0 {
    public static final <E extends Z> List<E> a(W<E> w10, M realm, N n10) {
        C4448t.f(w10, "<this>");
        C4448t.f(realm, "realm");
        if (n10 != null) {
            List<E> listW0 = realm.W0(w10.x().t("parkTypeValue", n10.getValue()).w());
            C4448t.c(listW0);
            return listW0;
        }
        List<E> listW1 = realm.W0(w10);
        C4448t.c(listW1);
        return listW1;
    }
}
