package com.go.disney.disneycruise.widget;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.R$dimen;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.google.android.material.snackbar.BaseTransientBottomBar;

/* JADX INFO: loaded from: classes5.dex */
public class ErrorBanner extends BaseTransientBottomBar<ErrorBanner> {
    private View dismissButton;
    private TextView messageTextView;
    private OnInteractionListener onInteractionListener;
    private View retryButton;
    private TextView titleTextView;

    public interface OnInteractionListener {
        void onErrorBannerDismiss();

        void onErrorBannerRetry();
    }

    private ErrorBanner(ViewGroup viewGroup, View view) {
        this(viewGroup, view, new BaseTransientBottomBar.ContentViewCallback() { // from class: com.go.disney.disneycruise.widget.ErrorBanner.1
            @Override // com.google.android.material.snackbar.ContentViewCallback
            public void animateContentIn(int i, int i2) {
            }

            @Override // com.google.android.material.snackbar.ContentViewCallback
            public void animateContentOut(int i, int i2) {
            }
        });
    }

    private ErrorBanner(ViewGroup viewGroup, View view, BaseTransientBottomBar.ContentViewCallback contentViewCallback) {
        super(viewGroup, view, contentViewCallback);
        this.titleTextView = (TextView) view.findViewById(R$id.banner_title);
        this.messageTextView = (TextView) view.findViewById(R$id.banner_message);
        View viewFindViewById = view.findViewById(R$id.retry_banner_button);
        this.retryButton = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.ErrorBanner.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ErrorBanner.this.dismiss();
                if (ErrorBanner.this.onInteractionListener != null) {
                    ErrorBanner.this.onInteractionListener.onErrorBannerRetry();
                }
            }
        });
        View viewFindViewById2 = view.findViewById(R$id.dismiss_banner_button);
        this.dismissButton = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.ErrorBanner.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ErrorBanner.this.dismiss();
                if (ErrorBanner.this.onInteractionListener != null) {
                    ErrorBanner.this.onInteractionListener.onErrorBannerDismiss();
                }
            }
        });
        View view2 = getView();
        view2.setPadding(0, 0, 0, 0);
        view2.setElevation(0.0f);
    }

    public static ErrorBanner make(View view, CharSequence charSequence, CharSequence charSequence2) {
        ViewGroup viewGroupFindSuitableParent = findSuitableParent(view);
        ErrorBanner errorBanner = new ErrorBanner(viewGroupFindSuitableParent, LayoutInflater.from(viewGroupFindSuitableParent.getContext()).inflate(R$layout.view_error_banner, viewGroupFindSuitableParent, false));
        errorBanner.setDuration(-2);
        errorBanner.setMessage(charSequence);
        errorBanner.setTitle(charSequence2);
        view.announceForAccessibility(String.format("%s%s", charSequence2, charSequence));
        View viewFindViewById = viewGroupFindSuitableParent.findViewById(R$id.tabContainer);
        if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
            errorBanner.setAnchorView(viewFindViewById);
        }
        return errorBanner;
    }

    public ErrorBanner setTitle(CharSequence charSequence) {
        this.titleTextView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        this.titleTextView.setText(charSequence);
        return this;
    }

    public ErrorBanner setMessage(CharSequence charSequence) {
        this.messageTextView.setText(charSequence);
        return this;
    }

    public ErrorBanner setOnInteractionListener(OnInteractionListener onInteractionListener) {
        this.onInteractionListener = onInteractionListener;
        return this;
    }

    public ErrorBanner withRetry() {
        this.retryButton.setVisibility(0);
        return this;
    }

    public ErrorBanner withoutDismiss() {
        this.dismissButton.setVisibility(8);
        return this;
    }

    public ErrorBanner setGJEStyle() {
        ((TextView) this.retryButton).setTextSize(2, 24.0f);
        ((TextView) this.dismissButton).setTextSize(2, 24.0f);
        ((ViewGroup.MarginLayoutParams) this.titleTextView.getLayoutParams()).topMargin = getContext().getResources().getDimensionPixelSize(R$dimen.margin_normal);
        ((ViewGroup.MarginLayoutParams) this.messageTextView.getLayoutParams()).bottomMargin = getContext().getResources().getDimensionPixelSize(R$dimen.margin_normal);
        return this;
    }

    private static ViewGroup findSuitableParent(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }
}
