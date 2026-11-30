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
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import com.disney.wdpro.facility.flex.e0;
import com.google.common.collect.q1;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Instrumented
public class ErrorBannerFragment extends androidx.fragment.app.l implements TraceFieldInterface {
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
    private com.disney.wdpro.analytics.k analyticsHelper;
    private int autoDismissDelayTime;
    private boolean autoDismissEnabled;
    private com.disney.wdpro.support.dialog.c.EnumC0012c bannerHierarchy;
    private boolean bannerModal;
    private View bottomBar;
    private ViewTreeObserver.OnGlobalLayoutListener bottomBarLayoutListener;
    private View content;
    private String contentDescription;
    private boolean disableAutoLink;
    private String errorType;
    private boolean isTransactional;
    private List<d> listeners;
    private CharSequence message;
    private boolean retry;
    private View root;
    private String title;
    private boolean withRetry;

    class a extends View.AccessibilityDelegate {
        a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return accessibilityEvent.getEventType() == 32 || super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 32) {
                accessibilityEvent.setContentDescription(ErrorBannerFragment.this.getString(h70.l.word_plus_white_space));
            }
        }
    }

    class b extends com.disney.wdpro.support.anim.a {
        final /* synthetic */ Runnable val$runnable;

        b(Runnable runnable) {
            this.val$runnable = runnable;
        }

        @Override // com.disney.wdpro.support.anim.a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.val$runnable.run();
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy;

        static {
            int[] iArr = new int[com.disney.wdpro.support.dialog.c.EnumC0012c.values().length];
            $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy = iArr;
            try {
                iArr[com.disney.wdpro.support.dialog.c.EnumC0012c.PROMOTIONAL_ALERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[com.disney.wdpro.support.dialog.c.EnumC0012c.POSITIVE_ALERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[com.disney.wdpro.support.dialog.c.EnumC0012c.TRANSACTIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[com.disney.wdpro.support.dialog.c.EnumC0012c.LEGACY_ALERT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface d {
        void onErrorBannerDismiss(String str);

        void onErrorBannerRetry(String str);
    }

    private void clearContentDescription(View... viewArr) {
        for (View view : viewArr) {
            view.setAccessibilityDelegate(new a());
        }
    }

    private void dismissWithAnimation(Runnable runnable) {
        Context context = getContext();
        if (context != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, h70.a.slide_out);
            animationLoadAnimation.setAnimationListener(new b(runnable));
            getView().startAnimation(animationLoadAnimation);
        }
    }

    public static ErrorBannerFragment getInstance(com.disney.wdpro.support.dialog.c.b bVar) {
        ErrorBannerFragment errorBannerFragment = new ErrorBannerFragment();
        errorBannerFragment.listeners = bVar.l();
        errorBannerFragment.setCancelable(bVar.p());
        Bundle bundle = new Bundle();
        bundle.putSerializable(HIERARCHY, bVar.k());
        bundle.putBoolean(IS_TRANSACTIONAL, bVar.s());
        bundle.putBoolean(WITH_RETRY, bVar.u());
        bundle.putBoolean(DISABLE_AUTOLINK, bVar.q());
        bundle.putCharSequence(BANNER_MESSAGE, bVar.m());
        bundle.putString(BANNER_TITLE, bVar.n());
        bundle.putBoolean(MODAL, bVar.r());
        bundle.putString("type", bVar.j() != null ? bVar.j().getName() : null);
        bundle.putBoolean(AUTO_DISMISS_ENABLED, bVar.o());
        bundle.putInt(AUTO_DISMISS_DELAY_TIME, bVar.i());
        errorBannerFragment.setArguments(bundle);
        return errorBannerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismiss$2() {
        super.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissAllowingStateLoss$3() {
        super.dismissAllowingStateLoss();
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStart$5() {
        this.content.sendAccessibilityEvent(128);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpAutoDismiss$4() {
        if (isResumed()) {
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupWindow$6(WindowManager.LayoutParams layoutParams, int i, Window window) {
        if (this.bottomBar.getVisibility() == 8) {
            i = 0;
        }
        layoutParams.y = i;
        window.setAttributes(layoutParams);
    }

    private void setUpAutoDismiss() {
        if (this.autoDismissEnabled) {
            this.root.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$setUpAutoDismiss$4();
                }
            }, this.autoDismissDelayTime);
        }
    }

    private void setupWindow() {
        final Window window = getDialog().getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        final WindowManager.LayoutParams attributes = window.getAttributes();
        View viewFindViewById = getActivity() == null ? null : requireActivity().findViewById(h70.g.tabContainer);
        this.bottomBar = viewFindViewById;
        if (viewFindViewById != null) {
            final int iRound = Math.round(getResources().getDimension(h70.d.bottombar_height));
            this.bottomBarLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.support.dialog.p
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    this.a.lambda$setupWindow$6(attributes, iRound, window);
                }
            };
            attributes.y = this.bottomBar.getVisibility() != 8 ? iRound : 0;
            this.bottomBar.getViewTreeObserver().addOnGlobalLayoutListener(this.bottomBarLayoutListener);
        }
        attributes.gravity = 80;
        attributes.flags &= -3;
        attributes.width = e0.m(getContext());
        window.setAttributes(attributes);
        if (this.bannerModal) {
            return;
        }
        window.setFlags(32, 32);
    }

    public void dismiss() {
        dismissWithAnimation(new Runnable() { // from class: com.disney.wdpro.support.dialog.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$dismiss$2();
            }
        });
    }

    public void dismissAllowingStateLoss() {
        dismissWithAnimation(new Runnable() { // from class: com.disney.wdpro.support.dialog.o
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$dismissAllowingStateLoss$3();
            }
        });
    }

    public void dismissAllowingStateLossSilently() {
        List<d> list = this.listeners;
        if (list != null) {
            list.clear();
        }
        dismissAllowingStateLoss();
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    public com.disney.wdpro.support.dialog.c.EnumC0012c getHierarchy() {
        return (this.bannerHierarchy != null || getArguments() == null) ? this.bannerHierarchy : (com.disney.wdpro.support.dialog.c.EnumC0012c) getArguments().getSerializable(HIERARCHY);
    }

    public boolean isTransactional() {
        return this.isTransactional;
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("ErrorBannerFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "ErrorBannerFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ErrorBannerFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.analyticsHelper = requireActivity().getApplication().u().getAnalyticsHelper();
        if (getArguments() != null) {
            this.bannerHierarchy = (com.disney.wdpro.support.dialog.c.EnumC0012c) getArguments().getSerializable(HIERARCHY);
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

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        CharSequence charSequence;
        String string;
        int i;
        try {
            TraceMachine.enterMethod(this._nr_trace, "ErrorBannerFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ErrorBannerFragment#onCreateView", (ArrayList) null);
        }
        View viewInflate = layoutInflater.inflate(h70.i.fragment_error_banner, (ViewGroup) null);
        this.root = viewInflate;
        this.content = viewInflate.findViewById(h70.g.banner_content);
        View view = (ImageButton) this.root.findViewById(h70.g.refresh_banner_button);
        View view2 = (ImageButton) this.root.findViewById(h70.g.dismiss_banner_button);
        TextView textView = (TextView) this.root.findViewById(h70.g.banner_title);
        TextView textView2 = (TextView) this.root.findViewById(h70.g.banner_message);
        this.isTransactional = getArguments().getBoolean(IS_TRANSACTIONAL, false);
        this.withRetry = getArguments().getBoolean(WITH_RETRY, false);
        this.disableAutoLink = getArguments().getBoolean(DISABLE_AUTOLINK, false);
        if (bundle != null) {
            string = bundle.getString(BANNER_TITLE);
            charSequence = bundle.getCharSequence(BANNER_MESSAGE);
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
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        int i2 = c.$SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[this.bannerHierarchy.ordinal()];
        if (i2 == 1) {
            i = h70.c.banner_green;
        } else if (i2 == 2) {
            i = h70.c.banner_active_blue;
        } else if (i2 == 3) {
            i = h70.c.banner_orange;
            dVar.f(com.disney.wdpro.commons.utils.m.a(getString(h70.l.accessibility_error_banner_prefix)));
        } else if (i2 != 4) {
            i = h70.c.banner_dark_blue;
            dVar.f(com.disney.wdpro.commons.utils.m.a(getString(h70.l.accessibility_error_banner_prefix)));
        } else {
            i = h70.c.hyperion_slate_900;
        }
        this.root.setBackgroundColor(l4.h.d(getResources(), i, (Resources.Theme) null));
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.lambda$onCreateView$0(view3);
            }
        });
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.lambda$onCreateView$1(view3);
            }
        });
        if (this.autoDismissEnabled) {
            view.setVisibility(8);
            view2.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.title)) {
            dVar.f(this.title);
        }
        dVar.f(this.message.toString());
        String string2 = dVar.toString();
        this.contentDescription = string2;
        this.content.setContentDescription(string2);
        clearContentDescription(this.root, this.content, textView2, view, view2);
        View view3 = this.root;
        TraceMachine.exitMethod();
        return view3;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        List<d> list = this.listeners;
        if (list != null) {
            for (d dVar : list) {
                if (this.retry) {
                    dVar.onErrorBannerRetry(getTag());
                } else {
                    dVar.onErrorBannerDismiss(getTag());
                }
            }
        }
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        setUpAutoDismiss();
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString(BANNER_TITLE, this.title);
        bundle.putCharSequence(BANNER_MESSAGE, this.message);
        super.onSaveInstanceState(bundle);
    }

    public void onStart() {
        int integer;
        super.onStart();
        try {
            integer = getResources().getInteger(h70.h.error_banner_animation_duration);
        } catch (Resources.NotFoundException unused) {
            integer = 200;
        }
        setupWindow();
        getView().startAnimation(AnimationUtils.loadAnimation(getContext(), h70.a.slide_in));
        this.analyticsHelper.e("User Alert", new Map.Entry[]{q1.m("alert.type", this.errorType), q1.m("alert.message", this.message.toString()), q1.m("alert.title", this.title)});
        this.content.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.j
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onStart$5();
            }
        }, integer);
    }

    public void onStop() {
        super.onStop();
        if (this.bottomBarLayoutListener != null) {
            this.bottomBar.getViewTreeObserver().removeOnGlobalLayoutListener(this.bottomBarLayoutListener);
        }
    }

    public void show(FragmentManager fragmentManager, String str) {
        if (isAdded() || isVisible()) {
            return;
        }
        super.show(fragmentManager, str);
    }

    public boolean showAllowingStateLoss(FragmentManager fragmentManager, String str) {
        if (isAdded() || isVisible()) {
            return false;
        }
        if ((getActivity() != null && requireActivity().isFinishing()) || fragmentManager.R0()) {
            return false;
        }
        n0 n0VarR = fragmentManager.r();
        n0VarR.f(this, str);
        n0VarR.l();
        return true;
    }

    public int show(n0 n0Var, String str) {
        if (isAdded() || isVisible()) {
            return 0;
        }
        return super.show(n0Var, str);
    }
}
