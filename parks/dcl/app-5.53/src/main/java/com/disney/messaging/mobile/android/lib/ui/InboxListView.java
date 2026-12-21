package com.disney.messaging.mobile.android.lib.ui;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.disney.messaging.mobile.android.lib.model.errors.NoInboxDomainIdError;
import com.disney.messaging.mobile.android.lib.model.inbox.InboxMessageHeader;
import com.disney.messaging.mobile.android.lib.ui.adapter.InboxAdapter;
import com.disney.messaging.mobile.android.lib.ui.adapter.InfiniteScrollAdapter;
import com.disney.messaging.mobile.android.lib.ui.listener.InboxMultiChoiceModeListener;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class InboxListView extends PaginatedListView<InboxMessageHeader> {
    private static InboxAdapter inboxAdapter;
    private Boolean domainReadOnly;
    private String inboxDomainId;
    private String noInboxDomainError;

    @Override // com.disney.messaging.mobile.android.lib.ui.PaginatedListView
    protected InfiniteScrollAdapter<InboxMessageHeader> createAdapter() {
        inboxAdapter = new InboxAdapter(getContext(), getMultiDeleteErrorClickListener(), this.inboxDomainId);
        return getInboxAdapter();
    }

    @Override // com.disney.messaging.mobile.android.lib.ui.PaginatedListView, com.disney.messaging.mobile.android.lib.ui.listener.PageFetchedListener
    public void onFetchError(RuntimeException runtimeException) {
        if (runtimeException instanceof NoInboxDomainIdError) {
            setEmptyText(this.noInboxDomainError);
            loaded();
        } else {
            super.onFetchError(runtimeException);
        }
    }

    private AdapterView.OnItemClickListener getItemClickListener() {
        return new AdapterView.OnItemClickListener() { // from class: com.disney.messaging.mobile.android.lib.ui.InboxListView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                InboxMessageHeader inboxMessageHeader = (InboxMessageHeader) InboxListView.getInboxAdapter().getItem(i);
                inboxMessageHeader.markAsRead();
                InboxListView.getInboxAdapter().getView(i, view, adapterView);
                InboxMessageDetailActivity.start(InboxListView.this.getContext(), InboxListView.this.inboxDomainId, inboxMessageHeader.getId(), inboxMessageHeader.getSubject(), InboxListView.this.domainReadOnly.booleanValue(), InboxListView.getInboxAdapter().getPosition(inboxMessageHeader));
            }
        };
    }

    public static InboxAdapter getInboxAdapter() {
        return inboxAdapter;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        super.setAdapter(listAdapter);
        if (listAdapter != null) {
            InboxMultiChoiceModeListener inboxMultiChoiceModeListener = new InboxMultiChoiceModeListener(this, getInboxAdapter(), this.domainReadOnly, getContext());
            AdapterView.OnItemClickListener itemClickListener = getItemClickListener();
            setChoiceMode(3);
            setMultiChoiceModeListener(inboxMultiChoiceModeListener);
            setOnItemClickListener(itemClickListener);
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dismissContextualActionBar();
    }

    public void dismissContextualActionBar() {
        setChoiceMode(0);
        setChoiceMode(3);
    }

    private DialogInterface.OnClickListener getMultiDeleteErrorClickListener() {
        return new DialogInterface.OnClickListener() { // from class: com.disney.messaging.mobile.android.lib.ui.InboxListView.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
                InboxListView.super.load();
            }
        };
    }

    public void setInboxDomainId(String str) {
        this.inboxDomainId = str;
    }
}
