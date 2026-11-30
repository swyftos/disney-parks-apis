package at;

import android.content.Context;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class i0 extends h0 {
    @Inject
    public i0(Context context, au.j.a aVar) {
        super(context, aVar);
    }

    @Override // at.h0, com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c */
    public void onBindViewHolder(h0.a aVar, ft.t tVar) {
        aVar.header.setText(tVar.b(this.categoryType));
        aVar.value.setText(ns.d.p(com.google.common.collect.r0.r(tVar.c(this.categoryType), new f0())));
    }
}
