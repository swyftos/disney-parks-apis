package com.disney.wdpro.ticket_sales_managers.activities;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketAssignModel;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.google.common.base.s;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class AssignTicketIntentHelper {
    private static final String ORDER_FORM_EXTRA = "order_form_extra";
    private static final String SELECTED_FRIEND_EXTRA = "selected_friend_extra";
    private static final String TICKET_ASSIGN_MODEL_EXTRA = "ticket_assign_model_extra";
    private static final String TICKET_INDEX_EXTRA = "ticket_index_extra";

    private AssignTicketIntentHelper() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static Intent constructIntent(Context context, Class<?> cls, TicketOrderForm ticketOrderForm, TicketAssignModel ticketAssignModel) {
        s.t(ticketOrderForm, "Ticket Order Form cannot be null");
        s.t(ticketAssignModel, "Ticket Assign Model cannot be null");
        Intent intent = new Intent(context, cls);
        intent.putExtra(ORDER_FORM_EXTRA, (Serializable) ticketOrderForm);
        intent.putExtra(TICKET_ASSIGN_MODEL_EXTRA, (Serializable) ticketAssignModel);
        return intent;
    }

    public static Intent constructResultIntent(int i, UserDataContainer userDataContainer) {
        s.t(userDataContainer, "Friend cannot be null");
        Intent intent = new Intent();
        intent.putExtra(TICKET_INDEX_EXTRA, i);
        intent.putExtra(SELECTED_FRIEND_EXTRA, (Serializable) userDataContainer);
        return intent;
    }

    public static UserDataContainer getSelectedFriendFromResult(Intent intent) {
        return intent.getSerializableExtra(SELECTED_FRIEND_EXTRA);
    }

    public static TicketAssignModel getTicketAssignModelFromIntent(Intent intent) {
        s.t(intent, "Intent == null");
        TicketAssignModel serializableExtra = intent.getSerializableExtra(TICKET_ASSIGN_MODEL_EXTRA);
        s.t(serializableExtra, "TicketAssignModel from intent is null");
        return serializableExtra;
    }

    public static int getTicketIndexFromResult(Intent intent) {
        return intent.getIntExtra(TICKET_INDEX_EXTRA, -1);
    }

    public static TicketOrderForm getTicketOrderFormFromIntent(Intent intent) {
        s.t(intent, "Intent == null");
        TicketOrderForm serializableExtra = intent.getSerializableExtra(ORDER_FORM_EXTRA);
        s.t(serializableExtra, "TicketOrderForm from intent is null");
        return serializableExtra;
    }
}
