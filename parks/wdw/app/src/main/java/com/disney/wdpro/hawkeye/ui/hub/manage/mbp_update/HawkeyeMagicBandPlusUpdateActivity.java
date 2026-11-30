package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import java.io.Serializable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0017¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMagicBandPlusUpdateActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lkw/b;", "Lny/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "onBackPressed", "Lkw/a;", "B0", "()Lkw/a;", "Lny/a;", "e", "()Lny/a;", "subcomponent", "Lkw/a;", "linkingSubcomponent", "Lny/a;", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusUpdateActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusUpdateActivity.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMagicBandPlusUpdateActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final class HawkeyeMagicBandPlusUpdateActivity extends DaggerOptionalFoundationStackActivity implements kw.b, ny.b {
    public static final int UPDATE_CANCELLED = 0;

    @NotNull
    public static final String UPDATE_CONFIG_ARG_KEY = "UPDATE_CONFIG_ARG_KEY";
    public static final int UPDATE_FAILED = 2;
    public static final int UPDATE_SUCCESS = 1;
    private ny.a linkingSubcomponent;
    private kw.a subcomponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMagicBandPlusUpdateActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "updateConfig", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;)Landroid/content/Intent;", "", "UPDATE_SUCCESS", "I", "UPDATE_FAILED", "UPDATE_CANCELLED", "", HawkeyeMagicBandPlusUpdateActivity.UPDATE_CONFIG_ARG_KEY, "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull HawkeyeOtaUpdateScreenConfig updateConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(updateConfig, "updateConfig");
            Intent intent = new Intent(context, (Class<?>) HawkeyeMagicBandPlusUpdateActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.putExtra(HawkeyeMagicBandPlusUpdateActivity.UPDATE_CONFIG_ARG_KEY, updateConfig);
            return intent;
        }

        private Companion() {
        }
    }

    @Override // kw.b
    @NotNull
    public kw.a B0() {
        kw.a aVar = this.subcomponent;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subcomponent");
        return null;
    }

    @Override // ny.b
    @NotNull
    public ny.a e() {
        ny.a aVar = this.linkingSubcomponent;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkingSubcomponent");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        overridePendingTransition(tu.g.do_nothing, tu.g.pull_down_to_bottom);
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        List<tu.f> listF0 = getSupportFragmentManager().F0();
        Intrinsics.checkNotNullExpressionValue(listF0, "getFragments(...)");
        if (listF0.isEmpty()) {
            super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
            return;
        }
        for (tu.f fVar : listF0) {
            if ((fVar instanceof tu.f) && fVar.onBackPressed()) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        com.disney.wdpro.hawkeye.ui.di.l application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeUiSubComponentProvider");
        com.disney.wdpro.hawkeye.ui.di.k kVarI = application.i();
        this.linkingSubcomponent = kVarI.e();
        kw.a.InterfaceC0185a interfaceC0185aN = kVarI.n();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        kw.a aVarBuild = interfaceC0185aN.a(new kw.n(cVar)).build();
        aVarBuild.b(this);
        this.subcomponent = aVarBuild;
        Intent intent = getIntent();
        if (intent != null) {
            HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig = (HawkeyeOtaUpdateScreenConfig) intent.getParcelableExtra(UPDATE_CONFIG_ARG_KEY);
            if (hawkeyeOtaUpdateScreenConfig instanceof HawkeyeOtaUpdateScreenConfig.PairingFlowType) {
                overridePendingTransition(tu.g.slide_in_from_right, tu.g.slide_out_to_left);
            } else {
                overridePendingTransition(tu.g.pull_up_from_bottom, 0);
            }
            if (hawkeyeOtaUpdateScreenConfig == null) {
                throw new IllegalStateException("Update configuration cannot be null");
            }
            ((com.disney.wdpro.commons.d) this).navigator.o(o.INSTANCE.a(hawkeyeOtaUpdateScreenConfig));
        }
    }
}
