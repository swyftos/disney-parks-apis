package com.disney.wdpro.opp.dine.review;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.ArrivalWindowOrderLimitReachedFragment;
import com.disney.wdpro.opp.dine.common.OPPBaseFragment;
import com.disney.wdpro.opp.dine.launcher.adapter.MenuErrorMessageDA;
import com.disney.wdpro.opp.dine.review.adapter.RestaurantClosedErrorViewAdapter;
import com.disney.wdpro.opp.dine.review.di.RestaurantClosedErrorSubComponent;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.FadeTransitionAnimation;
import com.google.common.base.s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002\"#B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0002H\u0014J\u0012\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J$\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u001c\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0012H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/RestaurantClosedErrorFragment;", "Lcom/disney/wdpro/opp/dine/common/OPPBaseFragment;", "Lcom/disney/wdpro/opp/dine/review/RestaurantClosedErrorPresenter;", "Lcom/disney/wdpro/opp/dine/review/RestaurantClosedErrorView;", "Lcom/disney/wdpro/opp/dine/launcher/adapter/MenuErrorMessageDA$MenuErrorMessageActions;", "<init>", "()V", "listener", "Lcom/disney/wdpro/opp/dine/review/RestaurantClosedErrorFragment$Listener;", "adapter", "Lcom/disney/wdpro/opp/dine/review/adapter/RestaurantClosedErrorViewAdapter;", "rootView", "Landroid/view/View;", "onAttach", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "context", "Landroid/content/Context;", "getContentViewResId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "createPresenter", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onActivityCreated", "displayErrorMessage", "model", "Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;", "onErrorAction", "errorType", "Listener", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RestaurantClosedErrorFragment extends OPPBaseFragment implements RestaurantClosedErrorView, MenuErrorMessageDA.MenuErrorMessageActions {
    private RestaurantClosedErrorViewAdapter adapter;
    private Listener listener;
    private View rootView;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/RestaurantClosedErrorFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new RestaurantClosedErrorFragment()).withAnimations(new FadeTransitionAnimation()).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/RestaurantClosedErrorFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "restaurantClosedErrorSubComponent", "Lcom/disney/wdpro/opp/dine/review/di/RestaurantClosedErrorSubComponent;", "getRestaurantClosedErrorSubComponent", "()Lcom/disney/wdpro/opp/dine/review/di/RestaurantClosedErrorSubComponent;", "goToFindAnotherRestaurantFromLauncher", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @NotNull
        RestaurantClosedErrorSubComponent getRestaurantClosedErrorSubComponent();

        void goToFindAnotherRestaurantFromLauncher();
    }

    @Override // com.disney.wdpro.opp.dine.review.RestaurantClosedErrorView
    public void displayErrorMessage(@NotNull MenuErrorRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        RestaurantClosedErrorViewAdapter restaurantClosedErrorViewAdapter = this.adapter;
        if (restaurantClosedErrorViewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            restaurantClosedErrorViewAdapter = null;
        }
        restaurantClosedErrorViewAdapter.displayError(model);
    }

    protected int getContentViewResId() {
        return R.layout.opp_dine_restaurant_closed_error_fragment;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        ((OPPBaseFragment) this).activityActions.removeAllHeaderRightViews();
        View view = this.rootView;
        RecyclerView.h hVar = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.restaurantClosedRecyclerView);
        if (recyclerViewFindViewById != null) {
            RecyclerView.h hVar2 = this.adapter;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                hVar = hVar2;
            }
            recyclerViewFindViewById.setAdapter(hVar);
        }
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RestaurantClosedErrorPresenter restaurantClosedErrorPresenter = (RestaurantClosedErrorPresenter) getPresenter();
        if (restaurantClosedErrorPresenter != null) {
            restaurantClosedErrorPresenter.displayErrorMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof ArrivalWindowOrderLimitReachedFragment.Listener, "Activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.adapter = new RestaurantClosedErrorViewAdapter(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        if (viewOnCreateView != null) {
            this.rootView = viewOnCreateView;
        }
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public void onErrorAction(int errorType) {
        Listener listener = this.listener;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        listener.goToFindAnotherRestaurantFromLauncher();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public RestaurantClosedErrorPresenter createPresenter() {
        Listener listener = this.listener;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        return listener.getRestaurantClosedErrorSubComponent().getPresenter();
    }
}
