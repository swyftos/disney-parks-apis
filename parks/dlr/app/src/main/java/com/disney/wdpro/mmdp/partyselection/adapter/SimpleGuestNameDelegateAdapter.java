package com.disney.wdpro.mmdp.partyselection.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter$SimpleGuestNameViewHolder;", "Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter$SimpleGuestNameViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter$SimpleGuestNameViewHolder;Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter$Model;)V", "Companion", "Model", "SimpleGuestNameViewHolder", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class SimpleGuestNameDelegateAdapter implements com.disney.wdpro.commons.adapter.c<SimpleGuestNameViewHolder, Model> {
    public static final int VIEW_TYPE = 305;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "guestName", "<init>", "(Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getGuestName", "()Ljava/lang/String;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements com.disney.wdpro.commons.adapter.g {

        @NotNull
        private final String guestName;

        public Model(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "guestName");
            this.guestName = str;
        }

        @NotNull
        public final String getGuestName() {
            return this.guestName;
        }

        public int getViewType() {
            return 305;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter$SimpleGuestNameViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter$Model;)V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class SimpleGuestNameViewHolder extends RecyclerView.g0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SimpleGuestNameViewHolder(@NotNull ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R.layout.mmdp_item_party_selection_simple_guest_name, false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view).setText(model.getGuestName());
        }
    }

    @Inject
    public SimpleGuestNameDelegateAdapter() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public SimpleGuestNameViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SimpleGuestNameViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull SimpleGuestNameViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
