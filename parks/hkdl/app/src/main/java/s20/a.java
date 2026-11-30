package s20;

import com.disney.wdpro.facility.model.FeatureMenuHeader;
import com.disney.wdpro.facility.model.FeatureMenuModule;
import com.disney.wdpro.facility.model.FeatureMenuSection;
import com.disney.wdpro.facility.model.FeatureMenuSignOut;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import dp.g;
import java.util.List;
import kotlin.Metadata;
import ln0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Ls20/a;", "", "", "Lcom/disney/wdpro/facility/model/FeatureMenuSection;", "sections", "Lln0/i;", "Ls20/c;", "e", "(Ljava/util/List;)Lln0/i;", "Lcom/disney/wdpro/facility/model/FeatureMenuHeader;", "header", "", "b", "(Lcom/disney/wdpro/facility/model/FeatureMenuHeader;)Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/FeatureMenuSignOut;", "signOut", "c", "(Lcom/disney/wdpro/facility/model/FeatureMenuSignOut;)Ljava/lang/String;", "", "d", "()V", "Ldp/g;", "Lcom/disney/wdpro/facility/model/FeatureMenuModule;", "a", "()Ldp/g;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface a {
    g<FeatureMenuModule> a();

    String b(FeatureMenuHeader header);

    String c(FeatureMenuSignOut signOut);

    default void d() {
    }

    i<List<c>> e(List<? extends FeatureMenuSection> sections);
}
