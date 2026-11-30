package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.legal.adapter;

import androidx.recyclerview.widget.h;
import com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/legal/adapter/OrionPamOneClickTermsAndConditionsAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamOneClickTermsAndConditionsAdapter extends MABaseDiffUtilAdapter {
    public static final int $stable = 8;

    @Inject
    public OrionPamOneClickTermsAndConditionsAdapter() {
        super(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MAStickyHeaderDelegateAdapter.Companion.getVIEW_TYPE()), new MAStickyHeaderDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAHyperionButtonDelegateAdapter.Companion.getVIEW_TYPE()), new MAHyperionButtonDelegateAdapter())}), (h.f) null, 2, (DefaultConstructorMarker) null);
    }
}
