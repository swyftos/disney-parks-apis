package com.go.disney.disneycruise.widget;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.SystemClock;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class ContentLoadingDialog extends Dialog {
    private static final long LOADING_MIN_SHOW_TIME = TimeUnit.SECONDS.toMillis(1);
    private View container;
    private int customBottomMargin;
    private View divider;
    private HeaderView headerView;
    private ProgressWheel loaderWheel;
    private TextView messageTextView;
    private long timeWhenShown;

    public enum Position {
        CENTER,
        BOTTOM,
        BOTTOM_CUSTOM_MARGIN
    }

    public ContentLoadingDialog(Context context) {
        super(context, R$style.AppTheme_Polaris_NoActionBar_Transparent);
        setContentView(R$layout.view_screen_loader);
        this.customBottomMargin = 0;
        this.messageTextView = (TextView) findViewById(R$id.screen_loader_message_textView);
        this.loaderWheel = (ProgressWheel) findViewById(R$id.screen_loader_wheel);
        this.container = findViewById(R$id.screen_loader_container);
        this.headerView = (HeaderView) findViewById(R$id.screen_loader_header);
        this.divider = findViewById(R$id.divider);
    }

    public void setSpinnerColor(int i) {
        this.loaderWheel.setSpinnerColor(i);
    }

    public void setMessage(int i) {
        this.messageTextView.setText(i);
    }

    public void setMessage(CharSequence charSequence) {
        this.messageTextView.setText(charSequence);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.widget.ContentLoadingDialog$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$widget$ContentLoadingDialog$Position;

        static {
            int[] iArr = new int[Position.values().length];
            $SwitchMap$com$go$disney$disneycruise$widget$ContentLoadingDialog$Position = iArr;
            try {
                iArr[Position.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$widget$ContentLoadingDialog$Position[Position.BOTTOM_CUSTOM_MARGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void setPosition(Position position) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.loaderWheel.getLayoutParams();
        int i = AnonymousClass2.$SwitchMap$com$go$disney$disneycruise$widget$ContentLoadingDialog$Position[position.ordinal()];
        if (i == 1) {
            layoutParams.addRule(12);
        } else if (i != 2) {
            layoutParams.addRule(13);
        } else {
            layoutParams.addRule(12);
            layoutParams.setMargins(0, 0, 0, this.customBottomMargin);
        }
        this.loaderWheel.setLayoutParams(layoutParams);
    }

    public void setCustomBottomMargin(int i) {
        this.customBottomMargin = i;
    }

    public void setTransparent() {
        this.container.setBackgroundColor(getContext().getResources().getColor(R.color.transparent));
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.timeWhenShown = SystemClock.elapsedRealtime();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            this.container.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.widget.ContentLoadingDialog.1
                @Override // java.lang.Runnable
                public void run() {
                    if (ContentLoadingDialog.super.getWindow() == null || ContentLoadingDialog.super.getWindow().getDecorView() == null || ContentLoadingDialog.super.getWindow().getDecorView().getParent() == null) {
                        return;
                    }
                    ContentLoadingDialog.super.dismiss();
                }
            }, LOADING_MIN_SHOW_TIME + (this.timeWhenShown - SystemClock.elapsedRealtime()));
        }
    }

    public void instantDismiss() {
        if (isShowing()) {
            super.dismiss();
        }
    }

    public void setBackgroundColor(int i) {
        this.container.setBackgroundColor(getContext().getResources().getColor(i));
    }

    public void showHeader(boolean z) {
        this.headerView.setVisibility(z ? 0 : 8);
    }

    public void setHeaderBackgroundColor(int i) {
        this.headerView.setBackgroundColor(getContext().getResources().getColor(i));
    }

    public void setHeaderTitle(int i) {
        this.headerView.setText(i);
    }

    public void setHeaderTitle(String str) {
        this.headerView.setText(str);
    }

    public void setHeaderTextAppearance(int i) {
        this.headerView.setTextAppearance(i);
    }

    public void setUpNavigationButtonAsCloseButton(boolean z) {
        this.headerView.setUpNavigationButtonEnabled(z);
        this.headerView.setUpNavigationButtonAsCloseButton(z);
    }

    public void setUpNavigationButtonColor(ColorStateList colorStateList) {
        this.headerView.setUpNavigationButtonColor(colorStateList);
    }

    public void setOnUpNavigationButtonClickListener(View.OnClickListener onClickListener) {
        this.headerView.setOnUpNavigationButtonClickListener(onClickListener);
    }

    public void enableDivider(boolean z) {
        this.divider.setVisibility(z ? 0 : 8);
    }
}
