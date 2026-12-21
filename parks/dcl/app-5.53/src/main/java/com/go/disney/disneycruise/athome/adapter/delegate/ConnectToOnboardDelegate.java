package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectToOnboardDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001e\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/ConnectToOnboardDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/ConnectToOnboardDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/ConnectToOnboardRM;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "shipName", "", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Ljava/lang/String;)V", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "getAtHomeConfigPreference", "()Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "getShipName", "()Ljava/lang/String;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "connectToOnboardRM", "ViewHolder", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ConnectToOnboardDelegate implements Delegate<ViewHolder, ConnectToOnboardRM> {
    public static final int $stable = 8;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final DelegateClickEventListener listener;
    private final String shipName;

    public ConnectToOnboardDelegate(DelegateClickEventListener delegateClickEventListener, AtHomeConfigPreference atHomeConfigPreference, String str) {
        Intrinsics.checkNotNullParameter(delegateClickEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(str, "shipName");
        this.listener = delegateClickEventListener;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.shipName = str;
    }

    public final DelegateClickEventListener getListener() {
        return this.listener;
    }

    public final AtHomeConfigPreference getAtHomeConfigPreference() {
        return this.atHomeConfigPreference;
    }

    public final String getShipName() {
        return this.shipName;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.connect_to_athome_onboard_card_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, ConnectToOnboardRM connectToOnboardRM) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(connectToOnboardRM);
    }

    /* JADX INFO: compiled from: ConnectToOnboardDelegate.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\n\u001a\n \b*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0018\u0010\r\u001a\n \b*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0018\u0010\u0010\u001a\n \b*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0018\u0010\u0013\u001a\n \b*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/ConnectToOnboardDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/ConnectToOnboardDelegate;Landroid/view/View;)V", "commonImageView", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "Landroid/widget/ImageView;", "card_view", "Landroidx/cardview/widget/CardView;", "Landroidx/cardview/widget/CardView;", "button_connect_to_onboard", "Landroidx/appcompat/widget/AppCompatButton;", "Landroidx/appcompat/widget/AppCompatButton;", "tv_title", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "tv_description", "bind", "", "connectToOnboardRM", "Lcom/go/disney/disneycruise/athome/adapter/delegate/ConnectToOnboardRM;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final AppCompatButton button_connect_to_onboard;
        private final CardView card_view;
        private final ImageView commonImageView;
        final /* synthetic */ ConnectToOnboardDelegate this$0;
        private final AppCompatTextView tv_description;
        private final AppCompatTextView tv_title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ConnectToOnboardDelegate connectToOnboardDelegate, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = connectToOnboardDelegate;
            this.commonImageView = (ImageView) view.findViewById(R.id.commonImageView);
            this.card_view = view.findViewById(R.id.card_view);
            this.button_connect_to_onboard = view.findViewById(R.id.button_connect_to_onboard);
            this.tv_title = view.findViewById(R.id.tv_title);
            this.tv_description = view.findViewById(R.id.tv_description);
        }

        public final void bind(ConnectToOnboardRM connectToOnboardRM) {
            this.commonImageView.setImageDrawable(((RecyclerView.ViewHolder) this).itemView.getContext().getDrawable(R.drawable.ic_welcome_onboard));
            CardView cardView = this.card_view;
            final ConnectToOnboardDelegate connectToOnboardDelegate = this.this$0;
            cardView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ConnectToOnboardDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ConnectToOnboardDelegate.ViewHolder.bind$lambda$0(connectToOnboardDelegate, view);
                }
            });
            AppCompatButton appCompatButton = this.button_connect_to_onboard;
            final ConnectToOnboardDelegate connectToOnboardDelegate2 = this.this$0;
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ConnectToOnboardDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ConnectToOnboardDelegate.ViewHolder.bind$lambda$1(connectToOnboardDelegate2, view);
                }
            });
            this.commonImageView.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.connect_to_athome_onboard_image_description));
            this.tv_title.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.connect_to_athome_onboard_card_title));
            if (this.this$0.getAtHomeConfigPreference().featureShipSpecificNetwork()) {
                String string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.connect_to_athome_onboard_card_ship_specific_subtitle, this.this$0.getShipName());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.tv_description.setText(string);
                this.tv_description.setContentDescription(string);
            } else {
                this.tv_description.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.connect_to_athome_onboard_card_subtitle));
            }
            this.button_connect_to_onboard.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.connect_to_athome_onboard_card_button));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(ConnectToOnboardDelegate connectToOnboardDelegate, View view) {
            connectToOnboardDelegate.getListener().onClickEvent(1126, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(ConnectToOnboardDelegate connectToOnboardDelegate, View view) {
            connectToOnboardDelegate.getListener().onClickEvent(1126, null);
        }
    }
}
