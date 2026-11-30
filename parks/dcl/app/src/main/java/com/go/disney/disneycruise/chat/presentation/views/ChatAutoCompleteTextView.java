package com.go.disney.disneycruise.chat.presentation.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.MultiAutoCompleteTextView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.chat.R$dimen;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ChatAutoCompleteTextView extends AppCompatMultiAutoCompleteTextView implements AdapterView.OnItemClickListener {
    private HashMap<String, Contact> contactList;
    private OnContactSelectedListener listener;
    private TextWatcher textWatcher;

    public interface OnContactSelectedListener {
        void onContactSelected(Contact contact);

        void onContactUnSelected(Contact contact);
    }

    public ChatAutoCompleteTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.contactList = new LinkedHashMap();
        this.textWatcher = new TextWatcher() { // from class: com.go.disney.disneycruise.chat.presentation.views.ChatAutoCompleteTextView.1
            String deletedNickname;
            int deletedNicknamePosition;

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                if (start == 0 || after >= count) {
                    return;
                }
                String strTrim = ChatAutoCompleteTextView.this.getText().subSequence(0, ChatAutoCompleteTextView.this.getSelectionEnd()).toString().trim();
                String strSubstring = strTrim.substring(0, strTrim.length() - 1);
                int iLastIndexOf = strSubstring.lastIndexOf(AnalyticsConstants.ANALYTICS_DELIMITER) + 1;
                this.deletedNicknamePosition = iLastIndexOf;
                this.deletedNickname = strSubstring.substring(iLastIndexOf).trim();
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Contact contact;
                if (start == 0 || before <= count || (contact = (Contact) ChatAutoCompleteTextView.this.contactList.get(this.deletedNickname)) == null) {
                    return;
                }
                Editable text = ChatAutoCompleteTextView.this.getText();
                ChatAutoCompleteTextView chatAutoCompleteTextView = ChatAutoCompleteTextView.this;
                chatAutoCompleteTextView.removeTextChangedListener(chatAutoCompleteTextView.textWatcher);
                text.replace(this.deletedNicknamePosition, ChatAutoCompleteTextView.this.getSelectionEnd(), "");
                ChatAutoCompleteTextView.this.setText(text);
                ChatAutoCompleteTextView.this.listener.onContactUnSelected(contact);
                ChatAutoCompleteTextView chatAutoCompleteTextView2 = ChatAutoCompleteTextView.this;
                chatAutoCompleteTextView2.addTextChangedListener(chatAutoCompleteTextView2.textWatcher);
            }
        };
        init();
    }

    private void init() {
        setInputType(16384);
        setTokenizer(new MultiAutoCompleteTextView.CommaTokenizer());
        setDropDownVerticalOffset(0);
        setDropDownHorizontalOffset(getResources().getDimensionPixelOffset(R$dimen.chat_autocomplete_drop_down_horizontal_offset));
        setDropDownWidth(-1);
        if (((AccessibilityManager) getContext().getSystemService("accessibility")).isEnabled()) {
            setDropDownHeight(-1);
        }
        setOnItemClickListener(this);
        addTextChangedListener(this.textWatcher);
    }

    public void setContactSelectedListener(OnContactSelectedListener listener) {
        this.listener = listener;
    }

    private void createChip(Contact contact) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) getText());
        TextView textView = (TextView) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R$layout.view_chat_contact_chip, (ViewGroup) null);
        textView.setText(contact.getNickname());
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        textView.layout(0, 0, textView.getMeasuredWidth(), textView.getMeasuredHeight());
        createChipBitmap(textView);
        BitmapDrawable chipBitmapDrawable = getChipBitmapDrawable(textView);
        int iLastIndexOf = spannableStringBuilder.toString().lastIndexOf(contact.getNickname());
        spannableStringBuilder.setSpan(new ImageSpan(chipBitmapDrawable), iLastIndexOf, contact.getNickname().length() + iLastIndexOf + 1, 33);
        setText(spannableStringBuilder);
    }

    private BitmapDrawable getChipBitmapDrawable(TextView textView) {
        Bitmap bitmapCopy = textView.getDrawingCache().copy(Bitmap.Config.ARGB_8888, true);
        textView.destroyDrawingCache();
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmapCopy);
        bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
        return bitmapDrawable;
    }

    private void createChipBitmap(TextView textView) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(textView.getWidth(), textView.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        bitmapCreateBitmap.recycle();
        canvas.translate(-textView.getScrollX(), -textView.getScrollY());
        textView.draw(canvas);
        textView.setDrawingCacheEnabled(true);
    }

    public void setContactList(List<Contact> contacts) {
        this.contactList.clear();
        setText("");
        for (Contact contact : contacts) {
            setText(getText().append((CharSequence) contact.getNickname()).append(AnalyticsConstants.ANALYTICS_DELIMITER).append(" "));
            createChip(contact);
            setSelection(getText().length());
            this.contactList.put(contact.getNickname(), contact);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Contact contact = (Contact) parent.getItemAtPosition(position);
        OnContactSelectedListener onContactSelectedListener = this.listener;
        if (onContactSelectedListener != null) {
            onContactSelectedListener.onContactSelected(contact);
        }
    }
}
