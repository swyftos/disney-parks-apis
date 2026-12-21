package com.go.disney.disneycruise.halfstack.adapter.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.halfstack.adapter.items.IconHalfStackItem;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IconHalfStackDelegateAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/halfstack/adapter/delegates/IconHalfStackDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/IconHalfStackDelegateAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/halfstack/adapter/items/IconHalfStackItem;", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/go/disney/disneycruise/halfstack/adapter/delegates/IconHalfStackDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/go/disney/disneycruise/halfstack/adapter/delegates/IconHalfStackDelegateAdapter$ViewHolder;Lcom/go/disney/disneycruise/halfstack/adapter/items/IconHalfStackItem;)V", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "getListener", "()Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class IconHalfStackDelegateAdapter implements DelegateAdapter<ViewHolder, IconHalfStackItem> {
    private final HalfStackListener listener;

    public IconHalfStackDelegateAdapter(HalfStackListener halfStackListener) {
        Intrinsics.checkNotNullParameter(halfStackListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = halfStackListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent, this.listener);
    }

    public void onBindViewHolder(ViewHolder holder, IconHalfStackItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    /* JADX INFO: compiled from: IconHalfStackDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/halfstack/adapter/delegates/IconHalfStackDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "itemView", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/view/ViewGroup;Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;)V", "Lcom/go/disney/disneycruise/halfstack/adapter/items/IconHalfStackItem;", "item", "", "bind", "(Lcom/go/disney/disneycruise/halfstack/adapter/items/IconHalfStackItem;)V", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "getListener", "()Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "icon", "Landroid/widget/TextView;", "title", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nIconHalfStackDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconHalfStackDelegateAdapter.kt\ncom/go/disney/disneycruise/halfstack/adapter/delegates/IconHalfStackDelegateAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView icon;
        private final HalfStackListener listener;
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ViewGroup viewGroup, HalfStackListener halfStackListener) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.icon_half_stack_item, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            Intrinsics.checkNotNullParameter(halfStackListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.listener = halfStackListener;
            this.icon = (TextView) viewGroup.findViewById(R$id.icon);
            this.title = (TextView) viewGroup.findViewById(R$id.title);
        }

        public final void bind(final IconHalfStackItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = ((RecyclerView.ViewHolder) this).itemView;
            this.icon.setText(item.getIcon());
            Integer iconColor = item.getIconColor();
            if (iconColor != null) {
                this.icon.setTextColor(ContextCompat.getColor(view.getContext(), iconColor.intValue()));
            }
            this.title.setText(item.getTitle());
            this.title.setContentDescription(item.getTitle() + view.getContext().getString(R$string.half_stack_button_suffix));
            view.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.halfstack.adapter.delegates.IconHalfStackDelegateAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    IconHalfStackDelegateAdapter.ViewHolder.bind$lambda$2$lambda$1(this.f$0, item, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2$lambda$1(ViewHolder viewHolder, IconHalfStackItem iconHalfStackItem, View view) {
            if (viewHolder.getAdapterPosition() != -1) {
                viewHolder.listener.onItemClicked(iconHalfStackItem);
            }
        }
    }
}
