package com.disney.wdpro.dine.mvvm.booking;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.dine.model.DineFilterState;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.mvvm.booking.search.SearchFilterState;
import com.disney.wdpro.dine.mvvm.booking.search.SearchFragment;
import com.disney.wdpro.dine.mvvm.common.view.DineStackActivity;
import com.disney.wdpro.dine.mvvm.common.view.ext.ActivityExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.dfm.DineDownScreenFragment;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiReservationFlowActivityBinding;
import com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchFragment;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.facilityui.fragments.filters.g;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.anim.f;
import com.google.common.collect.u1;
import com.google.common.collect.y0;
import com.squareup.otto.Subscribe;
import gp.q;
import gp.w;
import java.io.Serializable;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 R2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001RB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010\u0011J)\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0005J\u0019\u0010)\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010\u0005J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R(\u0010:\u001a\b\u0012\u0004\u0012\u000209088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001b\u0010K\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/DineSearchActivity;", "Lcom/disney/wdpro/dine/mvvm/common/view/DineStackActivity;", "Lcom/disney/wdpro/facilityui/fragments/filters/g$a;", "Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment$ActionsListener;", "<init>", "()V", "", "initFragments", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;", "searchFilterState", "toggleFilterFragment", "(Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;)V", "showSearchFragment", "showFilterFragment", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onRestoreInstanceState", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "", "filter", "onApplyFilter", "(Ljava/lang/Object;)V", "onApplyLiveFilter", "onShouldDismissFilter", "onClearFilter", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "filterState", "onFiltersClose", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)V", "onUserInteraction", "finish", "", "isEnableInputWidgets", "onLoadingState", "(Z)V", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "item", "onResultCardSelected", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationFlowActivityBinding;", "binding", "Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationFlowActivityBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/booking/DineSearchActivityViewModel;", "dineActivityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getDineActivityViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setDineActivityViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lgp/w;", "diningFacilityType", "Lgp/w;", "getDiningFacilityType", "()Lgp/w;", "setDiningFacilityType", "(Lgp/w;)V", "searchActivityViewModel$delegate", "Lkotlin/Lazy;", "getSearchActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/booking/DineSearchActivityViewModel;", "searchActivityViewModel", "Landroid/view/View;", "searchFragmentContainer", "Landroid/view/View;", "", "filterContainerHeight", "F", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineSearchActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineSearchActivity.kt\ncom/disney/wdpro/dine/mvvm/booking/DineSearchActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,345:1\n29#2:346\n19#2,3:348\n22#2:352\n1#3:347\n19#4:351\n*S KotlinDebug\n*F\n+ 1 DineSearchActivity.kt\ncom/disney/wdpro/dine/mvvm/booking/DineSearchActivity\n*L\n86#1:346\n60#1:348,3\n60#1:352\n60#1:351\n*E\n"})
public final class DineSearchActivity extends DineStackActivity implements g.a, WalkUpSearchFragment.ActionsListener {
    public static final int BOOKING_FAILURE_RESULT_CODE = 3001;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long DEFAULT_ANIMATION_DURATION = 300;
    public static final int DINE_SEARCH_REQUEST_CODE = 3000;

    @NotNull
    public static final String EXTRA_DINE_COMPLETION_DEEP_LINK = "book.completion.deep.link";

    @NotNull
    public static final String EXTRA_DINE_DATE = "book.date";

    @NotNull
    public static final String EXTRA_DINE_FACILITY_ID = "book.facility.id";

    @NotNull
    public static final String EXTRA_DINE_HIDE_DISMISS_NAVIGATION = "book.dine.hide.dismiss.navigation";

    @NotNull
    public static final String EXTRA_DINE_IS_DEEP_LINK = "book.is.deep.link";

    @NotNull
    public static final String EXTRA_DINE_PARTY_SIZE = "book.party.size";

    @NotNull
    public static final String EXTRA_DINE_REQUEST_SIGN_LANGUAGE = "book.dine.hide.request.sign.language";

    @NotNull
    public static final String EXTRA_DINE_REQUEST_WHEELCHAIR = "book.dine.hide.request.wheelchair";

    @NotNull
    public static final String EXTRA_DINE_SHOW_AVAILABLE_TIMES_SCREEN = "book.show.dine.available.times.screen";

    @NotNull
    public static final String EXTRA_DINE_TIME = "book.dine.time";
    private DineUiReservationFlowActivityBinding binding;

