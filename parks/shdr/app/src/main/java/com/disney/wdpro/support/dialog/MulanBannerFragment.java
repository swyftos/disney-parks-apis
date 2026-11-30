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
import android.widget.Button;
import android.widget.ImageView;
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
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ConstantsKt;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class MulanBannerFragment extends DialogFragment {
    public static final String BANNER_ANIMATION = "bannerAnimation";
    public static final String BANNER_MESSAGE = "bannerMessage";
    public static final String BANNER_POSITION_Y = "bannerPositionY";
    public static final String BANNER_TITLE = "bannerTitle";
    public static final String BANNER_TYPE = "banner_type";
    public static final String CANCEL_TIME = "cancel_time";
    public static final String CANCEL_TIME_WITH_CLOSE_BUTTON = "cancel_time_with_close_button";
    public static final String CONFIRM_CONTENT = "confirmContent";
    public static final String HIERARCHY = "hierarchy";
    public static final int HTTP_ERROR_STATUS_CODE_BANNER_DISPLAY_DURATION = 2000;
    public static final String HTTP_ERROR_STATUS_CODE_BANNER_TAG = "httpErrorStatusCodeBannerTag";
    public static final String IS_MESSAGE_MULTI_LINE = "isMessageMultiLine";
    public static final String IS_SINGLE_LAYOUT = "isSingleLayout";
    public static final String IS_TITLE_MULTI_LINE = "isTitleMultiLine";
    public static final String IS_TRANSACTIONAL = "isTransactional";
    public static final String MODAL = "modal";
    private AnalyticsHelper analyticsHelper;
    private int animationRes;
    private ImageView bannerCloseImageView;
    private String confirmContent;
    private ConfirmListener confirmListener;
    private TextView confirmTextView;
    private DismissListener dismissListener;
    private MulanBanner.Hierarchy hierarchy;
    private boolean isMessageMultiLine;
    private boolean isSingleLayout;
    private boolean isTitleMultiLine;
    private boolean isTransactional;
    private List<ErrorBannerListener> listeners;
    private String message;
    private boolean modal;
    private int positionY;
    private View root;
    private String title;
    private MulanBanner.BannerType bannerType = MulanBanner.BannerType.NONE_ICON;
    private int autoCancelTime = -1;
    private int autoCancelTimeWithCloseButton = -1;

    public interface ConfirmListener {
        void onConfirm();
    }

    public interface DismissListener {
        boolean isErrorBannerLocked();

        void setIsErrorBannerLocked(boolean z);
    }

    public interface ErrorBannerListener {
        void onErrorBannerDismiss(String str);
    }

    public static MulanBannerFragment getInstance(MulanBanner.Builder builder) {
        MulanBannerFragment mulanBannerFragment = new MulanBannerFragment();
        mulanBannerFragment.listeners = builder.getListeners();
        mulanBannerFragment.setCancelable(builder.isCancelable());
        mulanBannerFragment.confirmListener = builder.getConfirmListener();
        mulanBannerFragment.dismissListener = builder.getDismissListener();
        Bundle bundle = new Bundle();
        bundle.putSerializable("hierarchy", builder.getHierarchy());
        bundle.putBoolean("isTransactional", builder.isTransactional());
        bundle.putBoolean(IS_SINGLE_LAYOUT, builder.isSingleLayout());
        bundle.putBoolean(IS_TITLE_MULTI_LINE, builder.isTitleMultiLine());
        bundle.putBoolean(IS_MESSAGE_MULTI_LINE, builder.isMessageMultiLine());
        bundle.putString("bannerMessage", builder.getMessage());
        bundle.putString("bannerTitle", builder.getTitle());
        bundle.putInt(BANNER_ANIMATION, builder.getBannerAnimation());
        bundle.putInt(BANNER_POSITION_Y, builder.getBannerPositionY());
        bundle.putBoolean("modal", builder.isModal());
        bundle.putInt("cancel_time", builder.getAutoCancelTime());
        bundle.putInt(CANCEL_TIME_WITH_CLOSE_BUTTON, builder.getAutoCancelTimeWithCloseButton());
        bundle.putSerializable(BANNER_TYPE, builder.getBannerType() != null ? builder.getBannerType() : MulanBanner.BannerType.NONE_ICON);
        bundle.putString("confirmContent", builder.getConfirmContent());
        mulanBannerFragment.setArguments(bundle);
        return mulanBannerFragment;
    }

    private void initViewAccessibility() {
        if (AccessibilityUtil.getInstance(requireContext()).isAccessibilityService()) {
            AccessibilityUtil.setAccessibilityDelegate(this.confirmTextView, Button.class.getName());
            AccessibilityUtil.setAccessibilityDelegate(this.bannerCloseImageView, getString(R.string.accessibility_close_content_description), Button.class.getName());
            this.bannerCloseImageView.setVisibility(0);
        }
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

    public MulanBanner.Hierarchy getHierarchy() {
        return (this.hierarchy != null || getArguments() == null) ? this.hierarchy : (MulanBanner.Hierarchy) getArguments().getSerializable("hierarchy");
    }

    public boolean isTransactional() {
        return this.isTransactional;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.analyticsHelper = ((CommonsComponentProvider) getActivity().getApplication()).getCommonsComponent().getAnalyticsHelper();
        if (getArguments() != null) {
            this.hierarchy = (MulanBanner.Hierarchy) getArguments().getSerializable("hierarchy");
            this.bannerType = (MulanBanner.BannerType) getArguments().getSerializable(BANNER_TYPE);
            this.message = getArguments().getString("bannerMessage");
            this.title = getArguments().getString("bannerTitle");
            this.isTransactional = getArguments().getBoolean("isTransactional", false);
            this.isSingleLayout = getArguments().getBoolean(IS_SINGLE_LAYOUT, false);
            this.isTitleMultiLine = getArguments().getBoolean(IS_TITLE_MULTI_LINE, false);
            this.isMessageMultiLine = getArguments().getBoolean(IS_MESSAGE_MULTI_LINE, false);
            this.modal = getArguments().getBoolean("modal");
            this.autoCancelTime = getArguments().getInt("cancel_time");
            this.autoCancelTimeWithCloseButton = getArguments().getInt(CANCEL_TIME_WITH_CLOSE_BUTTON);
            this.confirmContent = getArguments().getString("confirmContent");
            this.animationRes = getArguments().getInt(BANNER_ANIMATION);
            this.positionY = getArguments().getInt(BANNER_POSITION_Y);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialogShow = new AlertDialog.Builder(getActivity(), R.style.mulan_banner).show();
        alertDialogShow.setCanceledOnTouchOutside(false);
        Window window = alertDialogShow.getWindow();
        int i = this.animationRes;
        if (i > 0) {
            window.setWindowAnimations(i);
        } else {
            window.setWindowAnimations(R.style.banner_animation);
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.flags &= -3;
        attributes.width = -1;
        int i2 = this.positionY;
        if (i2 > 0) {
            attributes.y = i2;
        }
        window.setAttributes(attributes);
        if (!this.modal) {
            alertDialogShow.getWindow().setFlags(32, 32);
        }
        return alertDialogShow;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        if (this.isSingleLayout) {
            this.root = layoutInflater.inflate(R.layout.mulan_banner_signle_layout, (ViewGroup) null);
        } else {
            View viewInflate = layoutInflater.inflate(R.layout.mulan_banner_multi_layout, (ViewGroup) null);
            this.root = viewInflate;
            TextView textView = (TextView) viewInflate.findViewById(R.id.bannerTitle);
            if (this.isTitleMultiLine) {
                textView.setMaxLines(3);
            } else {
                textView.setMaxLines(1);
            }
            String str = this.title;
            if (str == null || str.isEmpty()) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(this.title);
            }
        }
        ImageView imageView = (ImageView) this.root.findViewById(R.id.bannerStatusImage);
        TextView textView2 = (TextView) this.root.findViewById(R.id.bannerMessage);
        this.confirmTextView = (TextView) this.root.findViewById(R.id.bannerConfirmText);
        this.bannerCloseImageView = (ImageView) this.root.findViewById(R.id.bannerCloseImage);
        imageView.setVisibility(this.bannerType == MulanBanner.BannerType.NONE_ICON ? 8 : 0);
        MulanBanner.BannerType bannerType = this.bannerType;
        if (bannerType == MulanBanner.BannerType.SUCCESS) {
            imageView.setImageResource(R.drawable.shdr_mulan_toast_success_icon);
        } else if (bannerType == MulanBanner.BannerType.WARNING) {
            imageView.setImageResource(R.drawable.shdr_mulan_toast_warning_icon);
        } else if (bannerType == MulanBanner.BannerType.ERROR) {
            imageView.setImageResource(R.drawable.shdr_mulan_toast_error_icon);
        }
        if (!TextUtils.isEmpty(this.message)) {
            if (!this.isSingleLayout) {
                if (this.isMessageMultiLine) {
                    textView2.setMaxLines(10);
                } else {
                    textView2.setMaxLines(2);
                }
            }
            textView2.setText(this.message);
            textView2.setLinkTextColor(getResources().getColor(R.color.shdr_mulan_activate_blue));
            Linkify.addLinks(textView2, Patterns.PHONE, BridgeWebViewClient.TEL_TYPE, Linkify.sPhoneNumberMatchFilter, Linkify.sPhoneNumberTransformFilter);
        }
        this.bannerCloseImageView.setVisibility(this.autoCancelTime == -1 ? 0 : 8);
        this.bannerCloseImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.MulanBannerFragment.1
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (MulanBannerFragment.this.dismissListener == null || !MulanBannerFragment.this.dismissListener.isErrorBannerLocked()) {
                    MulanBannerFragment.this.dismiss();
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        if (this.autoCancelTime != -1 && !AccessibilityUtil.getInstance(requireContext()).isAccessibilityService()) {
            new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.MulanBannerFragment.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (MulanBannerFragment.this.getActivity() != null) {
                        MulanBannerFragment.this.dismissAllowingStateLoss();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, this.autoCancelTime);
        }
        if (this.autoCancelTimeWithCloseButton != -1) {
            new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.MulanBannerFragment.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    MulanBannerFragment.this.dismissAllowingStateLoss();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, this.autoCancelTimeWithCloseButton);
        }
        if (this.confirmContent != null) {
            this.confirmTextView.setVisibility(0);
            this.confirmTextView.setText(this.confirmContent);
            this.confirmTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.MulanBannerFragment.4
                @Override // android.view.View.OnClickListener
                @SensorsDataInstrumented
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    if (MulanBannerFragment.this.confirmListener != null) {
                        MulanBannerFragment.this.confirmListener.onConfirm();
                    }
                    MulanBannerFragment.this.dismiss();
                    SensorsDataAutoTrackHelper.trackViewOnClick(view);
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
        View view = this.root;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        ConstantsKt.setErrorCodeBannerShowing(false);
        List<ErrorBannerListener> list = this.listeners;
        if (list != null) {
            Iterator<ErrorBannerListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onErrorBannerDismiss(getTag());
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
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        this.analyticsHelper.trackAction("User Alert", Maps.immutableEntry("alert.type", this.bannerType.getName()), Maps.immutableEntry("alert.message", this.message), Maps.immutableEntry(GuestPhotoAnalyticsConstants.ALERT_TITLE, this.title));
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        initViewAccessibility();
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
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
        if ((isAdded() || isVisible()) && ConstantsKt.isErrorCodeBannerShowing()) {
            return 0;
        }
        return super.show(fragmentTransaction, str);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        if (ConstantsKt.isErrorCodeBannerShowing() || isAdded() || isVisible()) {
            return;
        }
        super.show(fragmentManager, str);
    }

    public void showAllowingStateLoss(FragmentManager fragmentManager, String str) {
        if (isAdded() || isVisible()) {
            return;
        }
        if ((getActivity() == null || !(getActivity().isFinishing() || getActivity().isDestroyed())) && !ConstantsKt.isErrorCodeBannerShowing()) {
            if (HTTP_ERROR_STATUS_CODE_BANNER_TAG.equals(str)) {
                ConstantsKt.setErrorCodeBannerShowing(true);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this, str);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
