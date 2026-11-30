package com.disney.wdpro.apcommerce.ui.adapters.changepass;

import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.adapters.changepass.TextAdapter.TextAlertViewHolder;
import com.disney.wdpro.apcommerce.ui.model.TextItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.util.e0;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TextAdapter<VH extends TextAlertViewHolder, T extends TextItem> implements c<VH, T> {
    private int headerLineVisibility;
    private int layoutId;
    private int textViewId;

    public class TextAlertViewHolder extends f.a {
        View headerTopLineView;
        TextView textView;

        public TextAlertViewHolder(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
            super(viewGroup, i, onClickListener);
            this.textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(TextAdapter.this.textViewId);
            this.headerTopLineView = ((RecyclerView.g0) this).itemView.findViewById(R.id.header_top_line);
        }
    }

    public TextAdapter(int i, int i2) {
        this.layoutId = i;
        this.textViewId = i2;
        this.headerLineVisibility = 0;
    }

    private String addBaseUrlToLinks(String str, String str2) {
        return str.replaceAll("href=\"(?!http)([^\"]+)\"", "href=\"" + str2 + "$1\"");
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public VH onCreateViewHolder(ViewGroup viewGroup) {
        return (VH) new TextAlertViewHolder(viewGroup, this.layoutId, null);
    }

    public void onBindViewHolder(VH vh, T t) {
        String strReplace = t.getText().replace("\n", APCommerceConstants.HTML_BREAK);
        if (!y.b(t.getWebBaseUrl())) {
            strReplace = addBaseUrlToLinks(strReplace, t.getWebBaseUrl());
        }
        vh.textView.setText(e0.j(strReplace));
        vh.textView.setMovementMethod(LinkMovementMethod.getInstance());
        View view = vh.headerTopLineView;
        if (view != null) {
            view.setVisibility(this.headerLineVisibility);
        }
    }

    public TextAdapter(int i, int i2, boolean z) {
        this.layoutId = i;
        this.textViewId = i2;
        this.headerLineVisibility = z ? 0 : 8;
    }
}
