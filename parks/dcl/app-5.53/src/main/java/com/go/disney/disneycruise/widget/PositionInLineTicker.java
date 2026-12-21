package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.util.RandomEmojiFactory;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PositionInLineTicker extends LinearLayout {

    @Inject
    protected AppMetricsHelper appMetricsHelper;
    private boolean countDownToNumber;
    private FlipTickerView firstDigitFlipView;
    private long flipDuration;
    private int initialPosition;
    private int introAnimationIntPosition;
    private boolean isEmojiVisible;
    private boolean isIntroAnimationPlaying;
    private int positionInLine;
    private FlipTickerView secondDigitFlipView;
    private FlipTickerView thirdDigitFlipView;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public PositionInLineTicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PositionInLineTicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isEmojiVisible = true;
        this.flipDuration = 100L;
        this.countDownToNumber = false;
        ((DclCommonsComponentProvider) context.getApplicationContext()).getDclCommonsComponent().inject(this);
        View.inflate(context, R$layout.view_position_in_line_ticker, this);
        this.firstDigitFlipView = (FlipTickerView) findViewById(R$id.position_in_line_first_digit);
        this.secondDigitFlipView = (FlipTickerView) findViewById(R$id.position_in_line_second_digit);
        this.thirdDigitFlipView = (FlipTickerView) findViewById(R$id.position_in_line_third_digit);
        setOrientation(0);
        setGravity(1);
        init();
    }

    private void init() {
        setPosition(0);
    }

    public void setPosition(int i) {
        setPositionInLine(i, false);
    }

    public void setFinalCardPosition(int i) {
        this.positionInLine = i;
    }

    public void setAnimatedPosition(int i) {
        setPositionInLine(i, true);
    }

    public void setEmojiVisibility(boolean z) {
        this.isEmojiVisible = z;
    }

    private void setPositionInLine(int i, boolean z) {
        if (this.isIntroAnimationPlaying && i != this.introAnimationIntPosition) {
            this.initialPosition = i;
            return;
        }
        if (i < 0) {
            this.appMetricsHelper.recordHandledException(new IllegalArgumentException("The position must be a positive number"));
            i = 0;
        }
        if (i > 999) {
            i = 999;
        }
        this.positionInLine = i;
        int[] iArrSplitNumberIntoThreeDigits = splitNumberIntoThreeDigits(i);
        showOrHideFirstDigit(iArrSplitNumberIntoThreeDigits);
        if (z) {
            this.firstDigitFlipView.smoothFlipToView(inflateViewForDigit(iArrSplitNumberIntoThreeDigits[0]));
            this.secondDigitFlipView.smoothFlipToView(inflateViewForDigit(iArrSplitNumberIntoThreeDigits[1]));
            this.thirdDigitFlipView.smoothFlipToView(inflateViewForDigit(iArrSplitNumberIntoThreeDigits[2]));
        } else {
            this.firstDigitFlipView.flipToView(inflateViewForDigit(iArrSplitNumberIntoThreeDigits[0]));
            this.secondDigitFlipView.flipToView(inflateViewForDigit(iArrSplitNumberIntoThreeDigits[1]));
            this.thirdDigitFlipView.flipToView(inflateViewForDigit(iArrSplitNumberIntoThreeDigits[2]));
        }
    }

    private View inflateViewForDigit(int i) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.view_position_in_line_ticker_digit, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R$id.position_in_line_digit);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.emoji_icon);
        textView.setText(String.valueOf(i));
        if (this.isEmojiVisible) {
            if (i == 0) {
                imageView.setImageResource(RandomEmojiFactory.generateRandomEmoji());
                textView.setVisibility(4);
                imageView.setVisibility(0);
            } else {
                textView.setVisibility(0);
                imageView.setVisibility(4);
            }
        }
        viewInflate.setTag(String.valueOf(i) + this.isEmojiVisible + this.introAnimationIntPosition);
        return viewInflate;
    }

    private int[] splitNumberIntoThreeDigits(int i) {
        String[] strArrSplit = String.format("%03d", Integer.valueOf(i)).split("(?<=.)");
        int[] iArr = new int[strArrSplit.length];
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            iArr[i2] = Integer.valueOf(strArrSplit[i2]).intValue();
        }
        return iArr;
    }

    private void showOrHideFirstDigit(int[] iArr) {
        if (iArr[0] == 0) {
            this.firstDigitFlipView.setVisibility(8);
        } else {
            this.firstDigitFlipView.setVisibility(0);
        }
    }

    public int getPosition() {
        return this.positionInLine;
    }

    public boolean playIntroAnimation(int i, boolean z) {
        this.countDownToNumber = z;
        if (this.isIntroAnimationPlaying || !isShown()) {
            return false;
        }
        this.isIntroAnimationPlaying = true;
        int position = getPosition();
        this.initialPosition = position;
        if (z) {
            int i2 = 9;
            if (position > 9) {
                i2 = 99;
                if (position > 99) {
                    i2 = 999;
                }
            }
            this.introAnimationIntPosition = i2;
        } else {
            this.introAnimationIntPosition = position + i;
        }
        flipIt();
        return true;
    }

    private void flipIt() {
        if (this.introAnimationIntPosition >= 0) {
            postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.widget.PositionInLineTicker$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$flipIt$0();
                }
            }, this.flipDuration);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flipIt$0() {
        setAnimatedPosition(this.introAnimationIntPosition);
        if (this.countDownToNumber) {
            int[] iArrSplitNumberIntoThreeDigits = splitNumberIntoThreeDigits(this.initialPosition);
            int[] iArrSplitNumberIntoThreeDigits2 = splitNumberIntoThreeDigits(this.introAnimationIntPosition);
            int i = iArrSplitNumberIntoThreeDigits2[0] > iArrSplitNumberIntoThreeDigits[0] ? 100 : 0;
            if (iArrSplitNumberIntoThreeDigits2[1] > iArrSplitNumberIntoThreeDigits[1]) {
                i += 10;
            }
            if (iArrSplitNumberIntoThreeDigits2[2] > iArrSplitNumberIntoThreeDigits[2]) {
                i++;
            }
            this.introAnimationIntPosition -= i;
        } else {
            this.introAnimationIntPosition--;
        }
        int i2 = this.introAnimationIntPosition;
        int i3 = this.initialPosition;
        if (i2 >= i3) {
            this.flipDuration += 50;
            flipIt();
        } else {
            this.flipDuration = 100L;
            this.isIntroAnimationPlaying = false;
            setAnimatedPosition(i3);
        }
    }
}
