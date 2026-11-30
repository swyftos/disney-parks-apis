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
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.anim.AnimationListenerAdapter;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.common.collect.Maps;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ErrorBannerFragment extends DialogFragment implements TraceFieldInterface {
    private static final String AUTO_DISMISS_DELAY_TIME = "autoDismissDelayTime";
    private static final String AUTO_DISMISS_ENABLED = "autoDismissEnabled";
    public static final String BANNER_MESSAGE = "bannerMessage";
    public static final String BANNER_TITLE = "bannerTitle";
    public static final String DISABLE_AUTOLINK = "disableAutoLink";
    private static final int EXTRA_FOCUS_DELAY = 200;
    public static final String HIERARCHY = "hierarchy";
    public static final String IS_TRANSACTIONAL = "isTransactional";
    public static final String MODAL = "modal";
    public static final String TYPE = "type";
    public static final String WITH_RETRY = "withRetry";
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
        bundle.putSerializable(HIERARCHY, builder.getHierarchy());
        bundle.putBoolean(IS_TRANSACTIONAL, builder.isTransactional());
        bundle.putBoolean(WITH_RETRY, builder.isWithRetry());
        bundle.putBoolean(DISABLE_AUTOLINK, builder.isDisableAutoLink());
        bundle.putCharSequence(BANNER_MESSAGE, builder.getMessage());
        bundle.putString(BANNER_TITLE, builder.getTitle());
        bundle.putBoolean(MODAL, builder.isModal());
        bundle.putString("type", builder.getBannerType() != null ? builder.getBannerType().getName() : null);
        bundle.putBoolean(AUTO_DISMISS_ENABLED, builder.isAutoDismissEnabled());
        bundle.putInt(AUTO_DISMISS_DELAY_TIME, builder.getAutoDismissDelayTime());
        errorBannerFragment.setArguments(bundle);
        return errorBannerFragment;
    }

    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("ErrorBannerFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "ErrorBannerFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ErrorBannerFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        this.analyticsHelper = requireActivity().getApplication().getCommonsComponent().getAnalyticsHelper();
        if (getArguments() != null) {
            this.bannerHierarchy = (Banner.Hierarchy) getArguments().getSerializable(HIERARCHY);
            this.message = getArguments().getCharSequence(BANNER_MESSAGE);
            this.title = getArguments().getString(BANNER_TITLE);
            this.withRetry = getArguments().getBoolean(WITH_RETRY);
            this.disableAutoLink = getArguments().getBoolean(DISABLE_AUTOLINK);
            this.isTransactional = getArguments().getBoolean(IS_TRANSACTIONAL);
            this.bannerModal = getArguments().getBoolean(MODAL);
            this.errorType = getArguments().getString("type");
            this.autoDismissEnabled = getArguments().getBoolean(AUTO_DISMISS_ENABLED);
            this.autoDismissDelayTime = getArguments().getInt(AUTO_DISMISS_DELAY_TIME);
        }
        TraceMachine.exitMethod();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        CharSequence charSequence;
        String string;
        int i;
        try {
            TraceMachine.enterMethod(this._nr_trace, "ErrorBannerFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ErrorBannerFragment#onCreateView", (ArrayList) null);
        }
        View viewInflate = inflater.inflate(R.layout.fragment_error_banner, (ViewGroup) null);
        this.root = viewInflate;
        this.content = viewInflate.findViewById(R.id.banner_content);
        ImageButton imageButton = (ImageButton) this.root.findViewById(R.id.refresh_banner_button);
        ImageButton imageButton2 = (ImageButton) this.root.findViewById(R.id.dismiss_banner_button);
        TextView textView = (TextView) this.root.findViewById(R.id.banner_title);
        TextView textView2 = (TextView) this.root.findViewById(R.id.banner_message);
        this.isTransactional = getArguments().getBoolean(IS_TRANSACTIONAL, false);
        this.withRetry = getArguments().getBoolean(WITH_RETRY, false);
        this.disableAutoLink = getArguments().getBoolean(DISABLE_AUTOLINK, false);
        if (savedInstanceState != null) {
            string = savedInstanceState.getString(BANNER_TITLE);
            charSequence = savedInstanceState.getCharSequence(BANNER_MESSAGE);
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
        imageButton.setVisibility(!this.withRetry ? 8 : 0);
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        int i2 = AnonymousClass3.$SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[this.bannerHierarchy.ordinal()];
        if (i2 == 1) {
            i = R.color.banner_green;
        } else if (i2 == 2) {
            i = R.color.banner_active_blue;
        } else if (i2 == 3) {
            i = R.color.banner_orange;
            contentDescriptionBuilder.append(R.string.accessibility_error_banner_prefix);
        } else if (i2 == 4) {
            i = R.color.jacarta;
        } else {
            i = R.color.banner_dark_blue;
            contentDescriptionBuilder.append(R.string.accessibility_error_banner_prefix);
        }
        this.root.setBackgroundColor(ResourcesCompat.getColor(getResources(), i, (Resources.Theme) null));
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m71x5b9c947c(view);
            }
        });
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m72xe8d745fd(view);
            }
        });
        if (this.autoDismissEnabled) {
            imageButton.setVisibility(8);
            imageButton2.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.title)) {
            contentDescriptionBuilder.append(this.title);
        }
        contentDescriptionBuilder.append(this.message.toString());
        String string2 = contentDescriptionBuilder.toString();
        this.contentDescription = string2;
        this.content.setContentDescription(string2);
        clearContentDescription(this.root, this.content, textView2, imageButton, imageButton2);
        View view = this.root;
        TraceMachine.exitMethod();
        return view;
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

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-disney-wdpro-support-dialog-ErrorBannerFragment, reason: not valid java name */
    /* synthetic */ void m71x5b9c947c(View view) {
        this.retry = true;
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$1$com-disney-wdpro-support-dialog-ErrorBannerFragment, reason: not valid java name */
    /* synthetic */ void m72xe8d745fd(View view) {
        this.retry = false;
        dismiss();
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    private void clearContentDescription(View... views) {
        for (View view : views) {
            view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment.1
                @Override // android.view.View.AccessibilityDelegate
                public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                    super.onPopulateAccessibilityEvent(host, event);
                    if (event.getEventType() == 32) {
                        event.setContentDescription(ErrorBannerFragment.this.getString(R.string.word_plus_white_space));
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
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.slide_out);
            animationLoadAnimation.setAnimationListener(new AnimationListenerAdapter() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment.2
                @Override // com.disney.wdpro.support.anim.AnimationListenerAdapter, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    runnable.run();
                }
            });
            getView().startAnimation(animationLoadAnimation);
        }
    }

    public void dismiss() {
        dismissWithAnimation(new Runnable() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m69x5e193f6e();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$dismiss$2$com-disney-wdpro-support-dialog-ErrorBannerFragment, reason: not valid java name */
    /* synthetic */ void m69x5e193f6e() {
        super.dismiss();
    }

    public void dismissAllowingStateLoss() {
        dismissWithAnimation(new Runnable() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m70xe5bc4bb0();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$dismissAllowingStateLoss$3$com-disney-wdpro-support-dialog-ErrorBannerFragment, reason: not valid java name */
    /* synthetic */ void m70xe5bc4bb0() {
        super.dismissAllowingStateLoss();
    }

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

    public void onResume() {
        super.onResume();
        setUpAutoDismiss();
    }

    private void setUpAutoDismiss() {
        if (this.autoDismissEnabled) {
            this.root.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m74x34dbaf7e();
                }
            }, this.autoDismissDelayTime);
        }
    }

    /* JADX INFO: renamed from: lambda$setUpAutoDismiss$4$com-disney-wdpro-support-dialog-ErrorBannerFragment, reason: not valid java name */
    /* synthetic */ void m74x34dbaf7e() {
        if (isResumed()) {
            dismiss();
        }
    }

    public void onSaveInstanceState(Bundle outState) {
        outState.putString(BANNER_TITLE, this.title);
        outState.putCharSequence(BANNER_MESSAGE, this.message);
        super.onSaveInstanceState(outState);
    }

    public void onStart() {
        int integer;
        super.onStart();
        try {
            integer = getResources().getInteger(R.integer.error_banner_animation_duration);
        } catch (Resources.NotFoundException unused) {
            integer = 200;
        }
        setupWindow();
        getView().startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.slide_in));
        this.analyticsHelper.trackAction("User Alert", new Map.Entry[]{Maps.immutableEntry("alert.type", this.errorType), Maps.immutableEntry("alert.message", this.message.toString()), Maps.immutableEntry("alert.title", this.title)});
        this.content.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m73xe629f66a();
            }
        }, integer);
    }

    /* JADX INFO: renamed from: lambda$onStart$5$com-disney-wdpro-support-dialog-ErrorBannerFragment, reason: not valid java name */
    /* synthetic */ void m73xe629f66a() {
        this.content.sendAccessibilityEvent(128);
    }

    private void setupWindow() {
        final Window window = getDialog().getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        final WindowManager.LayoutParams attributes = window.getAttributes();
        View viewFindViewById = getActivity() == null ? null : requireActivity().findViewById(R.id.tabContainer);
        this.bottomBar = viewFindViewById;
        if (viewFindViewById != null) {
            final int iRound = Math.round(getResources().getDimension(R.dimen.bottombar_height));
            this.bottomBarLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment$$ExternalSyntheticLambda6
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    this.f$0.m75xcb01e9f5(attributes, iRound, window);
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

    /* JADX INFO: renamed from: lambda$setupWindow$6$com-disney-wdpro-support-dialog-ErrorBannerFragment, reason: not valid java name */
    /* synthetic */ void m75xcb01e9f5(WindowManager.LayoutParams layoutParams, int i, Window window) {
        if (this.bottomBar.getVisibility() == 8) {
            i = 0;
        }
        layoutParams.y = i;
        window.setAttributes(layoutParams);
    }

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

    public void show(FragmentManager manager, String tag) {
        if (isAdded() || isVisible()) {
            return;
        }
        super.show(manager, tag);
    }

    public int show(FragmentTransaction transaction, String tag) {
        if (isAdded() || isVisible()) {
            return 0;
        }
        return super.show(transaction, tag);
    }

    public boolean isTransactional() {
        return this.isTransactional;
    }

    public Banner.Hierarchy getHierarchy() {
        if (this.bannerHierarchy == null && getArguments() != null) {
            return (Banner.Hierarchy) getArguments().getSerializable(HIERARCHY);
        }
        return this.bannerHierarchy;
    }

    public void dismissAllowingStateLossSilently() {
        List<ErrorBannerListener> list = this.listeners;
        if (list != null) {
            list.clear();
        }
        dismissAllowingStateLoss();
    }
}
