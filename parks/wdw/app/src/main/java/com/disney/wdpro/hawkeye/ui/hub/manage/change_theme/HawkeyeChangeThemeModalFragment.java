package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.fragment.app.s0;
import androidx.lifecycle.s;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.analytics.HawkeyeChangeThemeAnalyticsHelper;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeColorThemesListView;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 j2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003klmB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0005J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0005R\"\u0010(\u001a\u00020'8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R(\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001b\u0010^\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001b\u0010i\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010[\u001a\u0004\bg\u0010h¨\u0006n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$a;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MABottomSheetDismissListener;", "<init>", "()V", "Landroidx/appcompat/app/d;", "activity", "", "initDependencyInjection", "(Landroidx/appcompat/app/d;)V", "initializeViewModel", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;", "state", "v0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i$a;)V", "initializeRecyclerView", "", "string", "announceForAccessibility", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$b;", "newData", "H", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$b;)V", "v", "onBottomSheetDismissed", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "getBannerFactory$hawkeye_ui_release", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "u0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "o0", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$hawkeye_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/e;", "themeSelectionHandler", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/e;", "r0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/e;", "setThemeSelectionHandler$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/e;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "p0", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$d;", "themesDisplayConfiguration", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$d;", "s0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$d;", "setThemesDisplayConfiguration$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$d;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "q0", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration$hawkeye_ui_release", "(Lcom/disney/wdpro/commons/n;)V", "viewModel$delegate", "Lkotlin/Lazy;", "t0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/i;", "viewModel", "", "allowThemeSelection", "Z", "Ljv/c;", "binding", "Ljv/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/d;", "adapter$delegate", "m0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/d;", "adapter", "Companion", "ChangeThemeModalFragmentParams", "DLRChangeThemeModalFragmentParams", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeChangeThemeModalFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeChangeThemeModalFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,250:1\n106#2,15:251\n*S KotlinDebug\n*F\n+ 1 HawkeyeChangeThemeModalFragment.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment\n*L\n77#1:251,15\n*E\n"})
public final class HawkeyeChangeThemeModalFragment extends Fragment implements HawkeyeColorThemesListView.a, MABottomSheetActivity.MABottomSheetDismissListener, TraceFieldInterface {

    @NotNull
    private static final String CHANGE_THEME_DLR_PARAMS = "CHANGE_THEME_DLR_PARAMS";

    @NotNull
    private static final String HAWKEYE_CHANGE_THEME_MODAL_PARAMS = "HAWKEYE_CHANGE_THEME_MODAL_PARAMS";
    public Trace _nr_trace;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter;
    private boolean allowThemeSelection;

    @Inject
    public MABannerFactory bannerFactory;

    @Nullable
    private jv.c binding;

    @Inject
    public o crashHelper;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @Inject
    public n parkAppConfiguration;

    @Inject
    public com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.e themeSelectionHandler;

    @Inject
    public HawkeyeColorThemesListView.ThemesGridViewDisplayConfiguration themesDisplayConfiguration;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Inject
    public MAViewModelFactory<i> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b#\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$ChangeThemeModalFragmentParams;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "", uy.c.PUBLIC_ID, "selectedThemeId", "vid", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "analyticsData", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "b", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Ljava/lang/String;", "c", "d", "e", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ChangeThemeModalFragmentParams implements Parcelable {

        @NotNull
        private final HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData;

        @NotNull
        private final HawkeyeHubGuest guest;

        @NotNull
        private final String publicId;

        @NotNull
        private final String selectedThemeId;

        @NotNull
        private final String vid;

        @NotNull
        public static final Parcelable.Creator<ChangeThemeModalFragmentParams> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<ChangeThemeModalFragmentParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ChangeThemeModalFragmentParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ChangeThemeModalFragmentParams(parcel.readParcelable(ChangeThemeModalFragmentParams.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), HawkeyeChangeThemeAnalyticsHelper.AnalyticsData.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ChangeThemeModalFragmentParams[] newArray(int i) {
                return new ChangeThemeModalFragmentParams[i];
            }
        }

