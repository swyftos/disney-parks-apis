package com.disney.wdpro.opp.dine.mvvm.core.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.fnb.commons.compose.ui.components.filters.n;
import com.disney.wdpro.fnb.commons.geolocation.LocationValidatorActivity;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import com.disney.wdpro.fnb.commons.util.h;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.MobileOrderOnBackPressedListener;
import com.disney.wdpro.opp.dine.common.OPPBaseFragment;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.mvvm.core.error.MobileOrderErrorBannerBuilder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilterId;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.support.activities.k;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.common.base.s;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import h.i;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0002XWB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J;\u0010\u000e\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00072\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010 \u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u001c\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001d¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\u0004J\u0017\u0010(\u001a\u00020\u00072\b\b\u0002\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0004J\r\u0010-\u001a\u00020\u0007¢\u0006\u0004\b-\u0010\u0004J\r\u0010.\u001a\u00020\u0007¢\u0006\u0004\b.\u0010\u0004J\r\u0010/\u001a\u00020\u0007¢\u0006\u0004\b/\u0010\u0004J\r\u00100\u001a\u00020\u0007¢\u0006\u0004\b0\u0010\u0004J3\u00104\u001a\u00020\u00072\u0006\u00101\u001a\u00020\f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d2\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\u00020\u00072\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u001d\u0010;\u001a\u00020\u00072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00070\u001dH\u0004¢\u0006\u0004\b;\u0010<J\u000f\u0010:\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010\u0004J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001e\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\"\u0010K\u001a\u0010\u0012\f\u0012\n J*\u0004\u0018\u00010I0I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001d\u0010R\u001a\u0004\u0018\u00010M8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0013\u0010V\u001a\u0004\u0018\u00010S8F¢\u0006\u0006\u001a\u0004\bT\u0010U¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/opp/dine/common/MobileOrderOnBackPressedListener;", "<init>", "()V", "Lkotlin/Function1;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "callback", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "contentOverride", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", "validateLocationServicesState", "(Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setDismissNavigationIcon", "(Landroid/graphics/drawable/Drawable;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "iconString", "setPeptasiaDismissNavigationIcon", "(I)V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filter", "needToGoToLocationValidatorForNearbyFilter", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;)Z", "locationValidatorHeader", "Lkotlin/Function0;", "onContinue", "onRollback", "handleNearbyFilterSelected", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "hideDismissNavigation", "showBackIcon", "showDismissNavigation", "(Z)V", "onPause", "onResume", "onResumeFromBackground", "hideHeader", "hideHeaderNoAnimation", "showHeader", "showHeaderNoAnimation", "site", "afterLogin", "onError", "launchLogin", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder;", "builder", "displayErrorBanner", "(Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder;)V", "onBackPressed", "registerToBackPressedEvents", "(Lkotlin/jvm/functions/Function0;)V", "registeredToBackPressedEvent", "()Z", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment$Listener;", "wasPaused", "Z", "locationValidatorCallback", "Lkotlin/jvm/functions/Function1;", "onBackPressedEvent", "Lkotlin/jvm/functions/Function0;", "Lg/c;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "locationValidatorResult", "Lg/c;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "oppActions$delegate", "Lkotlin/Lazy;", "getOppActions", "()Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "oppActions", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "navigator", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public abstract class MobileOrderBaseFragment extends Fragment implements MobileOrderOnBackPressedListener, TraceFieldInterface {
    private static final int LOCATION_VALIDATOR_INVALID_RESULT = -1;
    public Trace _nr_trace;

    @Nullable
    private Listener listener;

    @Nullable
    private Function1<? super Boolean, Unit> locationValidatorCallback;

    @NotNull
    private final g.c<Intent> locationValidatorResult;

    @Nullable
    private Function0<Unit> onBackPressedEvent;

    /* JADX INFO: renamed from: oppActions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy oppActions;
    private boolean wasPaused;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "LOCATION_VALIDATOR_INVALID_RESULT", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @NotNull
        com.disney.wdpro.aligator.c getNavigator();
    }

    public MobileOrderBaseFragment() {
        g.c<Intent> cVarRegisterForActivityResult = registerForActivityResult(new i(), new g.a() { // from class: com.disney.wdpro.opp.dine.mvvm.core.fragment.b
            public final void a(Object obj) {
                MobileOrderBaseFragment.locationValidatorResult$lambda$0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.locationValidatorResult = cVarRegisterForActivityResult;
        this.oppActions = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.core.fragment.c
            public final Object invoke() {
                return MobileOrderBaseFragment.oppActions_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleNearbyFilterSelected$default(MobileOrderBaseFragment mobileOrderBaseFragment, List list, String str, Function0 function0, Function0 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleNearbyFilterSelected");
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        mobileOrderBaseFragment.handleNearbyFilterSelected(list, str, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleNearbyFilterSelected$lambda$0(Function0 function0, Function0 function1, boolean z) {
        if (z) {
            function0.invoke();
        } else if (function1 != null) {
            function1.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void launchLogin$default(MobileOrderBaseFragment mobileOrderBaseFragment, String str, Function0 function0, Function0 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchLogin");
        }
        if ((i & 4) != 0) {
            function1 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.core.fragment.d
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        mobileOrderBaseFragment.launchLogin(str, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    public static final void locationValidatorResult$lambda$0(MobileOrderBaseFragment mobileOrderBaseFragment, ActivityResult activityResult) {
        cq.b bVar;
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.b() == -1) {
            Intent intentA = activityResult.a();
            if (intentA == null) {
                bVar = cq.b.Dismiss;
            } else {
                int intExtra = intentA.getIntExtra("LOCATION_VALIDATION_RESULT", -1);
                bVar = intExtra != -1 ? cq.b.values()[intExtra] : cq.b.Dismiss;
                if (bVar == null) {
                    bVar = cq.b.Dismiss;
                }
            }
            Function1<? super Boolean, Unit> function1 = mobileOrderBaseFragment.locationValidatorCallback;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(bVar == cq.b.LocationPermissionEnabled));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OppActionsActivity oppActions_delegate$lambda$0(MobileOrderBaseFragment mobileOrderBaseFragment) {
        OPPBaseFragment.OppActivityActionsProvider activity = mobileOrderBaseFragment.getActivity();
        OPPBaseFragment.OppActivityActionsProvider oppActivityActionsProvider = activity instanceof OPPBaseFragment.OppActivityActionsProvider ? activity : null;
        if (oppActivityActionsProvider != null) {
            return oppActivityActionsProvider.getOppActionsActivity();
        }
        return null;
    }

    private final void setDismissNavigationIcon(Drawable drawable) {
        k activity = getActivity();
        k kVar = activity instanceof k ? activity : null;
        if (kVar != null) {
            kVar.setNavigationDrawable(drawable);
        }
    }

    private final void setPeptasiaDismissNavigationIcon(int iconString) {
        Context context = getContext();
        if (context != null) {
            setDismissNavigationIcon(new r70.a(context, R.font.peptasia, iconString, 18.0f, (Integer) null, 16, (DefaultConstructorMarker) null));
        }
    }

    public static /* synthetic */ void showDismissNavigation$default(MobileOrderBaseFragment mobileOrderBaseFragment, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showDismissNavigation");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        mobileOrderBaseFragment.showDismissNavigation(z);
    }

    private final void validateLocationServicesState(Function1<? super Boolean, Unit> callback, List<ContentModel> contentOverride, String header) {
        this.locationValidatorCallback = callback;
        Context context = getContext();
        if (context != null) {
            this.locationValidatorResult.a(LocationValidatorActivity.Companion.a(context, new LocationValidatorParams((Coordinates) null, (List) null, contentOverride, 0, header, true, cq.c.LOCATION_SERVICES, (List) null, 0, false, false, 1931, (DefaultConstructorMarker) null)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void validateLocationServicesState$default(MobileOrderBaseFragment mobileOrderBaseFragment, Function1 function1, List list, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validateLocationServicesState");
        }
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        mobileOrderBaseFragment.validateLocationServicesState(function1, list, str);
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public final void displayErrorBanner(@NotNull final MobileOrderErrorBannerBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.showErrorBanner(builder.getMessage(), builder.getTitle(), getClass().getSimpleName(), com.disney.wdpro.support.dialog.c.c.VALIDATION_ALERT, builder.getWithRetry(), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment.displayErrorBanner.1
                public void onErrorBannerDismiss(String tag) {
                    builder.getOnDismiss().invoke();
                }

                public void onErrorBannerRetry(String tag) {
                    builder.getOnRetry().invoke();
                }
            });
        }
    }

    @Nullable
    public final com.disney.wdpro.aligator.c getNavigator() {
        Listener listener = this.listener;
        if (listener != null) {
            return listener.getNavigator();
        }
        return null;
    }

    @Nullable
    public final OppActionsActivity getOppActions() {
        return (OppActionsActivity) this.oppActions.getValue();
    }

    public final void handleNearbyFilterSelected(@NotNull List<ContentModel> contentOverride, @NotNull String locationValidatorHeader, @NotNull final Function0<Unit> onContinue, @Nullable final Function0<Unit> onRollback) {
        Intrinsics.checkNotNullParameter(contentOverride, "contentOverride");
        Intrinsics.checkNotNullParameter(locationValidatorHeader, "locationValidatorHeader");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        validateLocationServicesState(new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.core.fragment.a
            public final Object invoke(Object obj) {
                return MobileOrderBaseFragment.handleNearbyFilterSelected$lambda$0(onContinue, onRollback, ((Boolean) obj).booleanValue());
            }
        }, contentOverride, locationValidatorHeader);
    }

    public final void hideDismissNavigation() {
        k activity = getActivity();
        k kVar = activity instanceof k ? activity : null;
        if (kVar != null) {
            kVar.hideDismissNavigation();
        }
    }

    public final void hideHeader() {
        k activity = getActivity();
        k kVar = activity instanceof k ? activity : null;
        if (kVar != null) {
            kVar.hideHeader();
        }
    }

    public final void hideHeaderNoAnimation() {
        k activity = getActivity();
        k kVar = activity instanceof k ? activity : null;
        if (kVar != null) {
            kVar.hideHeaderNoAnimation();
        }
    }

    public final void launchLogin(@NotNull String site, @NotNull final Function0<Unit> afterLogin, @NotNull final Function0<Unit> onError) {
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(afterLogin, "afterLogin");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Bundle bundle = new Bundle();
        bundle.putSerializable("LightBoxCallbacks", new LightBoxCallbacks() { // from class: com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment.launchLogin.2
            public boolean onCancel() {
                return true;
            }

            public boolean onError() {
                onError.invoke();
                return true;
            }

            public boolean onSuccess() {
                afterLogin.invoke();
                return true;
            }
        });
        com.disney.wdpro.aligator.c navigator = getNavigator();
        if (navigator != null) {
            navigator.o(new DeepLinkNavigationEntry.b("//" + g0.LOGIN.getLink()).m(site).o(bundle).k());
        }
    }

    public final boolean needToGoToLocationValidatorForNearbyFilter(@NotNull n filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return h.h(getContext()) && Intrinsics.areEqual(filter.d(), MobileOrderFilterId.NEAR_BY.getId()) && !filter.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof Listener, "activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    public void onBackPressed() {
        Function0<Unit> function0 = this.onBackPressedEvent;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void onPause() {
        super.onPause();
        this.wasPaused = true;
    }

    public void onResume() {
        super.onResume();
        if (this.wasPaused) {
            onResumeFromBackground();
        }
    }

    public void onResumeFromBackground() {
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    protected final void registerToBackPressedEvents(@NotNull Function0<Unit> onBackPressed) {
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        this.onBackPressedEvent = onBackPressed;
    }

    public boolean registeredToBackPressedEvent() {
        return this.onBackPressedEvent != null;
    }

    public final void showDismissNavigation(boolean showBackIcon) {
        SnowballHeader snowballHeader;
        Toolbar toolbar;
        k activity = getActivity();
        k kVar = activity instanceof k ? activity : null;
        if (kVar != null) {
            kVar.showDismissNavigation();
        }
        int i = showBackIcon ? R.string.icon_previous : R.string.icon_close;
        int i2 = showBackIcon ? R.string.mobile_order_home_back : R.string.close_button;
        setPeptasiaDismissNavigationIcon(i);
        OppActionsActivity oppActions = getOppActions();
        if (oppActions == null || (snowballHeader = oppActions.getSnowballHeader()) == null || (toolbar = snowballHeader.getToolbar()) == null) {
            return;
        }
        toolbar.setNavigationContentDescription(i2);
    }

    public final void showHeader() {
        k activity = getActivity();
        k kVar = activity instanceof k ? activity : null;
        if (kVar != null) {
            kVar.showHeader();
        }
    }

    public final void showHeaderNoAnimation() {
        k activity = getActivity();
        k kVar = activity instanceof k ? activity : null;
        if (kVar != null) {
            k.showHeaderNoAnimation$default(kVar, false, 1, (Object) null);
        }
    }
}
