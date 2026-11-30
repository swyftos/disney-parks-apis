package com.disney.wdpro.myplanrevamp.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.myplanrevamp.databinding.ActivityDialogBinding;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanCancelDSPFragment;
import com.disney.wdpro.myplanrevamp.model.CancelTicketInfo;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCancelDSPActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanCancelDSPActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DSP_TRACK_FACILITY_ID = "dsp_track_facility_id";
    public static final String DSP_TRACK_PRODUCT_NAME = "dsp_track_product_name";
    public static final String DSP_TRACK_PRODUCT_TYPE = "dsp_track_product_type";
    public static final String DSP_TRACK_TIME_SLOT = "dsp_track_time_slot";
    public static final String MY_PLAN_DETAIL_CANCEL_INFOS = "my_plan_detail_cancel_infos";

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCancelDSPActivity$Companion;", "", "<init>", "()V", "MY_PLAN_DETAIL_CANCEL_INFOS", "", "DSP_TRACK_PRODUCT_NAME", "DSP_TRACK_FACILITY_ID", "DSP_TRACK_PRODUCT_TYPE", "DSP_TRACK_TIME_SLOT", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "cancelTicketInfos", "", "Lcom/disney/wdpro/myplanrevamp/model/CancelTicketInfo;", "dspTrackProductName", "dspTrackFacilityId", "dspTrackProductType", "dspTrackTimeSlot", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, List list, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            if ((i & 8) != 0) {
                str2 = "";
            }
            if ((i & 16) != 0) {
                str3 = "";
            }
            if ((i & 32) != 0) {
                str4 = "";
            }
            return companion.createIntent(context, list, str, str2, str3, str4);
        }

        public final Intent createIntent(Context context, List<CancelTicketInfo> cancelTicketInfos, String dspTrackProductName, String dspTrackFacilityId, String dspTrackProductType, String dspTrackTimeSlot) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cancelTicketInfos, "cancelTicketInfos");
            Intrinsics.checkNotNullParameter(dspTrackProductName, "dspTrackProductName");
            Intrinsics.checkNotNullParameter(dspTrackFacilityId, "dspTrackFacilityId");
            Intrinsics.checkNotNullParameter(dspTrackProductType, "dspTrackProductType");
            Intrinsics.checkNotNullParameter(dspTrackTimeSlot, "dspTrackTimeSlot");
            Intent intent = new Intent(context, (Class<?>) MyPlanCancelDSPActivity.class);
            intent.putExtra(MyPlanCancelDSPActivity.MY_PLAN_DETAIL_CANCEL_INFOS, (Serializable) cancelTicketInfos);
            intent.putExtra(MyPlanCancelDSPActivity.DSP_TRACK_PRODUCT_NAME, dspTrackProductName);
            intent.putExtra(MyPlanCancelDSPActivity.DSP_TRACK_FACILITY_ID, dspTrackFacilityId);
            intent.putExtra(MyPlanCancelDSPActivity.DSP_TRACK_PRODUCT_TYPE, dspTrackProductType);
            intent.putExtra(MyPlanCancelDSPActivity.DSP_TRACK_TIME_SLOT, dspTrackTimeSlot);
            return intent;
        }
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider");
        ((MyPlanRevampUIComponentProvider) application).getMyPlanRevampUIComponent().inject(this);
        ActivityDialogBinding activityDialogBindingInflate = ActivityDialogBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityDialogBindingInflate, "inflate(...)");
        setContentView(activityDialogBindingInflate.getRoot());
        Serializable serializableExtra = getIntent().getSerializableExtra(MY_PLAN_DETAIL_CANCEL_INFOS);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.myplanrevamp.model.CancelTicketInfo>");
        this.navigator.to(MyPlanCancelDSPFragment.INSTANCE.newInstance((List) serializableExtra, getIntent().getStringExtra(DSP_TRACK_PRODUCT_NAME), getIntent().getStringExtra(DSP_TRACK_FACILITY_ID), getIntent().getStringExtra(DSP_TRACK_PRODUCT_TYPE), getIntent().getStringExtra(DSP_TRACK_TIME_SLOT))).noPush().navigate();
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
