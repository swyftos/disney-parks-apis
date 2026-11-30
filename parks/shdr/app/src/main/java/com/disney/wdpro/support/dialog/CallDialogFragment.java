package com.disney.wdpro.support.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.hybrid_framework.bridge.BridgeWebViewClient;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.font.DisneyFonts;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class CallDialogFragment extends DialogFragment {
    private static final String ANALYTICS_HELPER = "analytics_helper";
    private static final String EMPTY_STRING = "";
    private static final String ENTITY_TYPE = "entity_type";
    private static final String FACILITY_ID = "facility_id";
    private static final String FINDER_DETAIL_RESERVATION_CALL_CLICK_EVENT = "reservation_call_click";
    private static final String FINDER_DETAIL_RESERVATION_CANCEL_CLICK_EVENT = "reservation_cancel_click";
    private static final String MESSAGE_ARGS = "message";
    private static final String PAGE_NAME = "page_name";
    private static final String PHONE_NUMBER_ARGS = "phoneNumber";
    private static final String SCREEN_TYPE = "screen_type";
    private static final String TITLE_ARGS = "title";
    private AnalyticsHelper analyticsHelper;
    private String entityType;
    private String facilityId;
    private OnCallOptionClickedListener listener;
    private String message;
    private String pageName;
    private String phoneNumber;
    private String screenType;
    private String title;

    public static class Builder {
        private AnalyticsHelper analyticsHelper;
        private String entityType;
        private String facilityId;
        private String message;
        private String phoneNumber;
        private String screenType;
        private String title;

        public CallDialogFragment build() {
            return CallDialogFragment.newInstance(this);
        }

        public Builder withEntityType(AnalyticsHelper analyticsHelper) {
            this.analyticsHelper = analyticsHelper;
            return this;
        }

        public Builder withEntityType(String str) {
            this.entityType = str;
            return this;
        }

        public Builder withFacilityId(String str) {
            this.facilityId = str;
            return this;
        }

        public Builder withMessage(String str) {
            this.message = str;
            return this;
        }

        public Builder withPhoneNumber(String str) {
            this.phoneNumber = str;
            return this;
        }

        public Builder withScreenType(String str) {
            this.screenType = str;
            return this;
        }

        public Builder withTitle(String str) {
            this.title = str;
            return this;
        }
    }

    public interface OnCallOptionClickedListener {
        void onCallOptionClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void analyticsReservationClickEvent(AnalyticsHelper analyticsHelper, String str) {
        if (analyticsHelper == null) {
            return;
        }
        analyticsHelper.trackEvent(str, Maps.immutableEntry("facility_id", this.facilityId), Maps.immutableEntry("screen_type", this.screenType), Maps.immutableEntry("entity_type", this.entityType), Maps.immutableEntry("page_name", this.pageName));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CallDialogFragment newInstance(Builder builder) {
        CallDialogFragment callDialogFragment = new CallDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("title", builder.title);
        bundle.putString(PHONE_NUMBER_ARGS, builder.phoneNumber);
        bundle.putString("message", builder.message);
        bundle.putSerializable("facility_id", builder.facilityId);
        bundle.putSerializable("entity_type", builder.entityType);
        bundle.putSerializable("screen_type", builder.screenType);
        callDialogFragment.analyticsHelper = builder.analyticsHelper;
        callDialogFragment.setArguments(bundle);
        return callDialogFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnCallOptionClickedListener) {
            this.listener = (OnCallOptionClickedListener) context;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.title = getArguments().getString("title");
            this.phoneNumber = getArguments().getString(PHONE_NUMBER_ARGS);
            this.message = getArguments().getString("message");
            this.facilityId = getArguments().getString("facility_id");
            this.entityType = getArguments().getString("entity_type");
            this.screenType = getArguments().getString("screen_type");
            this.pageName = "content/finder/" + this.entityType + "/" + this.facilityId;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, androidx.fragment.app.FragmentActivity] */
    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final ?? activity = getActivity();
        LayoutInflater layoutInflater = getActivity().getLayoutInflater();
        if (bundle != null) {
            this.title = bundle.getString("title");
            this.message = bundle.getString("message");
            this.phoneNumber = bundle.getString(PHONE_NUMBER_ARGS);
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.message);
        View viewInflate = layoutInflater.inflate(zIsEmpty ? R.layout.call_dialog_only_phone_number : R.layout.call_dialog, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.telephony_dialog_message)).setText(zIsEmpty ? this.phoneNumber : this.message);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(viewInflate).setTitle(zIsEmpty ? "" : this.title).setPositiveButton(R.string.dialog_call, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.dialog.CallDialogFragment.2
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.content.DialogInterface.OnClickListener
            @SensorsDataInstrumented
            public void onClick(DialogInterface dialogInterface, int i) {
                if (activity.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
                    if (CallDialogFragment.this.listener != null) {
                        CallDialogFragment.this.listener.onCallOptionClicked();
                    }
                    Intent intent = new Intent("android.intent.action.DIAL");
                    intent.setData(Uri.parse(BridgeWebViewClient.TEL_TYPE.concat(CallDialogFragment.this.phoneNumber)));
                    activity.startActivity(intent);
                    CallDialogFragment callDialogFragment = CallDialogFragment.this;
                    callDialogFragment.analyticsReservationClickEvent(callDialogFragment.analyticsHelper, CallDialogFragment.FINDER_DETAIL_RESERVATION_CALL_CLICK_EVENT);
                } else {
                    Banner.from(activity.getString(com.disney.wdpro.commons.R.string.common_not_supported), "NO_TELEPHONY", activity).cancelable().show();
                }
                SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
            }
        }).setNegativeButton(R.string.dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.dialog.CallDialogFragment.1
            @Override // android.content.DialogInterface.OnClickListener
            @SensorsDataInstrumented
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                CallDialogFragment callDialogFragment = CallDialogFragment.this;
                callDialogFragment.analyticsReservationClickEvent(callDialogFragment.analyticsHelper, CallDialogFragment.FINDER_DETAIL_RESERVATION_CANCEL_CLICK_EVENT);
                SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
            }
        }).setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.support.dialog.CallDialogFragment.3
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                Typeface avenirHeavyTypeface = DisneyFonts.getAvenirHeavyTypeface(activity);
                AlertDialog alertDialog = (AlertDialog) dialogInterface;
                alertDialog.getButton(-2).setTypeface(avenirHeavyTypeface);
                alertDialog.getButton(-1).setTypeface(avenirHeavyTypeface);
            }
        });
        return alertDialogCreate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("title", this.title);
        bundle.putString("message", this.message);
        bundle.putString(PHONE_NUMBER_ARGS, this.phoneNumber);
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
}
