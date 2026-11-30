package com.go.disney.disneycruise.common.ext;

import android.content.res.Resources;
import android.util.TypedValue;
import kotlin.Metadata;

/* JADX INFO: compiled from: IntExtensions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "convertPxToDp", "(I)I", "dcl-commons_release"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "com/go/disney/disneycruise/common/ext/IntUtils")
final /* synthetic */ class IntUtils__IntExtensionsKt {
    public static final int convertPxToDp(int i) {
        return (int) TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }
}
