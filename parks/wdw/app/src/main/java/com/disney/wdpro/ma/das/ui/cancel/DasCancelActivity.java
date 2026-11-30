package com.disney.wdpro.ma.das.ui.cancel;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.navigation.DasCancelPartyNavData;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyFragment;
import com.disney.wdpro.ma.support.core.R;
import com.disney.wdpro.ma.support.core.common.MAEdgeToEdgeExt;
import com.disney.wdpro.ma.support.core.common.MANavigationIcon;
import com.disney.wdpro.ma.support.core.common.MANavigationIconKt;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import fb.m;
import h80.l;
import java.io.Serializable;
import java.util.List;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J%\u0010\u0014\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/DasCancelActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment$Listener;", "<init>", "()V", _UrlKt.FRAGMENT_ENCODE_SET, "addBackNavigationIcon", _UrlKt.FRAGMENT_ENCODE_SET, "planId", "displayCancelParty", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", _UrlKt.FRAGMENT_ENCODE_SET, "entitlementIds", _UrlKt.FRAGMENT_ENCODE_SET, "isAnyPartyMemberUnselected", "onCancelSuccess", "(Ljava/util/List;Z)V", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasCancelActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCancelActivity.kt\ncom/disney/wdpro/ma/das/ui/cancel/DasCancelActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1#2:112\n*E\n"})
public final class DasCancelActivity extends f implements DasCancelPartyFragment.Listener {

    @NotNull
    private static final String ARG_COMPLETION_DEEPLINK = "ARG_COMPLETION_DEEPLINK";

    @NotNull
    private static final String ARG_PLAN_ID = "PLAN_ID";
    private static final float NAV_ICON_SIZE_SP = 17.0f;
    public static final int STANDARD_MA_DETAIL_REFRESH_REQUEST_CODE = 1002;
    public static final int STANDARD_MA_DETAIL_REFRESH_RESULT_CODE = 1003;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = f.$stable;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/DasCancelActivity$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "ARG_PLAN_ID", _UrlKt.FRAGMENT_ENCODE_SET, DasCancelActivity.ARG_COMPLETION_DEEPLINK, "NAV_ICON_SIZE_SP", _UrlKt.FRAGMENT_ENCODE_SET, "STANDARD_MA_DETAIL_REFRESH_RESULT_CODE", _UrlKt.FRAGMENT_ENCODE_SET, "STANDARD_MA_DETAIL_REFRESH_REQUEST_CODE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "planId", "completionDeeplink", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.createIntent(context, str, str2);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull String planId, @Nullable String completionDeeplink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(planId, "planId");
            Intent intent = new Intent(context, (Class<?>) DasCancelActivity.class);
            intent.putExtra(DasCancelActivity.ARG_PLAN_ID, planId);
            if (completionDeeplink != null && completionDeeplink.length() != 0) {
                intent.putExtra(DasCancelActivity.ARG_COMPLETION_DEEPLINK, completionDeeplink);
            }
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addBackNavigationIcon() {
        MANavigationIcon mANavigationIcon = new MANavigationIcon(new r80.a(this, R.font.peptasia, l.icon_arrow_back, NAV_ICON_SIZE_SP, (Integer) null, 16, (DefaultConstructorMarker) null), NAV_ICON_SIZE_SP, R.color.disney_blue, "Back");
        SnowballHeader header = MANavigationIconKt.getHeader(this);
        Intrinsics.checkNotNull(header);
        MANavigationIconKt.setNavigationIconStyle(header, mANavigationIcon, new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.a
            public final Object invoke() {
                return DasCancelActivity.addBackNavigationIcon$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addBackNavigationIcon$lambda$0$0(DasCancelActivity dasCancelActivity) {
        dasCancelActivity.getOnBackPressedDispatcher().l();
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull String str, @Nullable String str2) {
        return INSTANCE.createIntent(context, str, str2);
    }

    private final void displayCancelParty(String planId) {
        if (planId != null) {
            ((com.disney.wdpro.commons.d) this).navigator.v(DasCancelPartyFragment.INSTANCE.newInstance(new DasCancelPartyNavData(planId))).m().navigate();
        } else {
            ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new IllegalStateException("PlanId is null!"));
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(com.disney.wdpro.ma.das.ui.R.anim.do_nothing, com.disney.wdpro.ma.das.ui.R.anim.pull_down_to_bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyFragment.Listener
    public void onCancelSuccess(@NotNull List<String> entitlementIds, boolean isAnyPartyMemberUnselected) {
        Intrinsics.checkNotNullParameter(entitlementIds, "entitlementIds");
        setResult(STANDARD_MA_DETAIL_REFRESH_RESULT_CODE);
        String stringExtra = getIntent().getStringExtra(ARG_COMPLETION_DEEPLINK);
        if (!m.b(stringExtra)) {
            finish();
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.o(new DeepLinkNavigationEntry.b(j0.d(stringExtra)).l().k());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        MAEdgeToEdgeExt mAEdgeToEdgeExt = MAEdgeToEdgeExt.INSTANCE;
        mAEdgeToEdgeExt.configureEdgeToEdgeWindow(this);
        super.onCreate(savedInstanceState);
        setContentView(com.disney.wdpro.ma.das.ui.R.layout.activity_das_cancel);
        addBackNavigationIcon();
        mAEdgeToEdgeExt.installEdgeToEdgeInsetListener(this);
        displayCancelParty(getIntent().getStringExtra(ARG_PLAN_ID));
    }
}
