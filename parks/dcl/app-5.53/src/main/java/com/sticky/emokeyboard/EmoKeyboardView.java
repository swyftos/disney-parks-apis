package com.sticky.emokeyboard;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import com.sticky.emokeyboard.continuous.ContinuousKeyboardFragment;
import com.sticky.emokeyboard.paginated.StickerKeyboardFragment;
import disney.com.stickies.lib.EmoMain;
import disney.com.stickies.lib.beans.Emo;
import disney.com.stickies.lib.beans.Sticker;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class EmoKeyboardView extends KeyboardView {
    private final View.OnClickListener mBackspaceClickListener;
    private int mCategoryBackground;
    private int mCategoryIndicatorColor;
    private boolean mEmoEnabled;
    private int mEmoIcon;
    private final KeyboardState.KeyboardCreator mEmoKeyboardCreator;
    private int mKeyboardBackground;
    private int mKeyboardControlsBackground;
    private int mKeyboardRowCount;
    private Sticker mLastPickedSticker;
    private final View.OnClickListener mOnClickSendListener;
    private OnEmoClickListener mOnEmoClickListener;
    private OnSendListener mOnSendListener;
    private OnStickerClickListener mOnStickerClickListener;
    private final View.OnClickListener mReturnClickListener;
    private boolean mStickerEnabled;
    private int mStickerIcon;
    private final KeyboardState.KeyboardCreator mStickerKeyboardCreator;
    private final View.OnClickListener mWhitespaceClickListener;

    public interface OnEmoClickListener {
        void onEmoClick(Emo emo);
    }

    public interface OnSendListener {
        void onSendMessage(Spannable spannable);

        void onSendSticker(Sticker sticker);
    }

    public interface OnStickerClickListener {
        void onPreviewClick(Sticker sticker);

        void onStickerClick(Sticker sticker);
    }

    public EmoKeyboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EmoKeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBackspaceClickListener = new View.OnClickListener() { // from class: com.sticky.emokeyboard.EmoKeyboardView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EmoKeyboardView.this.getMessageEditText().dispatchKeyEvent(new KeyEvent(0, 67));
            }
        };
        this.mReturnClickListener = new View.OnClickListener() { // from class: com.sticky.emokeyboard.EmoKeyboardView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EmoKeyboardView.this.appendToMessageEditText("\n");
            }
        };
        this.mWhitespaceClickListener = new View.OnClickListener() { // from class: com.sticky.emokeyboard.EmoKeyboardView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EmoKeyboardView.this.appendToMessageEditText(" ");
            }
        };
        this.mOnClickSendListener = new View.OnClickListener() { // from class: com.sticky.emokeyboard.EmoKeyboardView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EmoKeyboardView.this.onSendClick();
            }
        };
        this.mEmoKeyboardCreator = new KeyboardState.KeyboardCreator() { // from class: com.sticky.emokeyboard.EmoKeyboardView.5
            @Override // com.sticky.emokeyboard.KeyboardState.KeyboardCreator
            public Fragment onKeyboardCreate() {
                return new ContinuousKeyboardFragment().setBackspaceClickListener(EmoKeyboardView.this.mBackspaceClickListener).setReturnClickListener(EmoKeyboardView.this.mReturnClickListener).setWhitespaceClickListener(EmoKeyboardView.this.mWhitespaceClickListener).setCategoryIndicatorColor(EmoKeyboardView.this.mCategoryIndicatorColor).setCategoryBackgroundColor(EmoKeyboardView.this.mCategoryBackground).setKeyboardControlsBackground(EmoKeyboardView.this.mKeyboardControlsBackground).setKeyboardBackgroundColor(EmoKeyboardView.this.mKeyboardBackground).setEmoRowCount(EmoKeyboardView.this.mKeyboardRowCount).setEmoKeyboardListener(new OnEmoClickListener() { // from class: com.sticky.emokeyboard.EmoKeyboardView.5.1
                    @Override // com.sticky.emokeyboard.EmoKeyboardView.OnEmoClickListener
                    public void onEmoClick(Emo emo) {
                        try {
                            EmoKeyboardView.this.appendToMessageEditText(emo.getSpannable(0.7f, 0));
                            if (EmoKeyboardView.this.mOnEmoClickListener != null) {
                                EmoKeyboardView.this.mOnEmoClickListener.onEmoClick(emo);
                            }
                        } catch (Exception e) {
                            EmoKeyboardEditText.logException("Exception onEmoClick " + e.getMessage(), e);
                        }
                    }
                });
            }
        };
        this.mStickerKeyboardCreator = new KeyboardState.KeyboardCreator() { // from class: com.sticky.emokeyboard.EmoKeyboardView.6
            @Override // com.sticky.emokeyboard.KeyboardState.KeyboardCreator
            public Fragment onKeyboardCreate() {
                StickerKeyboardFragment stickerKeyboardFragment = new StickerKeyboardFragment();
                try {
                    stickerKeyboardFragment.setBackspaceClickListener(EmoKeyboardView.this.mBackspaceClickListener);
                    stickerKeyboardFragment.setReturnClickListener(EmoKeyboardView.this.mReturnClickListener);
                    stickerKeyboardFragment.setWhitespaceClickListener(EmoKeyboardView.this.mWhitespaceClickListener);
                    stickerKeyboardFragment.setOnStickerClickListener(new OnStickerClickListener() { // from class: com.sticky.emokeyboard.EmoKeyboardView.6.1
                        @Override // com.sticky.emokeyboard.EmoKeyboardView.OnStickerClickListener
                        public void onStickerClick(Sticker sticker) {
                            try {
                                EmoKeyboardView.this.mLastPickedSticker = sticker;
                                if (EmoKeyboardView.this.mOnStickerClickListener != null) {
                                    EmoKeyboardView.this.mOnStickerClickListener.onStickerClick(sticker);
                                }
                            } catch (Exception e) {
                                EmoKeyboardEditText.logException("Exception onStickerClick " + e.getMessage(), e);
                            }
                        }

                        @Override // com.sticky.emokeyboard.EmoKeyboardView.OnStickerClickListener
                        public void onPreviewClick(Sticker sticker) {
                            try {
                                if (EmoKeyboardView.this.mOnStickerClickListener != null) {
                                    EmoKeyboardView.this.mOnStickerClickListener.onPreviewClick(EmoKeyboardView.this.mLastPickedSticker);
                                }
                                EmoKeyboardView.this.onSendClick();
                            } catch (Exception e) {
                                EmoKeyboardEditText.logException("Exception onPreviewClick " + e.getMessage(), e);
                            }
                        }
                    });
                    return stickerKeyboardFragment;
                } catch (Exception e) {
                    EmoKeyboardEditText.logException("Exception onKeyboardCreate " + e.getMessage(), e);
                    return stickerKeyboardFragment;
                }
            }
        };
        init(context, attributeSet, i);
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.EmoKeyboardView, i, 0);
        try {
            this.mKeyboardBackground = typedArrayObtainStyledAttributes.getColor(R$styleable.EmoKeyboardView_keyboardBackground, 0);
            this.mCategoryBackground = typedArrayObtainStyledAttributes.getColor(R$styleable.EmoKeyboardView_categoryStripBackground, 0);
            this.mKeyboardRowCount = typedArrayObtainStyledAttributes.getInt(R$styleable.EmoKeyboardView_keyboardRowCount, 0);
            this.mCategoryIndicatorColor = typedArrayObtainStyledAttributes.getColor(R$styleable.EmoKeyboardView_categoryStripIndicatorColor, 0);
            this.mEmoEnabled = typedArrayObtainStyledAttributes.getBoolean(R$styleable.EmoKeyboardView_emoEnabled, true);
            this.mStickerEnabled = typedArrayObtainStyledAttributes.getBoolean(R$styleable.EmoKeyboardView_stickerEnabled, true);
            this.mEmoIcon = typedArrayObtainStyledAttributes.getResourceId(R$styleable.EmoKeyboardView_emoIcon, R$drawable.ic_mickey);
            this.mStickerIcon = typedArrayObtainStyledAttributes.getResourceId(R$styleable.EmoKeyboardView_stickerIcon, R$drawable.ic_disney);
            this.mKeyboardControlsBackground = typedArrayObtainStyledAttributes.getColor(R$styleable.EmoKeyboardView_keyboardControlsBackground, 0);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception init " + e.getMessage(), e);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setEmoEnabled(boolean z) {
        boolean z2 = this.mEmoEnabled != z;
        this.mEmoEnabled = z;
        adjustKeyboardStates(z, z2);
    }

    public void setStickerEnabled(boolean z) {
        try {
            boolean z2 = this.mStickerEnabled != z;
            this.mStickerEnabled = z;
            adjustKeyboardStates(z, z2);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception setStickerEnabled " + e.getMessage(), e);
        }
    }

    private void adjustKeyboardStates(boolean z, boolean z2) {
        if (!z) {
            try {
                hideKeyboards();
            } catch (Exception e) {
                EmoKeyboardEditText.logException("Exception adjustKeyboardStates " + e.getMessage(), e);
                return;
            }
        }
        if (z2) {
            layoutKeyboardStates();
        }
    }

    public int getKeyboardBackground() {
        return this.mKeyboardBackground;
    }

    public void setKeyboardBackground(int i) {
        this.mKeyboardBackground = i;
    }

    public int getCategoryBackground() {
        return this.mCategoryBackground;
    }

    public void setCategoryBackground(int i) {
        this.mCategoryBackground = i;
    }

    public int getCategoryIndicatorColor() {
        return this.mCategoryIndicatorColor;
    }

    public void setCategoryIndicatorColor(int i) {
        this.mCategoryIndicatorColor = i;
    }

    public int getKeyboardControlsBackground() {
        return this.mKeyboardControlsBackground;
    }

    public void setKeyboardControlsBackground(int i) {
        this.mKeyboardControlsBackground = i;
    }

    public int getKeyboardGridSpanCount() {
        return this.mKeyboardRowCount;
    }

    public void setKeyboardGridSpanCount(int i) {
        this.mKeyboardRowCount = i;
    }

    public void setOnEmoClickListener(OnEmoClickListener onEmoClickListener) {
        this.mOnEmoClickListener = onEmoClickListener;
    }

    public void setOnStickerClickListener(OnStickerClickListener onStickerClickListener) {
        this.mOnStickerClickListener = onStickerClickListener;
    }

    public void setOnSendListener(OnSendListener onSendListener) {
        this.mOnSendListener = onSendListener;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        throw new UnsupportedOperationException("Can't set OnClickListener to EmoKeyboardView");
    }

    @Override // com.sticky.emokeyboard.KeyboardView
    public void setSendView(View view) {
        super.setSendView(view);
        view.setOnClickListener(this.mOnClickSendListener);
    }

    public void appendToMessageEditText(CharSequence charSequence) {
        try {
            EditText messageEditText = getMessageEditText();
            messageEditText.getText().insert(messageEditText.getSelectionStart(), charSequence);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception appendToMessageEditText " + e.getMessage(), e);
        }
    }

    @Override // com.sticky.emokeyboard.KeyboardView
    public List<KeyboardState> buildKeyboardStateList() {
        LinkedList linkedList = new LinkedList();
        try {
            if (EmoMain.isInitialized()) {
                if (this.mEmoEnabled) {
                    linkedList.add(buildEmoKeyboardState());
                }
                if (this.mStickerEnabled) {
                    linkedList.add(buildStickerKeyboardState());
                }
            }
            return linkedList;
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception buildKeyboardStateList " + e.getMessage(), e);
            return linkedList;
        }
    }

    private KeyboardState buildEmoKeyboardState() {
        KeyboardState keyboardState = new KeyboardState();
        try {
            keyboardState.setId(1);
            keyboardState.setIcon(this.mEmoIcon);
            keyboardState.setKeyboardCreator(this.mEmoKeyboardCreator);
            keyboardState.setContentDescription(getContext().getString(R$string.emo_keyboard_content_description));
            return keyboardState;
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception buildEmoKeyboardState " + e.getMessage(), e);
            return keyboardState;
        }
    }

    private KeyboardState buildStickerKeyboardState() {
        KeyboardState keyboardState = new KeyboardState();
        try {
            keyboardState.setId(2);
            keyboardState.setIcon(this.mStickerIcon);
            keyboardState.setKeyboardCreator(this.mStickerKeyboardCreator);
            return keyboardState;
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception buildStickerKeyboardState " + e.getMessage(), e);
            return keyboardState;
        }
    }

    @Override // com.sticky.emokeyboard.KeyboardView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        try {
            getSendView().setOnClickListener(this.mOnClickSendListener);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception onFinishInflate " + e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSendClick() {
        try {
            if (this.mLastPickedSticker != null) {
                sendSticker();
            } else {
                sendEmo();
            }
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception onSendClick " + e.getMessage(), e);
        }
    }

    private void sendEmo() {
        try {
            if (TextUtils.isEmpty(getMessageEditText().getText())) {
                return;
            }
            OnSendListener onSendListener = this.mOnSendListener;
            if (onSendListener != null) {
                onSendListener.onSendMessage(getMessageEditText().getText());
            }
            clearMessageText();
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception sendEmo " + e.getMessage(), e);
        }
    }

    private void sendSticker() {
        try {
            ((StickerKeyboardFragment) getCurrentKeyboardState().getKeyboardFragment()).dismissPreview();
            OnSendListener onSendListener = this.mOnSendListener;
            if (onSendListener != null) {
                onSendListener.onSendSticker(this.mLastPickedSticker);
            }
            this.mLastPickedSticker = null;
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception sendSticker " + e.getMessage(), e);
        }
    }
}
