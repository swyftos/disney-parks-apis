package com.disney.commerce.hkdlcommercelib.features.collectable;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.bases.BaseNavHostActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/CollectableActivity;", "Lcom/disney/hkdlcore/views/bases/BaseNavHostActivity;", "graphResID", C4Constants.LogDomain.DEFAULT, "<init>", "(I)V", "getGraphResID", "()I", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CollectableActivity extends BaseNavHostActivity {
    public static final int $stable = BaseNavHostActivity.$stable;
    private final int graphResID;

    public CollectableActivity() {
        this(0, 1, null);
    }

    @Override // com.disney.hkdlcore.views.bases.BaseNavHostActivity
    public int getGraphResID() {
        return this.graphResID;
    }

    public CollectableActivity(int i) {
        this.graphResID = i;
    }

    public /* synthetic */ CollectableActivity(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? R.navigation.nav_graph_collectible : i);
    }
}
