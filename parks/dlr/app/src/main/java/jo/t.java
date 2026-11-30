package jo;

import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u000e\u001a(\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b\u0018\u0001 \f*\u0012\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\r0\n2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0010\u001a(\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b\u0018\u0001 \f*\u0012\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\r0\n2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ljo/t;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "Lro/j$a;", "facetCategoryTypes", "", "b", "(Lro/j$a;)Ljava/lang/String;", "facetCategory", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "kotlin.jvm.PlatformType", "", "a", "(Lro/j$a;)Ljava/util/List;", "c", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "finderDetailViewModel", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "d", "()Lcom/disney/wdpro/facilityui/fragments/detail/q;", "setFinderDetailViewModel", "(Lcom/disney/wdpro/facilityui/fragments/detail/q;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class t implements com.disney.wdpro.commons.adapter.g {

    @Nullable
    private com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel;

    @Nullable
    public final List<FacilityFacet> a(@NotNull ro.j.a facetCategory) {
        Intrinsics.checkNotNullParameter(facetCategory, "facetCategory");
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = getFinderDetailViewModel();
        if (finderDetailViewModel != null) {
            return finderDetailViewModel.g(facetCategory);
        }
        return null;
    }

    @Nullable
    public final String b(@NotNull ro.j.a facetCategoryTypes) {
        Intrinsics.checkNotNullParameter(facetCategoryTypes, "facetCategoryTypes");
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = getFinderDetailViewModel();
        if (finderDetailViewModel != null) {
            return finderDetailViewModel.h(facetCategoryTypes);
        }
        return null;
    }

    @Nullable
    public final List<FacilityFacet> c(@NotNull ro.j.a facetCategory) {
        Intrinsics.checkNotNullParameter(facetCategory, "facetCategory");
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = getFinderDetailViewModel();
        if (finderDetailViewModel != null) {
            return finderDetailViewModel.j(facetCategory);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public com.disney.wdpro.facilityui.fragments.detail.q getFinderDetailViewModel() {
        return this.finderDetailViewModel;
    }
}
