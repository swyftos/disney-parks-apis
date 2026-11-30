package com.disney.wdpro.my_plans_ui.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.presentation.presenter.FilterTogglePresenter;
import com.disney.wdpro.my_plans_ui.presentation.view.FilterToggleView;
import com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansFilterFragment;
import com.disney.wdpro.support.filter.t;
import com.disney.wdpro.support.filter.u;
import com.disney.wdpro.support.filter.w;
import com.google.common.collect.o;
import java.io.Serializable;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 .2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001.B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0006J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/MyPlansFilterActivity;", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/wdpro/my_plans_ui/presentation/view/FilterToggleView;", "Lcom/disney/wdpro/support/filter/t$b;", "Lcom/disney/wdpro/support/accessibility/a;", "<init>", "()V", "", "displayFilterFragment", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "finish", "", "showToggle", "updateFilterView", "(Z)V", "filtersApplied", "updateFilterButtonColor", "", "filter", "onApplyFilter", "(Ljava/lang/Object;)V", "onApplyLiveFilter", "onClearFilter", "onShouldDismissFilter", "", ItineraryHybridActivity.TITlE_PARAM, "setScreenTitleContentDescription", "(Ljava/lang/String;)V", "setScreenTitleContentDescriptionWithoutHeading", "msg", "announceScreenName", "Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansFilterFragment;", "filterFragment", "Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansFilterFragment;", "Lcom/disney/wdpro/my_plans_ui/presentation/presenter/FilterTogglePresenter;", "presenter", "Lcom/disney/wdpro/my_plans_ui/presentation/presenter/FilterTogglePresenter;", "getPresenter", "()Lcom/disney/wdpro/my_plans_ui/presentation/presenter/FilterTogglePresenter;", "setPresenter", "(Lcom/disney/wdpro/my_plans_ui/presentation/presenter/FilterTogglePresenter;)V", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MyPlansFilterActivity extends com.disney.wdpro.commons.d implements FilterToggleView, t.b, com.disney.wdpro.support.accessibility.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private MyPlansFilterFragment filterFragment;

    @Inject
    public FilterTogglePresenter presenter;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/MyPlansFilterActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) MyPlansFilterActivity.class);
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    private final void displayFilterFragment() {
        if (this.filterFragment == null) {
            MyPlansFilterFragment.Companion companion = MyPlansFilterFragment.INSTANCE;
            ArrayList<u> filterGroups = getPresenter().getFilterGroups();
            Intrinsics.checkNotNullExpressionValue(filterGroups, "getFilterGroups(...)");
            o<u, w> selectedFilterItems = getPresenter().getSelectedFilterItems();
            Intrinsics.checkNotNullExpressionValue(selectedFilterItems, "getSelectedFilterItems(...)");
            this.filterFragment = companion.newInstance(filterGroups, selectedFilterItems);
        }
        MyPlansFilterFragment myPlansFilterFragment = this.filterFragment;
        if (myPlansFilterFragment != null) {
            com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
            cVar.o(cVar.v(myPlansFilterFragment).m().k());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void announceScreenName(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        com.disney.wdpro.support.util.b.H(this, msg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        getPresenter().trackFilterDismissed();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @NotNull
    public final FilterTogglePresenter getPresenter() {
        FilterTogglePresenter filterTogglePresenter = this.presenter;
        if (filterTogglePresenter != null) {
            return filterTogglePresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onApplyFilter(@NotNull Object filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        com.disney.wdpro.support.filter.a aVar = filter instanceof com.disney.wdpro.support.filter.a ? (com.disney.wdpro.support.filter.a) filter : null;
        Intent intent = new Intent();
        intent.putExtra(MyPlansFilterFragment.KEY_FILTERED_ITEMS, (Serializable) aVar);
        setResult(-1, intent);
        getPresenter().applyFilter(aVar);
        finish();
    }

    public void onApplyLiveFilter(@NotNull Object filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
    }

    public void onClearFilter() {
        getPresenter().clearFilters();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(R.anim.pull_up_from_bottom, R.anim.do_nothing);
        setContentView(R.layout.activity_my_plans_filter);
        if (savedInstanceState == null) {
            displayFilterFragment();
        }
    }

    protected void onPause() {
        super.onPause();
        getPresenter().unregister();
        getPresenter().detachView();
    }

    protected void onResume() {
        super.onResume();
        getPresenter().attachView(this);
        getPresenter().register();
        getPresenter().trackFilterOpened();
    }

    public void onShouldDismissFilter() {
    }

    public final void setPresenter(@NotNull FilterTogglePresenter filterTogglePresenter) {
        Intrinsics.checkNotNullParameter(filterTogglePresenter, "<set-?>");
        this.presenter = filterTogglePresenter;
    }

    public void setScreenTitleContentDescription(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, ItineraryHybridActivity.TITlE_PARAM);
    }

    public void setScreenTitleContentDescriptionWithoutHeading(@Nullable String title) {
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.FilterToggleView
    public void updateFilterButtonColor(boolean filtersApplied) {
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.FilterToggleView
    public void updateFilterView(boolean showToggle) {
    }
}
