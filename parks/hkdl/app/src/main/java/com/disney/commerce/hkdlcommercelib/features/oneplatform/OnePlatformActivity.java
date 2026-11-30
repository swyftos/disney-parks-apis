package com.disney.commerce.hkdlcommercelib.features.oneplatform;

import android.os.Bundle;
import androidx.navigation.o1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.bases.BaseNavHostActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0017\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/OnePlatformActivity;", "Lcom/disney/hkdlcore/views/bases/BaseNavHostActivity;", "<init>", "()V", "Landroidx/navigation/o1;", "Landroid/os/Bundle;", "customNavigation", "(Landroidx/navigation/o1;)Landroid/os/Bundle;", C4Constants.LogDomain.DEFAULT, "getGraphResID", "()I", "graphResID", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class OnePlatformActivity extends BaseNavHostActivity {
    public static final String KEY_FULFILLMENT_LOCATION = "fulfillmentLocation";
    public static final String KEY_PARAMS_VALUE = "paramsValue";
    public static final String KEY_POI_DEEPLINK = "poiDeeplink";
    public static final String KEY_SUB_FEATURE = "subFeature";
    public static final int $stable = BaseNavHostActivity.$stable;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlcore.views.bases.BaseNavHostActivity
    public Bundle customNavigation(o1 o1Var) {
        Intrinsics.checkNotNullParameter(o1Var, "<this>");
        return getIntent().getExtras();
    }

    @Override // com.disney.hkdlcore.views.bases.BaseNavHostActivity
    public int getGraphResID() {
        return R.navigation.nav_graph_one_platform;
    }
}
