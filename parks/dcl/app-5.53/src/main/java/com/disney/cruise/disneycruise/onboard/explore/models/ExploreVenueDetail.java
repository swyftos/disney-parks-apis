package com.disney.cruise.disneycruise.onboard.explore.models;

import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.onboard.explore.ExploreNavigation;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExploreVenueDetail.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/explore/models/ExploreVenueDetail;", "Lcom/disney/cruise/disneycruise/onboard/explore/ExploreNavigation;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getFinderList", "Lcom/disney/cruise/disneycruise/model/FinderListItemInfo;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ExploreVenueDetail extends ExploreNavigation {
    private final Uri uri;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExploreVenueDetail(Uri uri) {
        super(uri);
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
    }

    @Override // com.disney.cruise.disneycruise.onboard.explore.ExploreNavigation
    public FinderListItemInfo getFinderList() {
        return new FinderListItemInfo(this.uri.getQueryParameter("venueId"), OnBoardDateUtils.formatCurrentLocalDate(), "", this.uri.getQueryParameter("cmp"));
    }
}
