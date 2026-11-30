package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.detail.ui.detail.di.DetailsActivitySubComponent;
import com.disney.wdpro.ma.detail.ui.detail.di.MADetailUiSubcomponentProvider;
import com.disney.wdpro.ma.detail.ui.detail.di.MADetailsActivitySubComponentProvider;
import com.disney.wdpro.ma.detail.ui.detail.di.MAParkPassDetailsModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001cB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0015¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/ma/detail/ui/detail/di/MADetailsActivitySubComponentProvider;", "Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/ma/detail/ui/detail/di/DetailsActivitySubComponent;", "detailsActivitySubComponent", "Lcom/disney/wdpro/ma/detail/ui/detail/di/DetailsActivitySubComponent;", "getDetailsActivitySubComponent", "()Lcom/disney/wdpro/ma/detail/ui/detail/di/DetailsActivitySubComponent;", "setDetailsActivitySubComponent", "(Lcom/disney/wdpro/ma/detail/ui/detail/di/DetailsActivitySubComponent;)V", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MANonStandardPassDetailsActivity extends com.disney.wdpro.support.activities.f implements MADetailsActivitySubComponentProvider, ScreenNavigationHelper {

    @NotNull
    private static final String ARG_COMPLETION_DEEPLINK = "ARG_COMPLETION_DEEPLINK";

    @NotNull
    private static final String ARG_ENTITLEMENT_IDS = "ARG_ENTITLEMENT_IDS";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public DetailsActivitySubComponent detailsActivitySubComponent;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsActivity$Companion;", "", "<init>", "()V", MANonStandardPassDetailsActivity.ARG_ENTITLEMENT_IDS, "", MANonStandardPassDetailsActivity.ARG_COMPLETION_DEEPLINK, "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "entitlementIds", "", "completionDeeplink", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent newInstance$default(Companion companion, Context context, List list, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.newInstance(context, list, str);
        }

        @JvmStatic
        @NotNull
        public final Intent newInstance(@NotNull Context context, @NotNull List<String> entitlementIds, @Nullable String completionDeeplink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(entitlementIds, "entitlementIds");
            Intent intent = new Intent(context, (Class<?>) MANonStandardPassDetailsActivity.class);
            intent.putStringArrayListExtra(MANonStandardPassDetailsActivity.ARG_ENTITLEMENT_IDS, new ArrayList<>(entitlementIds));
            if (completionDeeplink != null && completionDeeplink.length() != 0) {
                intent.putExtra(MANonStandardPassDetailsActivity.ARG_COMPLETION_DEEPLINK, completionDeeplink);
            }
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newInstance(@NotNull Context context, @NotNull List<String> list, @Nullable String str) {
        return INSTANCE.newInstance(context, list, str);
    }

    @Override // com.disney.wdpro.ma.detail.ui.detail.di.MADetailsActivitySubComponentProvider
    @NotNull
    public DetailsActivitySubComponent getDetailsActivitySubComponent() {
        DetailsActivitySubComponent detailsActivitySubComponent = this.detailsActivitySubComponent;
        if (detailsActivitySubComponent != null) {
            return detailsActivitySubComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("detailsActivitySubComponent");
        return null;
    }

    @Override // com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (resultCode == 1003) {
            setResult(resultCode);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.detail.ui.detail.di.MADetailUiSubcomponentProvider");
        setDetailsActivitySubComponent(((MADetailUiSubcomponentProvider) application).getDetailUiSubcomponent().getDetailsActivitySubComponent(new MAParkPassDetailsModule(this)));
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pass_details);
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra(ARG_ENTITLEMENT_IDS);
        if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
            ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new Exception("Entitlement id is null"));
            return;
        }
        String stringExtra = getIntent().getStringExtra(ARG_COMPLETION_DEEPLINK);
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        MANonStandardPassDetailsFragment.Companion companion = MANonStandardPassDetailsFragment.INSTANCE;
        String str = stringArrayListExtra.get(0);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        cVar.v(companion.newInstance(str, stringExtra)).m().navigate();
    }

    @Override // com.disney.wdpro.ma.detail.ui.detail.di.MADetailsActivitySubComponentProvider
    public void setDetailsActivitySubComponent(@NotNull DetailsActivitySubComponent detailsActivitySubComponent) {
        Intrinsics.checkNotNullParameter(detailsActivitySubComponent, "<set-?>");
        this.detailsActivitySubComponent = detailsActivitySubComponent;
    }

    @Override // com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultAndFinishContainingActivity(int i) {
        super.setResultAndFinishContainingActivity(i);
    }
}
