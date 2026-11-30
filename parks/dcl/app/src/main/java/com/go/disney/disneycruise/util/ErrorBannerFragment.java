package com.go.disney.disneycruise.util;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.R$color;
import com.disney.wdpro.R$dimen;
import com.disney.wdpro.R$id;
import com.disney.wdpro.R$integer;
import com.disney.wdpro.R$layout;
import com.disney.wdpro.R$string;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.anim.AnimationListenerAdapter;
import com.disney.wdpro.support.util.ViewUtil;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class ErrorBannerFragment extends DialogFragment implements TraceFieldInterface {
    public Trace _nr_trace;
    private int animationDuration = 200;
    private int autoDismissDelayTime;
    private boolean autoDismissEnabled;
    private View bottomBar;
    private ViewTreeObserver.OnGlobalLayoutListener bottomBarLayoutListener;
    private View content;
    private String contentDescriptionMessage;
    private boolean disableAutoLink;
    private Banner.Hierarchy hierarchy;
    private boolean isTransactional;
    private List<ErrorBannerListener> listeners;
    private CharSequence message;
    private boolean modal;
    private boolean retry;
    private View root;
    private String title;
    private String type;
    private boolean withRetry;

    public interface ErrorBannerListener {
        void onErrorBannerDismiss(String str);

        void onErrorBannerRetry(String str);
    }

    public static ErrorBannerFragment getInstance(Banner.Builder builder) {
        ErrorBannerFragment errorBannerFragment = new ErrorBannerFragment();
        errorBannerFragment.listeners = builder.getListeners();
        errorBannerFragment.setCancelable(builder.isCancelable());
        Bundle bundle = new Bundle();
        bundle.putSerializable("hierarchy", builder.getHierarchy());
        bundle.putBoolean("isTransactional", builder.isTransactional());
        bundle.putBoolean("withRetry", builder.isWithRetry());
        bundle.putBoolean("disableAutoLink", builder.isDisableAutoLink());
        bundle.putCharSequence("bannerMessage", builder.getMessage());
        bundle.putString("bannerContentDescriptionMessage", builder.getContentDescriptionMessage());
        bundle.putString("bannerTitle", builder.getTitle());
        bundle.putBoolean("modal", builder.isModal());
        bundle.putString("type", builder.getBannerType() != null ? builder.getBannerType().getName() : null);
        bundle.putBoolean("autoDismissEnabled", builder.isAutoDismissEnabled());
        bundle.putInt("autoDismissDelayTime", builder.getAutoDismissDelayTime());
        errorBannerFragment.setArguments(bundle);
        return errorBannerFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("ErrorBannerFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "ErrorBannerFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ErrorBannerFragment#onCreate", null);
        }
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.hierarchy = (Banner.Hierarchy) getArguments().getSerializable("hierarchy");
            this.message = getArguments().getCharSequence("bannerMessage");
            this.contentDescriptionMessage = getArguments().getString("bannerContentDescriptionMessage");
            this.title = getArguments().getString("bannerTitle");
            this.withRetry = getArguments().getBoolean("withRetry");
            this.disableAutoLink = getArguments().getBoolean("disableAutoLink");
            this.isTransactional = getArguments().getBoolean("isTransactional");
            this.modal = getArguments().getBoolean("modal");
            this.type = getArguments().getString("type");
            this.autoDismissEnabled = getArguments().getBoolean("autoDismissEnabled");
            this.autoDismissDelayTime = getArguments().getInt("autoDismissDelayTime");
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        CharSequence charSequence;
        int i;
        String string2 = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "ErrorBannerFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ErrorBannerFragment#onCreateView", null);
        }
        View viewInflate = layoutInflater.inflate(R$layout.fragment_error_banner, (ViewGroup) null);
        this.root = viewInflate;
        this.content = viewInflate.findViewById(R$id.banner_content);
        View view = (ImageButton) this.root.findViewById(R$id.refresh_banner_button);
        View view2 = (ImageButton) this.root.findViewById(com.go.disney.disneycruise.R$id.dismiss_banner_button);
        TextView textView = (TextView) this.root.findViewById(com.go.disney.disneycruise.R$id.banner_title);
        TextView textView2 = (TextView) this.root.findViewById(com.go.disney.disneycruise.R$id.banner_message);
        this.isTransactional = getArguments().getBoolean("isTransactional", false);
        this.withRetry = getArguments().getBoolean("withRetry", false);
        this.disableAutoLink = getArguments().getBoolean("disableAutoLink", false);
        if (bundle != null) {
            string2 = bundle.getString("bannerTitle");
            charSequence = bundle.getCharSequence("bannerMessage");
            string = bundle.getString("bannerContentDescriptionMessage");
        } else {
            string = null;
            charSequence = null;
        }
        if (string2 != null) {
            this.title = string2;
        }
        if (charSequence != null) {
            this.message = charSequence;
        }
        if (string != null) {
            this.contentDescriptionMessage = string;
        }
        String str = this.title;
        if (str == null || str.isEmpty()) {
            textView.setVisibility(8);
        } else {
            textView.setText(this.title);
        }
        if (this.disableAutoLink) {
            textView2.setAutoLinkMask(0);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        CharSequence charSequence2 = this.message;
        if (charSequence2 == null || charSequence2.length() == 0) {
            RuntimeException runtimeException = new RuntimeException("Banner must have a message");
            TraceMachine.exitMethod();
            throw runtimeException;
        }
        textView2.setText(this.message);
        if (!TextUtils.isEmpty(this.contentDescriptionMessage)) {
            textView2.setContentDescription(this.contentDescriptionMessage);
        }
        view.setVisibility(!this.withRetry ? 8 : 0);
        int i2 = AnonymousClass3.$SwitchMap$com$go$disney$disneycruise$util$Banner$Hierarchy[this.hierarchy.ordinal()];
        if (i2 == 1) {
            i = R$color.banner_orange;
        } else if (i2 == 2) {
            i = R$color.banner_green;
        } else if (i2 == 3) {
            i = R$color.banner_active_blue;
        } else {
            i = R$color.banner_dark_blue;
        }
        this.root.setBackgroundColor(getResources().getColor(i));
        view.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.util.ErrorBannerFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f$0.lambda$onCreateView$0(view3);
            }
        });
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.util.ErrorBannerFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f$0.lambda$onCreateView$1(view3);
            }
        });
        if (this.autoDismissEnabled) {
            view.setVisibility(8);
            view2.setVisibility(8);
        }
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        if (!TextUtils.isEmpty(this.title)) {
            contentDescriptionBuilder.append(this.title);
        }
        if (!TextUtils.isEmpty(this.contentDescriptionMessage)) {
            contentDescriptionBuilder.append(this.contentDescriptionMessage);
        } else {
            contentDescriptionBuilder.append(this.message.toString());
        }
        this.content.setContentDescription(contentDescriptionBuilder.toString());
        clearContentDescription(this.root, this.content, textView2, view, view2);
        View view3 = this.root;
        TraceMachine.exitMethod();
        return view3;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.util.ErrorBannerFragment$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$util$Banner$Hierarchy;

        static {
            int[] iArr = new int[Banner.Hierarchy.values().length];
            $SwitchMap$com$go$disney$disneycruise$util$Banner$Hierarchy = iArr;
            try {
                iArr[Banner.Hierarchy.TRANSACTIONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$util$Banner$Hierarchy[Banner.Hierarchy.PROMOTIONAL_ALERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$util$Banner$Hierarchy[Banner.Hierarchy.POSITIVE_ALERT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        this.retry = true;
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        this.retry = false;
        dismiss();
    }

    private void clearContentDescription(View... viewArr) {
        for (View view : viewArr) {
            view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.go.disney.disneycruise.util.ErrorBannerFragment.1
                @Override // android.view.View.AccessibilityDelegate
                public void onPopulateAccessibilityEvent(View view2, AccessibilityEvent accessibilityEvent) {
                    super.onPopulateAccessibilityEvent(view2, accessibilityEvent);
                    if (accessibilityEvent.getEventType() == 32) {
                        accessibilityEvent.setContentDescription(ErrorBannerFragment.this.getString(R$string.word_plus_white_space));
                    }
                }

                @Override // android.view.View.AccessibilityDelegate
                public boolean dispatchPopulateAccessibilityEvent(View view2, AccessibilityEvent accessibilityEvent) {
                    return accessibilityEvent.getEventType() == 32 || super.dispatchPopulateAccessibilityEvent(view2, accessibilityEvent);
                }
            });
        }
    }

    private void dismissWithAnimation(final Runnable runnable) {
        Context context = getContext();
        if (context != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R$anim.slide_out);
            animationLoadAnimation.setAnimationListener(new AnimationListenerAdapter() { // from class: com.go.disney.disneycruise.util.ErrorBannerFragment.2
                @Override // com.disney.wdpro.support.anim.AnimationListenerAdapter, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    runnable.run();
                }
            });
            getView().startAnimation(animationLoadAnimation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismiss$2() {
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        dismissWithAnimation(new Runnable() { // from class: com.go.disney.disneycruise.util.ErrorBannerFragment$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$dismiss$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissAllowingStateLoss$3() {
        super.dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        dismissWithAnimation(new Runnable() { // from class: com.go.disney.disneycruise.util.ErrorBannerFragment$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$dismissAllowingStateLoss$3();
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        List<ErrorBannerListener> list = this.listeners;
        if (list != null) {
            for (ErrorBannerListener errorBannerListener : list) {
                if (this.retry) {
                    errorBannerListener.onErrorBannerRetry(getTag());
                } else {
                    errorBannerListener.onErrorBannerDismiss(getTag());
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        setUpAutoDismiss();
    }

    private void setUpAutoDismiss() {
        if (this.autoDismissEnabled) {
            this.root.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.util.ErrorBannerFragment$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setUpAutoDismiss$4();
                }
            }, this.autoDismissDelayTime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpAutoDismiss$4() {
        if (isResumed()) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("bannerTitle", this.title);
        bundle.putCharSequence("bannerMessage", this.message);
        bundle.putString("bannerContentDescriptionMessage", this.contentDescriptionMessage);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.animationDuration = getResources().getInteger(R$integer.error_banner_animation_duration);
        setupWindow();
        getView().startAnimation(AnimationUtils.loadAnimation(getContext(), R$anim.slide_in));
        this.content.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.util.ErrorBannerFragment$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onStart$5();
            }
        }, this.animationDuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStart$5() {
        this.content.sendAccessibilityEvent(128);
    }

    private void setupWindow() {
        final Window window = getDialog().getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        final WindowManager.LayoutParams attributes = window.getAttributes();
        View viewFindViewById = getActivity() == null ? null : getActivity().findViewById(com.go.disney.disneycruise.R$id.tabContainer);
        this.bottomBar = viewFindViewById;
        if (viewFindViewById != null) {
            final int iRound = Math.round(getResources().getDimension(R$dimen.bottombar_height));
            this.bottomBarLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.go.disney.disneycruise.util.ErrorBannerFragment$$ExternalSyntheticLambda6
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    this.f$0.lambda$setupWindow$6(attributes, iRound, window);
                }
            };
            attributes.y = this.bottomBar.getVisibility() != 8 ? iRound : 0;
            this.bottomBar.getViewTreeObserver().addOnGlobalLayoutListener(this.bottomBarLayoutListener);
        }
        attributes.gravity = 80;
        attributes.flags &= -3;
        attributes.width = ViewUtil.getScreenWidth(getContext());
        window.setAttributes(attributes);
        if (this.modal) {
            return;
        }
        window.setFlags(32, 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupWindow$6(WindowManager.LayoutParams layoutParams, int i, Window window) {
        if (this.bottomBar.getVisibility() == 8) {
            i = 0;
        }
        layoutParams.y = i;
        window.setAttributes(layoutParams);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.bottomBarLayoutListener != null) {
            this.bottomBar.getViewTreeObserver().removeOnGlobalLayoutListener(this.bottomBarLayoutListener);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        if (isAdded() || isVisible()) {
            return;
        }
        super.show(fragmentManager, str);
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction fragmentTransaction, String str) {
        if (isAdded() || isVisible()) {
            return 0;
        }
        return super.show(fragmentTransaction, str);
    }
}
