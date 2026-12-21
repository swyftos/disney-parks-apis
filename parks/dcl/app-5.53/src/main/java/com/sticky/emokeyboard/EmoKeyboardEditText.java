package com.sticky.emokeyboard;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.Editable;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import disney.com.stickies.lib.EmoMain;
import disney.com.stickies.lib.parser.EmoParser;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public class EmoKeyboardEditText extends EditText {
    private View.OnFocusChangeListener mKeyboardOnFocusChangeListener;
    private View.OnTouchListener mKeyboardOnTouchListener;

    public static void logError(String str) {
    }

    public static void logMessage(String str) {
    }

    public EmoKeyboardEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    protected void setKeyboardOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.mKeyboardOnFocusChangeListener = onFocusChangeListener;
        super.setOnFocusChangeListener(onFocusChangeListener);
    }

    protected void setKeyboardOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mKeyboardOnTouchListener = onTouchListener;
        super.setOnTouchListener(onTouchListener);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (hasFocus() && isEnabled() && getInputType() != 0) {
            return new EmoInputConnection(super.onCreateInputConnection(editorInfo), true);
        }
        return null;
    }

    @Override // android.view.View
    public void setOnTouchListener(final View.OnTouchListener onTouchListener) {
        super.setOnTouchListener(new View.OnTouchListener() { // from class: com.sticky.emokeyboard.EmoKeyboardEditText.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                boolean zOnTouch = EmoKeyboardEditText.this.mKeyboardOnTouchListener != null ? EmoKeyboardEditText.this.mKeyboardOnTouchListener.onTouch(view, motionEvent) : false;
                View.OnTouchListener onTouchListener2 = onTouchListener;
                if (onTouchListener2 != null) {
                    onTouchListener2.onTouch(view, motionEvent);
                }
                return zOnTouch;
            }
        });
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(final View.OnFocusChangeListener onFocusChangeListener) {
        super.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.sticky.emokeyboard.EmoKeyboardEditText.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                try {
                    if (EmoKeyboardEditText.this.mKeyboardOnFocusChangeListener != null) {
                        EmoKeyboardEditText.this.mKeyboardOnFocusChangeListener.onFocusChange(view, z);
                    }
                    View.OnFocusChangeListener onFocusChangeListener2 = onFocusChangeListener;
                    if (onFocusChangeListener2 != null) {
                        onFocusChangeListener2.onFocusChange(view, z);
                    }
                } catch (Exception e) {
                    EmoKeyboardEditText.logException("Exception setOnFocusChangeListener " + e.getMessage(), e);
                }
            }
        });
    }

    public class SpanHolder {
        private int end;
        private ImageSpan imageSpan;
        private int start;
        private String text = "";
        boolean selected = false;

        public SpanHolder() {
        }

        public void setImageSpan(ImageSpan imageSpan) {
            this.imageSpan = imageSpan;
        }

        public int getStart() {
            return this.start;
        }

        public void setStart(int i) {
            this.start = i;
        }

        public int getEnd() {
            return this.end;
        }

        public void setEnd(int i) {
            this.end = i;
        }

        public String getText() {
            return this.text;
        }

        public void setText(String str) {
            this.text = str;
        }

        public void setSelected(boolean z) {
            this.selected = z;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0152 A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:16:0x0123, B:18:0x012d, B:20:0x013d, B:25:0x014c, B:27:0x0152, B:29:0x0160, B:31:0x0169, B:33:0x016f, B:35:0x0175, B:42:0x01c7, B:44:0x0206, B:49:0x0211, B:52:0x0217, B:54:0x023f, B:36:0x019c, B:38:0x01a5, B:40:0x01ab, B:55:0x0248, B:59:0x0269, B:61:0x026f, B:63:0x0275, B:65:0x0291, B:66:0x0296, B:67:0x02be, B:68:0x0352), top: B:72:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0160 A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:16:0x0123, B:18:0x012d, B:20:0x013d, B:25:0x014c, B:27:0x0152, B:29:0x0160, B:31:0x0169, B:33:0x016f, B:35:0x0175, B:42:0x01c7, B:44:0x0206, B:49:0x0211, B:52:0x0217, B:54:0x023f, B:36:0x019c, B:38:0x01a5, B:40:0x01ab, B:55:0x0248, B:59:0x0269, B:61:0x026f, B:63:0x0275, B:65:0x0291, B:66:0x0296, B:67:0x02be, B:68:0x0352), top: B:72:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0167  */
    /* JADX WARN: Code duplicated, block: B:36:0x019c A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:16:0x0123, B:18:0x012d, B:20:0x013d, B:25:0x014c, B:27:0x0152, B:29:0x0160, B:31:0x0169, B:33:0x016f, B:35:0x0175, B:42:0x01c7, B:44:0x0206, B:49:0x0211, B:52:0x0217, B:54:0x023f, B:36:0x019c, B:38:0x01a5, B:40:0x01ab, B:55:0x0248, B:59:0x0269, B:61:0x026f, B:63:0x0275, B:65:0x0291, B:66:0x0296, B:67:0x02be, B:68:0x0352), top: B:72:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x01a5 A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:16:0x0123, B:18:0x012d, B:20:0x013d, B:25:0x014c, B:27:0x0152, B:29:0x0160, B:31:0x0169, B:33:0x016f, B:35:0x0175, B:42:0x01c7, B:44:0x0206, B:49:0x0211, B:52:0x0217, B:54:0x023f, B:36:0x019c, B:38:0x01a5, B:40:0x01ab, B:55:0x0248, B:59:0x0269, B:61:0x026f, B:63:0x0275, B:65:0x0291, B:66:0x0296, B:67:0x02be, B:68:0x0352), top: B:72:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x01c7 A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:16:0x0123, B:18:0x012d, B:20:0x013d, B:25:0x014c, B:27:0x0152, B:29:0x0160, B:31:0x0169, B:33:0x016f, B:35:0x0175, B:42:0x01c7, B:44:0x0206, B:49:0x0211, B:52:0x0217, B:54:0x023f, B:36:0x019c, B:38:0x01a5, B:40:0x01ab, B:55:0x0248, B:59:0x0269, B:61:0x026f, B:63:0x0275, B:65:0x0291, B:66:0x0296, B:67:0x02be, B:68:0x0352), top: B:72:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x023a  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x01c7, please report this as an issue */
    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        boolean z;
        int iMax;
        int iMin;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        SpanHolder spanHolder;
        try {
            ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            int length = getEditableText().length();
            int length2 = getEditableText().length();
            Editable text = getText();
            String string = text.toString();
            if (isFocused()) {
                int selectionStart = getSelectionStart();
                int selectionEnd = getSelectionEnd();
                iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
                int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
                iMin = Math.min(selectionStart, selectionEnd);
                int iMax3 = Math.max(selectionStart, selectionEnd);
                logError("emo. original. selStart = " + selectionStart + ", selEnd = " + selectionEnd);
                logError("emo. original. oldMin = " + iMin + ", oldMax = " + iMax3);
                logError("emo. original. selection_min = " + iMin + ", selection_max = " + iMax3);
                length2 = iMax2;
                length = iMax3;
            } else {
                iMax = 0;
                iMin = 0;
            }
            CharSequence charSequenceSubSequence = text.toString().subSequence(iMax, length2);
            charSequenceSubSequence.toString();
            logError("emo. oldtext = " + charSequenceSubSequence.toString());
            if (charSequenceSubSequence.toString().startsWith(")(")) {
                iMin++;
            }
            int i6 = iMin;
            ArrayList<SpanHolder> arrayList = new ArrayList<>();
            logMessage("wholetext = " + string);
            char[] charArray = string.toCharArray();
            int length3 = charArray.length;
            String str2 = "";
            int i7 = 0;
            String strValueOf = "";
            String strValueOf2 = strValueOf;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            z = true;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            while (true) {
                String str3 = str2;
                if (i7 >= length3) {
                    break;
                }
                try {
                    char c = charArray[i7];
                    int i14 = i10 + 1;
                    if (strValueOf.isEmpty()) {
                        i2 = length3;
                        i3 = i7;
                        if (String.valueOf(c).equals("(")) {
                            strValueOf = String.valueOf(c);
                            i4 = i14;
                        }
                        if (strValueOf.isEmpty()) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            if (String.valueOf(c).equals(")")) {
                                strValueOf2 = String.valueOf(c);
                                i12 = i14;
                            }
                        }
                        if (strValueOf.isEmpty() && !strValueOf2.isEmpty()) {
                            String strSubstring = string.substring(i4, i12 + 1);
                            str = strValueOf;
                            ImageSpan imageSpanFromText = EmoParser.getEmoInstance().getImageSpanFromText(strSubstring, 0.7f);
                            i13++;
                            spanHolder = new SpanHolder();
                            spanHolder.setImageSpan(imageSpanFromText);
                            spanHolder.setStart(i4);
                            spanHolder.setEnd(i14);
                            spanHolder.setText(strSubstring);
                        } else {
                            str = strValueOf;
                            spanHolder = null;
                            if (str.isEmpty() && strValueOf2.isEmpty()) {
                                i13++;
                                SpanHolder spanHolder2 = new SpanHolder();
                                spanHolder2.setImageSpan(null);
                                spanHolder2.setStart(i14);
                                spanHolder2.setEnd(i5 + 2);
                                spanHolder2.setText(String.valueOf(c));
                                spanHolder = spanHolder2;
                            }
                        }
                        if (spanHolder != null) {
                            arrayList.add(spanHolder);
                            logError("emo. term. i = " + i14 + ", start = " + spanHolder.getStart() + ", end = " + spanHolder.getEnd() + ", term = " + spanHolder.getText());
                            if (i6 >= spanHolder.getStart() && i6 <= spanHolder.getEnd()) {
                                i8 = i13;
                            }
                            if (i9 == -1 && i5 + 2 >= length) {
                                i9 = i13;
                            }
                            logError("emo. term. fromTerm = " + i8 + ", toTerm = " + i9);
                            i11 = -1;
                            i12 = -1;
                            strValueOf = str3;
                            strValueOf2 = strValueOf;
                        } else {
                            i11 = i4;
                            strValueOf = str;
                        }
                        i7 = i3 + 1;
                        i10 = i14;
                        str2 = str3;
                        length3 = i2;
                    } else {
                        i2 = length3;
                        i3 = i7;
                    }
                    i4 = i11;
                    if (strValueOf.isEmpty()) {
                        i5 = i10;
                        if (String.valueOf(c).equals(")")) {
                            strValueOf2 = String.valueOf(c);
                            i12 = i14;
                        }
                    } else {
                        i5 = i10;
                    }
                    if (strValueOf.isEmpty()) {
                        str = strValueOf;
                        spanHolder = null;
                        if (str.isEmpty()) {
                            i13++;
                            SpanHolder spanHolder3 = new SpanHolder();
                            spanHolder3.setImageSpan(null);
                            spanHolder3.setStart(i14);
                            spanHolder3.setEnd(i5 + 2);
                            spanHolder3.setText(String.valueOf(c));
                            spanHolder = spanHolder3;
                        }
                    } else {
                        str = strValueOf;
                        spanHolder = null;
                        if (str.isEmpty()) {
                            i13++;
                            SpanHolder spanHolder4 = new SpanHolder();
                            spanHolder4.setImageSpan(null);
                            spanHolder4.setStart(i14);
                            spanHolder4.setEnd(i5 + 2);
                            spanHolder4.setText(String.valueOf(c));
                            spanHolder = spanHolder4;
                        }
                    }
                    if (spanHolder != null) {
                        arrayList.add(spanHolder);
                        logError("emo. term. i = " + i14 + ", start = " + spanHolder.getStart() + ", end = " + spanHolder.getEnd() + ", term = " + spanHolder.getText());
                        if (i6 >= spanHolder.getStart()) {
                            i8 = i13;
                        }
                        if (i9 == -1) {
                            i9 = i13;
                        }
                        logError("emo. term. fromTerm = " + i8 + ", toTerm = " + i9);
                        i11 = -1;
                        i12 = -1;
                        strValueOf = str3;
                        strValueOf2 = strValueOf;
                    } else {
                        i11 = i4;
                        strValueOf = str;
                    }
                    i7 = i3 + 1;
                    i10 = i14;
                    str2 = str3;
                    length3 = i2;
                } catch (Exception e) {
                    e = e;
                    logException("Exception COPIED " + e.getMessage(), e);
                    return z;
                }
            }
            logError("emo. fromTerm = " + i8 + ", toTerm = " + i9);
            switch (i) {
                case R.id.selectAll:
                    super.onTextContextMenuItem(i);
                    return z;
                case R.id.cut:
                    super.onTextContextMenuItem(i);
                    String customizedText = getCustomizedText(arrayList, i6, length, i8, i9);
                    logError("emo. CUT newtext = " + customizedText);
                    int iIndexOf = string.indexOf(customizedText);
                    int length4 = customizedText.length() + iIndexOf;
                    String strSubstring2 = string.substring(0, iIndexOf);
                    String strSubstring3 = string.substring(length4, string.length());
                    logError("emo. CUT remaining start = " + iIndexOf + ", end = " + length4);
                    StringBuilder sb = new StringBuilder();
                    sb.append("emo. CUT remaining text = ");
                    sb.append(strSubstring2);
                    sb.append(strSubstring3);
                    logError(sb.toString());
                    setText(EmoMain.emoCodeToCharSequence(strSubstring2 + strSubstring3, 0.7f));
                    setSelection(getText().length());
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("newtext", customizedText));
                    return z;
                case R.id.copy:
                    super.onTextContextMenuItem(i);
                    String customizedText2 = getCustomizedText(arrayList, i6, length, i8, i9);
                    logError("emo. COPIED newtext = " + customizedText2);
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("newtext", customizedText2));
                    return z;
                case R.id.paste:
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() > 0) {
                        getText().insert(getSelectionStart(), EmoMain.emoCodeToCharSequence(primaryClip.getItemAt(0).getText(), 0.7f));
                        return true;
                    }
                    super.onTextContextMenuItem(i);
                    return z;
                default:
                    return z;
            }
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    private String getCustomizedText(ArrayList<SpanHolder> arrayList, int i, int i2, int i3, int i4) {
        StringBuilder sb = new StringBuilder();
        try {
            logError("emo. spans count = " + arrayList.size());
            int i5 = -1;
            for (SpanHolder spanHolder : arrayList) {
                i5++;
                spanHolder.getText().length();
                boolean z = i5 >= i3 && i5 <= i4;
                if (z) {
                    spanHolder.setSelected(true);
                    sb.append(spanHolder.getText());
                }
                logMessage("emo. ti = " + i5 + ", text: " + spanHolder.getText() + " --> match = " + z);
            }
        } catch (Exception e) {
            logError("Exception COPIED " + e.getMessage());
            e.printStackTrace();
        }
        return sb.toString();
    }

    private class EmoInputConnection extends InputConnectionWrapper {
        public EmoInputConnection(InputConnection inputConnection, boolean z) {
            super(inputConnection, z);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int i, int i2) {
            if (i == 1 && i2 == 0) {
                try {
                    return sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67));
                } catch (Exception e) {
                    EmoKeyboardEditText.logException("Exception deleteSurroundingText " + e.getMessage(), e);
                }
            }
            return super.deleteSurroundingText(i, i2);
        }
    }

    public static void logException(String str, Exception exc) {
        LogInstrumentation.e("EMOKEYBOARD", str + ". " + exc.getMessage());
        exc.printStackTrace();
    }
}