        public ChangeThemeModalFragmentParams(@NotNull HawkeyeHubGuest hawkeyeHubGuest, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData) {
            Intrinsics.checkNotNullParameter(hawkeyeHubGuest, ParkReservationModuleDTO.GUEST_KEY);
            Intrinsics.checkNotNullParameter(str, uy.c.PUBLIC_ID);
            Intrinsics.checkNotNullParameter(str2, "selectedThemeId");
            Intrinsics.checkNotNullParameter(str3, "vid");
            Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
            this.guest = hawkeyeHubGuest;
            this.publicId = str;
            this.selectedThemeId = str2;
            this.vid = str3;
            this.analyticsData = analyticsData;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeChangeThemeAnalyticsHelper.AnalyticsData getAnalyticsData() {
            return this.analyticsData;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeHubGuest getGuest() {
            return this.guest;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPublicId() {
            return this.publicId;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSelectedThemeId() {
            return this.selectedThemeId;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getVid() {
            return this.vid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChangeThemeModalFragmentParams)) {
                return false;
            }
            ChangeThemeModalFragmentParams changeThemeModalFragmentParams = (ChangeThemeModalFragmentParams) other;
            return Intrinsics.areEqual(this.guest, changeThemeModalFragmentParams.guest) && Intrinsics.areEqual(this.publicId, changeThemeModalFragmentParams.publicId) && Intrinsics.areEqual(this.selectedThemeId, changeThemeModalFragmentParams.selectedThemeId) && Intrinsics.areEqual(this.vid, changeThemeModalFragmentParams.vid) && Intrinsics.areEqual(this.analyticsData, changeThemeModalFragmentParams.analyticsData);
        }

        public int hashCode() {
            return (((((((this.guest.hashCode() * 31) + this.publicId.hashCode()) * 31) + this.selectedThemeId.hashCode()) * 31) + this.vid.hashCode()) * 31) + this.analyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeThemeModalFragmentParams(guest=" + this.guest + ", publicId=" + this.publicId + ", selectedThemeId=" + this.selectedThemeId + ", vid=" + this.vid + ", analyticsData=" + this.analyticsData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.guest, flags);
            dest.writeString(this.publicId);
            dest.writeString(this.selectedThemeId);
            dest.writeString(this.vid);
            this.analyticsData.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$DLRChangeThemeModalFragmentParams;", "Landroid/os/Parcelable;", "", "vid", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "magicBandPlus", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "analyticsData", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "b", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/analytics/HawkeyeChangeThemeAnalyticsHelper$AnalyticsData;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DLRChangeThemeModalFragmentParams implements Parcelable {

        @NotNull
        private final HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData;

        @NotNull
        private final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo magicBandPlus;

        @NotNull
        private final String vid;

        @NotNull
        public static final Parcelable.Creator<DLRChangeThemeModalFragmentParams> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<DLRChangeThemeModalFragmentParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DLRChangeThemeModalFragmentParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new DLRChangeThemeModalFragmentParams(parcel.readString(), parcel.readParcelable(DLRChangeThemeModalFragmentParams.class.getClassLoader()), HawkeyeChangeThemeAnalyticsHelper.AnalyticsData.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DLRChangeThemeModalFragmentParams[] newArray(int i) {
                return new DLRChangeThemeModalFragmentParams[i];
            }
        }

        public DLRChangeThemeModalFragmentParams(@NotNull String str, @NotNull HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo, @NotNull HawkeyeChangeThemeAnalyticsHelper.AnalyticsData analyticsData) {
            Intrinsics.checkNotNullParameter(str, "vid");
            Intrinsics.checkNotNullParameter(hawkeyeMBPDetailsInfo, "magicBandPlus");
            Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
            this.vid = str;
            this.magicBandPlus = hawkeyeMBPDetailsInfo;
            this.analyticsData = analyticsData;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeChangeThemeAnalyticsHelper.AnalyticsData getAnalyticsData() {
            return this.analyticsData;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo getMagicBandPlus() {
            return this.magicBandPlus;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getVid() {
            return this.vid;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DLRChangeThemeModalFragmentParams)) {
                return false;
            }
            DLRChangeThemeModalFragmentParams dLRChangeThemeModalFragmentParams = (DLRChangeThemeModalFragmentParams) other;
            return Intrinsics.areEqual(this.vid, dLRChangeThemeModalFragmentParams.vid) && Intrinsics.areEqual(this.magicBandPlus, dLRChangeThemeModalFragmentParams.magicBandPlus) && Intrinsics.areEqual(this.analyticsData, dLRChangeThemeModalFragmentParams.analyticsData);
        }

        public int hashCode() {
            return (((this.vid.hashCode() * 31) + this.magicBandPlus.hashCode()) * 31) + this.analyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "DLRChangeThemeModalFragmentParams(vid=" + this.vid + ", magicBandPlus=" + this.magicBandPlus + ", analyticsData=" + this.analyticsData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.vid);
            dest.writeParcelable(this.magicBandPlus, flags);
            this.analyticsData.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalFragment$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$ChangeThemeModalFragmentParams;", "params", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment;", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$ChangeThemeModalFragmentParams;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$DLRChangeThemeModalFragmentParams;", "b", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$DLRChangeThemeModalFragmentParams;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment;", "", HawkeyeChangeThemeModalFragment.HAWKEYE_CHANGE_THEME_MODAL_PARAMS, "Ljava/lang/String;", HawkeyeChangeThemeModalFragment.CHANGE_THEME_DLR_PARAMS, "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final HawkeyeChangeThemeModalFragment a(@NotNull ChangeThemeModalFragmentParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment = new HawkeyeChangeThemeModalFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(HawkeyeChangeThemeModalFragment.HAWKEYE_CHANGE_THEME_MODAL_PARAMS, params);
            hawkeyeChangeThemeModalFragment.setArguments(bundle);
            return hawkeyeChangeThemeModalFragment;
        }

        @NotNull
        public final HawkeyeChangeThemeModalFragment b(@NotNull DLRChangeThemeModalFragmentParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment = new HawkeyeChangeThemeModalFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(HawkeyeChangeThemeModalFragment.CHANGE_THEME_DLR_PARAMS, params);
            hawkeyeChangeThemeModalFragment.setArguments(bundle);
            return hawkeyeChangeThemeModalFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$5\n*L\n1#1,222:1\n*E\n"})
    public static final class b extends Lambda implements Function0<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m406invoke() {
            return this.$this_viewModels;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/x1;", "invoke", "()Landroidx/lifecycle/x1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class c extends Lambda implements Function0<x1> {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x1 m407invoke() {
            return (x1) this.$ownerProducer.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/w1;", "invoke", "()Landroidx/lifecycle/w1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class d extends Lambda implements Function0<w1> {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final w1 m408invoke() {
            return s0.a(this.$owner$delegate).getViewModelStore();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Lz5/a;", "invoke", "()Lz5/a;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<z5.a> {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        @NotNull
        public final z5.a invoke() {
            z5.a aVar;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (aVar = (z5.a) function0.invoke()) != null) {
                return aVar;
            }
            s sVarA = s0.a(this.$owner$delegate);
            s sVar = sVarA instanceof s ? sVarA : null;
            return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
        }
    }

    public HawkeyeChangeThemeModalFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.f
            public final Object invoke() {
                return HawkeyeChangeThemeModalFragment.x0(this.a);
            }
        };
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new c(new b(this)));
        this.viewModel = s0.b(this, Reflection.getOrCreateKotlinClass(i.class), new d(lazy), new e(null, lazy), function0);
        this.allowThemeSelection = true;
        this.adapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.g
            public final Object invoke() {
                return HawkeyeChangeThemeModalFragment.l0(this.a);
            }
        });
    }

    private final void announceForAccessibility(String string) {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("accessibility") : null;
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null) {
            AccessibilityManagerExtensionsKt.announceMessage$default(accessibilityManager, string, 0, 2, (Object) null);
        }
    }

    private final void initDependencyInjection(androidx.appcompat.app.d activity) {
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.di.HawkeyeChangeThemeModalActivitySubcomponentProvider");
        ((cw.b) activity).j().getBuilder().a(new cw.o(activity, getViewLifecycleOwner().getLifecycle())).build().a(this);
    }

    private final void initializeRecyclerView() {
        jv.c cVar = this.binding;
        if (cVar != null) {
            cVar.recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            cVar.recyclerView.setAdapter(m0());
        }
    }

    private final void initializeViewModel() {
        ChangeThemeModalFragmentParams changeThemeModalFragmentParams;
        DLRChangeThemeModalFragmentParams dLRChangeThemeModalFragmentParams;
        t0().getScreenState().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.e
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                HawkeyeChangeThemeModalFragment.w0(this.a, (i.a) obj);
            }
        });
        if (com.disney.wdpro.hawkeye.ui.common.g.a(q0())) {
            Bundle arguments = getArguments();
            if (arguments == null || (dLRChangeThemeModalFragmentParams = (DLRChangeThemeModalFragmentParams) arguments.getParcelable(CHANGE_THEME_DLR_PARAMS)) == null) {
                return;
            }
            t0().Y(dLRChangeThemeModalFragmentParams.getVid(), dLRChangeThemeModalFragmentParams.getMagicBandPlus(), dLRChangeThemeModalFragmentParams.getAnalyticsData());
            return;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (changeThemeModalFragmentParams = (ChangeThemeModalFragmentParams) arguments2.getParcelable(HAWKEYE_CHANGE_THEME_MODAL_PARAMS)) == null) {
            return;
        }
        t0().X(changeThemeModalFragmentParams.getGuest(), changeThemeModalFragmentParams.getPublicId(), changeThemeModalFragmentParams.getVid(), changeThemeModalFragmentParams.getSelectedThemeId(), changeThemeModalFragmentParams.getAnalyticsData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.d l0(HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment) {
        return new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.d(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(521001, new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.adapter.a(hawkeyeChangeThemeModalFragment, hawkeyeChangeThemeModalFragment.o0(), hawkeyeChangeThemeModalFragment.p0(), hawkeyeChangeThemeModalFragment.s0())), TuplesKt.to(321003, new com.disney.wdpro.hawkeye.ui.common.adapter.a()), TuplesKt.to(Integer.valueOf(MAHyperionButtonDelegateAdapter.Companion.getVIEW_TYPE()), new MAHyperionButtonDelegateAdapter())}));
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.d m0() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.d) this.adapter.getValue();
    }

