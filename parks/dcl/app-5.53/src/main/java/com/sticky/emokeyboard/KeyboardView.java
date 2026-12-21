package com.sticky.emokeyboard;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class KeyboardView extends LinearLayout {
    private AccessibilityManager accessibilityManager;
    private Integer mCurrentStateIndex;
    private FragmentManager mFragmentManager;
    private FrameLayout mFrameSend;
    private List<KeyboardState> mKeyboardStateList;
    private KeyboardStateListener mKeyboardStateListener;
    private ViewGroup mLayoutMessage;
    private LinearLayout mLnlIcons;
    private int mMessageViewBackground;
    private View mSendView;
    private int mSoftInputIcon;
    private TextView mTextMessageLabel;
    private final TextWatcher mTextWatcherChatMessage;
    private EmoKeyboardEditText mTxtMessage;
    private final View.OnClickListener mTxtMessageClickListener;
    private final View.OnFocusChangeListener mTxtMessageFocusListener;
    private final View.OnTouchListener mTxtMessageTouchListener;

    public interface KeyboardStateListener {
        void onShowKeyboardStateClick(KeyboardState keyboardState);

        void onShowSoftInputClick();
    }

    public abstract List<KeyboardState> buildKeyboardStateList();

    public KeyboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTxtMessageClickListener = new View.OnClickListener() { // from class: com.sticky.emokeyboard.KeyboardView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    if (KeyboardView.this.mFragmentManager.isDestroyed() || KeyboardView.this.mFragmentManager.getBackStackEntryCount() <= 0 || !KeyboardView.this.accessibilityManager.isEnabled()) {
                        if (KeyboardView.this.isKeyboardShown()) {
                            KeyboardView.this.hideSoftInput();
                            return;
                        }
                        return;
                    }
                    KeyboardView.this.mFragmentManager.popBackStack("keyboardTransaction", 1);
                } catch (Exception e) {
                    EmoKeyboardEditText.logException("Exception mTxtMessageClickListener " + e.getMessage(), e);
                }
            }
        };
        this.mTxtMessageTouchListener = new View.OnTouchListener() { // from class: com.sticky.emokeyboard.KeyboardView.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                try {
                    if (!KeyboardView.this.isKeyboardShown() || motionEvent.getAction() != 0) {
                        return false;
                    }
                    view.onTouchEvent(motionEvent);
                    KeyboardView.this.hideSoftInput();
                    return true;
                } catch (Exception e) {
                    EmoKeyboardEditText.logException("Exception mTxtMessageTouchListener " + e.getMessage(), e);
                    return false;
                }
            }
        };
        this.mTxtMessageFocusListener = new View.OnFocusChangeListener() { // from class: com.sticky.emokeyboard.KeyboardView.4
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    return;
                }
                try {
                    if (KeyboardView.this.isShown()) {
                        KeyboardView.this.hideKeyboards();
                    }
                } catch (Exception e) {
                    EmoKeyboardEditText.logException("Exception onFocusChange " + e.getMessage(), e);
                }
            }
        };
        this.mTextWatcherChatMessage = new TextWatcher() { // from class: com.sticky.emokeyboard.KeyboardView.6
            boolean isTextLabelSet;

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                try {
                    if (KeyboardView.this.getMessageEditText().getText().toString().length() > 0) {
                        if (this.isTextLabelSet) {
                            return;
                        }
                        KeyboardView.this.mTextMessageLabel.setVisibility(0);
                        KeyboardView.this.mTextMessageLabel.setText(KeyboardView.this.getMessageEditText().getHint());
                        this.isTextLabelSet = true;
                        return;
                    }
                    if (TextUtils.isEmpty(KeyboardView.this.getMessageEditText().getText()) && KeyboardView.this.getMessageEditText().getVisibility() == 0) {
                        KeyboardView.this.mTextMessageLabel.setText("");
                        KeyboardView.this.mTextMessageLabel.setVisibility(4);
                        this.isTextLabelSet = false;
                    }
                } catch (Exception e) {
                    EmoKeyboardEditText.logException("Exception afterTextChanged " + e.getMessage(), e);
                }
            }
        };
        init(context, attributeSet, i);
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.KeyboardView, i, 0);
            try {
                try {
                    this.mMessageViewBackground = typedArrayObtainStyledAttributes.getColor(R$styleable.KeyboardView_messageViewBackground, 0);
                    this.mSoftInputIcon = typedArrayObtainStyledAttributes.getResourceId(R$styleable.KeyboardView_softInputIcon, R$drawable.ic_soft_input);
                } catch (Exception e) {
                    EmoKeyboardEditText.logException("Exception init " + e.getMessage(), e);
                }
                typedArrayObtainStyledAttributes.recycle();
                setOrientation(1);
                ((Activity) getContext()).getWindow().setSoftInputMode(3);
                this.accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } catch (Exception e2) {
            EmoKeyboardEditText.logException("Exception init " + e2.getMessage(), e2);
        }
    }

    public List<KeyboardState> getKeyboardStateList() {
        return this.mKeyboardStateList;
    }

    public void setFragmentManager(FragmentManager fragmentManager) {
        try {
            this.mFragmentManager = fragmentManager;
            fragmentManager.addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: com.sticky.emokeyboard.KeyboardView.1
                public void onBackStackChanged() {
                    if (!KeyboardView.this.isKeyboardShown() || KeyboardView.this.mCurrentStateIndex == null) {
                        for (KeyboardState keyboardState : KeyboardView.this.mKeyboardStateList) {
                            keyboardState.getIconImage().setImageResource(keyboardState.getIcon());
                            keyboardState.getIconImage().setContentDescription(keyboardState.getContentDescription());
                        }
                        return;
                    }
                    KeyboardState keyboardState2 = (KeyboardState) KeyboardView.this.mKeyboardStateList.get(KeyboardView.this.mCurrentStateIndex.intValue());
                    keyboardState2.getIconImage().setImageResource(KeyboardView.this.mSoftInputIcon);
                    keyboardState2.getIconImage().setContentDescription(KeyboardView.this.getContext().getString(R$string.soft_input_content_description));
                }
            });
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception setFragmentManager " + e.getMessage(), e);
        }
    }

    public FragmentManager getFragmentManager() {
        return this.mFragmentManager;
    }

    public int getMessageViewBackground() {
        return this.mMessageViewBackground;
    }

    public void setMessageViewBackground(int i) {
        this.mMessageViewBackground = i;
    }

    public EditText getMessageEditText() {
        return this.mTxtMessage;
    }

    public View getSendView() {
        return this.mSendView;
    }

    public void setSendView(View view) {
        try {
            this.mSendView = view;
            this.mFrameSend.removeAllViews();
            this.mFrameSend.addView(this.mSendView);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception setSendView " + e.getMessage(), e);
        }
    }

    public void clearMessageText() {
        this.mTxtMessage.setText("");
    }

    public ViewGroup getMessageLayout() {
        return this.mLayoutMessage;
    }

    public KeyboardState getCurrentKeyboardState() {
        List<KeyboardState> list;
        Integer num = this.mCurrentStateIndex;
        if (num == null || (list = this.mKeyboardStateList) == null) {
            return null;
        }
        return list.get(num.intValue());
    }

    public void setKeyboardStateListener(KeyboardStateListener keyboardStateListener) {
        this.mKeyboardStateListener = keyboardStateListener;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        new KeyboardViewSavedState(parcelableOnSaveInstanceState).setCurrentStateIndex(this.mCurrentStateIndex);
        return parcelableOnSaveInstanceState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        try {
            if (parcelable instanceof KeyboardViewSavedState) {
                KeyboardViewSavedState keyboardViewSavedState = (KeyboardViewSavedState) parcelable;
                super.onRestoreInstanceState(keyboardViewSavedState.getSuperState());
                this.mCurrentStateIndex = keyboardViewSavedState.getCurrentStateIndex();
                return;
            }
            super.onRestoreInstanceState(parcelable);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception onRestoreInstanceState " + e.getMessage(), e);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            return;
        }
        try {
            hideSoftInput();
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception onWindowFocusChanged " + e.getMessage(), e);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        try {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.message_view, (ViewGroup) this, true);
            ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R$id.rel_message);
            this.mLayoutMessage = viewGroup;
            int i = this.mMessageViewBackground;
            if (i != 0) {
                viewGroup.setBackgroundColor(i);
            }
            this.mFrameSend = (FrameLayout) viewInflate.findViewById(R$id.frame_send);
            this.mSendView = viewInflate.findViewById(R$id.send);
            this.mTxtMessage = (EmoKeyboardEditText) viewInflate.findViewById(R$id.txt_message);
            this.mLnlIcons = (LinearLayout) viewInflate.findViewById(R$id.lnl_icons);
            this.mTxtMessage.setKeyboardOnTouchListener(this.mTxtMessageTouchListener);
            this.mTxtMessage.setOnClickListener(this.mTxtMessageClickListener);
            this.mTxtMessage.setKeyboardOnFocusChangeListener(this.mTxtMessageFocusListener);
            this.mTxtMessage.addTextChangedListener(this.mTextWatcherChatMessage);
            TextView textView = (TextView) viewInflate.findViewById(R$id.txt_message_label);
            this.mTextMessageLabel = textView;
            textView.setText(this.mTxtMessage.getHint());
            layoutKeyboardStates();
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception onFinishInflate " + e.getMessage(), e);
        }
    }

    protected void layoutKeyboardStates() {
        try {
            List<KeyboardState> listBuildKeyboardStateList = buildKeyboardStateList();
            this.mKeyboardStateList = listBuildKeyboardStateList;
            if (listBuildKeyboardStateList == null) {
                this.mKeyboardStateList = new LinkedList();
            }
            this.mCurrentStateIndex = null;
            LinearLayout linearLayout = this.mLnlIcons;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
                for (int i = 0; i < this.mKeyboardStateList.size(); i++) {
                    ImageView imageViewBuildStateIcon = buildStateIcon(i);
                    this.mLnlIcons.addView(imageViewBuildStateIcon);
                    imageViewBuildStateIcon.setImageResource(this.mKeyboardStateList.get(i).getIcon());
                }
            }
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception layoutKeyboardStates " + e.getMessage(), e);
        }
    }

    private ImageView buildStateIcon(final int i) {
        ImageView imageView = new ImageView(getContext());
        try {
            imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.keyboard_icon_padding);
            imageView.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.sticky.emokeyboard.KeyboardView.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    KeyboardView.this.onStateIconClick(i);
                }
            });
            KeyboardState keyboardState = this.mKeyboardStateList.get(i);
            imageView.setContentDescription(keyboardState.getContentDescription());
            keyboardState.setIconImage(imageView);
            return imageView;
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception buildStateIcon " + e.getMessage(), e);
            return imageView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStateIconClick(int i) {
        try {
            checkFragmentManager();
            this.mTxtMessage.requestFocus();
            KeyboardState keyboardState = this.mKeyboardStateList.get(i);
            hideKeyboards();
            if (isKeyboardShown()) {
                this.mCurrentStateIndex = null;
                showSoftInput();
                KeyboardStateListener keyboardStateListener = this.mKeyboardStateListener;
                if (keyboardStateListener != null) {
                    keyboardStateListener.onShowSoftInputClick();
                    return;
                }
                return;
            }
            this.mCurrentStateIndex = Integer.valueOf(i);
            hideSoftInput();
            this.mFragmentManager.beginTransaction().setCustomAnimations(R$anim.slide_in_up, R$anim.slide_out_down).replace(R$id.frame_emo_keyboard, keyboardState.getKeyboardFragment()).addToBackStack("keyboardTransaction").commit();
            KeyboardStateListener keyboardStateListener2 = this.mKeyboardStateListener;
            if (keyboardStateListener2 != null) {
                keyboardStateListener2.onShowKeyboardStateClick(keyboardState);
            }
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception onStateIconClick " + e.getMessage(), e);
        }
    }

    private void showSoftInput() {
        try {
            ((InputMethodManager) getContext().getSystemService("input_method")).toggleSoftInput(2, 1);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception showSoftInput " + e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideSoftInput() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            }
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception hideSoftInput " + e.getMessage(), e);
        }
    }

    private void checkFragmentManager() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("EmoKeyboardView fragmentManager is null, set it by using setFragmentManager(FragmentManager) method");
        }
    }

    public void hideKeyboards() {
        try {
            FragmentManager fragmentManager = this.mFragmentManager;
            if (fragmentManager == null || fragmentManager.isDestroyed()) {
                return;
            }
            this.mFragmentManager.popBackStack("keyboardTransaction", 1);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception hideKeyboards " + e.getMessage(), e);
        }
    }

    public void hideCurrentKeyboard() {
        try {
            if (isKeyboardShown()) {
                hideKeyboards();
            } else {
                hideSoftInput();
            }
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception hideCurrentKeyboard " + e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isKeyboardShown() {
        return this.mFragmentManager.findFragmentById(R$id.frame_emo_keyboard) != null;
    }
}
