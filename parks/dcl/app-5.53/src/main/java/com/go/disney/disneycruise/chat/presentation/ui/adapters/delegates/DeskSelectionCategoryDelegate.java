package com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.R$drawable;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.common.view.RoundedButton;
import com.go.disney.disneycruise.onboard.model.GuestServicesContacts;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DeskSelectionCategoryDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u000f\u0010\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryDelegate;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryDelegate$OnItemListener;", "<init>", "(Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryDelegate$OnItemListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "deskSelectionCategoryRM", "ViewHolder", "State", "OnItemListener", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DeskSelectionCategoryDelegate implements DelegateAdapter<ViewHolder, DeskSelectionCategoryRM> {
    private final OnItemListener listener;

    /* JADX INFO: compiled from: DeskSelectionCategoryDelegate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryDelegate$OnItemListener;", "", "onCardClicked", "", "deskSelectionCategoryRM", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;", "onCardCtaClicked", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface OnItemListener {
        void onCardClicked(DeskSelectionCategoryRM deskSelectionCategoryRM);

        void onCardCtaClicked(DeskSelectionCategoryRM deskSelectionCategoryRM);
    }

    @Inject
    public DeskSelectionCategoryDelegate(OnItemListener onItemListener) {
        Intrinsics.checkNotNullParameter(onItemListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = onItemListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, DeskSelectionCategoryRM deskSelectionCategoryRM) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(deskSelectionCategoryRM, "deskSelectionCategoryRM");
        holder.bind(deskSelectionCategoryRM);
    }

    /* JADX INFO: compiled from: DeskSelectionCategoryDelegate.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001a\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010 \u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001c\u0010!\u001a\u00020\u0017*\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H\u0002J$\u0010$\u001a\u00020\u0017*\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&2\u0006\u0010\"\u001a\u00020#H\u0002R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\n\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\u000b\u001a\n \b*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0018\u0010\u000e\u001a\n \b*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0018\u0010\u0011\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\u0012\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\u0013\u001a\n \b*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006'"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryDelegate;Landroid/view/ViewGroup;)V", "category_description", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "Landroid/widget/TextView;", "category_title", "desk_selection_category_container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "guest_services_chat_button", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "open_hours_label", "opens_at_label", "visual_indicator_view", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "bind", "", "deskSelectionCategoryRM", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;", "setupClosedCard", "itemView", "Landroid/view/View;", "configClosedActionButton", "closedAction", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;", "setupOpenedCard", "initOpenHoursSectionAccessibility", "position", "", "initClosedHoursSectionAccessibility", "closedHoursText", "", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView category_description;
        private final TextView category_title;
        private final ConstraintLayout desk_selection_category_container;
        private final RoundedButton guest_services_chat_button;
        private final TextView open_hours_label;
        private final TextView opens_at_label;
        final /* synthetic */ DeskSelectionCategoryDelegate this$0;
        private final ImageView visual_indicator_view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DeskSelectionCategoryDelegate deskSelectionCategoryDelegate, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_desk_selection_category_delegate, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = deskSelectionCategoryDelegate;
            this.category_description = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.category_description);
            this.category_title = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.category_title);
            this.desk_selection_category_container = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.desk_selection_category_container);
            this.guest_services_chat_button = (RoundedButton) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.guest_services_chat_button);
            this.open_hours_label = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.open_hours_label);
            this.opens_at_label = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.opens_at_label);
            this.visual_indicator_view = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.visual_indicator_view);
        }

        public final void bind(DeskSelectionCategoryRM deskSelectionCategoryRM) {
            Intrinsics.checkNotNullParameter(deskSelectionCategoryRM, "deskSelectionCategoryRM");
            View view = ((RecyclerView.ViewHolder) this).itemView;
            this.category_title.setText(deskSelectionCategoryRM.getTitle());
            this.category_description.setText(deskSelectionCategoryRM.getSubtitle());
            ImageView imageView = this.visual_indicator_view;
            if (imageView != null) {
                RequestManager requestManagerWith = Glide.with(imageView.getContext());
                GuestServicesContacts.Section.Media media = deskSelectionCategoryRM.getMedia();
                requestManagerWith.load(media != null ? media.getMediaPath() : null).placeholder(R$drawable.ic_place_holder_desk).centerCrop().into(imageView);
            }
            if (Intrinsics.areEqual(deskSelectionCategoryRM.getState(), State.OPEN.getValue())) {
                Intrinsics.checkNotNull(view);
                setupOpenedCard(view, deskSelectionCategoryRM);
            } else {
                Intrinsics.checkNotNull(view);
                setupClosedCard(view, deskSelectionCategoryRM);
            }
        }

        private final void setupClosedCard(View itemView, final DeskSelectionCategoryRM deskSelectionCategoryRM) {
            AppCompatButton appCompatButton = this.guest_services_chat_button;
            final DeskSelectionCategoryDelegate deskSelectionCategoryDelegate = this.this$0;
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DeskSelectionCategoryDelegate.ViewHolder.setupClosedCard$lambda$2(deskSelectionCategoryDelegate, deskSelectionCategoryRM, view);
                }
            });
            this.category_title.setTextColor(ContextCompat.getColor(itemView.getContext(), R$color.luxlite_active_dark_blue));
            this.desk_selection_category_container.setBackground(ContextCompat.getDrawable(itemView.getContext(), R$drawable.desk_selection_category_closed_hour_background));
            this.open_hours_label.setVisibility(0);
            this.open_hours_label.setTextColor(ContextCompat.getColor(itemView.getContext(), R$color.polaris_polymer_red));
            String string = itemView.getResources().getString(R$string.desk_category_guest_services_closed_label);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (deskSelectionCategoryRM.getOpensAt().length() > 0) {
                String opensAt = deskSelectionCategoryRM.getOpensAt();
                String str = string + itemView.getResources().getString(R$string.desk_category_guest_services_closed_label_semicolon);
                this.open_hours_label.setText(str);
                this.opens_at_label.setText(itemView.getResources().getString(R$string.desk_category_guest_services_closed_hours, opensAt));
                this.opens_at_label.setVisibility(0);
                string = str + itemView.getResources().getString(R$string.desk_category_guest_services_closed_hours, opensAt);
            } else {
                this.open_hours_label.setText(string);
                this.opens_at_label.setVisibility(8);
            }
            itemView.setEnabled(false);
            configClosedActionButton(deskSelectionCategoryRM.getClosedAction(), itemView);
            initClosedHoursSectionAccessibility(itemView, deskSelectionCategoryRM, string, getAdapterPosition());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setupClosedCard$lambda$2(DeskSelectionCategoryDelegate deskSelectionCategoryDelegate, DeskSelectionCategoryRM deskSelectionCategoryRM, View view) {
            deskSelectionCategoryDelegate.listener.onCardCtaClicked(deskSelectionCategoryRM);
        }

        private final void configClosedActionButton(GuestServicesContacts.Section.ClosedAction closedAction, View itemView) {
            String action;
            if (closedAction != null && (action = closedAction.getAction()) != null && !StringsKt.isBlank(action)) {
                this.guest_services_chat_button.setVisibility(0);
                this.guest_services_chat_button.setText(closedAction.getTitle());
            } else {
                this.guest_services_chat_button.setVisibility(8);
            }
        }

        private final void setupOpenedCard(View itemView, final DeskSelectionCategoryRM deskSelectionCategoryRM) {
            final DeskSelectionCategoryDelegate deskSelectionCategoryDelegate = this.this$0;
            itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DeskSelectionCategoryDelegate.ViewHolder.setupOpenedCard$lambda$3(deskSelectionCategoryDelegate, deskSelectionCategoryRM, view);
                }
            });
            this.category_title.setTextColor(ContextCompat.getColor(itemView.getContext(), R$color.polaris_active_teal));
            this.desk_selection_category_container.setBackground(ContextCompat.getDrawable(itemView.getContext(), R$drawable.desk_selection_category_border));
            this.open_hours_label.setTextColor(ContextCompat.getColor(itemView.getContext(), R$color.luxlite_active_dark_blue));
            if (deskSelectionCategoryRM.getOperatingHours().length() == 0) {
                this.open_hours_label.setVisibility(8);
            } else {
                this.open_hours_label.setVisibility(0);
                this.open_hours_label.setText(deskSelectionCategoryRM.getOperatingHours());
            }
            this.guest_services_chat_button.setVisibility(8);
            this.opens_at_label.setVisibility(8);
            initOpenHoursSectionAccessibility(itemView, deskSelectionCategoryRM, getAdapterPosition());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setupOpenedCard$lambda$3(DeskSelectionCategoryDelegate deskSelectionCategoryDelegate, DeskSelectionCategoryRM deskSelectionCategoryRM, View view) {
            deskSelectionCategoryDelegate.listener.onCardClicked(deskSelectionCategoryRM);
        }

        private final void initOpenHoursSectionAccessibility(View view, DeskSelectionCategoryRM deskSelectionCategoryRM, int i) {
            view.setContentDescription(view.getResources().getString(R$string.accessibility_desk_category_guest_services_open_hours, deskSelectionCategoryRM.getTitle(), deskSelectionCategoryRM.getOperationHoursAccessibilityText(), deskSelectionCategoryRM.getSubtitle(), Integer.valueOf(i + 1), Integer.valueOf(deskSelectionCategoryRM.getGuestServicesContactSize())));
        }

        private final void initClosedHoursSectionAccessibility(View view, DeskSelectionCategoryRM deskSelectionCategoryRM, String str, int i) {
            view.setContentDescription(view.getResources().getString(R$string.accessibility_desk_category_guest_services_closed_hours, deskSelectionCategoryRM.getTitle(), str, deskSelectionCategoryRM.getSubtitle(), Integer.valueOf(i + 1), Integer.valueOf(deskSelectionCategoryRM.getGuestServicesContactSize())));
        }
    }

    /* JADX INFO: compiled from: DeskSelectionCategoryDelegate.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryDelegate$State;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "OPEN", "CLOSED", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum State {
        OPEN("OPEN"),
        CLOSED("CLOSED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        State(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }
}
