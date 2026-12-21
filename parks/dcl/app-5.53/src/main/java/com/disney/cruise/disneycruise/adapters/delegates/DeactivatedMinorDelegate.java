package com.disney.cruise.disneycruise.adapters.delegates;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DeactivatedMinorDelegate implements Delegate<ViewHolder, ChatContact> {
    private final OnInteractionListener listener;
    private final MyAccountAnalytics myAccountAnalytics;

    public interface OnInteractionListener {
        void onActivateGuest(ChatContact chatContact);
    }

    public DeactivatedMinorDelegate(MyAccountAnalytics myAccountAnalytics, OnInteractionListener listener) {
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
        private final Switch deactivationSwitch;
        private final CompoundButton.OnCheckedChangeListener onGuestDeactivationChangedListener;
        private final Button requestNewPinButton;
        private final LinearLayout switchContainer;

        /* JADX INFO: renamed from: com.disney.cruise.disneycruise.adapters.delegates.DeactivatedMinorDelegate$ViewHolder$1, reason: invalid class name */
        class AnonymousClass1 implements CompoundButton.OnCheckedChangeListener {
            AnonymousClass1() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, final boolean isChecked) {
                String string;
                ViewHolder.this.requestNewPinButton.setVisibility(isChecked ? 8 : 0);
                Context context = buttonView.getContext();
                if (isChecked) {
                    string = context.getString(R$string.my_account_accessibility_pin_switch_enabled);
                } else {
                    string = context.getString(R$string.my_account_accessibility_pin_switch_disabled);
                }
                ViewHolder.this.switchContainer.setContentDescription(string);
                ViewHolder.this.updateSwitchAccessibilityClickDescription();
                if (isChecked) {
                    return;
                }
                DeactivatedMinorDelegate.this.myAccountAnalytics.trackActivateGuestAction();
                ViewHolder.this.requestNewPinButton.sendAccessibilityEvent(4);
                ViewHolder.this.requestNewPinButton.getHandler().post(new Runnable() { // from class: com.disney.cruise.disneycruise.adapters.delegates.DeactivatedMinorDelegate$ViewHolder$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onCheckedChanged$0();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onCheckedChanged$0() {
                ViewHolder.this.requestNewPinButton.sendAccessibilityEvent(8);
            }
        }

        public ViewHolder(ViewGroup parent) {
            super(parent);
            this.onGuestDeactivationChangedListener = new AnonymousClass1();
            LinearLayout linearLayout = (LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deactivation_switch_container);
            this.switchContainer = linearLayout;
            linearLayout.setVisibility(0);
            this.deactivationSwitch = (Switch) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deactivation_switch);
            this.requestNewPinButton = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.request_new_pin_button);
        }

        @Override // com.disney.cruise.disneycruise.adapters.delegates.BaseMinorViewHolder
        public void bind(final ChatContact contact) {
            super.bind(contact);
            this.requestNewPinButton.setVisibility(8);
            this.deactivationSwitch.setOnCheckedChangeListener(null);
            this.deactivationSwitch.setChecked(true);
            this.deactivationSwitch.setOnCheckedChangeListener(this.onGuestDeactivationChangedListener);
            this.requestNewPinButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.DeactivatedMinorDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(contact, view);
                }
            });
            this.switchContainer.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.my_account_accessibility_pin_switch_enabled));
            this.switchContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.DeactivatedMinorDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$1(view);
                }
            });
            updateSwitchAccessibilityClickDescription();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(ChatContact chatContact, View view) {
            DeactivatedMinorDelegate.this.myAccountAnalytics.trackRequestNewPermissionPinAction();
            DeactivatedMinorDelegate.this.listener.onActivateGuest(chatContact);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1(View view) {
            Switch r0 = this.deactivationSwitch;
            r0.setChecked(!r0.isChecked());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateSwitchAccessibilityClickDescription() {
            this.switchContainer.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.cruise.disneycruise.adapters.delegates.DeactivatedMinorDelegate.ViewHolder.2
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View v, AccessibilityNodeInfo info) {
                    String string;
                    super.onInitializeAccessibilityNodeInfo(v, info);
                    if (ViewHolder.this.deactivationSwitch.isChecked()) {
                        string = v.getContext().getString(R$string.accessibility_deactivate);
                    } else {
                        string = v.getContext().getString(R$string.accessibility_activate);
                    }
                    info.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), string));
                }
            });
        }
    }
}
