package com.disney.wdpro.opp.dine.menu_list.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.n0;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppFoundationStackActivity;
import com.disney.wdpro.opp.dine.di.OppDineComponentProvider;
import com.disney.wdpro.opp.dine.menu_list.ui.activities.di.MenuListDinningActivitySubcomponent;
import com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragment;
import com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragmentLanding;
import com.disney.wdpro.opp.dine.menu_list.ui.fragments.di.MenuListFragmentSubcomponent;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u000eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/menu_list/ui/activities/MenuListDiningActivity;", "Lcom/disney/wdpro/opp/dine/common/OppFoundationStackActivity;", "Lcom/disney/wdpro/opp/dine/menu_list/ui/fragments/MenuListFragmentLanding$Listener;", "Lcom/disney/wdpro/opp/dine/menu_list/ui/fragments/MenuListFragment$Listener;", "<init>", "()V", "activitySubComponent", "Lcom/disney/wdpro/opp/dine/menu_list/ui/activities/di/MenuListDinningActivitySubcomponent;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getMenuListFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/menu_list/ui/fragments/di/MenuListFragmentSubcomponent;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuListDiningActivity extends OppFoundationStackActivity implements MenuListFragmentLanding.Listener, MenuListFragment.Listener {

    @Nullable
    private MenuListDinningActivitySubcomponent activitySubComponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/menu_list/ui/activities/MenuListDiningActivity$Companion;", "", "<init>", "()V", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "facilityId", "", "facilityName", "showHeader", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent newInstance$default(Companion companion, Context context, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.newInstance(context, str, str2, z);
        }

        @JvmStatic
        @NotNull
        public final Intent newInstance(@NotNull Context context, @NotNull String facilityId, @Nullable String facilityName, boolean showHeader) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intent intent = new Intent(context, (Class<?>) MenuListDiningActivity.class);
            intent.putExtra(MenuListFragmentLanding.FACILITY_ID, facilityId);
            intent.putExtra(MenuListFragmentLanding.FACILITY_NAME, facilityName);
            intent.putExtra(MenuListFragmentLanding.SHOW_HEADER_FLAG, showHeader);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newInstance(@NotNull Context context, @NotNull String str, @Nullable String str2, boolean z) {
        return INSTANCE.newInstance(context, str, str2, z);
    }

    @Override // com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragmentLanding.Listener, com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragment.Listener
    @Nullable
    public MenuListFragmentSubcomponent getMenuListFragmentSubComponent() {
        MenuListDinningActivitySubcomponent menuListDinningActivitySubcomponent = this.activitySubComponent;
        if (menuListDinningActivitySubcomponent != null) {
            return menuListDinningActivitySubcomponent.menuListFragmentSubcomponent();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.OppFoundationStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.di.OppDineComponentProvider");
        this.activitySubComponent = ((OppDineComponentProvider) application).getOppDineComponent().mobileOrderMenuListActivitySubComponent().build();
        super.onCreate(savedInstanceState);
        SnowballHeader snowballHeaderFindViewById = findViewById(R.id.toolbar);
        if (snowballHeaderFindViewById != null) {
            snowballHeaderFindViewById.hide();
        }
        String stringExtra = getIntent().getStringExtra(MenuListFragmentLanding.FACILITY_ID);
        String stringExtra2 = getIntent().getStringExtra(MenuListFragmentLanding.FACILITY_NAME);
        n0 n0VarR = getSupportFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        n0VarR.b(R.id.fragment_container, MenuListFragmentLanding.newInstance(stringExtra, stringExtra2));
        n0VarR.k();
    }
}
