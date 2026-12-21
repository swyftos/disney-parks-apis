package com.disney.cruise.disneycruise.adapters;

import com.disney.cruise.disneycruise.adapters.delegates.ActiveMinorDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.DeactivatedMinorDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.InactiveMinorDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.MinorActivationHeaderDelegate;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PermissionPinsAdapter extends MultiViewTypeAdapter implements ActiveMinorDelegate.OnInteractionListener, DeactivatedMinorDelegate.OnInteractionListener {
    private final OnChangeGuestStateListener listener;

    public interface OnChangeGuestStateListener {
        void onActivateGuest(ChatContact chatContact);

        void onDeactivateGuest(ChatContact chatContact);
    }

    public PermissionPinsAdapter(MyAccountAnalytics myAccountAnalytics, OnChangeGuestStateListener listener, boolean pushNotificationsEnabled) {
        this.listener = listener;
        putDelegate(ViewType.PER_PIN_HEADER.ordinal(), new MinorActivationHeaderDelegate(pushNotificationsEnabled));
        putDelegate(ViewType.PER_PIN_ACTIVE.ordinal(), new ActiveMinorDelegate(myAccountAnalytics, this));
        putDelegate(ViewType.PER_PIN_INACTIVE.ordinal(), new InactiveMinorDelegate());
        putDelegate(ViewType.PER_PIN_DEACTIVATED.ordinal(), new DeactivatedMinorDelegate(myAccountAnalytics, this));
    }

    public void setChatContacts(List<ChatContact> chatContacts) {
        clearItemList();
        addItem(ViewType.PER_PIN_HEADER.ordinal(), (Object) null);
        for (ChatContact chatContact : chatContacts) {
            int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$onboard$data$guest$model$AccountStatus[AccountStatus.findByStatus(chatContact.getStatus()).ordinal()];
            if (i == 1) {
                addItem(ViewType.PER_PIN_ACTIVE.ordinal(), chatContact);
            } else if (i == 2 || i == 3) {
                addItem(ViewType.PER_PIN_INACTIVE.ordinal(), chatContact);
            } else if (i == 4) {
                addItem(ViewType.PER_PIN_DEACTIVATED.ordinal(), chatContact);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.adapters.PermissionPinsAdapter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$onboard$data$guest$model$AccountStatus;

        static {
            int[] iArr = new int[AccountStatus.values().length];
            $SwitchMap$com$go$disney$disneycruise$onboard$data$guest$model$AccountStatus = iArr;
            try {
                iArr[AccountStatus.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$onboard$data$guest$model$AccountStatus[AccountStatus.INACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$onboard$data$guest$model$AccountStatus[AccountStatus.NOT_ACTIVATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$onboard$data$guest$model$AccountStatus[AccountStatus.DEACTIVATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.DeactivatedMinorDelegate.OnInteractionListener
    public void onActivateGuest(ChatContact chatContact) {
        this.listener.onActivateGuest(chatContact);
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.ActiveMinorDelegate.OnInteractionListener
    public void onDeactivateGuest(ChatContact chatContact) {
        this.listener.onDeactivateGuest(chatContact);
    }
}
