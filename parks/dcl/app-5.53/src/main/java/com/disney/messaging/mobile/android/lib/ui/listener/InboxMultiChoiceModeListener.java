package com.disney.messaging.mobile.android.lib.ui.listener;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.AbsListView;
import android.widget.ListView;
import com.disney.messaging.mobile.android.lib.R$id;
import com.disney.messaging.mobile.android.lib.R$menu;
import com.disney.messaging.mobile.android.lib.R$string;
import com.disney.messaging.mobile.android.lib.ui.adapter.InboxAdapter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class InboxMultiChoiceModeListener implements AbsListView.MultiChoiceModeListener {
    private InboxAdapter adapter;
    private String confirmationMessage;
    private String confirmationNegativeBttn;
    private String confirmationPositiveBttn;
    private Context context;
    private Boolean domainReadOnly;
    private ListView listView;
    private Menu menu;
    private String selectedTxt;
    private boolean markAsIconSet = false;
    private String confirmationTitle = String.valueOf(R$string.inbox_multichoice_delete_confirmation_title);

    public InboxMultiChoiceModeListener(ListView listView, InboxAdapter inboxAdapter, Boolean bool, Context context) {
        this.listView = listView;
        this.adapter = inboxAdapter;
        this.domainReadOnly = bool;
        this.context = context;
        getStrings();
    }

    private void getStrings() {
        this.selectedTxt = this.context.getResources().getString(R$string.inbox_multichoice_selected);
        this.confirmationTitle = this.context.getResources().getString(R$string.inbox_multichoice_delete_confirmation_title);
        this.confirmationMessage = this.context.getResources().getString(R$string.inbox_multichoice_confirmation_msg);
        this.confirmationPositiveBttn = this.context.getResources().getString(R$string.inbox_multichoice_selected_positive_bttn);
        this.confirmationNegativeBttn = this.context.getResources().getString(R$string.inbox_multichoice_negative_bttn);
    }

    @Override // android.widget.AbsListView.MultiChoiceModeListener
    public void onItemCheckedStateChanged(ActionMode actionMode, int i, long j, boolean z) {
        refreshCheckCount(actionMode);
        this.adapter.toggleSelection(i);
        setMarkAsIconVisibility();
    }

    private void refreshCheckCount(ActionMode actionMode) {
        actionMode.setTitle(this.listView.getCheckedItemCount() + " " + this.selectedTxt);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        actionMode.getMenuInflater().inflate(R$menu.inbox, menu);
        this.menu = menu;
        return true;
    }

    private void setMarkAsIconVisibility() {
        boolean firstSelectedValue = this.adapter.getFirstSelectedValue();
        if (this.markAsIconSet) {
            return;
        }
        setIcon(firstSelectedValue);
    }

    private void setIcon(boolean z) {
        if (z) {
            this.menu.findItem(R$id.markAsUnread).setVisible(true);
        } else {
            this.menu.findItem(R$id.markAsRead).setVisible(true);
        }
        this.markAsIconSet = true;
    }

    private void hideDeleteButtonIfItemIsReadOnly(MenuItem menuItem) {
        menuItem.setVisible(!this.domainReadOnly.booleanValue());
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        hideDeleteButtonIfItemIsReadOnly(menu.findItem(R$id.delete));
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.delete) {
            createConfirmationDeleteDialog(actionMode);
            return true;
        }
        if (menuItem.getItemId() != R$id.markAsUnread && menuItem.getItemId() != R$id.markAsRead) {
            return false;
        }
        markAs(actionMode);
        return true;
    }

    private void markAs(ActionMode actionMode) {
        this.adapter.markMessagesAs();
        actionMode.finish();
    }

    private void createConfirmationDeleteDialog(final ActionMode actionMode) {
        new AlertDialog.Builder(this.listView.getContext()).setTitle(this.confirmationTitle).setMessage(this.confirmationMessage).setPositiveButton(this.confirmationPositiveBttn, new DialogInterface.OnClickListener() { // from class: com.disney.messaging.mobile.android.lib.ui.listener.InboxMultiChoiceModeListener.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                InboxMultiChoiceModeListener.this.adapter.removeSelectedMessages();
                actionMode.finish();
            }
        }).setNegativeButton(this.confirmationNegativeBttn, new DialogInterface.OnClickListener() { // from class: com.disney.messaging.mobile.android.lib.ui.listener.InboxMultiChoiceModeListener.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        }).create().show();
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        InboxAdapter inboxAdapter = this.adapter;
        if (inboxAdapter != null) {
            inboxAdapter.clearSelection();
            this.markAsIconSet = false;
        }
    }
}
