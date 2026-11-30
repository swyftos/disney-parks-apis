package com.disney.commerce.hkdlcommercelib.features.mypurchase;

import android.view.View;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.bases.BaseNavHostActivity;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0014R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseActivity;", "Lcom/disney/hkdlcore/views/bases/BaseNavHostActivity;", "<init>", "()V", "graphResID", C4Constants.LogDomain.DEFAULT, "getGraphResID", "()I", "loaderVisibility", "Ljava/lang/Integer;", "onStop", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MyPurchaseActivity extends BaseNavHostActivity {
    public static final int $stable = 8;
    private Integer loaderVisibility;

    @Override // com.disney.hkdlcore.views.bases.BaseNavHostActivity
    public int getGraphResID() {
        return R.navigation.nav_graph_my_purchase;
    }

    protected void onStop() {
        View viewFindViewById = findViewById(R.id.loader);
        this.loaderVisibility = viewFindViewById != null ? Integer.valueOf(viewFindViewById.getVisibility()) : null;
        super.onStop();
        if (viewFindViewById != null) {
            Integer num = this.loaderVisibility;
            viewFindViewById.setVisibility(num != null ? num.intValue() : 8);
        }
    }
}
