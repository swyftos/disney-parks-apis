package com.disney.wdpro.ma.orion.ui.hub;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.core.view.r0;
import androidx.core.view.x0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel;
import com.disney.wdpro.ma.orion.hub.OrionHubActions;
import com.disney.wdpro.ma.orion.hub.OrionHubController;
import com.disney.wdpro.ma.orion.hub.OrionHubFactory;
import com.disney.wdpro.ma.orion.hub.OrionHubTabSource;
import com.disney.wdpro.ma.orion.hub.OrionHubTabType;
import com.disney.wdpro.ma.orion.hub.OrionHubViewModel;
import com.disney.wdpro.ma.orion.hub.ShouldEnableLLTogglePreset;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.databinding.ActivityOrionHubBinding;
import com.disney.wdpro.ma.orion.ui.di.OrionHubActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.di.OrionHubActivitySubComponentProvider;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubComponent;
import com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.hub.analytics.OrionHubAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.hub.di.OrionHubModule;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.i;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ±\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0004²\u0001±\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\n*\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\n*\u00020\u00182\b\b\u0001\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\tJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\tJ\u0019\u0010\"\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH\u0017¢\u0006\u0004\b(\u0010\tJ\u000f\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010\u000eJ\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0010H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J!\u0010@\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ)\u0010F\u001a\u00020\n2\u0006\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\b\u0010E\u001a\u0004\u0018\u00010DH\u0015¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0010H\u0016¢\u0006\u0004\bH\u0010:R\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR(\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001b\u0010\\\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R(\u0010^\u001a\b\u0012\u0004\u0012\u00020]0P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010S\u001a\u0004\b_\u0010U\"\u0004\b`\u0010WR\u001b\u0010d\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010Y\u001a\u0004\bb\u0010cR\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010m\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010t\u001a\u00020s8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR#\u0010{\u001a\u00020z8\u0006@\u0006X\u0087.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R*\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001a\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001a\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001a\u0010 \u0001\u001a\u00030\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001a\u0010£\u0001\u001a\u00030¢\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001a\u0010¦\u0001\u001a\u00030¥\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001a\u0010©\u0001\u001a\u00030¨\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001a\u0010¬\u0001\u001a\u00030«\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001a\u0010¯\u0001\u001a\u00030®\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001¨\u0006³\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/di/OrionHubActivitySubComponentProvider;", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubController;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;", "Lcom/disney/wdpro/ma/orion/ui/hub/CheckCanDoPullToRefreshExtraConditionProvider;", "<init>", "()V", "", "injectDependencies", "", "getInitialTabIndexToShow", "()I", "tabIndex", "", "animate", "switchToTabWithIndex", "(IZ)V", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "tabType", "getIndexOfTabWithType", "(Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;)Ljava/lang/Integer;", "Lcom/google/android/material/tabs/TabLayout$f;", "updateFontForSelectedState", "(Lcom/google/android/material/tabs/TabLayout$f;)V", "fontResId", "updateFont", "(Lcom/google/android/material/tabs/TabLayout$f;I)V", "setupAppBarLayout", "configureSnowballHeaderForStarryNight", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "onBackPressed", "getLayoutResourceId", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "isAnimated", "setTabSelected", "(Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;Z)V", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "getToolbarState", "()Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "expanded", "setToolbarExpanded", "(Z)V", "Ljava/time/LocalDate;", "getDisplayDate", "()Ljava/time/LocalDate;", "shouldRefreshPlans", "()Z", "Lcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;", OrionDeepLinkConstants.TipboardParams.SHOULD_ENABLE_LL_TOGGLE, "()Lcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;", "", "parkId", "switchTab", "(Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;Ljava/lang/String;)V", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "canDoPullToRefresh", "Lcom/disney/wdpro/ma/orion/hub/OrionHubFactory;", "orionHubFactory", "Lcom/disney/wdpro/ma/orion/hub/OrionHubFactory;", "getOrionHubFactory", "()Lcom/disney/wdpro/ma/orion/hub/OrionHubFactory;", "setOrionHubFactory", "(Lcom/disney/wdpro/ma/orion/hub/OrionHubFactory;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionScreenContentViewModel;", "screenContentViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getScreenContentViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setScreenContentViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "screenContentViewModel$delegate", "Lkotlin/Lazy;", "getScreenContentViewModel", "()Lcom/disney/wdpro/ma/orion/ui/hub/OrionScreenContentViewModel;", "screenContentViewModel", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel;", "orionHubViewModelFactory", "getOrionHubViewModelFactory", "setOrionHubViewModelFactory", "orionHubViewModel$delegate", "getOrionHubViewModel", "()Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel;", "orionHubViewModel", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "genieOnboarding", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "getGenieOnboarding", "()Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "setGenieOnboarding", "(Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;)V", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "getGlobalCtaAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "setGlobalCtaAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/hub/analytics/OrionHubAnalyticsHelper;", "hubAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/hub/analytics/OrionHubAnalyticsHelper;", "getHubAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/hub/analytics/OrionHubAnalyticsHelper;", "setHubAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/hub/analytics/OrionHubAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "parkPreselectionChannel", "Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "getParkPreselectionChannel", "()Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "setParkPreselectionChannel", "(Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;)V", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "facilityConsumableDataSource", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "getFacilityConsumableDataSource", "()Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "setFacilityConsumableDataSource", "(Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;)V", "Lcom/disney/wdpro/ma/orion/ui/di/OrionHubActivitySubComponent;", "hubActivitySubComponent", "Lcom/disney/wdpro/ma/orion/ui/di/OrionHubActivitySubComponent;", "getHubActivitySubComponent", "()Lcom/disney/wdpro/ma/orion/ui/di/OrionHubActivitySubComponent;", "setHubActivitySubComponent", "(Lcom/disney/wdpro/ma/orion/ui/di/OrionHubActivitySubComponent;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubComponent$Builder;", "experienceTimeFragmentSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubComponent$Builder;", "getExperienceTimeFragmentSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubComponent$Builder;", "setExperienceTimeFragmentSubcomponentBuilder", "(Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubComponent$Builder;)V", "Landroid/widget/ImageView;", "navBarImageView", "Landroid/widget/ImageView;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubAdapter;", "orionHubAdapter", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubAdapter;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubConfig;", "orionHubConfig", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubConfig;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubActivity$TabLoadState;", "tabLoadState", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubActivity$TabLoadState;", "Lcom/disney/wdpro/ma/orion/ui/databinding/ActivityOrionHubBinding;", "binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/ActivityOrionHubBinding;", "Landroidx/viewpager2/widget/ViewPager2;", "featureViewPager", "Landroidx/viewpager2/widget/ViewPager2;", "Lcom/google/android/material/appbar/AppBarLayout;", "toolbarContainer", "Lcom/google/android/material/appbar/AppBarLayout;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubTabLayout;", "featureTabLayout", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubTabLayout;", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "orionHubMotionLayout", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "Companion", "TabLoadState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionHubActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionHubActivity.kt\ncom/disney/wdpro/ma/orion/ui/hub/OrionHubActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 7 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n*L\n1#1,404:1\n1#2:405\n9#3,4:406\n360#4,7:410\n360#4,7:417\n1869#4,2:424\n1869#4,2:428\n1869#4,2:440\n1321#5,2:426\n16#6,3:430\n19#6:434\n16#6,3:435\n19#6:439\n16#7:433\n16#7:438\n*S KotlinDebug\n*F\n+ 1 OrionHubActivity.kt\ncom/disney/wdpro/ma/orion/ui/hub/OrionHubActivity\n*L\n163#1:406,4\n266#1:410,7\n276#1:417,7\n285#1:424,2\n385#1:428,2\n229#1:440,2\n321#1:426,2\n94#1:430,3\n94#1:434\n101#1:435,3\n101#1:439\n94#1:433\n101#1:438\n*E\n"})
public final class OrionHubActivity extends DaggerOptionalFoundationStackActivity implements OrionHubActivitySubComponentProvider, OrionExperienceTimeFragmentSubcomponentBuilderProvider, ScreenNavigationHelper, OrionHubController, OrionHubActions, CheckCanDoPullToRefreshExtraConditionProvider {

