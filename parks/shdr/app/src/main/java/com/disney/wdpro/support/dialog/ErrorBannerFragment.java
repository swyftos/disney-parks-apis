package com.disney.wdpro.support.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.text.util.Linkify;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.guestphotolib.utils.GuestPhotoAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.bridge.BridgeWebViewClient;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.font.DisneyFonts;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class ErrorBannerFragment extends DialogFragment {
    public static final String BANNER_MESSAGE = "bannerMessage";
    public static final String BANNER_TITLE = "bannerTitle";
    public static final String CANCEL_TIME = "cancel_time";
    public static final String CONFIRM_CONYENT = "confirmContent";
    private static final int EXTRA_FOCUS_DELAY = 200;
    public static final String HIERARCHY = "hierarchy";
    public static final String IS_TRANSACTIONAL = "isTransactional";
    public static final String MODAL = "modal";
    public static final String TYPE = "type";
    public static final String WITH_RETRY = "withRetry";
    private AnalyticsHelper analyticsHelper;
    private String confirmContent;
    private ConfirmListener confirmListener;
    private View content;
    private DismissListener dismissListener;
    private Banner.Hierarchy hierarchy;
    private boolean isTransactional;
    private List<ErrorBannerListener> listeners;
    private String message;
    private boolean modal;
    private boolean retry;
    private View root;
    private String title;
    private String type;
    private boolean withRetry;
    private int autoCancelTime = -1;
    private int animationDuration = 200;

    /* JADX INFO: renamed from: com.disney.wdpro.support.dialog.ErrorBannerFragment$7, reason: invalid class name */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy;

        static {
            int[] iArr = new int[Banner.Hierarchy.values().length];
            $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy = iArr;
            try {
                iArr[Banner.Hierarchy.TRANSACTIONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[Banner.Hierarchy.PROMOTIONAL_ALERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[Banner.Hierarchy.POSITIVE_ALERT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface ConfirmListener {
        void onConfirm();
    }

    public interface DismissListener {
        boolean isErrorBannerLocked();

        void setIsErrorBannerLocked(boolean z);
    }

    public interface ErrorBannerListener {
        void onErrorBannerDismiss(String str);

        void onErrorBannerRetry(String str);
    }

    private void clearContentDescription(View... viewArr) {
        for (View view : viewArr) {
            view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment.5
                @Override // android.view.View.AccessibilityDelegate
                public boolean dispatchPopulateAccessibilityEvent(View view2, AccessibilityEvent accessibilityEvent) {
                    return accessibilityEvent.getEventType() == 32 || super.dispatchPopulateAccessibilityEvent(view2, accessibilityEvent);
                }

                @Override // android.view.View.AccessibilityDelegate
                public void onPopulateAccessibilityEvent(View view2, AccessibilityEvent accessibilityEvent) {
                    super.onPopulateAccessibilityEvent(view2, accessibilityEvent);
                    if (accessibilityEvent.getEventType() == 32) {
                        accessibilityEvent.setContentDescription(ErrorBannerFragment.this.getString(R.string.word_plus_white_space));
                    }
                }
            });
        }
    }

    public static ErrorBannerFragment getInstance(Banner.Builder builder) {
        ErrorBannerFragment errorBannerFragment = new ErrorBannerFragment();
        errorBannerFragment.listeners = builder.getListeners();
        errorBannerFragment.setCancelable(builder.isCancelable());
        errorBannerFragment.confirmListener = builder.getConfirmListener();
        errorBannerFragment.dismissListener = builder.getDismissListener();
        Bundle bundle = new Bundle();
        bundle.putSerializable("hierarchy", builder.getHierarchy());
        bundle.putBoolean("isTransactional", builder.isTransactional());
        bundle.putBoolean(WITH_RETRY, builder.isWithRetry());
        bundle.putString("bannerMessage", builder.getMessage());
        bundle.putString("bannerTitle", builder.getTitle());
        bundle.putBoolean("modal", builder.isModal());
        bundle.putInt("cancel_time", builder.getAutoCancelTime());
        bundle.putString("type", builder.getBannerType() != null ? builder.getBannerType().getName() : null);
        bundle.putString("confirmContent", builder.getConfirmContent());
        errorBannerFragment.setArguments(bundle);
        return errorBannerFragment;
    }

    @Deprecated
    private static ErrorBannerFragment getInstance(boolean z, boolean z2, ErrorBannerListener errorBannerListener, String str, String str2, boolean z3) {
        ErrorBannerFragment errorBannerFragment = new ErrorBannerFragment();
        if (errorBannerListener != null) {
            errorBannerFragment.listeners = Lists.newArrayList(errorBannerListener);
        }
        errorBannerFragment.setCancelable(z3);
        Bundle bundle = new Bundle();
        bundle.putSerializable("hierarchy", Banner.Hierarchy.SERVICE_ERROR);
        bundle.putBoolean("isTransactional", z);
        bundle.putBoolean(WITH_RETRY, z2);
        bundle.putString("bannerMessage", str2);
        bundle.putString("bannerTitle", str);
        bundle.putBoolean("modal", false);
        errorBannerFragment.setArguments(bundle);
        return errorBannerFragment;
    }

    @Deprecated
    public static ErrorBannerFragment newInstance(String str, String str2, boolean z, ErrorBannerListener errorBannerListener) {
        return getInstance(false, z, errorBannerListener, str, str2, false);
    }

    @Deprecated
    public static ErrorBannerFragment newInstance(boolean z, ErrorBannerListener errorBannerListener) {
        return getInstance(false, z, errorBannerListener, null, null, false);
    }

    @Deprecated
    public static ErrorBannerFragment newTransactionalInstance(ErrorBannerListener errorBannerListener) {
        return getInstance(true, false, errorBannerListener, null, null, false);
    }

    @Deprecated
    public static ErrorBannerFragment newTransactionalInstance(String str, String str2, ErrorBannerListener errorBannerListener) {
        return getInstance(true, false, errorBannerListener, str, str2, false);
    }

    public void dismissAllowingStateLossSilently() {
        List<ErrorBannerListener> list = this.listeners;
        if (list != null) {
            list.clear();
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public Banner.Hierarchy getHierarchy() {
        return (this.hierarchy != null || getArguments() == null) ? this.hierarchy : (Banner.Hierarchy) getArguments().getSerializable("hierarchy");
    }

    public boolean isTransactional() {
        return this.isTransactional;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.analyticsHelper = ((CommonsComponentProvider) getActivity().getApplication()).getCommonsComponent().getAnalyticsHelper();
        if (getArguments() != null) {
            this.hierarchy = (Banner.Hierarchy) getArguments().getSerializable("hierarchy");
            this.message = getArguments().getString("bannerMessage");
            this.title = getArguments().getString("bannerTitle");
            this.withRetry = getArguments().getBoolean(WITH_RETRY);
            this.isTransactional = getArguments().getBoolean("isTransactional");
            this.modal = getArguments().getBoolean("modal");
            this.type = getArguments().getString("type");
            this.autoCancelTime = getArguments().getInt("cancel_time");
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialogShow = new AlertDialog.Builder(getActivity(), R.style.error_banner).show();
        alertDialogShow.setCanceledOnTouchOutside(false);
        Window window = alertDialogShow.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.flags &= -3;
        attributes.width = -1;
        window.setAttributes(attributes);
        if (!this.modal) {
            alertDialogShow.getWindow().setFlags(32, 32);
        }
        return alertDialogShow;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        int i;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        String string2 = null;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_error_banner, (ViewGroup) null);
        this.root = viewInflate;
        this.content = viewInflate.findViewById(R.id.banner_content);
        View view = (ImageButton) this.root.findViewById(R.id.refresh_banner_button);
        View view2 = (ImageButton) this.root.findViewById(R.id.dismiss_banner_button);
        TextView textView = (TextView) this.root.findViewById(R.id.banner_title);
        TextView textView2 = (TextView) this.root.findViewById(R.id.banner_message);
        this.isTransactional = getArguments().getBoolean("isTransactional", false);
        this.withRetry = getArguments().getBoolean(WITH_RETRY, false);
        this.confirmContent = getArguments().getString("confirmContent");
        TextView textView3 = (TextView) this.root.findViewById(R.id.confirm_banner_textview);
        textView.setTypeface(DisneyFonts.getAvenirHeavyTypeface(getActivity()), 1);
        textView2.setTypeface(DisneyFonts.getAvenirRomanTypeface(getActivity()), 0);
        if (bundle != null) {
            string2 = bundle.getString("bannerTitle");
            string = bundle.getString("bannerMessage");
        } else {
            string = null;
        }
        if (string2 != null) {
            this.title = string2;
        }
        if (string != null) {
            this.message = string;
        }
        String str = this.title;
        if (str == null || str.isEmpty()) {
            textView.setVisibility(8);
        } else {
            textView.setText(this.title);
        }
        String str2 = this.message;
        if (str2 == null || str2.isEmpty()) {
            RuntimeException runtimeException = new RuntimeException("Banner must have a message");
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            throw runtimeException;
        }
        textView2.setText(this.message);
        Linkify.addLinks(textView2, Patterns.PHONE, BridgeWebViewClient.TEL_TYPE, Linkify.sPhoneNumberMatchFilter, Linkify.sPhoneNumberTransformFilter);
        view.setVisibility(!this.withRetry ? 8 : 0);
        int i2 = AnonymousClass7.$SwitchMap$com$disney$wdpro$support$dialog$Banner$Hierarchy[this.hierarchy.ordinal()];
        if (i2 == 1) {
            i = R.color.banner_orange;
        } else if (i2 != 2) {
            i = i2 != 3 ? R.color.banner_dark_blue : R.color.banner_active_blue;
        } else {
            i = R.color.banner_green;
        }
        this.root.setBackgroundColor(getResources().getColor(i));
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment.1
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view3) {
                NBSActionInstrumentation.onClickEventEnter(view3);
                ErrorBannerFragment.this.retry = true;
                ErrorBannerFragment.this.dismiss();
                SensorsDataAutoTrackHelper.trackViewOnClick(view3);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        view2.setVisibility(this.autoCancelTime != -1 ? 8 : 0);
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment.2
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view3) {
                NBSActionInstrumentation.onClickEventEnter(view3);
                if (ErrorBannerFragment.this.dismissListener != null && ErrorBannerFragment.this.dismissListener.isErrorBannerLocked()) {
                    SensorsDataAutoTrackHelper.trackViewOnClick(view3);
                    NBSActionInstrumentation.onClickEventExit();
                } else {
                    ErrorBannerFragment.this.retry = false;
                    ErrorBannerFragment.this.dismiss();
                    SensorsDataAutoTrackHelper.trackViewOnClick(view3);
                    NBSActionInstrumentation.onClickEventExit();
                }
            }
        });
        if (this.autoCancelTime != -1) {
            new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ErrorBannerFragment.this.dismissAllowingStateLoss();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, this.autoCancelTime);
        }
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        if (!TextUtils.isEmpty(this.title)) {
            contentDescriptionBuilder.append(this.title);
        }
        contentDescriptionBuilder.append(this.message);
        this.content.setContentDescription(contentDescriptionBuilder.toString());
        if (this.confirmContent != null) {
            textView3.setVisibility(0);
            view2.setVisibility(8);
            textView3.setText(this.confirmContent);
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment.4
                @Override // android.view.View.OnClickListener
                @SensorsDataInstrumented
                public void onClick(View view3) {
                    NBSActionInstrumentation.onClickEventEnter(view3);
                    if (ErrorBannerFragment.this.confirmListener != null) {
                        ErrorBannerFragment.this.confirmListener.onConfirm();
                    }
                    ErrorBannerFragment.this.dismiss();
                    SensorsDataAutoTrackHelper.trackViewOnClick(view3);
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
        clearContentDescription(this.root, this.content, textView2, view, view2, textView3);
        View view3 = this.root;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view3;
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
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("bannerTitle", this.title);
        bundle.putString("bannerMessage", this.message);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        this.animationDuration = getResources().getInteger(R.integer.error_banner_animation_duration);
        if (getDialog() != null) {
            getDialog().getWindow().setWindowAnimations(R.style.banner_animation);
        }
        this.analyticsHelper.trackAction("User Alert", Maps.immutableEntry("alert.type", this.type), Maps.immutableEntry("alert.message", this.message), Maps.immutableEntry(GuestPhotoAnalyticsConstants.ALERT_TITLE, this.title));
        this.content.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.ErrorBannerFragment.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ErrorBannerFragment.this.content.sendAccessibilityEvent(128);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, this.animationDuration);
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction fragmentTransaction, String str) {
        if (isAdded() || isVisible()) {
            return 0;
        }
        return super.show(fragmentTransaction, str);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        if (isAdded() || isVisible()) {
            return;
        }
        super.show(fragmentManager, str);
    }

    public void showAllowingStateLoss(FragmentManager fragmentManager, String str) {
        if (isAdded() || isVisible()) {
            return;
        }
        if (getActivity() == null || !(getActivity().isFinishing() || getActivity().isDestroyed())) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this, str);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
