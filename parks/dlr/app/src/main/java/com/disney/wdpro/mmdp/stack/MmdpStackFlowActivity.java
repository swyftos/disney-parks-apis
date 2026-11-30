package com.disney.wdpro.mmdp.stack;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.MmdpStackActivity;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.di.header.HeaderActivitySubComponent;
import com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider;
import com.disney.wdpro.mmdp.di.header.MmdpActivityModule;
import com.disney.wdpro.mmdp.di.header.MmdpActivitySubComponent;
import com.disney.wdpro.mmdp.landing.ui.MmdpLandingFragment;
import com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionFragment;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/stack/MmdpStackFlowActivity;", "Lcom/disney/wdpro/mmdp/common/MmdpStackActivity;", "Lcom/disney/wdpro/mmdp/di/header/MmdpActivityComponentProvider;", "<init>", "()V", "activitySubComponent", "Lcom/disney/wdpro/mmdp/di/header/MmdpActivitySubComponent;", "getActivitySubComponent", "()Lcom/disney/wdpro/mmdp/di/header/MmdpActivitySubComponent;", "setActivitySubComponent", "(Lcom/disney/wdpro/mmdp/di/header/MmdpActivitySubComponent;)V", "getLayoutResourceId", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "finish", "overlapToolbar", "", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpStackFlowActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpStackFlowActivity.kt\ncom/disney/wdpro/mmdp/stack/MmdpStackFlowActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public final class MmdpStackFlowActivity extends MmdpStackActivity implements MmdpActivityComponentProvider {
    public static final int ADD_PASSES_REQUEST_CODE = 601;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FLOW_TYPE_KEY = "FLOW_TYPE_KEY";
    private static final int INVALID_FLOW_TYPE = -1;

    @NotNull
    private static final String REDIRECT_TO_GET_PASSES_KEY = "REDIRECT_TO_GET_PASSES_KEY";
    public static final int SET_UP_MAGIC_MOBILE_REQUEST_CODE = 701;
    public MmdpActivitySubComponent activitySubComponent;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/stack/MmdpStackFlowActivity$Companion;", "", "<init>", "()V", "ADD_PASSES_REQUEST_CODE", "", "SET_UP_MAGIC_MOBILE_REQUEST_CODE", "INVALID_FLOW_TYPE", MmdpStackFlowActivity.REDIRECT_TO_GET_PASSES_KEY, "", "FLOW_TYPE_KEY", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "redirectToGetPasses", "", "flowType", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, boolean z, FlowType flowType, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                flowType = FlowType.ENROLLMENT;
            }
            return companion.createIntent(context, z, flowType);
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, boolean redirectToGetPasses, @NotNull FlowType flowType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            Intent intent = new Intent(context, (Class<?>) MmdpStackFlowActivity.class);
            intent.putExtra(MmdpStackFlowActivity.REDIRECT_TO_GET_PASSES_KEY, redirectToGetPasses);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.putExtra("FLOW_TYPE_KEY", flowType.ordinal());
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @Override // com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider
    @NotNull
    public MmdpActivitySubComponent getActivitySubComponent() {
        MmdpActivitySubComponent mmdpActivitySubComponent = this.activitySubComponent;
        if (mmdpActivitySubComponent != null) {
            return mmdpActivitySubComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activitySubComponent");
        return null;
    }

    public int getLayoutResourceId() {
        return R.layout.mmdp_activity_stack;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mmdp.common.MmdpStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        HeaderActivitySubComponent headerActivitySubComponent = getHeaderActivitySubComponent();
        c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        MmdpActivitySubComponent mmdpActivitySubComponentPlus = headerActivitySubComponent.plus(new MmdpActivityModule(this, cVar));
        mmdpActivitySubComponentPlus.inject(this);
        setActivitySubComponent(mmdpActivitySubComponentPlus);
        if (savedInstanceState != null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(getIntent().getIntExtra("FLOW_TYPE_KEY", INVALID_FLOW_TYPE));
        if (numValueOf.intValue() == INVALID_FLOW_TYPE) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            FlowType flowType = FlowType.values()[numValueOf.intValue()];
            if (flowType != null) {
                if (getIntent().getBooleanExtra(REDIRECT_TO_GET_PASSES_KEY, false)) {
                    ((com.disney.wdpro.commons.d) this).navigator.o(MmdpPartySelectionFragment.INSTANCE.createNavigationEntry(true, flowType));
                    return;
                } else {
                    ((com.disney.wdpro.commons.d) this).navigator.o(MmdpLandingFragment.Companion.createNavigationEntry$default(MmdpLandingFragment.INSTANCE, true, false, 2, null));
                    return;
                }
            }
        }
        throw new IllegalStateException("Flow type must not be null");
    }

    public boolean overlapToolbar() {
        return true;
    }

    @Override // com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider
    public void setActivitySubComponent(@NotNull MmdpActivitySubComponent mmdpActivitySubComponent) {
        Intrinsics.checkNotNullParameter(mmdpActivitySubComponent, "<set-?>");
        this.activitySubComponent = mmdpActivitySubComponent;
    }
}