    @Inject
    public k<DineSearchActivityViewModel> dineActivityViewModelFactory;

    @Inject
    @Named("DiningFacilityType")
    public w diningFacilityType;
    private float filterContainerHeight;

    /* JADX INFO: renamed from: searchActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy searchActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.c
        public final Object invoke() {
            return DineSearchActivity.searchActivityViewModel_delegate$lambda$0(this.a);
        }
    });
    private View searchFragmentContainer;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008d\u0001\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0002\u0010$J\u008d\u0001\u0010%\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0002\u0010'J\u008d\u0001\u0010(\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0002\u0010$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/DineSearchActivity$Companion;", "", "<init>", "()V", "DEFAULT_ANIMATION_DURATION", "", "EXTRA_DINE_FACILITY_ID", "", "EXTRA_DINE_PARTY_SIZE", "EXTRA_DINE_DATE", "EXTRA_DINE_COMPLETION_DEEP_LINK", "EXTRA_DINE_TIME", "EXTRA_DINE_IS_DEEP_LINK", "EXTRA_DINE_SHOW_AVAILABLE_TIMES_SCREEN", "EXTRA_DINE_HIDE_DISMISS_NAVIGATION", "EXTRA_DINE_REQUEST_SIGN_LANGUAGE", "EXTRA_DINE_REQUEST_WHEELCHAIR", "DINE_SEARCH_REQUEST_CODE", "", "BOOKING_FAILURE_RESULT_CODE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "facilityId", "partySize", "date", "completionDeepLink", "time", "Lcom/disney/wdpro/dine/model/DineTime;", "isDeepLink", "", "showAvailableTimesScreen", "hideDismissNavigation", "isSignLanguageRequested", "isWheelchairRequested", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Landroid/content/Intent;", "createNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "createLocalIntent", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, String str2, String str3, String str4, DineTime dineTime, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                str4 = null;
            }
            if ((i & 32) != 0) {
                dineTime = null;
            }
            if ((i & 64) != 0) {
                bool = Boolean.FALSE;
            }
            if ((i & RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM) != 0) {
                bool2 = Boolean.FALSE;
            }
            if ((i & 256) != 0) {
                bool3 = Boolean.FALSE;
            }
            if ((i & 512) != 0) {
                bool4 = Boolean.FALSE;
            }
            if ((i & 1024) != 0) {
                bool5 = Boolean.FALSE;
            }
            return companion.createIntent(context, str, str2, str3, str4, dineTime, bool, bool2, bool3, bool4, bool5);
        }

        private final Intent createLocalIntent(Context context, String facilityId, String partySize, String date, String completionDeepLink, DineTime time, Boolean isDeepLink, Boolean showAvailableTimesScreen, Boolean hideDismissNavigation, Boolean isSignLanguageRequested, Boolean isWheelchairRequested) {
            Intent intent = new Intent(context, (Class<?>) DineSearchActivity.class);
            if (facilityId != null) {
                intent.putExtra(DineSearchActivity.EXTRA_DINE_FACILITY_ID, facilityId);
            }
            if (partySize != null) {
                intent.putExtra(DineSearchActivity.EXTRA_DINE_PARTY_SIZE, partySize);
            }
            if (date != null) {
                intent.putExtra(DineSearchActivity.EXTRA_DINE_DATE, date);
            }
            if (completionDeepLink != null) {
                intent.putExtra(DineSearchActivity.EXTRA_DINE_COMPLETION_DEEP_LINK, completionDeepLink);
            }
            if (time != null) {
                intent.putExtra(DineSearchActivity.EXTRA_DINE_TIME, time);
            }
            if (isDeepLink != null) {
                intent.putExtra(DineSearchActivity.EXTRA_DINE_IS_DEEP_LINK, isDeepLink.booleanValue());
            }
            if (showAvailableTimesScreen != null) {
                intent.putExtra(DineSearchActivity.EXTRA_DINE_SHOW_AVAILABLE_TIMES_SCREEN, showAvailableTimesScreen.booleanValue());
            }
            if (hideDismissNavigation != null) {
                intent.putExtra(DineSearchActivity.EXTRA_DINE_HIDE_DISMISS_NAVIGATION, hideDismissNavigation.booleanValue());
            }
            if (isSignLanguageRequested != null) {
                intent.putExtra(DineSearchActivity.EXTRA_DINE_REQUEST_SIGN_LANGUAGE, isSignLanguageRequested.booleanValue());
            }
            if (isWheelchairRequested != null) {
                intent.putExtra(DineSearchActivity.EXTRA_DINE_REQUEST_WHEELCHAIR, isWheelchairRequested.booleanValue());
            }
            return intent;
        }

        static /* synthetic */ Intent createLocalIntent$default(Companion companion, Context context, String str, String str2, String str3, String str4, DineTime dineTime, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                str4 = null;
            }
            if ((i & 32) != 0) {
                dineTime = null;
            }
            if ((i & 64) != 0) {
                bool = Boolean.FALSE;
            }
            if ((i & RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM) != 0) {
                bool2 = Boolean.FALSE;
            }
            if ((i & 256) != 0) {
                bool3 = Boolean.FALSE;
            }
            if ((i & 512) != 0) {
                bool4 = Boolean.FALSE;
            }
            if ((i & 1024) != 0) {
                bool5 = Boolean.FALSE;
            }
            return companion.createLocalIntent(context, str, str2, str3, str4, dineTime, bool, bool2, bool3, bool4, bool5);
        }

        public static /* synthetic */ IntentNavigationEntry createNavigationEntry$default(Companion companion, Context context, String str, String str2, String str3, String str4, DineTime dineTime, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                str4 = null;
            }
            if ((i & 32) != 0) {
                dineTime = null;
            }
            if ((i & 64) != 0) {
                bool = Boolean.FALSE;
            }
            if ((i & RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM) != 0) {
                bool2 = Boolean.FALSE;
            }
            if ((i & 256) != 0) {
                bool3 = Boolean.FALSE;
            }
            if ((i & 512) != 0) {
                bool4 = Boolean.FALSE;
            }
            if ((i & 1024) != 0) {
                bool5 = Boolean.FALSE;
            }
            return companion.createNavigationEntry(context, str, str2, str3, str4, dineTime, bool, bool2, bool3, bool4, bool5);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, null, null, null, null, null, null, null, null, null, null, 2046, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createNavigationEntry$default(this, context, null, null, null, null, null, null, null, null, null, null, 2046, null);
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, str, null, null, null, null, null, null, null, null, null, 2044, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createNavigationEntry$default(this, context, str, null, null, null, null, null, null, null, null, null, 2044, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, str, str2, null, null, null, null, null, null, null, null, 2040, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createNavigationEntry$default(this, context, str, str2, null, null, null, null, null, null, null, null, 2040, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, str, str2, str3, null, null, null, null, null, null, null, 2032, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createNavigationEntry$default(this, context, str, str2, str3, null, null, null, null, null, null, null, 2032, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, str, str2, str3, str4, null, null, null, null, null, null, 2016, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createNavigationEntry$default(this, context, str, str2, str3, str4, null, null, null, null, null, null, 2016, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, str, str2, str3, str4, dineTime, null, null, null, null, null, 1984, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createNavigationEntry$default(this, context, str, str2, str3, str4, dineTime, null, null, null, null, null, 1984, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, str, str2, str3, str4, dineTime, bool, null, null, null, null, 1920, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createNavigationEntry$default(this, context, str, str2, str3, str4, dineTime, bool, null, null, null, null, 1920, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, str, str2, str3, str4, dineTime, bool, bool2, null, null, null, 1792, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createNavigationEntry$default(this, context, str, str2, str3, str4, dineTime, bool, bool2, null, null, null, 1792, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, str, str2, str3, str4, dineTime, bool, bool2, bool3, null, null, 1536, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createNavigationEntry$default(this, context, str, str2, str3, str4, dineTime, bool, bool2, bool3, null, null, 1536, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, str, str2, str3, str4, dineTime, bool, bool2, bool3, bool4, null, 1024, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createNavigationEntry$default(this, context, str, str2, str3, str4, dineTime, bool, bool2, bool3, bool4, null, 1024, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String facilityId, @Nullable String partySize, @Nullable String date, @Nullable String completionDeepLink, @Nullable DineTime time, @Nullable Boolean isDeepLink, @Nullable Boolean showAvailableTimesScreen, @Nullable Boolean hideDismissNavigation, @Nullable Boolean isSignLanguageRequested, @Nullable Boolean isWheelchairRequested) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createLocalIntent(context, facilityId, partySize, date, completionDeepLink, time, isDeepLink, showAvailableTimesScreen, hideDismissNavigation, isSignLanguageRequested, isWheelchairRequested);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String facilityId, @Nullable String partySize, @Nullable String date, @Nullable String completionDeepLink, @Nullable DineTime time, @Nullable Boolean isDeepLink, @Nullable Boolean showAvailableTimesScreen, @Nullable Boolean hideDismissNavigation, @Nullable Boolean isSignLanguageRequested, @Nullable Boolean isWheelchairRequested) {
            Intrinsics.checkNotNullParameter(context, "context");
            Boolean bool = Boolean.TRUE;
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(createIntent(context, facilityId, partySize, date, completionDeepLink, time, isDeepLink, showAvailableTimesScreen, hideDismissNavigation, isSignLanguageRequested, isWheelchairRequested)).withAnimations((Intrinsics.areEqual(showAvailableTimesScreen, bool) || Intrinsics.areEqual(hideDismissNavigation, bool)) ? new com.disney.wdpro.support.anim.g() : new f()).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final IntentNavigationEntry createNavigationEntry(@NotNull Context context) {
        return INSTANCE.createNavigationEntry(context);
    }

    private final DineSearchActivityViewModel getSearchActivityViewModel() {
        return (DineSearchActivityViewModel) this.searchActivityViewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initFragments() {
        com.disney.wdpro.facilityui.model.finderfilter.f fVar = new com.disney.wdpro.facilityui.model.finderfilter.f(new DineFilterState(null, 1, null).getCategoryListItem(), (y0) null, (u1) null, (q) null, com.disney.wdpro.facilityui.model.finderfilter.b.DINING.getId(), false, 14, (DefaultConstructorMarker) null);
        n0 n0VarR = getSupportFragmentManager().r();
        int i = R.id.fragment_container;
        SearchFragment.Companion companion = SearchFragment.INSTANCE;
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString(EXTRA_DINE_FACILITY_ID) : null;
        Bundle extras2 = getIntent().getExtras();
        String string2 = extras2 != null ? extras2.getString(EXTRA_DINE_PARTY_SIZE) : null;
        Bundle extras3 = getIntent().getExtras();
        String string3 = extras3 != null ? extras3.getString(EXTRA_DINE_DATE) : null;
        Bundle extras4 = getIntent().getExtras();
        String string4 = extras4 != null ? extras4.getString(EXTRA_DINE_COMPLETION_DEEP_LINK) : null;
        Bundle extras5 = getIntent().getExtras();
        Serializable serializable = extras5 != null ? extras5.getSerializable(EXTRA_DINE_TIME) : null;
        DineTime dineTime = serializable instanceof DineTime ? (DineTime) serializable : null;
        Bundle extras6 = getIntent().getExtras();
        Boolean boolValueOf = extras6 != null ? Boolean.valueOf(extras6.getBoolean(EXTRA_DINE_IS_DEEP_LINK)) : null;
        Bundle extras7 = getIntent().getExtras();
        Boolean boolValueOf2 = extras7 != null ? Boolean.valueOf(extras7.getBoolean(EXTRA_DINE_SHOW_AVAILABLE_TIMES_SCREEN)) : null;
        Bundle extras8 = getIntent().getExtras();
        Boolean boolValueOf3 = extras8 != null ? Boolean.valueOf(extras8.getBoolean(EXTRA_DINE_REQUEST_SIGN_LANGUAGE)) : null;
        Bundle extras9 = getIntent().getExtras();
        n0VarR.v(i, companion.createInstance(string, string2, string3, string4, dineTime, boolValueOf, boolValueOf2, boolValueOf3, extras9 != null ? Boolean.valueOf(extras9.getBoolean(EXTRA_DINE_REQUEST_WHEELCHAIR)) : null)).v(R.id.filter_container, DineFilterFragment.INSTANCE.newInstance(fVar)).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(DineSearchActivity dineSearchActivity, View view) {
        dineSearchActivity.getSearchActivityViewModel().onCloseFilter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DineSearchActivityViewModel searchActivityViewModel_delegate$lambda$0(DineSearchActivity dineSearchActivity) {
        return (DineSearchActivityViewModel) v1.f(dineSearchActivity, dineSearchActivity.getDineActivityViewModelFactory()).a(DineSearchActivityViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showFilterFragment() {
        AnimatorSet animatorSet = new AnimatorSet();
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding = this.binding;
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding2 = null;
        if (dineUiReservationFlowActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineUiReservationFlowActivityBinding = null;
        }
        final View viewFindViewById = dineUiReservationFlowActivityBinding.filterContainer.findViewById(R.id.separator);
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding3 = this.binding;
        if (dineUiReservationFlowActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineUiReservationFlowActivityBinding3 = null;
        }
        View viewFindViewById2 = dineUiReservationFlowActivityBinding3.filterContainer.findViewById(R.id.ll_filter_content);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.filter_clear);
        if (viewFindViewById3 != null) {
            ViewExtensionsKt.setAccessibilityDelegateActions(viewFindViewById3, true, new Pair[0]);
            ViewExtensionsKt.sendAccessibilityFocusDelayed$default(viewFindViewById3, 0L, 1, null);
        }
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.filter_apply);
        if (viewFindViewById4 != null) {
            ViewExtensionsKt.setAccessibilityDelegateActions(viewFindViewById4, true, new Pair(16, getString(R.string.dine_accessibility_filter_done_button_action)));
        }
        this.filterContainerHeight = viewFindViewById2.getMeasuredHeight();
        View view = this.searchFragmentContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchFragmentContainer");
            view = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.filterContainerHeight);
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding4 = this.binding;
        if (dineUiReservationFlowActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineUiReservationFlowActivityBinding4 = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dineUiReservationFlowActivityBinding4.overlayContainer, "translationY", 0.0f, this.filterContainerHeight);
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding5 = this.binding;
        if (dineUiReservationFlowActivityBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineUiReservationFlowActivityBinding5 = null;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(dineUiReservationFlowActivityBinding5.filterContainer, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f);
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding6 = this.binding;
        if (dineUiReservationFlowActivityBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineUiReservationFlowActivityBinding6 = null;
        }
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(dineUiReservationFlowActivityBinding6.filterContainer, "scaleX", 0.5f, 1.0f);
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding7 = this.binding;
        if (dineUiReservationFlowActivityBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineUiReservationFlowActivityBinding2 = dineUiReservationFlowActivityBinding7;
        }
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(dineUiReservationFlowActivityBinding2.filterContainer, "scaleY", 0.5f, 1.0f);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.dine.mvvm.booking.DineSearchActivity.showFilterFragment.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding8 = this.binding;
                DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding9 = null;
                if (dineUiReservationFlowActivityBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dineUiReservationFlowActivityBinding8 = null;
                }
                dineUiReservationFlowActivityBinding8.overlayContainer.setVisibility(0);
                View view2 = this.searchFragmentContainer;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchFragmentContainer");
                    view2 = null;
                }
                view2.setImportantForAccessibility(4);
                DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding10 = this.binding;
                if (dineUiReservationFlowActivityBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    dineUiReservationFlowActivityBinding9 = dineUiReservationFlowActivityBinding10;
                }
                dineUiReservationFlowActivityBinding9.filterContainer.setImportantForAccessibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                viewFindViewById.setVisibility(8);
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    private final void showSearchFragment() {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.searchFragmentContainer;
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchFragmentContainer");
            view = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", this.filterContainerHeight, 0.0f);
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding2 = this.binding;
        if (dineUiReservationFlowActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineUiReservationFlowActivityBinding2 = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dineUiReservationFlowActivityBinding2.overlayContainer, "translationY", this.filterContainerHeight, 0.0f);
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding3 = this.binding;
        if (dineUiReservationFlowActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineUiReservationFlowActivityBinding3 = null;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(dineUiReservationFlowActivityBinding3.filterContainer, (Property<FrameLayout, Float>) View.ALPHA, 1.0f, 0.0f);
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding4 = this.binding;
        if (dineUiReservationFlowActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineUiReservationFlowActivityBinding4 = null;
        }
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(dineUiReservationFlowActivityBinding4.filterContainer, "scaleX", 1.0f, 0.5f);
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding5 = this.binding;
        if (dineUiReservationFlowActivityBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineUiReservationFlowActivityBinding = dineUiReservationFlowActivityBinding5;
        }
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(dineUiReservationFlowActivityBinding.filterContainer, "scaleY", 1.0f, 0.5f);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.dine.mvvm.booking.DineSearchActivity.showSearchFragment.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding6 = DineSearchActivity.this.binding;
                DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding7 = null;
                if (dineUiReservationFlowActivityBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dineUiReservationFlowActivityBinding6 = null;
                }
                dineUiReservationFlowActivityBinding6.filterContainer.setImportantForAccessibility(4);
                View view2 = DineSearchActivity.this.searchFragmentContainer;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchFragmentContainer");
                    view2 = null;
                }
                view2.setImportantForAccessibility(2);
                View view3 = DineSearchActivity.this.searchFragmentContainer;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchFragmentContainer");
                    view3 = null;
                }
                view3.announceForAccessibility(DineSearchActivity.this.getString(R.string.dine_accessibility_search_screen_shown));
                DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding8 = DineSearchActivity.this.binding;
                if (dineUiReservationFlowActivityBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    dineUiReservationFlowActivityBinding7 = dineUiReservationFlowActivityBinding8;
                }
                View view4 = dineUiReservationFlowActivityBinding7.overlayContainer;
                Intrinsics.checkNotNullExpressionValue(view4, "overlayContainer");
                ViewExtensionsKt.setAsGone(view4);
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleFilterFragment(SearchFilterState searchFilterState) {
        if (searchFilterState instanceof SearchFilterState.FilterOpen) {
            showFilterFragment();
        } else if (searchFilterState instanceof SearchFilterState.FilterClose) {
            showSearchFragment();
        } else if (searchFilterState instanceof SearchFilterState.PassBackPress) {
            onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        Bundle extras;
        super.finish();
        Bundle extras2 = getIntent().getExtras();
        if ((extras2 == null || !extras2.getBoolean(EXTRA_DINE_SHOW_AVAILABLE_TIMES_SCREEN)) && ((extras = getIntent().getExtras()) == null || !extras.getBoolean(EXTRA_DINE_HIDE_DISMISS_NAVIGATION))) {
            return;
        }
        ActivityExtensionsKt.overridePendingTransitionExitNextAnimation(this);
    }

    @NotNull
    public final k<DineSearchActivityViewModel> getDineActivityViewModelFactory() {
        k<DineSearchActivityViewModel> kVar = this.dineActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineActivityViewModelFactory");
        return null;
    }

    @NotNull
    public final w getDiningFacilityType() {
        w wVar = this.diningFacilityType;
        if (wVar != null) {
            return wVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("diningFacilityType");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        setResult(resultCode);
        getSearchActivityViewModel().onActivityResult(requestCode, resultCode, data);
    }

    public void onApplyFilter(@NotNull Object filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
    }

    public void onApplyLiveFilter(@NotNull Object filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        if (filter instanceof q) {
            getSearchActivityViewModel().onApplyFilter((q) filter);
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCancelled();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCommitted(fragment, z);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(androidx.activity.e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    public void onClearFilter() {
        getSearchActivityViewModel().onClearFilter();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBindingInflate = DineUiReservationFlowActivityBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(dineUiReservationFlowActivityBindingInflate, "inflate(...)");
        this.binding = dineUiReservationFlowActivityBindingInflate;
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding = null;
        if (dineUiReservationFlowActivityBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineUiReservationFlowActivityBindingInflate = null;
        }
        setContentView(dineUiReservationFlowActivityBindingInflate.getRoot());
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString(EXTRA_DINE_FACILITY_ID) : null;
        Bundle extras2 = getIntent().getExtras();
        boolean z = false;
        boolean z2 = extras2 != null && extras2.getBoolean(EXTRA_DINE_SHOW_AVAILABLE_TIMES_SCREEN);
        Bundle extras3 = getIntent().getExtras();
        if (extras3 != null && extras3.getBoolean(EXTRA_DINE_HIDE_DISMISS_NAVIGATION)) {
            z = true;
        }
        if (z2 || z) {
            hideDismissNavigation();
            disableAutoDismissNavigation();
        }
        if (!getSearchActivityViewModel().isDineEnabled() || !getSearchActivityViewModel().isPrepaidDineTSREnabled(string) || !getSearchActivityViewModel().isDinePackageEnabled(string) || !getSearchActivityViewModel().isDineShowEnabled(string)) {
            ((com.disney.wdpro.commons.d) this).navigator.v(DineDownScreenFragment.INSTANCE.newInstance()).m().navigate();
            return;
        }
        getLifecycle().a(getSearchActivityViewModel());
        getSearchActivityViewModel().getFilterStateLiveData$dine_ui_release().observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.DineSearchActivity$onCreate$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.toggleFilterFragment((SearchFilterState) t);
            }
        });
        if (savedInstanceState == null) {
            initFragments();
        }
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding2 = this.binding;
        if (dineUiReservationFlowActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineUiReservationFlowActivityBinding2 = null;
        }
        dineUiReservationFlowActivityBinding2.overlayContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DineSearchActivity.onCreate$lambda$0(this.a, view);
            }
        });
        DineUiReservationFlowActivityBinding dineUiReservationFlowActivityBinding3 = this.binding;
        if (dineUiReservationFlowActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineUiReservationFlowActivityBinding = dineUiReservationFlowActivityBinding3;
        }
        FrameLayout frameLayout = dineUiReservationFlowActivityBinding.fragmentContainer;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "fragmentContainer");
        this.searchFragmentContainer = frameLayout;
    }

    public void onFiltersClose(@Nullable com.disney.wdpro.facilityui.model.finderfilter.f filterState) {
        getSearchActivityViewModel().closeFilterOrNavigateBack();
    }

    public void onLoadingState(boolean isEnableInputWidgets) {
        getSearchActivityViewModel().onLoadingState(isEnableInputWidgets);
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginEvent) {
        Intrinsics.checkNotNullParameter(loginEvent, "loginEvent");
        onLoginDataEvent(loginEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(@NotNull Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super/*android.app.Activity*/.onRestoreInstanceState(savedInstanceState);
        getSearchActivityViewModel().onRestore$dine_ui_release(savedInstanceState);
    }

    public void onResultCardSelected(@NotNull WalkUpSearchResultDA.Model item) {
        Intrinsics.checkNotNullParameter(item, "item");
        getSearchActivityViewModel().onResultCardSelected(item);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getSearchActivityViewModel().onSaveInstance$dine_ui_release(outState);
    }

    public void onShouldDismissFilter() {
        getSearchActivityViewModel().closeFilterOrNavigateBack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
        getSearchActivityViewModel().onUserInteraction();
    }

    public final void setDineActivityViewModelFactory(@NotNull k<DineSearchActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.dineActivityViewModelFactory = kVar;
    }

    public final void setDiningFacilityType(@NotNull w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "<set-?>");
        this.diningFacilityType = wVar;
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str) {
        return INSTANCE.createIntent(context, str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str) {
        return INSTANCE.createNavigationEntry(context, str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2) {
        return INSTANCE.createIntent(context, str, str2);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2) {
        return INSTANCE.createNavigationEntry(context, str, str2);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        return INSTANCE.createIntent(context, str, str2, str3);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        return INSTANCE.createNavigationEntry(context, str, str2, str3);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        return INSTANCE.createIntent(context, str, str2, str3, str4);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        return INSTANCE.createNavigationEntry(context, str, str2, str3, str4);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime) {
        return INSTANCE.createIntent(context, str, str2, str3, str4, dineTime);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime) {
        return INSTANCE.createNavigationEntry(context, str, str2, str3, str4, dineTime);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool) {
        return INSTANCE.createIntent(context, str, str2, str3, str4, dineTime, bool);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool) {
        return INSTANCE.createNavigationEntry(context, str, str2, str3, str4, dineTime, bool);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2) {
        return INSTANCE.createIntent(context, str, str2, str3, str4, dineTime, bool, bool2);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2) {
        return INSTANCE.createNavigationEntry(context, str, str2, str3, str4, dineTime, bool, bool2);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        return INSTANCE.createIntent(context, str, str2, str3, str4, dineTime, bool, bool2, bool3);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        return INSTANCE.createNavigationEntry(context, str, str2, str3, str4, dineTime, bool, bool2, bool3);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4) {
        return INSTANCE.createIntent(context, str, str2, str3, str4, dineTime, bool, bool2, bool3, bool4);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4) {
        return INSTANCE.createNavigationEntry(context, str, str2, str3, str4, dineTime, bool, bool2, bool3, bool4);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5) {
        return INSTANCE.createIntent(context, str, str2, str3, str4, dineTime, bool, bool2, bool3, bool4, bool5);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DineTime dineTime, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5) {
        return INSTANCE.createNavigationEntry(context, str, str2, str3, str4, dineTime, bool, bool2, bool3, bool4, bool5);
    }
}
