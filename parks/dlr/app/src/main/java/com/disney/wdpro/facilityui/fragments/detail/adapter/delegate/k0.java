package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class k0 extends j0 {
    @Inject
    public k0(Context context, ro.j.a aVar) {
        super(context, aVar);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0
    /* JADX INFO: renamed from: a */
    public void onBindViewHolder(j0.a aVar, jo.t tVar) {
        aVar.header.setText(tVar.b(this.categoryType));
        aVar.value.setText(com.disney.wdpro.facilityui.adapters.d.p(com.google.common.collect.h1.t(tVar.c(this.categoryType), new h0())));
    }
}
