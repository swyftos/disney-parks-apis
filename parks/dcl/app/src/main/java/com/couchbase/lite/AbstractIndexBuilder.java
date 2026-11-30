package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;

/* JADX INFO: loaded from: classes3.dex */
class AbstractIndexBuilder {
    AbstractIndexBuilder() {
    }

    public static ValueIndex valueIndex(ValueIndexItem... valueIndexItemArr) {
        Preconditions.assertNotZero(valueIndexItemArr.length, OnBoardMetricsAnalyticsConstants.ITEMS);
        return new ValueIndex(valueIndexItemArr);
    }

    public static FullTextIndex fullTextIndex(FullTextIndexItem... fullTextIndexItemArr) {
        Preconditions.assertNotZero(fullTextIndexItemArr.length, OnBoardMetricsAnalyticsConstants.ITEMS);
        return new FullTextIndex(fullTextIndexItemArr);
    }
}
