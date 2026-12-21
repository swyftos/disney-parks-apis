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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

            /* JADX WARN: Type inference failed for: r1v1, types: [android.widget.TextView, com.go.disney.disneycruise.chat.presentation.views.ChatAutoCompleteTextView] */
            /* JADX WARN: Type inference failed for: r4v1, types: [android.widget.TextView, com.go.disney.disneycruise.chat.presentation.views.ChatAutoCompleteTextView] */
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Contact contact;
                if (start == 0 || before <= count || (contact = (Contact) ChatAutoCompleteTextView.this.contactList.get(this.deletedNickname)) == null) {
                    return;
                }
                Editable text = ChatAutoCompleteTextView.this.getText();
                ?? r4 = ChatAutoCompleteTextView.this;
                r4.removeTextChangedListener(((ChatAutoCompleteTextView) r4).textWatcher);
                text.replace(this.deletedNicknamePosition, ChatAutoCompleteTextView.this.getSelectionEnd(), "");
                ChatAutoCompleteTextView.this.setText(text);
                ChatAutoCompleteTextView.this.listener.onContactUnSelected(contact);
                ?? r1 = ChatAutoCompleteTextView.this;
                r1.addTextChangedListener(((ChatAutoCompleteTextView) r1).textWatcher);
            }
        };
        init();
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    /* JADX WARN: Multi-variable type inference failed */
    private void createChip(Contact contact) {
        int length;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) getText());
        TextView textView = (TextView) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R$layout.view_chat_contact_chip, (ViewGroup) null);
        textView.setText(contact.getNickname());
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        textView.layout(0, 0, textView.getMeasuredWidth(), textView.getMeasuredHeight());
        BitmapDrawable chipBitmapDrawable = getChipBitmapDrawable(textView);
        int iLastIndexOf = spannableStringBuilder.toString().lastIndexOf(contact.getNickname());
        if (iLastIndexOf >= 0 && (length = contact.getNickname().length() + iLastIndexOf + 1) <= spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(new ImageSpan(chipBitmapDrawable), iLastIndexOf, length, 33);
            setText(spannableStringBuilder);
        }
    }

    private Bitmap createChipBitmap(TextView textView) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(textView.getMeasuredWidth(), textView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(-textView.getScrollX(), -textView.getScrollY());
        textView.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BitmapDrawable getChipBitmapDrawable(TextView textView) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), createChipBitmap(textView));
        bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
        return bitmapDrawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setContactList(List<Contact> contacts) {
        this.contactList.clear();
        setText("");
        for (Contact contact : contacts) {
            setText(getText().append((CharSequence) contact.getNickname()).append((CharSequence) AnalyticsConstants.ANALYTICS_DELIMITER).append((CharSequence) " "));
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
