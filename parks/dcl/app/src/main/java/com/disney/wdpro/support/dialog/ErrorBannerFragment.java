package com.disney.wdpro.support.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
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
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$anim;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$integer;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.anim.AnimationListenerAdapter;
import com.disney.wdpro.support.util.ViewUtil;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.google.common.collect.Maps;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class ErrorBannerFragment extends DialogFragment implements TraceFieldInterface {
    public Trace _nr_trace;
    private AnalyticsHelper analyticsHelper;
    private int autoDismissDelayTime;
    private boolean autoDismissEnabled;
    private Banner.Hierarchy bannerHierarchy;
    private boolean bannerModal;
    private View bottomBar;
    private ViewTreeObserver.OnGlobalLayoutListener bottomBarLayoutListener;
    private View content;
    private String contentDescription;
    private boolean disableAutoLink;
    private String errorType;
    private boolean isTransactional;
    private List<ErrorBannerListener> listeners;
    private CharSequence message;
    private boolean retry;
    private View root;
    private String title;
    private boolean withRetry;

    public interface ErrorBannerListener {
        void onErrorBannerDismiss(String tag);

        void onErrorBannerRetry(String tag);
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
        bundle.putString("bannerTitle", builder.getTitle());
        bundle.putBoolean("modal", builder.isModal());
        bundle.putString("type", builder.getBannerType() != null ? builder.getBannerType().getName() : null);
        bundle.putBoolean("autoDismissEnabled", builder.isAutoDismissEnabled());
        bundle.putInt("autoDismissDelayTime", builder.getAutoDismissDelayTime());
        errorBannerFragment.setArguments(bundle);
        return errorBannerFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("ErrorBannerFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "ErrorBannerFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ErrorBannerFragment#onCreate", null);
        }
        super.onCreate(savedInstanceState);
        this.analyticsHelper = ((CommonsComponentProvider) requireActivity().getApplication()).getCommonsComponent().getAnalyticsHelper();
        if (getArguments() != null) {
            this.bannerHierarchy = (Banner.Hierarchy) getArguments().getSerializable("hierarchy");
            this.message = getArguments().getCharSequence("bannerMessage");
            this.title = getArguments().getString("bannerTitle");
            this.withRetry = getArguments().getBoolean("withRetry");
            this.disableAutoLink = getArguments().getBoolean("disableAutoLink");
            this.isTransactional = getArguments().getBoolean("isTransactional");
            this.bannerModal = getArguments().getBoolean("modal");
            this.errorType = getArguments().getString("type");
            this.autoDismissEnabled = getArguments().getBoolean("autoDismissEnabled");
            this.autoDismissDelayTime = getArguments().getInt("autoDismissDelayTime");
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        CharSequence charSequence;
        String string;
        int i;
        try {
            TraceMachine.enterMethod(this._nr_trace, "ErrorBannerFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ErrorBannerFragment#onCreateView", null);
        }
        View viewInflate = inflater.inflate(R$layout.fragment_error_banner, (ViewGroup) null);
        this.root = viewInflate;
        this.content = viewInflate.findViewById(R$id.banner_content);
        View view = (ImageButton) this.root.findViewById(R$id.refresh_banner_button);
        View view2 = (ImageButton) this.root.findViewById(R$id.dismiss_banner_button);
        TextView textView = (TextView) this.root.findViewById(R$id.banner_title);
        TextView textView2 = (TextView) this.root.findViewById(R$id.banner_message);
        this.isTransactional = getArguments().getBoolean("isTransactional", false);
        this.withRetry = getArguments().getBoolean("withRetry", false);
        this.disableAutoLink = getArguments().getBoolean("disableAutoLink", false);
        if (savedInstanceState != null) {
            string = savedInstanceState.getString("bannerTitle");
            charSequence = savedInstanceState.getCharSequence("bannerMessage");
        } else {
            charSequence = null;
            string = null;
        }
        if (string != null) {
            this.title = string;
        }
        if (charSequence != null) {
            this.message = charSequence;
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
        if (this.message == null) {
            this.message = "";
        }
        textView2.setText(this.message);
        view.setVisibility(!this.withRetry ? 8 : 0);
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        int i2 = AnonymousClass3.$SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[this.bannerHierarchy.ordinal()];
        if (i2 == 1) {
            i = R$color.banner_green;
        } else if (i2 == 2) {
            i = R$color.banner_active_blue;
        } else if (i2 == 3) {
            i = R$color.banner_orange;
            contentDescriptionBuilder.append(GlueTextUtilKt.asGlueText(getString(R$string.accessibility_error_banner_prefix)));
        } else if (i2 == 4) {
            i = R$color.hyperion_slate_900;
        } else {
            i = R$color.banner_dark_blue;
            contentDescriptionBuilder.append(GlueTextUtilKt.asGlueText(getString(R$string.accessibility_error_banner_prefix)));
        }
        this.root.setBackgroundColor(ResourcesCompat.getColor(getResources(), i, null));
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f$0.lambda$onCreateView$0(view3);
            }
        });
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f$0.lambda$onCreateView$1(view3);
            }
        });
        if (this.autoDismissEnabled) {
            view.setVisibility(8);
            view2.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.title)) {
            contentDescriptionBuilder.append(this.title);
        }
        contentDescriptionBuilder.append(this.message.toString());
        String string2 = contentDescriptionBuilder.toString();
        this.contentDescription = string2;
        this.content.setContentDescription(string2);
        clearContentDescription(this.root, this.content, textView2, view, view2);
        View view3 = this.root;
        TraceMachine.exitMethod();
        return view3;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.dialog.ErrorBannerFragment$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy;

        static {
            int[] iArr = new int[Banner.Hierarchy.values().length];
            $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy = iArr;
            try {
                iArr[Banner.Hierarchy.PROMOTIONAL_ALERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[Banner.Hierarchy.POSITIVE_ALERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[Banner.Hierarchy.TRANSACTIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[Banner.Hierarchy.LEGACY_ALERT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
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

    private void clearContentDescription(View... views) {
        for (View view : views) {
            view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment.1
                @Override // android.view.View.AccessibilityDelegate
                public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                    super.onPopulateAccessibilityEvent(host, event);
                    if (event.getEventType() == 32) {
                        event.setContentDescription(ErrorBannerFragment.this.getString(R$string.word_plus_white_space));
                    }
                }

                @Override // android.view.View.AccessibilityDelegate
                public boolean dispatchPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                    return event.getEventType() == 32 || super.dispatchPopulateAccessibilityEvent(host, event);
                }
            });
        }
    }

    private void dismissWithAnimation(final Runnable runnable) {
        Context context = getContext();
        if (context != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R$anim.slide_out);
            animationLoadAnimation.setAnimationListener(new AnimationListenerAdapter() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment.2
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
        dismissWithAnimation(new Runnable() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda1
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
        dismissWithAnimation(new Runnable() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$dismissAllowingStateLoss$3();
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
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
            this.root.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda4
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
    public void onSaveInstanceState(Bundle outState) {
        outState.putString("bannerTitle", this.title);
        outState.putCharSequence("bannerMessage", this.message);
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        int integer;
        super.onStart();
        try {
            integer = getResources().getInteger(R$integer.error_banner_animation_duration);
        } catch (Resources.NotFoundException unused) {
            integer = 200;
        }
        setupWindow();
        getView().startAnimation(AnimationUtils.loadAnimation(getContext(), R$anim.slide_in));
        this.analyticsHelper.trackAction(AnalyticsConstants.USER_ALERT, Maps.immutableEntry("alert.type", this.errorType), Maps.immutableEntry("alert.message", this.message.toString()), Maps.immutableEntry("alert.title", this.title));
        this.content.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onStart$5();
            }
        }, integer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStart$5() {
        this.content.sendAccessibilityEvent(128);
    }

    private void setupWindow() {
        final Window window = getDialog().getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        final WindowManager.LayoutParams attributes = window.getAttributes();
        View viewFindViewById = getActivity() == null ? null : requireActivity().findViewById(R$id.tabContainer);
        this.bottomBar = viewFindViewById;
        if (viewFindViewById != null) {
            final int iRound = Math.round(getResources().getDimension(R$dimen.bottombar_height));
            this.bottomBarLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda6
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
        if (this.bannerModal) {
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

    public boolean showAllowingStateLoss(FragmentManager manager, String tag) {
        if (isAdded() || isVisible()) {
            return false;
        }
        if ((getActivity() != null && requireActivity().isFinishing()) || manager.isDestroyed()) {
            return false;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        fragmentTransactionBeginTransaction.add(this, tag);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String tag) {
        if (isAdded() || isVisible()) {
            return;
        }
        super.show(manager, tag);
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction transaction, String tag) {
        if (isAdded() || isVisible()) {
            return 0;
        }
        return super.show(transaction, tag);
    }

    public Banner.Hierarchy getHierarchy() {
        if (this.bannerHierarchy == null && getArguments() != null) {
            return (Banner.Hierarchy) getArguments().getSerializable("hierarchy");
        }
        return this.bannerHierarchy;
    }
}
