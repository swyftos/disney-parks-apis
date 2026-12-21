package com.disney.cruise.disneycruise.adapters.delegates;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.disney.cruise.disneycruise.utils.AccessibilityUtils;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ActiveMinorDelegate implements Delegate<ViewHolder, ChatContact> {
    private final OnInteractionListener listener;
    private final MyAccountAnalytics myAccountAnalytics;

    public interface OnInteractionListener {
        void onDeactivateGuest(ChatContact chatContact);
    }

    public ActiveMinorDelegate(MyAccountAnalytics myAccountAnalytics, OnInteractionListener listener) {
        this.myAccountAnalytics = myAccountAnalytics;
        this.listener = listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, ChatContact contact) {
        holder.bind(contact);
    }

    public class ViewHolder extends BaseMinorViewHolder {
        private ChatContact contact;
        private final Switch deactivationSwitch;
        private final CompoundButton.OnCheckedChangeListener onGuestDeactivationChangedListener;
        private final LinearLayout switchContainer;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(CompoundButton compoundButton, boolean z) {
            if (z) {
                showConfirmGuestDeactivationDialog();
            }
        }

        public ViewHolder(ViewGroup parent) {
            super(parent);
            this.onGuestDeactivationChangedListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.ActiveMinorDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    this.f$0.lambda$new$0(compoundButton, z);
                }
            };
            LinearLayout linearLayout = (LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deactivation_switch_container);
            this.switchContainer = linearLayout;
            linearLayout.setVisibility(0);
            this.deactivationSwitch = (Switch) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deactivation_switch);
        }

        @Override // com.disney.cruise.disneycruise.adapters.delegates.BaseMinorViewHolder
        public void bind(final ChatContact contact) {
            super.bind(contact);
            this.contact = contact;
            changeSwitchStateSilently(false);
            this.switchContainer.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.my_account_accessibility_pin_switch_disabled));
            this.switchContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.ActiveMinorDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$1(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1(View view) {
            Switch r0 = this.deactivationSwitch;
            r0.setChecked(!r0.isChecked());
        }

        private void showConfirmGuestDeactivationDialog() {
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            AlertDialog.Builder builder = new AlertDialog.Builder(((RecyclerView.ViewHolder) this).itemView.getContext());
            String string = context.getString(R$string.chat_deactivate_guest_confirmation_title);
            builder.setTitle(string);
            builder.setMessage(context.getString(R$string.minor_activation_deactivation_dialog_message, this.contact.getNickname()));
            builder.setPositiveButton(R$string.minor_activation_deactivation_dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.ActiveMinorDelegate$ViewHolder$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.lambda$showConfirmGuestDeactivationDialog$2(dialogInterface, i);
                }
            });
            builder.setNegativeButton(R$string.minor_activation_deactivation_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.ActiveMinorDelegate$ViewHolder$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.lambda$showConfirmGuestDeactivationDialog$3(dialogInterface, i);
                }
            });
            builder.setCancelable(false);
            AccessibilityUtils.setDialogTitleContentDescription(builder.show(), string);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$showConfirmGuestDeactivationDialog$2(DialogInterface dialogInterface, int i) {
            ActiveMinorDelegate.this.myAccountAnalytics.trackDeactivateGuestAction();
            ActiveMinorDelegate.this.listener.onDeactivateGuest(this.contact);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$showConfirmGuestDeactivationDialog$3(DialogInterface dialogInterface, int i) {
            changeSwitchStateSilently(false);
        }

        private void changeSwitchStateSilently(boolean checked) {
            this.deactivationSwitch.setOnCheckedChangeListener(null);
            this.deactivationSwitch.setChecked(checked);
            this.deactivationSwitch.setOnCheckedChangeListener(this.onGuestDeactivationChangedListener);
        }
    }
}
