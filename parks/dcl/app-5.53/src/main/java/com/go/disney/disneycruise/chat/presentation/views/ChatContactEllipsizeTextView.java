package com.go.disney.disneycruise.chat.presentation.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.go.disney.disneycruise.chat.utils.ChatUtils;
import com.google.android.gms.common.util.CollectionUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatContactEllipsizeTextView extends AppCompatTextView {
    private OnChatContactEllipsizeTextViewListener chatContactEllipsizeTextViewListener;
    private List<String> contactList;

    public interface OnChatContactEllipsizeTextViewListener {
        void onBuildTextException(StringIndexOutOfBoundsException exception, Map<String, Object> attributes);
    }

    public ChatContactEllipsizeTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init() {
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.go.disney.disneycruise.chat.presentation.views.ChatContactEllipsizeTextView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.f$0.lambda$init$0(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        buildText();
    }

    public void setChatContactEllipsizeTextViewListener(OnChatContactEllipsizeTextViewListener chatContactEllipsizeTextViewListener) {
        this.chatContactEllipsizeTextViewListener = chatContactEllipsizeTextViewListener;
    }

    public void setContactList(List<String> contactList) {
        if (CollectionUtils.isEmpty(contactList)) {
            return;
        }
        this.contactList = contactList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void buildText() {
        String strJoinList;
        if (CollectionUtils.isEmpty(this.contactList)) {
            return;
        }
        if (this.contactList.size() > 1) {
            if (getLayout() != null) {
                try {
                    strJoinList = ChatUtils.getEllipsizeText(this.contactList, getPaint(), getMeasuredWidth());
                } catch (StringIndexOutOfBoundsException e) {
                    HashMap map = new HashMap();
                    map.put("selectedContactsNicknames", this.contactList.toString());
                    map.put("selectedContactsNicknamesTextWidth", Integer.valueOf(getMeasuredWidth()));
                    OnChatContactEllipsizeTextViewListener onChatContactEllipsizeTextViewListener = this.chatContactEllipsizeTextViewListener;
                    if (onChatContactEllipsizeTextViewListener != null) {
                        onChatContactEllipsizeTextViewListener.onBuildTextException(e, map);
                    }
                    strJoinList = ChatUtils.joinList(this.contactList);
                }
            } else {
                strJoinList = null;
            }
        } else {
            strJoinList = this.contactList.get(0);
        }
        setText(strJoinList);
    }
}
