package com.disney.wdpro.dine.mvvm.common.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.ui.R;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0006\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleDividerDA;", "Lcom/disney/wdpro/commons/adapter/f;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleDividerDA$Model;", "<init>", "()V", "Companion", "Model", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SimpleDividerDA extends f<Model> {
    public static final int VIEW_TYPE = 107;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleDividerDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "", "getViewType", "()I", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {
        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 107;
        }
    }

    @Inject
    public SimpleDividerDA() {
        super(R.layout.dine_ui_simple_divider_item);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }
}
