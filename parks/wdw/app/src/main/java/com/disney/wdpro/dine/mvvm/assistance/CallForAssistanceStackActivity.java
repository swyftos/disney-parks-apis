package com.disney.wdpro.dine.mvvm.assistance;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextSwitcher;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity;
import com.disney.wdpro.dine.mvvm.common.view.ext.ActivityExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceStackActivity;", "Lcom/disney/wdpro/dine/mvvm/common/view/DineFoundationActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getLayoutResourceId", "", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CallForAssistanceStackActivity extends DineFoundationActivity {

    @NotNull
    private static final String CAUSE_FOR_ASSISTANCE = "CAUSE_FOR_ASSISTANCE";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DINE_RESERVATION = "DINE_RESERVATION";

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceStackActivity$Companion;", "", "<init>", "()V", CallForAssistanceStackActivity.CAUSE_FOR_ASSISTANCE, "", CallForAssistanceStackActivity.DINE_RESERVATION, "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "causeForAssistance", "", "dineReservation", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, int causeForAssistance, @NotNull CallForAssistanceDineReservation dineReservation) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dineReservation, "dineReservation");
            Intent intent = new Intent(context, (Class<?>) CallForAssistanceStackActivity.class);
            intent.putExtra(CallForAssistanceStackActivity.CAUSE_FOR_ASSISTANCE, causeForAssistance);
            intent.putExtra(CallForAssistanceStackActivity.DINE_RESERVATION, dineReservation);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, int i, @NotNull CallForAssistanceDineReservation callForAssistanceDineReservation) {
        return INSTANCE.createIntent(context, i, callForAssistanceDineReservation);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity
    public int getLayoutResourceId() {
        return R.layout.activity_stack;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        int intExtra = getIntent().getIntExtra(CAUSE_FOR_ASSISTANCE, 0);
        CallForAssistanceDineReservation callForAssistanceDineReservation = (CallForAssistanceDineReservation) getIntent().getParcelableExtra(DINE_RESERVATION);
        super.onCreate(savedInstanceState);
        SnowballHeader snowballHeaderFindViewById = findViewById(R.id.toolbar);
        if (snowballHeaderFindViewById != null) {
            ActivityExtensionsKt.linkHeaderViewModel(this, getHeaderViewModelFactory(), snowballHeaderFindViewById);
            TextSwitcher headerViewTitle = snowballHeaderFindViewById.getHeaderViewTitle();
            if (headerViewTitle != null) {
                headerViewTitle.setMeasureAllChildren(false);
            }
        }
        if (savedInstanceState == null) {
            c cVar = ((com.disney.wdpro.commons.d) this).navigator;
            KCallForAssistanceFragment.Companion companion = KCallForAssistanceFragment.INSTANCE;
            Intrinsics.checkNotNull(callForAssistanceDineReservation);
            cVar.o(companion.createNavigationEntry(intExtra, callForAssistanceDineReservation));
        }
    }
}
