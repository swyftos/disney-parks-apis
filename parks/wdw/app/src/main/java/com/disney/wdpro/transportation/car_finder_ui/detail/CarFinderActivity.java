package com.disney.wdpro.transportation.car_finder_ui.detail;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.d0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.facilityui.fragments.detail.n;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.transportation.car_finder_ui.R;
import com.disney.wdpro.transportation.car_finder_ui.base.ViewModelActivity;
import com.disney.wdpro.transportation.car_finder_ui.di.CarFinderComponentProvider;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.navigation.CarFinderNavigationListener;
import com.disney.wdpro.transportation.car_finder_ui.util.HeaderExtensionsKt;
import com.disney.wdpro.transportation.car_finder_ui.util.TransformationUtilsKt;
import com.disney.wdpro.transportation.car_finder_ui.util.ViewAccessibilityExtensionsKt;
import com.google.android.material.appbar.AppBarLayout;
import gp.x;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001;B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0007J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0007JA\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0007J\u0019\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0007J\u0019\u0010,\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0017H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010\u0007J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0007J\u0019\u00104\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\b¢\u0006\u0004\b6\u0010\u0007J\r\u00107\u001a\u00020\b¢\u0006\u0004\b7\u0010\u0007J\r\u00108\u001a\u00020\b¢\u0006\u0004\b8\u0010\u0007J\r\u00109\u001a\u00020\b¢\u0006\u0004\b9\u0010\u0007J\r\u0010:\u001a\u00020\b¢\u0006\u0004\b:\u0010\u0007¨\u0006<"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderActivity;", "Lcom/disney/wdpro/transportation/car_finder_ui/base/ViewModelActivity;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/navigation/CarFinderNavigationListener;", "Lcom/disney/wdpro/support/views/CTASection$c;", "Landroidx/lifecycle/d0;", "<init>", "()V", "", "loadObservers", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "state", "handleState", "(Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "carFinderModel", "init", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;)V", "applyHeaderTitleAccessibility", "Landroid/widget/TextView;", "getHeaderTitleView", "()Landroid/widget/TextView;", "configToolbarContainer", "", "toolbarBackgroundColor", "headerTextColor", "navigationIconColor", "headerScrollFlags", "", "scrollingViewBehavior", "configHeader", "(ILjava/lang/Integer;IIZ)V", "injectThis", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel;", "navigateToCarFinderHubFragment", "Lgp/x;", "finderItem", "navigateToGuestServicesPage", "(Lgp/x;)V", "getLayoutResourceId", "()I", "stepBack", "onBackPressed", "Lcom/disney/wdpro/support/views/j;", "callToAction", "onCallToActionClicked", "(Lcom/disney/wdpro/support/views/j;)V", "hideHeader", "showHeader", "focusHeader", "setHeaderTransparent", "setHeaderColor", "Companion", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public final class CarFinderActivity extends ViewModelActivity<CarFinderViewModel> implements CarFinderNavigationListener, CTASection.c, d0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int FTUE_REQUEST_CODE = 1000;
    public static final int FTUE_RESULT_CODE_OK = -1;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderActivity$Companion;", "", "<init>", "()V", "FTUE_REQUEST_CODE", "", "FTUE_RESULT_CODE_OK", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentPutExtra = new Intent(context, (Class<?>) CarFinderActivity.class).putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.FOUNDATION);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        private Companion() {
        }
    }

    private final void applyHeaderTitleAccessibility() {
        TextView headerTitleView = getHeaderTitleView();
        if (headerTitleView != null) {
            headerTitleView.setImportantForAccessibility(1);
            ViewAccessibilityExtensionsKt.setAsAccessibilityHeading$default(headerTitleView, false, 1, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void configHeader(int toolbarBackgroundColor, Integer headerTextColor, int navigationIconColor, int headerScrollFlags, boolean scrollingViewBehavior) {
        CoordinatorLayout.f layoutParams = ((LinearLayout) findViewById(R.id.layout_container)).getLayoutParams();
        AppBarLayout.e eVar = null;
        CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? layoutParams : null;
        if (fVar != null) {
            fVar.o(scrollingViewBehavior ? new AppBarLayout.ScrollingViewBehavior() : null);
        }
        SnowballHeader header = HeaderExtensionsKt.getHeader(this);
        header.setNavigationIconColor(androidx.core.content.a.getColor(this, navigationIconColor));
        Toolbar toolbar = header.getToolbar();
        if (toolbar != null) {
            toolbar.setBackgroundColor(androidx.core.content.a.getColor(this, toolbarBackgroundColor));
        }
        View childAt = header.getHeaderViewTitle().getChildAt(1);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) childAt;
        textView.setTextAppearance(R.style.Header);
        if (headerTextColor != null) {
            textView.setTextColor(androidx.core.content.a.getColor(this, headerTextColor.intValue()));
        }
        AppBarLayout.e layoutParams2 = header.getLayoutParams();
        AppBarLayout.e eVar2 = layoutParams2 instanceof AppBarLayout.e ? layoutParams2 : null;
        if (eVar2 != null) {
            eVar2.g(headerScrollFlags);
            eVar = eVar2;
        }
        header.setLayoutParams(eVar);
        applyHeaderTitleAccessibility();
    }

    static /* synthetic */ void configHeader$default(CarFinderActivity carFinderActivity, int i, Integer num, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = R.color.white;
        }
        if ((i4 & 2) != 0) {
            num = null;
        }
        if ((i4 & 8) != 0) {
            i3 = 16;
        }
        if ((i4 & 16) != 0) {
            z = true;
        }
        carFinderActivity.configHeader(i, num, i2, i3, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void configToolbarContainer() {
        AppBarLayout appBarLayoutFindViewById = findViewById(R.id.toolbar_container);
        appBarLayoutFindViewById.setBackgroundColor(androidx.core.content.a.getColor(this, R.color.transparent));
        appBarLayoutFindViewById.setStateListAnimator(null);
        appBarLayoutFindViewById.setElevation(0.0f);
    }

    private final TextView getHeaderTitleView() {
        View childAt = HeaderExtensionsKt.getHeader(this).getHeaderViewTitle().getChildAt(1);
        if (childAt instanceof TextView) {
            return (TextView) childAt;
        }
        return null;
    }

    private final void handleState(CarFinderViewModel.State state) {
        if (state instanceof CarFinderViewModel.State.LoadingInitialData) {
            return;
        }
        if (state instanceof CarFinderViewModel.State.InitialDataLoaded) {
            init(((CarFinderViewModel.State.InitialDataLoaded) state).getCarFinderModel());
        } else if (state instanceof CarFinderViewModel.State.InitialDataError) {
            c.m(this, 0, 0, (p.d) null, 7, (Object) null);
        }
    }

    private final void init(CarFinderModel carFinderModel) {
        configHeader$default(this, 0, null, R.color.hyperion_blue_700, 0, false, 27, null);
        SnowballHeader header = HeaderExtensionsKt.getHeader(this);
        header.getToolbar().setNavigationContentDescription(R.string.back_button_content_description);
        header.setHeaderTitle(carFinderModel.getTitle());
        applyHeaderTitleAccessibility();
        header.setNavigationIcon(l4.h.f(header.getResources(), R.drawable.ic_back, (Resources.Theme) null));
        header.show();
        navigateToCarFinderHubFragment();
    }

    private final void loadObservers() {
        getViewModel().getCarFinderStatesLiveData().removeObservers(this);
        getViewModel().getCarFinderStatesLiveData().observe(this, new CarFinderActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.a
            public final Object invoke(Object obj) {
                return CarFinderActivity.loadObservers$lambda$0(this.a, (CarFinderViewModel.State) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$0(CarFinderActivity carFinderActivity, CarFinderViewModel.State state) {
        carFinderActivity.handleState(state);
        return Unit.INSTANCE;
    }

    public final void focusHeader() {
        applyHeaderTitleAccessibility();
        TextView headerTitleView = getHeaderTitleView();
        if (headerTitleView != null) {
            headerTitleView.sendAccessibilityEvent(8);
        }
    }

    public int getLayoutResourceId() {
        return R.layout.activity_car_finder;
    }

    public final void hideHeader() {
        HeaderExtensionsKt.getHeader(this).hide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.transportation.car_finder_ui.base.ViewModelActivity
    public void injectThis() {
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.transportation.car_finder_ui.di.CarFinderComponentProvider");
        ((CarFinderComponentProvider) applicationContext).getCarFinderComponent().inject(this);
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.navigation.CarFinderNavigationListener
    public void navigateToCarFinderHubFragment() {
        ((com.disney.wdpro.commons.d) this).navigator.v(CarFinderHubFragment.INSTANCE.newInstance()).o(R.id.fragment_container).m().navigate();
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.navigation.CarFinderNavigationListener
    public void navigateToGuestServicesPage(@Nullable x finderItem) {
        ((com.disney.wdpro.commons.d) this).navigator.v(n.X0(finderItem)).o(R.id.fragment_container).withAnimations(new com.disney.wdpro.support.anim.g()).navigate();
    }

    public void onBackPressed() {
        super.onBackPressed();
        getViewModel().trackBackCTAAction();
    }

    public void onCallToActionClicked(@Nullable com.disney.wdpro.support.views.j callToAction) {
        onBackPressed();
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.base.ViewModelActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        loadObservers();
        SnowballHeader header = HeaderExtensionsKt.getHeader(this);
        header.hide();
        View dividerView = header.getDividerView();
        if (dividerView != null) {
            dividerView.setVisibility(8);
        }
        header.getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onBackPressed();
            }
        });
        if (savedInstanceState == null) {
            getViewModel().onInitMainScreen();
        }
    }

    public final void setHeaderColor() {
        configHeader$default(this, 0, null, R.color.hyperion_blue_700, 0, false, 27, null);
        findViewById(R.id.toolbar_container).setElevation(TransformationUtilsKt.toPx(4));
    }

    public final void setHeaderTransparent() {
        configToolbarContainer();
        configHeader(R.color.transparent, Integer.valueOf(R.color.white), R.color.white, 1, false);
    }

    public final void showHeader() {
        HeaderExtensionsKt.getHeader(this).show();
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.navigation.CarFinderNavigationListener
    public void stepBack() {
        finish();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.transportation.car_finder_ui.base.ViewModelActivity
    @NotNull
    public CarFinderViewModel getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (CarFinderViewModel) v1.f(this, factory).a(CarFinderViewModel.class);
    }
}
