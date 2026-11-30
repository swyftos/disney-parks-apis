package com.disney.wdpro.android.mdx.adapters;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.service.model.CastGuestPass;
import vk.g;
import vk.k;

/* JADX INFO: loaded from: classes32.dex */
public class c extends ArrayAdapter<CastGuestPass> {
    private Context context;
    private int layoutResourceId;

    private static class a {
        TextView guestPassEntitlementId;
        TextView guestPassName;

        private a() {
        }
    }

    public c(Context context, int i) {
        super(context, i);
        this.layoutResourceId = i;
        this.context = context;
    }

    private void a(a aVar, CastGuestPass castGuestPass) {
        String mepSerialNo = castGuestPass.getMepSerialNo();
        String entitlementId = castGuestPass.getEntitlementId();
        aVar.guestPassName.setText(m.e(this.context.getString(k.guest_pass_name), new Object[]{mepSerialNo}));
        aVar.guestPassEntitlementId.setText(m.e(this.context.getString(k.mep_entitlement_id), new Object[]{entitlementId}));
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        CastGuestPass castGuestPass = (CastGuestPass) getItem(i);
        if (view == null || view.getTag() == null) {
            view = View.inflate(getContext(), this.layoutResourceId, null);
            aVar = new a();
            aVar.guestPassName = (TextView) view.findViewById(g.guest_pass_name);
            aVar.guestPassEntitlementId = (TextView) view.findViewById(g.guest_pass_id);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        a(aVar, castGuestPass);
        return view;
    }
}
