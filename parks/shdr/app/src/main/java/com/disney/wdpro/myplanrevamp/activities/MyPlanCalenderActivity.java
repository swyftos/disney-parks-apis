package com.disney.wdpro.myplanrevamp.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.myplanrevamp.databinding.ActivityDialogBinding;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.mulan_calender.constant.CalenderConst;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0014J\b\u0010\n\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCalenderActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onAttachedToWindow", "onDestroy", "finish", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanCalenderActivity extends BaseActivity {
    public static final String COPY_TEMPLATE_FIRST_DAY = "first_day_items";
    public static final String COPY_TEMPLATE_SECOND_DAY = "second_day_items";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String ENTRY_FROM = "entry_from";
    public static final String PLAN_DATE = "plan_date";
    public static final String PLAN_ID = "plan_id";

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jh\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00132\u001c\b\u0002\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCalenderActivity$Companion;", "", "<init>", "()V", "PLAN_DATE", "", "ENTRY_FROM", "PLAN_ID", "COPY_TEMPLATE_FIRST_DAY", "COPY_TEMPLATE_SECOND_DAY", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "planDate", "entryFrom", "planId", "firstDayItems", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "secondDayItems", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            if ((i & 8) != 0) {
                str3 = "";
            }
            if ((i & 16) != 0) {
                arrayList = new ArrayList();
            }
            if ((i & 32) != 0) {
                arrayList2 = new ArrayList();
            }
            return companion.createIntent(context, str, str2, str3, arrayList, arrayList2);
        }

        public final Intent createIntent(Context context, String planDate, String entryFrom, String planId, ArrayList<String> firstDayItems, ArrayList<String> secondDayItems) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(planDate, "planDate");
            Intrinsics.checkNotNullParameter(entryFrom, "entryFrom");
            Intrinsics.checkNotNullParameter(planId, "planId");
            Intent intent = new Intent(context, (Class<?>) MyPlanCalenderActivity.class);
            intent.putExtra("plan_date", planDate);
            intent.putExtra(MyPlanCalenderActivity.ENTRY_FROM, entryFrom);
            intent.putExtra("plan_id", planId);
            if (firstDayItems == null) {
                firstDayItems = new ArrayList<>();
            }
            intent.putExtra(MyPlanCalenderActivity.COPY_TEMPLATE_FIRST_DAY, firstDayItems);
            if (secondDayItems == null) {
                secondDayItems = new ArrayList<>();
            }
            intent.putExtra(MyPlanCalenderActivity.COPY_TEMPLATE_SECOND_DAY, secondDayItems);
            return intent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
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
        String stringExtra = getIntent().getStringExtra("plan_date");
        String stringExtra2 = getIntent().getStringExtra(ENTRY_FROM);
        String stringExtra3 = getIntent().getStringExtra("plan_id");
        this.navigator.to(MyPlanCalenderFragment.INSTANCE.newInstance(stringExtra == null ? "" : stringExtra, stringExtra2 == null ? "" : stringExtra2, stringExtra3 == null ? "" : stringExtra3, getIntent().getStringArrayListExtra(COPY_TEMPLATE_FIRST_DAY), getIntent().getStringArrayListExtra(COPY_TEMPLATE_SECOND_DAY))).noPush().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        super.onDestroy();
        SharedPreferenceUtility.remove(this, CalenderConst.SERVICE_DATE_LIST);
        SharedPreferenceUtility.putString(this, CalenderConst.SERVICE_TODAY_DATE, "");
    }
}
