package com.disney.wdpro.ma.das.ui.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.detail.navigation.DasDetailNavData;
import com.disney.wdpro.ma.das.ui.detail.ui.DasDetailFragment;
import com.disney.wdpro.ma.support.core.common.MAEdgeToEdgeExt;
import com.disney.wdpro.ma.support.core.common.MANavigationIcon;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconKt;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/DasDetailActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", _UrlKt.FRAGMENT_ENCODE_SET, "addCloseXNavigationIcon", _UrlKt.FRAGMENT_ENCODE_SET, "entitlementId", "displayDetail", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "navigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "getNavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "setNavigationIconFactory", "(Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;)V", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasDetailActivity.kt\ncom/disney/wdpro/ma/das/ui/detail/DasDetailActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
public final class DasDetailActivity extends f {

    @NotNull
    private static final String ARG_ENTITLEMENT_ID = "ENTITLEMENT_ID";

    @Inject
    public MANavigationIconFactory navigationIconFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/DasDetailActivity$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "ARG_ENTITLEMENT_ID", _UrlKt.FRAGMENT_ENCODE_SET, "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "entitlementId", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull String entitlementId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
            Intent intent = new Intent(context, (Class<?>) DasDetailActivity.class);
            intent.putExtra(DasDetailActivity.ARG_ENTITLEMENT_ID, entitlementId);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addCloseXNavigationIcon() {
        MANavigationIcon navigationIcon = getNavigationIconFactory().getNavigationIcon(this, MANavigationIconFactory.MANavigationIconStyle.CLOSE);
        SnowballHeader header = MANavigationIconKt.getHeader(this);
        Intrinsics.checkNotNull(header);
        MANavigationIconKt.setNavigationIconStyle(header, navigationIcon, new Function0() { // from class: com.disney.wdpro.ma.das.ui.detail.a
            public final Object invoke() {
                return DasDetailActivity.addCloseXNavigationIcon$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addCloseXNavigationIcon$lambda$0$0(DasDetailActivity dasDetailActivity) {
        dasDetailActivity.getOnBackPressedDispatcher().l();
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull String str) {
        return INSTANCE.createIntent(context, str);
    }

    private final void displayDetail(String entitlementId) {
        if (entitlementId != null) {
            ((com.disney.wdpro.commons.d) this).navigator.v(DasDetailFragment.INSTANCE.newInstance(new DasDetailNavData(entitlementId))).m().navigate();
        } else {
            ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new IllegalStateException("EntitlementId is null!"));
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @NotNull
    public final MANavigationIconFactory getNavigationIconFactory() {
        MANavigationIconFactory mANavigationIconFactory = this.navigationIconFactory;
        if (mANavigationIconFactory != null) {
            return mANavigationIconFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationIconFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        MAEdgeToEdgeExt mAEdgeToEdgeExt = MAEdgeToEdgeExt.INSTANCE;
        mAEdgeToEdgeExt.configureEdgeToEdgeWindow(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_das_detail);
        addCloseXNavigationIcon();
        mAEdgeToEdgeExt.installEdgeToEdgeInsetListener(this);
        displayDetail(getIntent().getStringExtra(ARG_ENTITLEMENT_ID));
    }

    public final void setNavigationIconFactory(@NotNull MANavigationIconFactory mANavigationIconFactory) {
        Intrinsics.checkNotNullParameter(mANavigationIconFactory, "<set-?>");
        this.navigationIconFactory = mANavigationIconFactory;
    }
}