    private final i t0() {
        return (i) this.viewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void v0(i.a state) throws NoWhenBranchMatchedException {
        this.allowThemeSelection = true;
        if (state instanceof i.a.DisplayThemesForSelection) {
            m0().submitList(((i.a.DisplayThemesForSelection) state).a());
            return;
        }
        if (state instanceof i.a.UpdatingBand) {
            this.allowThemeSelection = false;
            i.a.UpdatingBand fVar = (i.a.UpdatingBand) state;
            announceForAccessibility(fVar.getAccessibilityAnnouncement());
            m0().submitList(fVar.b());
            return;
        }
        if (state instanceof i.a.BandUpdated) {
            this.allowThemeSelection = false;
            i.a.BandUpdated bVar = (i.a.BandUpdated) state;
            announceForAccessibility(bVar.getAccessibilityAnnouncement());
            m0().submitList(bVar.b());
            t0().b0();
            return;
        }
        if (state instanceof i.a.NewThemeSelected) {
            m0().submitList(((i.a.NewThemeSelected) state).a());
            return;
        }
        if (state instanceof i.a.C0039a) {
            r activity = getActivity();
            if (activity != null) {
                activity.setResult(HawkeyeChangeThemeModalActivity.CHANGE_THEME_RESULT_FAILED);
                activity.finish();
                return;
            }
            return;
        }
        if (!(state instanceof i.a.ThemeChangedSuccessfully)) {
            throw new NoWhenBranchMatchedException();
        }
        r activity2 = getActivity();
        if (activity2 != null) {
            Intent intent = new Intent();
            intent.putExtra(HawkeyeChangeThemeModalActivity.NEW_ASSET_DATA_ARG, (Parcelable) ((i.a.ThemeChangedSuccessfully) state).getUpdateAssetData());
            activity2.setResult(-1, intent);
            activity2.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void w0(HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment, i.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(aVar);
        hawkeyeChangeThemeModalFragment.v0(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c x0(HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment) {
        return hawkeyeChangeThemeModalFragment.u0();
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeColorThemesListView.a
    public void H(@NotNull HawkeyeColorThemesListView.HawkeyeThemeSelectedData newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        r0().a(newData);
    }

    @NotNull
    public final o o0() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        r rVarRequireActivity = requireActivity();
        androidx.appcompat.app.d dVar = rVarRequireActivity instanceof androidx.appcompat.app.d ? (androidx.appcompat.app.d) rVarRequireActivity : null;
        if (dVar != null) {
            initDependencyInjection(dVar);
            initializeViewModel();
            initializeRecyclerView();
        }
    }

    public void onBottomSheetDismissed() {
        t0().r();
        requireActivity().setResult(0);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeChangeThemeModalFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeChangeThemeModalFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        jv.c cVarC = jv.c.c(inflater, container, false);
        this.binding = cVarC;
        ConstraintLayout constraintLayoutB = cVarC != null ? cVarC.b() : null;
        TraceMachine.exitMethod();
        return constraintLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> p0() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    @NotNull
    public final n q0() {
        n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.e r0() {
        com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.e eVar = this.themeSelectionHandler;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeSelectionHandler");
        return null;
    }

    @NotNull
    public final HawkeyeColorThemesListView.ThemesGridViewDisplayConfiguration s0() {
        HawkeyeColorThemesListView.ThemesGridViewDisplayConfiguration themesGridViewDisplayConfiguration = this.themesDisplayConfiguration;
        if (themesGridViewDisplayConfiguration != null) {
            return themesGridViewDisplayConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themesDisplayConfiguration");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<i> u0() {
        MAViewModelFactory<i> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeColorThemesListView.a
    public void v(@NotNull HawkeyeColorThemesListView.HawkeyeThemeSelectedData newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (this.allowThemeSelection) {
            t0().c0(newData);
            r0().b(newData);
        }
    }
}
