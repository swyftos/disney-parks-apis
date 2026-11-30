package com.disney.wdpro.opp.dine.di;

import android.app.Activity;
import com.disney.wdpro.opp.dine.activity.OppDeepLinkDispatcherActivity;
import com.disney.wdpro.opp.dine.activity.OppDineActivity;
import com.disney.wdpro.opp.dine.common.MyOrdersActivity;
import com.disney.wdpro.opp.dine.menu_list.ui.activities.MenuListDiningActivity;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation.MobileOrderDiningMenuHybridActivity;
import java.util.Set;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005H\u0007J\u0016\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005H\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/di/OppEdgeActivityModule;", "", "<init>", "()V", "provideOppActivities", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "provideOppExcludeActivities", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppEdgeActivityModule {
    public static final int $stable = 0;

    @NotNull
    public static final OppEdgeActivityModule INSTANCE = new OppEdgeActivityModule();

    private OppEdgeActivityModule() {
    }

    @JvmStatic
    @Named("IncludedActivities")
    @NotNull
    public static final Set<Class<? extends Activity>> provideOppActivities() {
        return SetsKt.setOf(new Class[]{OppDineActivity.class, OppDeepLinkDispatcherActivity.class, MyOrdersActivity.class, MobileOrderHomeActivity.class, MenuListDiningActivity.class, MobileOrderFinderDetailsActivity.class, MobileOrderDiningMenuHybridActivity.class});
    }

    @JvmStatic
    @Named("ExcludedActivities")
    @NotNull
    public static final Set<Class<? extends Activity>> provideOppExcludeActivities() {
        return SetsKt.emptySet();
    }
}
