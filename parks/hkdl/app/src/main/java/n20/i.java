package n20;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import bp.q;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ss.d0;
import ss.z;
import ts.o;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Ln20/i;", "Lss/z;", "Lm40/d;", "recommenderMapDetailsProvider", "<init>", "(Lm40/d;)V", "Lts/b;", "categoryItem", "Lau/q;", "facilityFilter", "Landroidx/lifecycle/m0;", "Lts/i;", "f", "(Lts/b;Lau/q;)Landroidx/lifecycle/m0;", "Lm40/d;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class i implements z {
    private final m40.d recommenderMapDetailsProvider;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"n20/i$a", "Lm40/g;", "Lts/i;", "detailMapContract", "", "a", "(Lts/i;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a implements m40.g {
        final /* synthetic */ r0<ts.i> $result;

        a(r0<ts.i> r0Var) {
            this.$result = r0Var;
        }

        public void a(ts.i detailMapContract) {
            Intrinsics.checkNotNullParameter(detailMapContract, "detailMapContract");
            this.$result.postValue(detailMapContract);
        }
    }

    @Inject
    public i(m40.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "recommenderMapDetailsProvider");
        this.recommenderMapDetailsProvider = dVar;
    }

    public /* bridge */ boolean a() {
        return super.a();
    }

    public /* bridge */ rt.a b() {
        return super.b();
    }

    public /* bridge */ boolean c() {
        return super.c();
    }

    public /* bridge */ boolean d() {
        return super.d();
    }

    public /* bridge */ m0<List<q>> e(List<String> list) {
        return super.e(list);
    }

    public m0<ts.i> f(ts.b categoryItem, au.q facilityFilter) {
        r0 r0Var = new r0();
        this.recommenderMapDetailsProvider.a(new a(r0Var));
        return r0Var;
    }

    public /* bridge */ m0<d0> g(o oVar) {
        return super.g(oVar);
    }

    public /* bridge */ void h(List<String> list, List<String> list2, List<String> list3) {
        super.h(list, list2, list3);
    }

    public /* bridge */ m0<List<ts.b>> i() {
        return super.i();
    }

    public /* bridge */ m0<com.disney.wdpro.facilityui.model.finderfilter.f> j(ts.b bVar) {
        return super.j(bVar);
    }
}
