package com.disney.cruise.disneycruise.onboard.explore;

import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.onboard.explore.models.ExploreActivityDetail;
import com.disney.cruise.disneycruise.onboard.explore.models.ExploreVenueDetail;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExploreNavigationFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/explore/ExploreNavigationFactory;", "", "<init>", "()V", "getExploreDetail", "Lcom/disney/cruise/disneycruise/onboard/explore/ExploreNavigation;", "exploreDetail", "Lcom/disney/cruise/disneycruise/onboard/explore/ExploreType;", "uri", "Landroid/net/Uri;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ExploreNavigationFactory {
    public static final ExploreNavigationFactory INSTANCE = new ExploreNavigationFactory();

    private ExploreNavigationFactory() {
    }

    public final ExploreNavigation getExploreDetail(ExploreType exploreDetail, Uri uri) {
        Intrinsics.checkNotNullParameter(exploreDetail, "exploreDetail");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (exploreDetail instanceof ExploreType.ExploreVenueDetail) {
            return new ExploreVenueDetail(uri);
        }
        if (exploreDetail instanceof ExploreType.ExploreActivityDetail) {
            return new ExploreActivityDetail(uri);
        }
        throw new NoWhenBranchMatchedException();
    }
}
