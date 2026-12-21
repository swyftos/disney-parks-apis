package com.go.disney.disneycruise.athome.utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ContentLoadingDialogBuilder {
    private final DialogParams params;

    public ContentLoadingDialogBuilder(Context context) {
        this.params = new DialogParams(context);
    }

    public ContentLoadingDialogBuilder setSpinnerColor(int color) {
        this.params.spinnerColor = Integer.valueOf(color);
        return this;
    }

    public ContentLoadingDialogBuilder setMessage(int msg) {
        this.params.messageRes = msg;
        return this;
    }

    public ContentLoadingDialogBuilder setMessage(String msg) {
        this.params.message = msg;
        return this;
    }

    public ContentLoadingDialogBuilder setTextColor(int color) {
        this.params.textColor = Integer.valueOf(color);
        return this;
    }

    public ContentLoadingDialogBuilder setTransparent() {
        this.params.transparent = true;
        return this;
    }

    public ContentLoadingDialogBuilder setCancelable(boolean cancelable) {
        this.params.cancelable = cancelable;
        return this;
    }

    public ContentLoadingDialogBuilder setPosition(ContentLoadingDialog.Position position) {
        this.params.position = position;
        return this;
    }

    public ContentLoadingDialogBuilder setMarginBottom(int position) {
        setPosition(ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN);
        this.params.bottomMargin = position;
        return this;
    }

    public ContentLoadingDialog create() {
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(this.params.context);
        this.params.apply(contentLoadingDialog);
        return contentLoadingDialog;
    }

    public ContentLoadingDialogBuilder setBackgroundColor(int color) {
        this.params.backgroundColor = Integer.valueOf(color);
        return this;
    }

    public ContentLoadingDialogBuilder showHeader(boolean show) {
        this.params.enableHeader = show;
        return this;
    }

    public ContentLoadingDialogBuilder setUpNavigatorButtonColor(ColorStateList colors) {
        this.params.upNavigatorButtonColors = colors;
        return this;
    }

    public ContentLoadingDialogBuilder setHeaderTitle(int title) {
        this.params.titleRes = title;
        return this;
    }

    public ContentLoadingDialogBuilder setHeaderTitle(String title) {
        this.params.title = title;
        return this;
    }

    public ContentLoadingDialogBuilder setTitleTextAppearance(int style) {
        this.params.textAppearanceRes = style;
        return this;
    }

    public ContentLoadingDialogBuilder setupNavigatorButtonlistener(View.OnClickListener listener) {
        this.params.upNavigatorButtonlistener = listener;
        return this;
    }

    public ContentLoadingDialogBuilder setHeaderBackgroundColor(int color) {
        this.params.headerBackgroundColor = Integer.valueOf(color);
        return this;
    }

    private static class DialogParams {
        private Integer backgroundColor;
        private boolean cancelable;
        private Context context;
        private Integer headerBackgroundColor;
        private String message;
        private ContentLoadingDialog.Position position;
        private Integer spinnerColor;
        private Integer textColor;
        private String title;
        private boolean transparent;
        private ColorStateList upNavigatorButtonColors;
        private View.OnClickListener upNavigatorButtonlistener;
        private int messageRes = -1;
        private int bottomMargin = -1;
        private int titleRes = -1;
        private int textAppearanceRes = -1;
        private boolean enableHeader = false;

        DialogParams(Context context) {
            this.context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void apply(ContentLoadingDialog dialog) {
            dialog.setCancelable(this.cancelable);
            if (this.spinnerColor != null) {
                dialog.setSpinnerColor(this.context.getResources().getColor(this.spinnerColor.intValue()));
            }
            if (this.textColor != null) {
                ((TextView) dialog.findViewById(R$id.screen_loader_message_textView)).setTextColor(this.context.getResources().getColor(this.textColor.intValue()));
            }
            if (this.transparent) {
                dialog.setTransparent();
            }
            int i = this.messageRes;
            if (i != -1) {
                dialog.setMessage(i);
            } else if (!android.text.TextUtils.isEmpty(this.message)) {
                dialog.setMessage(this.message);
            }
            int i2 = this.bottomMargin;
            if (i2 != -1) {
                dialog.setCustomBottomMargin(i2);
            }
            ContentLoadingDialog.Position position = this.position;
            if (position != null) {
                dialog.setPosition(position);
            }
            Integer num = this.backgroundColor;
            if (num != null) {
                dialog.setBackgroundColor(num.intValue());
            }
            boolean z = this.enableHeader;
            if (z) {
                dialog.showHeader(z);
                dialog.enableDivider(this.enableHeader);
                dialog.setUpNavigationButtonAsCloseButton(this.enableHeader);
            }
            int i3 = this.titleRes;
            if (i3 != -1) {
                dialog.setHeaderTitle(i3);
            } else if (!android.text.TextUtils.isEmpty(this.title)) {
                dialog.setHeaderTitle(this.title);
            }
            int i4 = this.textAppearanceRes;
            if (i4 != -1) {
                dialog.setHeaderTextAppearance(i4);
            }
            ColorStateList colorStateList = this.upNavigatorButtonColors;
            if (colorStateList != null) {
                dialog.setUpNavigationButtonColor(colorStateList);
            }
            Integer num2 = this.headerBackgroundColor;
            if (num2 != null) {
                dialog.setHeaderBackgroundColor(num2.intValue());
            }
            View.OnClickListener onClickListener = this.upNavigatorButtonlistener;
            if (onClickListener != null) {
                dialog.setOnUpNavigationButtonClickListener(onClickListener);
            }
        }
    }
}