    @NotNull
    private static final String ARG_HUB_CONFIG = "ARG_HUB_CONFIG";
    private ActivityOrionHubBinding binding;
    public OrionExperienceTimeFragmentSubComponent.Builder experienceTimeFragmentSubcomponentBuilder;

    @Inject
    public OrionFacilityConsumableDataSource facilityConsumableDataSource;
    private OrionHubTabLayout featureTabLayout;
    private ViewPager2 featureViewPager;

    @Inject
    public OrionGenieOnboarding genieOnboarding;

    @Inject
    public OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;
    public OrionHubActivitySubComponent hubActivitySubComponent;

    @Inject
    public OrionHubAnalyticsHelper hubAnalyticsHelper;
    private ImageView navBarImageView;
    private OrionHubAdapter orionHubAdapter;

    @Nullable
    private OrionHubConfig orionHubConfig;

    @Inject
    public OrionHubFactory orionHubFactory;
    private MotionLayout orionHubMotionLayout;

    @Inject
    public MAViewModelFactory<OrionHubViewModel> orionHubViewModelFactory;

    @Inject
    public OrionParkPreselectionChannel parkPreselectionChannel;

    @Inject
    public MAViewModelFactory<OrionScreenContentViewModel> screenContentViewModelFactory;
    private AppBarLayout toolbarContainer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: screenContentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy screenContentViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.hub.b
        public final Object invoke() {
            return OrionHubActivity.screenContentViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: orionHubViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy orionHubViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.hub.c
        public final Object invoke() {
            return OrionHubActivity.orionHubViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private TabLoadState tabLoadState = TabLoadState.FIRST_LOAD;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubActivity$Companion;", "", "<init>", "()V", OrionHubActivity.ARG_HUB_CONFIG, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "config", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionHubConfig config) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            Intent intent = new Intent(context, (Class<?>) OrionHubActivity.class);
            intent.putExtra(OrionHubActivity.ARG_HUB_CONFIG, config);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubActivity$TabLoadState;", "", "<init>", "(Ljava/lang/String;I)V", "FIRST_LOAD", "TAB_CLICK", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum TabLoadState {
        FIRST_LOAD,
        TAB_CLICK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<TabLoadState> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.disney.wdpro.aligator.d.values().length];
            try {
                iArr[com.disney.wdpro.aligator.d.STACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.disney.wdpro.aligator.d.FOUNDATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void configureSnowballHeaderForStarryNight() {
        View dividerView;
        Toolbar toolbar;
        Toolbar toolbar2;
        TextSwitcher headerViewTitle;
        Sequence<View> sequenceA;
        AppBarLayout appBarLayoutFindViewById = findViewById(R.id.toolbar_container);
        ImageView imageView = null;
        if (appBarLayoutFindViewById != null) {
            appBarLayoutFindViewById.setOutlineProvider(null);
        }
        SnowballHeader snowballHeaderFindViewById = findViewById(R.id.toolbar);
        if (snowballHeaderFindViewById != null && (headerViewTitle = snowballHeaderFindViewById.getHeaderViewTitle()) != null && (sequenceA = x0.a(headerViewTitle)) != null) {
            for (View view : sequenceA) {
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setTextColor(-1);
                }
            }
        }
        if (snowballHeaderFindViewById != null && (toolbar2 = snowballHeaderFindViewById.getToolbar()) != null) {
            toolbar2.setElevation(0.0f);
        }
        if (snowballHeaderFindViewById != null) {
            snowballHeaderFindViewById.setElevation(0.0f);
        }
        Drawable drawable = androidx.core.content.a.getDrawable(this, R.drawable.orion_starry_background);
        if (drawable != null && snowballHeaderFindViewById != null && (toolbar = snowballHeaderFindViewById.getToolbar()) != null) {
            toolbar.setBackground(new CenterCropDrawable(drawable));
        }
        if (snowballHeaderFindViewById != null && (dividerView = snowballHeaderFindViewById.getDividerView()) != null) {
            dividerView.setVisibility(8);
        }
        View childAt = snowballHeaderFindViewById != null ? snowballHeaderFindViewById.getChildAt(0) : null;
        LinearLayout linearLayout = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
        if (linearLayout != null && this.navBarImageView == null) {
            ImageView imageView2 = new ImageView(getBaseContext());
            this.navBarImageView = imageView2;
            imageView2.setId(R.id.orion_hub_activity_nav_bar_image_view_id);
            ImageView imageView3 = this.navBarImageView;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navBarImageView");
                imageView3 = null;
            }
            imageView3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            Drawable drawable2 = androidx.core.content.a.getDrawable(this, R.drawable.orion_starry_nav_background);
            if (drawable2 != null) {
                ImageView imageView4 = this.navBarImageView;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navBarImageView");
                    imageView4 = null;
                }
                imageView4.setImageDrawable(new CenterCropDrawable(drawable2));
            }
            ImageView imageView5 = this.navBarImageView;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navBarImageView");
            } else {
                imageView = imageView5;
            }
            linearLayout.addView(imageView, 0);
        }
    }

    private final Integer getIndexOfTabWithType(OrionHubTabType tabType) {
        Iterator it = getOrionHubFactory().getSources().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((OrionHubTabSource) it.next()).getType() == tabType) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() != -1) {
            return numValueOf;
        }
        return null;
    }

    private final int getInitialTabIndexToShow() {
        Integer indexOfTabWithType;
        OrionHubConfig orionHubConfig = this.orionHubConfig;
        if ((orionHubConfig != null ? orionHubConfig.getTab() : null) == null && getGenieOnboarding().isOnboardedToday() && (indexOfTabWithType = getIndexOfTabWithType(OrionHubTabType.DAY_VIEW)) != null) {
            return indexOfTabWithType.intValue();
        }
        Iterator it = getOrionHubFactory().getSources().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            String key = ((OrionHubTabSource) it.next()).getType().getKey();
            OrionHubConfig orionHubConfig2 = this.orionHubConfig;
            if (Intrinsics.areEqual(key, orionHubConfig2 != null ? orionHubConfig2.getTab() : null)) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionHubViewModel getOrionHubViewModel() {
        return (OrionHubViewModel) this.orionHubViewModel.getValue();
    }

    private final OrionScreenContentViewModel getScreenContentViewModel() {
        return (OrionScreenContentViewModel) this.screenContentViewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void injectDependencies() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionHubActivitySubComponent orionHubActivitySubComponentPlus = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionHubModule(this));
        orionHubActivitySubComponentPlus.inject(this);
        setHubActivitySubComponent(orionHubActivitySubComponentPlus);
        setExperienceTimeFragmentSubcomponentBuilder(getHubActivitySubComponent().getExperienceTimeFragmentSubComponentBuilder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreate$lambda$0(final OrionHubActivity orionHubActivity, final OrionScreenContentViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        OrionHubTabLayout orionHubTabLayout;
        ViewPager2 viewPager2;
        if (uiState instanceof OrionScreenContentViewModel.UiState.ScreenContentRetrieved) {
            orionHubActivity.switchToTabWithIndex(orionHubActivity.getInitialTabIndexToShow(), false);
            OrionHubTabLayout orionHubTabLayout2 = orionHubActivity.featureTabLayout;
            if (orionHubTabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureTabLayout");
                orionHubTabLayout = null;
            } else {
                orionHubTabLayout = orionHubTabLayout2;
            }
            ViewPager2 viewPager3 = orionHubActivity.featureViewPager;
            if (viewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureViewPager");
                viewPager2 = null;
            } else {
                viewPager2 = viewPager3;
            }
            new com.google.android.material.tabs.d(orionHubTabLayout, viewPager2, true, true, new com.google.android.material.tabs.d.b() { // from class: com.disney.wdpro.ma.orion.ui.hub.a
                public final void onConfigureTab(TabLayout.f fVar, int i) {
                    OrionHubActivity.onCreate$lambda$0$0(uiState, orionHubActivity, fVar, i);
                }
            }).a();
            OrionHubTabLayout orionHubTabLayout3 = orionHubActivity.featureTabLayout;
            if (orionHubTabLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureTabLayout");
                orionHubTabLayout3 = null;
            }
            IntIterator it = new IntRange(0, orionHubTabLayout3.getTabCount()).iterator();
            while (it.hasNext()) {
                int iNextInt = it.nextInt();
                OrionHubTabLayout orionHubTabLayout4 = orionHubActivity.featureTabLayout;
                if (orionHubTabLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("featureTabLayout");
                    orionHubTabLayout4 = null;
                }
                TabLayout.f tabAt = orionHubTabLayout4.getTabAt(iNextInt);
                if (tabAt != null) {
                    orionHubActivity.updateFontForSelectedState(tabAt);
                }
            }
            SnowballHeader snowballHeaderFindViewById = orionHubActivity.findViewById(R.id.toolbar);
            if (snowballHeaderFindViewById != null) {
                snowballHeaderFindViewById.setHeaderTitle(((OrionScreenContentViewModel.UiState.ScreenContentRetrieved) uiState).getScreenTitle().getText());
            }
        } else if (!(uiState instanceof OrionScreenContentViewModel.UiState.ErrorRetrievingScreenContent)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0$0(OrionScreenContentViewModel.UiState uiState, OrionHubActivity orionHubActivity, TabLayout.f fVar, int i) {
        Intrinsics.checkNotNullParameter(fVar, OrionDeepLinkConstants.TAB_KEY);
        if (i == 0) {
            OrionScreenContentViewModel.UiState.ScreenContentRetrieved screenContentRetrieved = (OrionScreenContentViewModel.UiState.ScreenContentRetrieved) uiState;
            fVar.u(screenContentRetrieved.getTipBoardTabTitle().getText());
            orionHubActivity.updateFontForSelectedState(fVar);
            fVar.n(screenContentRetrieved.getTipBoardTabTitle().getText());
        } else if (i == 1) {
            OrionScreenContentViewModel.UiState.ScreenContentRetrieved screenContentRetrieved2 = (OrionScreenContentViewModel.UiState.ScreenContentRetrieved) uiState;
            fVar.u(screenContentRetrieved2.getItineraryTabTitle().getText());
            orionHubActivity.updateFontForSelectedState(fVar);
            fVar.n(screenContentRetrieved2.getItineraryTabTitle().getText());
        }
        r0.n0(fVar.i, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.orion.ui.hub.OrionHubActivity$onCreate$2$1$1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.q0(Button.class.getName());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionHubViewModel orionHubViewModel_delegate$lambda$0(OrionHubActivity orionHubActivity) {
        return v1.f(orionHubActivity, orionHubActivity.getOrionHubViewModelFactory()).a(OrionHubViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionScreenContentViewModel screenContentViewModel_delegate$lambda$0(OrionHubActivity orionHubActivity) {
        return (OrionScreenContentViewModel) v1.f(orionHubActivity, orionHubActivity.getScreenContentViewModelFactory()).a(OrionScreenContentViewModel.class);
    }

    private final void setupAppBarLayout() {
        AppBarLayout appBarLayout = this.toolbarContainer;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            appBarLayout = null;
        }
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.h() { // from class: com.disney.wdpro.ma.orion.ui.hub.e
            public final void a(AppBarLayout appBarLayout2, int i) {
                OrionHubActivity.setupAppBarLayout$lambda$0(this.a, appBarLayout2, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAppBarLayout$lambda$0(OrionHubActivity orionHubActivity, AppBarLayout appBarLayout, int i) {
        float f = -i;
        MotionLayout motionLayout = null;
        Float fValueOf = appBarLayout != null ? Float.valueOf(appBarLayout.getTotalScrollRange()) : null;
        Intrinsics.checkNotNull(fValueOf);
        float fFloatValue = f / fValueOf.floatValue();
        MotionLayout motionLayout2 = orionHubActivity.orionHubMotionLayout;
        if (motionLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orionHubMotionLayout");
        } else {
            motionLayout = motionLayout2;
        }
        motionLayout.setProgress(fFloatValue);
        if (fFloatValue == 1.0f) {
            orionHubActivity.setToolbarState(orionHubActivity.getOrionHubViewModel(), OrionHubViewModel.OrionHubToolbarState.Collapsed.INSTANCE);
        } else if (fFloatValue == 0.0f) {
            orionHubActivity.setToolbarState(orionHubActivity.getOrionHubViewModel(), OrionHubViewModel.OrionHubToolbarState.Expanded.INSTANCE);
        } else {
            orionHubActivity.setToolbarState(orionHubActivity.getOrionHubViewModel(), OrionHubViewModel.OrionHubToolbarState.Changing.INSTANCE);
        }
        orionHubActivity.setAppBarPositionOffset(orionHubActivity.getOrionHubViewModel(), appBarLayout.getTotalScrollRange() + appBarLayout.getTop());
    }

    private final void switchToTabWithIndex(int tabIndex, boolean animate) {
        ViewPager2 viewPager2 = this.featureViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureViewPager");
            viewPager2 = null;
        }
        viewPager2.m(tabIndex, animate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void updateFont(TabLayout.f fVar, int i) {
        ArrayList<View> arrayList = new ArrayList<>();
        fVar.i.findViewsWithText(arrayList, fVar.j(), 1);
        Iterator it = CollectionsKt.filterIsInstance(arrayList, TextView.class).iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setTypeface(h.h(getApplicationContext(), i));
        }
    }

    private final void updateFontForSelectedState(TabLayout.f fVar) {
        updateFont(fVar, fVar.k() ? R.font.twdc_font_heavy : R.font.twdc_font_light);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(@NotNull Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        Configuration configuration = new Configuration(newBase.getResources().getConfiguration());
        configuration.fontScale = 1.0f;
        applyOverrideConfiguration(configuration);
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(newBase);
    }

    @Override // com.disney.wdpro.ma.orion.ui.hub.CheckCanDoPullToRefreshExtraConditionProvider
    public boolean canDoPullToRefresh() {
        return Intrinsics.areEqual(getOrionHubViewModel().getToolbarStateLiveData().getValue(), OrionHubViewModel.OrionHubToolbarState.Expanded.INSTANCE);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    @Nullable
    public LocalDate getDisplayDate() {
        OrionHubConfig orionHubConfig = this.orionHubConfig;
        if (orionHubConfig != null) {
            return orionHubConfig.getDisplayDate();
        }
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubcomponentBuilderProvider
    @NotNull
    public OrionExperienceTimeFragmentSubComponent.Builder getExperienceTimeFragmentSubcomponentBuilder() {
        OrionExperienceTimeFragmentSubComponent.Builder builder = this.experienceTimeFragmentSubcomponentBuilder;
        if (builder != null) {
            return builder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("experienceTimeFragmentSubcomponentBuilder");
        return null;
    }

    @NotNull
    public final OrionFacilityConsumableDataSource getFacilityConsumableDataSource() {
        OrionFacilityConsumableDataSource orionFacilityConsumableDataSource = this.facilityConsumableDataSource;
        if (orionFacilityConsumableDataSource != null) {
            return orionFacilityConsumableDataSource;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityConsumableDataSource");
        return null;
    }

    @NotNull
    public final OrionGenieOnboarding getGenieOnboarding() {
        OrionGenieOnboarding orionGenieOnboarding = this.genieOnboarding;
        if (orionGenieOnboarding != null) {
            return orionGenieOnboarding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genieOnboarding");
        return null;
    }

    @NotNull
    public final OrionGlobalCtaAnalyticsHelper getGlobalCtaAnalyticsHelper() {
        OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper = this.globalCtaAnalyticsHelper;
        if (orionGlobalCtaAnalyticsHelper != null) {
            return orionGlobalCtaAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalCtaAnalyticsHelper");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.di.OrionHubActivitySubComponentProvider
    @NotNull
    public OrionHubActivitySubComponent getHubActivitySubComponent() {
        OrionHubActivitySubComponent orionHubActivitySubComponent = this.hubActivitySubComponent;
        if (orionHubActivitySubComponent != null) {
            return orionHubActivitySubComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hubActivitySubComponent");
        return null;
    }

    @NotNull
    public final OrionHubAnalyticsHelper getHubAnalyticsHelper() {
        OrionHubAnalyticsHelper orionHubAnalyticsHelper = this.hubAnalyticsHelper;
        if (orionHubAnalyticsHelper != null) {
            return orionHubAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hubAnalyticsHelper");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getLayoutResourceId() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            return R.layout.activity_orion_stack;
        }
        if (i == 2) {
            return R.layout.activity_orion_foundation;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @NotNull
    public final OrionHubFactory getOrionHubFactory() {
        OrionHubFactory orionHubFactory = this.orionHubFactory;
        if (orionHubFactory != null) {
            return orionHubFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orionHubFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionHubViewModel> getOrionHubViewModelFactory() {
        MAViewModelFactory<OrionHubViewModel> mAViewModelFactory = this.orionHubViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orionHubViewModelFactory");
        return null;
    }

    @NotNull
    public final OrionParkPreselectionChannel getParkPreselectionChannel() {
        OrionParkPreselectionChannel orionParkPreselectionChannel = this.parkPreselectionChannel;
        if (orionParkPreselectionChannel != null) {
            return orionParkPreselectionChannel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkPreselectionChannel");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionScreenContentViewModel> getScreenContentViewModelFactory() {
        MAViewModelFactory<OrionScreenContentViewModel> mAViewModelFactory = this.screenContentViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenContentViewModelFactory");
        return null;
    }

    @NotNull
    public OrionHubViewModel.OrionHubToolbarState getToolbarState() {
        OrionHubViewModel.OrionHubToolbarState orionHubToolbarState = (OrionHubViewModel.OrionHubToolbarState) getOrionHubViewModel().getToolbarStateLiveData().getValue();
        return orionHubToolbarState == null ? OrionHubViewModel.OrionHubToolbarState.Expanded.INSTANCE : orionHubToolbarState;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void navigateOneStepBack() {
        super.navigateOneStepBack();
    }

    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        Objects.toString(data);
        OrionHubAdapter orionHubAdapter = this.orionHubAdapter;
        if (orionHubAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orionHubAdapter");
            orionHubAdapter = null;
        }
        ActivityOrionHubBinding activityOrionHubBinding = this.binding;
        if (activityOrionHubBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOrionHubBinding = null;
        }
        Class<?> clazzAtPosition = orionHubAdapter.getClazzAtPosition(activityOrionHubBinding.featureViewPager.getCurrentItem());
        if (clazzAtPosition != null) {
            List listE0 = getSupportFragmentManager().E0();
            Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
            for (Object obj : CollectionsKt.filterIsInstance(listE0, clazzAtPosition)) {
                Fragment fragment = obj instanceof Fragment ? (Fragment) obj : null;
                if (fragment != null) {
                    fragment.onActivityResult(requestCode, resultCode, data);
                }
            }
        }
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
        getGlobalCtaAnalyticsHelper().trackBackAction("TipBoard", "Genie_TipBoard");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        OrionHubConfig orionHubConfig;
        Parcelable parcelable;
        injectDependencies();
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        getFacilityConsumableDataSource().consume();
        Intent intent = getIntent();
        OrionHubTabLayout orionHubTabLayout = null;
        if (intent != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) intent.getParcelableExtra(ARG_HUB_CONFIG, OrionHubConfig.class);
            } else {
                Parcelable parcelableExtra = intent.getParcelableExtra(ARG_HUB_CONFIG);
                if (!(parcelableExtra instanceof OrionHubConfig)) {
                    parcelableExtra = null;
                }
                parcelable = (OrionHubConfig) parcelableExtra;
            }
            orionHubConfig = (OrionHubConfig) parcelable;
        } else {
            orionHubConfig = null;
        }
        this.orionHubConfig = orionHubConfig;
        ActivityOrionHubBinding activityOrionHubBindingInflate = ActivityOrionHubBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityOrionHubBindingInflate, "inflate(...)");
        this.binding = activityOrionHubBindingInflate;
        if (activityOrionHubBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOrionHubBindingInflate = null;
        }
        MotionLayout root = activityOrionHubBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        if (getType() == com.disney.wdpro.aligator.d.STACK) {
            setContentView(root);
        }
        findViewById(R.id.stackRoot).setSystemUiVisibility(1280);
        AppBarLayout appBarLayoutFindViewById = findViewById(R.id.toolbar_container);
        Intrinsics.checkNotNullExpressionValue(appBarLayoutFindViewById, "findViewById(...)");
        this.toolbarContainer = appBarLayoutFindViewById;
        Object objFindViewById = findViewById(R.id.featureTabLayout);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.featureTabLayout = (OrionHubTabLayout) objFindViewById;
        ViewPager2 viewPager2FindViewById = findViewById(R.id.featureViewPager);
        Intrinsics.checkNotNullExpressionValue(viewPager2FindViewById, "findViewById(...)");
        this.featureViewPager = viewPager2FindViewById;
        MotionLayout motionLayoutFindViewById = findViewById(R.id.orionHubMotionLayout);
        Intrinsics.checkNotNullExpressionValue(motionLayoutFindViewById, "findViewById(...)");
        this.orionHubMotionLayout = motionLayoutFindViewById;
        ViewPager2 viewPager2 = this.featureViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureViewPager");
            viewPager2 = null;
        }
        viewPager2.setUserInputEnabled(false);
        this.orionHubAdapter = new OrionHubAdapter(this, getOrionHubFactory());
        View view = this.featureViewPager;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureViewPager");
            view = null;
        }
        view.setSaveFromParentEnabled(false);
        ViewPager2 viewPager3 = this.featureViewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureViewPager");
            viewPager3 = null;
        }
        RecyclerView.h hVar = this.orionHubAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orionHubAdapter");
            hVar = null;
        }
        viewPager3.setAdapter(hVar);
        OrionHubTabLayout orionHubTabLayout2 = this.featureTabLayout;
        if (orionHubTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureTabLayout");
        } else {
            orionHubTabLayout = orionHubTabLayout2;
        }
        orionHubTabLayout.addOnTabSelectedListener(new TabLayout.d() { // from class: com.disney.wdpro.ma.orion.ui.hub.OrionHubActivity.onCreate.1

            /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.hub.OrionHubActivity$onCreate$1$WhenMappings */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[TabLoadState.values().length];
                    try {
                        iArr[TabLoadState.FIRST_LOAD.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[TabLoadState.TAB_CLICK.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public void onTabReselected(TabLayout.f tab) {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public void onTabSelected(TabLayout.f tab) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(tab, OrionDeepLinkConstants.TAB_KEY);
                OrionHubTabType type = ((OrionHubTabSource) OrionHubActivity.this.getOrionHubFactory().getSources().get(tab.g())).getType();
                OrionHubActivity.this.updateFont(tab, R.font.twdc_font_heavy);
                OrionHubActivity orionHubActivity = OrionHubActivity.this;
                orionHubActivity.setTabSelectedState(orionHubActivity.getOrionHubViewModel(), type);
                int i = WhenMappings.$EnumSwitchMapping$0[OrionHubActivity.this.tabLoadState.ordinal()];
                if (i == 1) {
                    OrionHubActivity.this.tabLoadState = TabLoadState.TAB_CLICK;
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    OrionHubActivity.this.getHubAnalyticsHelper().trackTabClickAction(type);
                }
            }

            public void onTabUnselected(TabLayout.f tab) {
                Intrinsics.checkNotNullParameter(tab, OrionDeepLinkConstants.TAB_KEY);
                OrionHubActivity.this.updateFont(tab, R.font.twdc_font_light);
            }
        });
        setupAppBarLayout();
        configureSnowballHeaderForStarryNight();
        getScreenContentViewModel().getState().observe(this, new OrionHubActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.hub.d
            public final Object invoke(Object obj) {
                return OrionHubActivity.onCreate$lambda$0(this.a, (OrionScreenContentViewModel.UiState) obj);
            }
        }));
        getScreenContentViewModel().getScreenContent();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    public /* bridge */ void setAppBarPositionOffset(@NotNull OrionHubViewModel orionHubViewModel, int i) {
        super.setAppBarPositionOffset(orionHubViewModel, i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubcomponentBuilderProvider
    public void setExperienceTimeFragmentSubcomponentBuilder(@NotNull OrionExperienceTimeFragmentSubComponent.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.experienceTimeFragmentSubcomponentBuilder = builder;
    }

    public final void setFacilityConsumableDataSource(@NotNull OrionFacilityConsumableDataSource orionFacilityConsumableDataSource) {
        Intrinsics.checkNotNullParameter(orionFacilityConsumableDataSource, "<set-?>");
        this.facilityConsumableDataSource = orionFacilityConsumableDataSource;
    }

    public final void setGenieOnboarding(@NotNull OrionGenieOnboarding orionGenieOnboarding) {
        Intrinsics.checkNotNullParameter(orionGenieOnboarding, "<set-?>");
        this.genieOnboarding = orionGenieOnboarding;
    }

    public final void setGlobalCtaAnalyticsHelper(@NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "<set-?>");
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    @Override // com.disney.wdpro.ma.orion.ui.di.OrionHubActivitySubComponentProvider
    public void setHubActivitySubComponent(@NotNull OrionHubActivitySubComponent orionHubActivitySubComponent) {
        Intrinsics.checkNotNullParameter(orionHubActivitySubComponent, "<set-?>");
        this.hubActivitySubComponent = orionHubActivitySubComponent;
    }

    public final void setHubAnalyticsHelper(@NotNull OrionHubAnalyticsHelper orionHubAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionHubAnalyticsHelper, "<set-?>");
        this.hubAnalyticsHelper = orionHubAnalyticsHelper;
    }

    public final void setOrionHubFactory(@NotNull OrionHubFactory orionHubFactory) {
        Intrinsics.checkNotNullParameter(orionHubFactory, "<set-?>");
        this.orionHubFactory = orionHubFactory;
    }

    public final void setOrionHubViewModelFactory(@NotNull MAViewModelFactory<OrionHubViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.orionHubViewModelFactory = mAViewModelFactory;
    }

    public final void setParkPreselectionChannel(@NotNull OrionParkPreselectionChannel orionParkPreselectionChannel) {
        Intrinsics.checkNotNullParameter(orionParkPreselectionChannel, "<set-?>");
        this.parkPreselectionChannel = orionParkPreselectionChannel;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultCodeAndFinishContainingActivity(int i) {
        super.setResultCodeAndFinishContainingActivity(i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultOkAndFinishContainingActivity() {
        super.setResultOkAndFinishContainingActivity();
    }

    public final void setScreenContentViewModelFactory(@NotNull MAViewModelFactory<OrionScreenContentViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.screenContentViewModelFactory = mAViewModelFactory;
    }

    public void setTabSelected(@NotNull OrionHubTabType tabType, boolean isAnimated) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Integer indexOfTabWithType = getIndexOfTabWithType(tabType);
        if (indexOfTabWithType != null) {
            int iIntValue = indexOfTabWithType.intValue();
            ViewPager2 viewPager2 = this.featureViewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureViewPager");
                viewPager2 = null;
            }
            viewPager2.m(iIntValue, isAnimated);
        }
    }

    public /* bridge */ void setTabSelectedState(@NotNull OrionHubViewModel orionHubViewModel, @NotNull OrionHubTabType orionHubTabType) {
        super.setTabSelectedState(orionHubViewModel, orionHubTabType);
    }

    public void setToolbarExpanded(boolean expanded) {
        AppBarLayout appBarLayout = this.toolbarContainer;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            appBarLayout = null;
        }
        appBarLayout.setExpanded(expanded);
    }

    public /* bridge */ void setToolbarState(@NotNull OrionHubViewModel orionHubViewModel, @NotNull OrionHubViewModel.OrionHubToolbarState orionHubToolbarState) {
        super.setToolbarState(orionHubViewModel, orionHubToolbarState);
    }

    @NotNull
    public ShouldEnableLLTogglePreset shouldEnableLLToggle() {
        ShouldEnableLLTogglePreset shouldEnableLLToggle;
        OrionHubConfig orionHubConfig = this.orionHubConfig;
        return (orionHubConfig == null || (shouldEnableLLToggle = orionHubConfig.getShouldEnableLLToggle()) == null) ? ShouldEnableLLTogglePreset.NotSet : shouldEnableLLToggle;
    }

    public boolean shouldRefreshPlans() {
        OrionHubConfig orionHubConfig = this.orionHubConfig;
        if (orionHubConfig != null) {
            return orionHubConfig.getRefreshPlans();
        }
        return false;
    }

    public void switchTab(@NotNull OrionHubTabType tabType, @Nullable String parkId) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Integer indexOfTabWithType = getIndexOfTabWithType(tabType);
        if (indexOfTabWithType != null) {
            int iIntValue = indexOfTabWithType.intValue();
            ViewPager2 viewPager2 = this.featureViewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureViewPager");
                viewPager2 = null;
            }
            viewPager2.m(iIntValue, true);
            if (parkId != null) {
                i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new OrionHubActivity$switchTab$1$1$1(this, parkId, null), 3, (Object) null);
            }
        }
    }
}
