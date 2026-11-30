package com.disney.wdpro.myplanrevamp.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.myplanrevamp.databinding.ActivityDialogBinding;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanEntryPassFragment;
import com.disney.wdpro.myplanrevamp.model.TicketInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/MyPlanEntryPassActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onAttachedToWindow", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanEntryPassActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PLAN_DATE_PARAM = "plan_date_param";
    public static final String PLAN_ID_PARAM = "plan_id_param";
    public static final String TICKET_INFOS_PARAM = "ticket_infos_param";

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/MyPlanEntryPassActivity$Companion;", "", "<init>", "()V", "TICKET_INFOS_PARAM", "", "PLAN_ID_PARAM", "PLAN_DATE_PARAM", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "planId", "planDate", "ticketInfos", "", "Lcom/disney/wdpro/myplanrevamp/model/TicketInfo;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String planId, String planDate, List<TicketInfo> ticketInfos) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(ticketInfos, "ticketInfos");
            Intent intent = new Intent(context, (Class<?>) MyPlanEntryPassActivity.class);
            intent.putExtra(MyPlanEntryPassActivity.TICKET_INFOS_PARAM, (Serializable) ticketInfos);
            intent.putExtra(MyPlanEntryPassActivity.PLAN_ID_PARAM, planId);
            intent.putExtra(MyPlanEntryPassActivity.PLAN_DATE_PARAM, planDate);
            return intent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.app.Activity*/.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            window.getDecorView().setBackgroundColor(0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.gravity = 80;
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityDialogBinding activityDialogBindingInflate = ActivityDialogBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityDialogBindingInflate, "inflate(...)");
        setContentView(activityDialogBindingInflate.getRoot());
        Serializable serializableExtra = getIntent().getSerializableExtra(TICKET_INFOS_PARAM);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.myplanrevamp.model.TicketInfo>");
        String stringExtra = getIntent().getStringExtra(PLAN_ID_PARAM);
        String stringExtra2 = getIntent().getStringExtra(PLAN_DATE_PARAM);
        this.navigator.to(MyPlanEntryPassFragment.INSTANCE.newInstance(stringExtra, stringExtra2, (List) serializableExtra)).noPush().navigate();
    }
}
