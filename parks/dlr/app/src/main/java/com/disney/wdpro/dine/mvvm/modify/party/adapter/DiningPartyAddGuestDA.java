package com.disney.wdpro.dine.mvvm.modify.party.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.ui.R;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u000e\u000f\rB\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA;", "Lcom/disney/wdpro/commons/adapter/f;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$Model;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$ActionListener;", "actionListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$ActionListener;)V", "Lcom/disney/wdpro/commons/adapter/f$a;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/commons/adapter/f$a;Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$Model;)V", "Companion", "Model", "ActionListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiningPartyAddGuestDA extends f<Model> {
    public static final int VIEW_TYPE = 703;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$ActionListener;", "", "onAddGuestClicked", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void onAddGuestClicked();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "addAGuestLabel", "<init>", "(Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getAddAGuestLabel", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {

        @NotNull
        private final String addAGuestLabel;

        public Model(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "addAGuestLabel");
            this.addAGuestLabel = str;
        }

        @NotNull
        public final String getAddAGuestLabel() {
            return this.addAGuestLabel;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 703;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public DiningPartyAddGuestDA(@NotNull final ActionListener actionListener) {
        super(R.layout.dine_ui_binder_dining_party_add_guest_cta, new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.modify.party.adapter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                actionListener.onAddGuestClicked();
            }
        });
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.f
    public void onBindViewHolder(@NotNull f.a holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBindViewHolder(holder, item);
        ((TextView) ((RecyclerView.g0) holder).itemView.findViewById(R.id.tv_dine_choose_party_add_guest)).setText(item.getAddAGuestLabel());
    }
}
