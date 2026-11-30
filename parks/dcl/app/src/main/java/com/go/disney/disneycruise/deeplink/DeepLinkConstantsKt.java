package com.go.disney.disneycruise.deeplink;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.inmobile.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¨\u0006\u0004"}, d2 = {"child", "", MMEConstants.ROOT, AnalyticsConstants.LINK, "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeepLinkConstantsKt {
    public static final String child(String root, String link) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(link, "link");
        return root + '/' + link;
    }
}
