package com.disney.messaging.mobile.android.lib.ui.adapter;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.disney.messaging.mobile.android.lib.R$drawable;
import com.disney.messaging.mobile.android.lib.R$id;
import com.disney.messaging.mobile.android.lib.R$layout;
import com.disney.messaging.mobile.android.lib.R$string;
import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.manager.UmInboxManager;
import com.disney.messaging.mobile.android.lib.manager.UmManagerProvider;
import com.disney.messaging.mobile.android.lib.model.Paginable;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.disney.messaging.mobile.android.lib.model.inbox.InboxMessageHeader;
import com.disney.messaging.mobile.android.lib.model.inbox.InboxPage;
import com.disney.messaging.mobile.android.lib.ui.util.InflaterUtils;
import com.disney.messaging.mobile.android.lib.ui.util.UIUtils;
import com.disney.messaging.mobile.android.lib.util.Callbacks;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class InboxAdapter extends InfiniteScrollAdapter<InboxMessageHeader> {
    private Context context;
    private boolean firstSelectedValue;
    private String inboxDomainId;
    private UmInboxManager inboxManager;
    private DialogInterface.OnClickListener multiActionFailClickListener;
    private SparseBooleanArray selectedPositions;

    public InboxAdapter(Context context, DialogInterface.OnClickListener onClickListener, String str) {
        super(context, R$layout.row_inbox_header);
        this.inboxManager = UmManagerProvider.getUmInboxManager();
        this.context = context;
        this.multiActionFailClickListener = onClickListener;
        this.inboxDomainId = str;
        this.selectedPositions = new SparseBooleanArray();
    }

    public boolean getFirstSelectedValue() {
        return this.firstSelectedValue;
    }

    @Override // com.disney.messaging.mobile.android.lib.ui.adapter.InfiniteScrollAdapter
    public View getCustomView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = InflaterUtils.inflateInboxRow(this.context, viewGroup);
            viewHolder = new ViewHolder(view);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.setData((InboxMessageHeader) getItem(i), this.selectedPositions.get(i));
        viewHolder.setEnvelopeClickListener(i, (ListView) viewGroup);
        return view;
    }

    @Override // com.disney.messaging.mobile.android.lib.ui.adapter.InfiniteScrollAdapter
    protected void fetchPage(int i, Callback<Paginable<InboxMessageHeader>> callback) {
        Callback<InboxPage> callbackCast = Callbacks.cast(callback);
        if (isDomainDefined()) {
            this.inboxManager.fetchInboxList(this.inboxDomainId, i, callbackCast);
        } else {
            this.inboxManager.fetchInboxList(i, callbackCast);
        }
    }

    public void toggleSelection(int i) {
        boolean z = this.selectedPositions.get(i);
        this.selectedPositions.put(i, !z);
        saveValueIfFirstSelection(z);
        notifyDataSetChanged();
    }

    private void saveValueIfFirstSelection(boolean z) {
        if (this.selectedPositions.size() != 1 || z) {
            return;
        }
        this.firstSelectedValue = getSelectedMessagesHeaders().get(0).isRead();
    }

    public void clearSelection() {
        this.selectedPositions.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static View.OnClickListener getEnvelopeClickListener(final int i, final ListView listView) {
        return new View.OnClickListener() { // from class: com.disney.messaging.mobile.android.lib.ui.adapter.InboxAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ListView listView2 = listView;
                int i2 = i;
                listView2.setItemChecked(i2, !listView2.isItemChecked(i2));
            }
        };
    }

    private List<String> getSelectedMessagesIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getCount(); i++) {
            if (this.selectedPositions.get(i)) {
                arrayList.add(((InboxMessageHeader) getItem(i)).getId());
            }
        }
        return arrayList;
    }

    private List<InboxMessageHeader> getSelectedMessagesHeaders() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getCount(); i++) {
            if (this.selectedPositions.get(i)) {
                arrayList.add((InboxMessageHeader) getItem(i));
            }
        }
        return arrayList;
    }

    public void removeSelectedMessages() {
        UIUtils.showPleaseWaitDialog(this.context);
        List<String> selectedMessagesIds = getSelectedMessagesIds();
        Callback<Void> multipleDeletionCallback = getMultipleDeletionCallback(getSelectedMessagesHeaders());
        if (isDomainDefined()) {
            this.inboxManager.deleteMessages(this.inboxDomainId, selectedMessagesIds, multipleDeletionCallback);
        } else {
            this.inboxManager.deleteMessages(selectedMessagesIds, multipleDeletionCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMultipleActionError(String str) {
        UIUtils.showDialog(this.context.getResources().getString(R$string.error_dialog_title), str, this.context, this.multiActionFailClickListener);
    }

    public void removeMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Callback<Void> deletionCallback = getDeletionCallback(str);
        if (isDomainDefined()) {
            this.inboxManager.deleteMessage(this.inboxDomainId, str, deletionCallback);
        } else {
            this.inboxManager.deleteMessage(str, deletionCallback);
        }
    }

    public void markMessagesAs() {
        UIUtils.showPleaseWaitDialog(this.context);
        List<String> selectedMessagesIds = getSelectedMessagesIds();
        List<InboxMessageHeader> selectedMessagesHeaders = getSelectedMessagesHeaders();
        boolean z = !this.firstSelectedValue;
        Callback<Void> multipleMarkAsCallback = getMultipleMarkAsCallback(selectedMessagesHeaders, z);
        if (isDomainDefined()) {
            this.inboxManager.markMessages(this.inboxDomainId, selectedMessagesIds, z, multipleMarkAsCallback);
        } else {
            this.inboxManager.markMessages(selectedMessagesIds, z, multipleMarkAsCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InboxMessageHeader findMessage(String str) {
        for (InboxMessageHeader inboxMessageHeader : getItems()) {
            if (str.equals(inboxMessageHeader.getId())) {
                return inboxMessageHeader;
            }
        }
        return null;
    }

    private Callback<Void> getMultipleDeletionCallback(final List<InboxMessageHeader> list) {
        return new Callback<Void>() { // from class: com.disney.messaging.mobile.android.lib.ui.adapter.InboxAdapter.2
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(Void r3) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InboxAdapter.this.remove((InboxMessageHeader) it.next());
                }
                UIUtils.dismissPleaseWaitDialog();
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError umError) {
                String string = InboxAdapter.this.context.getResources().getString(R$string.error_delete);
                UIUtils.dismissPleaseWaitDialog();
                InboxAdapter.this.showMultipleActionError(string);
            }
        };
    }

    private Callback<Void> getMultipleMarkAsCallback(final List<InboxMessageHeader> list, final boolean z) {
        return new Callback<Void>() { // from class: com.disney.messaging.mobile.android.lib.ui.adapter.InboxAdapter.3
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(Void r3) {
                for (InboxMessageHeader inboxMessageHeader : list) {
                    inboxMessageHeader.markAs(z);
                    InboxAdapter.this.refreshRow(inboxMessageHeader);
                }
                UIUtils.dismissPleaseWaitDialog();
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError umError) {
                String string = InboxAdapter.this.context.getResources().getString(R$string.error_markAs);
                UIUtils.dismissPleaseWaitDialog();
                InboxAdapter.this.showMultipleActionError(string);
            }
        };
    }

    public void refreshRow(InboxMessageHeader inboxMessageHeader) {
        int position = getPosition(inboxMessageHeader);
        remove(getItem(position));
        insert(inboxMessageHeader, position);
    }

    private Callback<Void> getDeletionCallback(final String str) {
        return new Callback<Void>() { // from class: com.disney.messaging.mobile.android.lib.ui.adapter.InboxAdapter.4
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(Void r2) {
                InboxMessageHeader inboxMessageHeaderFindMessage = InboxAdapter.this.findMessage(str);
                if (inboxMessageHeaderFindMessage != null) {
                    InboxAdapter.this.remove(inboxMessageHeaderFindMessage);
                }
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError umError) {
                InboxAdapter.this.showMultipleActionError(InboxAdapter.this.context.getResources().getString(R$string.error_delete));
            }
        };
    }

    public static class ViewHolder {
        TextView dateTextView;
        TextView fromTextView;
        ImageView iconImageView;
        TextView subjectTextView;

        public ViewHolder(View view) {
            this.fromTextView = (TextView) view.findViewById(R$id.fromTextView);
            this.subjectTextView = (TextView) view.findViewById(R$id.subjectTextView);
            this.dateTextView = (TextView) view.findViewById(R$id.dateTextView);
            this.iconImageView = (ImageView) view.findViewById(R$id.icon);
        }

        public void setData(InboxMessageHeader inboxMessageHeader, boolean z) {
            this.fromTextView.setText(inboxMessageHeader.getSender());
            this.subjectTextView.setText(inboxMessageHeader.getSubject());
            this.dateTextView.setText(inboxMessageHeader.getRelativeTimeSpan());
            if (inboxMessageHeader.isRead()) {
                setReadStyle();
            } else {
                setUnreadStyle();
            }
            if (z) {
                setSelectedStyle();
            }
        }

        public void setEnvelopeClickListener(int i, ListView listView) {
            this.iconImageView.setOnClickListener(InboxAdapter.getEnvelopeClickListener(i, listView));
        }

        private void setSelectedStyle() {
            setBackgroundColor(Color.parseColor("#cfe9f3"));
            this.iconImageView.setImageResource(R$drawable.messageselected);
        }

        private void setUnreadStyle() {
            this.fromTextView.setTypeface(null, 1);
            this.subjectTextView.setTypeface(null, 1);
            this.iconImageView.setImageResource(R$drawable.envelopeclose);
            setBackgroundColor(Color.parseColor("#FFFFFF"));
        }

        private void setReadStyle() {
            this.fromTextView.setTypeface(null, 0);
            this.subjectTextView.setTypeface(null, 0);
            this.iconImageView.setImageResource(R$drawable.envelopeopen);
            setBackgroundColor(Color.parseColor("#eeeeee"));
        }

        private void setBackgroundColor(int i) {
            ((View) this.iconImageView.getParent()).setBackgroundColor(i);
        }
    }

    private boolean isDomainDefined() {
        return this.inboxDomainId != null;
    }
}
