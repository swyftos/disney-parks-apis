package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0014X\u0094D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalActivity;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity;", "Lpv/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lpv/a;", "b", "()Lpv/a;", "", "hasModalDash", "Z", "getHasModalDash", "()Z", "subcomponent", "Lpv/a;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "d0", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration$hawkeye_ui_release", "(Lcom/disney/wdpro/commons/n;)V", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeChangeThemeModalActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeChangeThemeModalActivity.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
public final class HawkeyeChangeThemeModalActivity extends MABottomSheetActivity implements pv.b {

    @NotNull
    private static final String CHANGE_THEME_DLR_EXTRAS = "CHANGE_THEME_DLR_EXTRAS";
    public static final int CHANGE_THEME_REQUEST_CODE = 3476391;
    public static final int CHANGE_THEME_RESULT_FAILED = 93476391;

    @NotNull
    private static final String HAWKEYE_CHANGE_THEME_EXTRAS = "HAWKEYE_CHANGE_THEME_EXTRAS";

    @NotNull
    public static final String NEW_ASSET_DATA_ARG = "NEW_ASSET_DATA_ARG";
    private final boolean hasModalDash = true;

    @Inject
    public n parkAppConfiguration;
    private pv.a subcomponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$ChangeThemeModalFragmentParams;", "params", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$ChangeThemeModalFragmentParams;)Landroid/content/Intent;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$DLRChangeThemeModalFragmentParams;", "b", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$DLRChangeThemeModalFragmentParams;)Landroid/content/Intent;", "", "CHANGE_THEME_REQUEST_CODE", "I", "CHANGE_THEME_RESULT_FAILED", "", HawkeyeChangeThemeModalActivity.NEW_ASSET_DATA_ARG, "Ljava/lang/String;", HawkeyeChangeThemeModalActivity.HAWKEYE_CHANGE_THEME_EXTRAS, HawkeyeChangeThemeModalActivity.CHANGE_THEME_DLR_EXTRAS, "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull HawkeyeChangeThemeModalFragment.ChangeThemeModalFragmentParams params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intent intent = new Intent(context, (Class<?>) HawkeyeChangeThemeModalActivity.class);
            intent.putExtra(HawkeyeChangeThemeModalActivity.HAWKEYE_CHANGE_THEME_EXTRAS, params);
            intent.addFlags(536870912);
            return intent;
        }

        @NotNull
        public final Intent b(@NotNull Context context, @NotNull HawkeyeChangeThemeModalFragment.DLRChangeThemeModalFragmentParams params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intent intent = new Intent(context, (Class<?>) HawkeyeChangeThemeModalActivity.class);
            intent.putExtra(HawkeyeChangeThemeModalActivity.CHANGE_THEME_DLR_EXTRAS, params);
            intent.addFlags(536870912);
            return intent;
        }

        private Companion() {
        }
    }

    @Override // pv.b
    @NotNull
    public pv.a b() {
        pv.a aVar = this.subcomponent;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subcomponent");
        return null;
    }

    @NotNull
    public final n d0() {
        n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    protected boolean getHasModalDash() {
        return this.hasModalDash;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragmentB;
        super.onCreate(savedInstanceState);
        com.disney.wdpro.hawkeye.ui.di.l application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeUiSubComponentProvider");
        pv.a aVarB = application.h().b();
        aVarB.a(this);
        this.subcomponent = aVarB;
        if (com.disney.wdpro.hawkeye.ui.common.g.a(d0())) {
            Intent intent = getIntent();
            HawkeyeChangeThemeModalFragment.DLRChangeThemeModalFragmentParams dLRChangeThemeModalFragmentParams = intent != null ? (HawkeyeChangeThemeModalFragment.DLRChangeThemeModalFragmentParams) intent.getParcelableExtra(CHANGE_THEME_DLR_EXTRAS) : null;
            if (dLRChangeThemeModalFragmentParams == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            hawkeyeChangeThemeModalFragmentB = HawkeyeChangeThemeModalFragment.INSTANCE.b(dLRChangeThemeModalFragmentParams);
        } else {
            Intent intent2 = getIntent();
            HawkeyeChangeThemeModalFragment.ChangeThemeModalFragmentParams changeThemeModalFragmentParams = intent2 != null ? (HawkeyeChangeThemeModalFragment.ChangeThemeModalFragmentParams) intent2.getParcelableExtra(HAWKEYE_CHANGE_THEME_EXTRAS) : null;
            if (changeThemeModalFragmentParams == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            hawkeyeChangeThemeModalFragmentB = HawkeyeChangeThemeModalFragment.INSTANCE.a(changeThemeModalFragmentParams);
        }
        getSupportFragmentManager().r().b(getFragmentContainerId(), hawkeyeChangeThemeModalFragmentB).k();
    }
}
