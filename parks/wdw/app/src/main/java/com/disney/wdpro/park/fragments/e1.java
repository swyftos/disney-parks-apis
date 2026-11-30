package com.disney.wdpro.park.fragments;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.park.activities.HubCampaignActivity;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.x6;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.AnimatedImageCardItem;
import com.disney.wdpro.support.dashboard.CardAdapter;
import com.disney.wdpro.support.dashboard.HeroImageView;
import com.disney.wdpro.support.dashboard.TabColors;
import com.disney.wdpro.support.dashboard.TabView;
import com.disney.wdpro.support.flex.BackgroundColors;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.flex.ErrorScreen;
import com.disney.wdpro.support.views.loading.LoadingView;
import com.disney.wdpro.support.widget.tabs.HyperionTabLayout;
import com.google.android.material.tabs.TabLayout;
import com.squareup.picasso.Transformation;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002fgB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0013\u001a\u00020\u00072\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000f\"\u00020\f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\u0017\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J-\u0010*\u001a\u0004\u0018\u00010\f2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0006J-\u00106\u001a\u00020\u00072\u0006\u00102\u001a\u0002012\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000204\u0018\u000103H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u000204H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010>\u001a\u00020\u00072\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010\u0006R\u0016\u0010A\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010C\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010BR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR$\u0010J\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020<\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010L\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010d¨\u0006h"}, d2 = {"Lcom/disney/wdpro/park/fragments/e1;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/park/hubcampaign/a0;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Lcom/google/android/material/tabs/d$b;", "<init>", "()V", "", "L0", "G0", "Lcom/disney/wdpro/support/flex/ErrorScreen;", "errorScreen", "Landroid/view/View;", "E0", "(Lcom/disney/wdpro/support/flex/ErrorScreen;)Landroid/view/View;", "", "views", "Lkotlin/Function0;", "onDataDisplayed", "w0", "([Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "initViews", "C0", "Lcom/disney/wdpro/support/dashboard/TabColors;", "tabColors", "X0", "(Lcom/disney/wdpro/support/dashboard/TabColors;)V", "Lcom/disney/wdpro/support/flex/BackgroundColors;", "background", "K0", "(Lcom/disney/wdpro/support/flex/BackgroundColors;)V", "F0", "Landroidx/lifecycle/u1$c;", "factory", "B0", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/park/hubcampaign/a0;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "position", "onConfigureTab", "(Lcom/google/android/material/tabs/TabLayout$f;I)V", "onDestroyView", "campaignId", "Ljava/lang/String;", "tabID", "Lcom/disney/wdpro/park/hubcampaign/i;", "hubCampaignTabsAdapter", "Lcom/disney/wdpro/park/hubcampaign/i;", "contentViews", "[Landroid/view/View;", "Lkotlin/Pair;", "originalStatusBarColors", "Lkotlin/Pair;", "hubStatusBarColors", "Lcom/disney/wdpro/support/flex/BackgroundColors;", "Lcom/disney/wdpro/park/hubcampaign/f0;", "hubItemDecoration", "Lcom/disney/wdpro/park/hubcampaign/f0;", "Lcom/disney/wdpro/support/dashboard/CardAdapter;", "moduleAdapter", "Lcom/disney/wdpro/support/dashboard/CardAdapter;", "Lg40/l;", "binding", "Lg40/l;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "A0", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "setLiveConfigurations$park_lib_release", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Lcom/disney/wdpro/park/braze/c;", "brazeHelper", "Lcom/disney/wdpro/park/braze/c;", "z0", "()Lcom/disney/wdpro/park/braze/c;", "setBrazeHelper$park_lib_release", "(Lcom/disney/wdpro/park/braze/c;)V", "Companion", "a", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHubCampaignFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignFragment.kt\ncom/disney/wdpro/park/fragments/HubCampaignFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,374:1\n13805#2,2:375\n257#3,2:377\n299#3,2:379\n192#3,3:381\n*S KotlinDebug\n*F\n+ 1 HubCampaignFragment.kt\ncom/disney/wdpro/park/fragments/HubCampaignFragment\n*L\n285#1:375,2\n146#1:377,2\n154#1:379,2\n157#1:381,3\n*E\n"})
public final class e1 extends com.disney.wdpro.commons.viewmodels.b<com.disney.wdpro.park.hubcampaign.a0> implements ActionHandler, com.google.android.material.tabs.d.b {
    public static final long DRAW_DELAY = 300;

    @NotNull
    public static final String HUB_SCREEN_REPORTER_KEY = "dynamicHubKey";

    @NotNull
    public static final String STATUS_BAR_TEXT_STYLE_DARK = "dark";

    @NotNull
    public static final String STATUS_BAR_TEXT_STYLE_LIGHT = "light";

    @NotNull
    public static final String VIEWED_LUISA = "VIEWED_LUISA_";

    @Nullable
    private g40.l binding;

    @Inject
    public com.disney.wdpro.park.braze.c brazeHelper;
    private String campaignId;
    private View[] contentViews;
    private com.disney.wdpro.park.hubcampaign.i hubCampaignTabsAdapter;
    private com.disney.wdpro.park.hubcampaign.f0 hubItemDecoration;

    @Nullable
    private BackgroundColors hubStatusBarColors;

    @Inject
    public LiveConfigurations liveConfigurations;
    private CardAdapter moduleAdapter;

    @Nullable
    private Pair<Integer, Integer> originalStatusBarColors;

    @Nullable
    private String tabID;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.fragments.e1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/fragments/e1$a;", "", "<init>", "()V", "", "campaignId", HubCampaignActivity.TAB_ID, "Lcom/disney/wdpro/park/fragments/e1;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/park/fragments/e1;", "STATUS_BAR_TEXT_STYLE_LIGHT", "Ljava/lang/String;", "STATUS_BAR_TEXT_STYLE_DARK", "", "DRAW_DELAY", "J", "VIEWED_LUISA", "HUB_SCREEN_REPORTER_KEY", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e1 a(@NotNull String campaignId, @Nullable String tabId) {
            Intrinsics.checkNotNullParameter(campaignId, "campaignId");
            e1 e1Var = new e1();
            Bundle bundle = new Bundle();
            bundle.putString("campaignId", campaignId);
            bundle.putString(HubCampaignActivity.TAB_ID, tabId);
            e1Var.setArguments(bundle);
            return e1Var;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/park/fragments/e1$b;", "Lcom/google/android/material/tabs/TabLayout$d;", "<init>", "(Lcom/disney/wdpro/park/fragments/e1;)V", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "onTabSelected", "(Lcom/google/android/material/tabs/TabLayout$f;)V", "onTabUnselected", "onTabReselected", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class b implements TabLayout.d {
        public b() {
        }

        public void onTabReselected(@NotNull TabLayout.f tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            e1.v0(e1.this).b1(tab.h(), true);
        }

        public void onTabSelected(@NotNull TabLayout.f tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            e1.v0(e1.this).Y0(tab.h());
            e1.v0(e1.this).W0(tab.h());
        }

        public void onTabUnselected(@NotNull TabLayout.f tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            e1.v0(e1.this).b1(tab.h(), false);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadingView.b.values().length];
            try {
                iArr[LoadingView.b.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoadingView.b.LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoadingView.b.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$postDelayed$runnable$1\n+ 2 HubCampaignFragment.kt\ncom/disney/wdpro/park/fragments/HubCampaignFragment\n*L\n1#1,415:1\n157#2:416\n*E\n"})
    public static final class d implements Runnable {
        final /* synthetic */ RecyclerView $this_apply$inlined;

        public d(RecyclerView recyclerView) {
            this.$this_apply$inlined = recyclerView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.$this_apply$inlined.requestLayout();
        }
    }

    public e1() {
        setDynamicScreenKey(HUB_SCREEN_REPORTER_KEY);
    }

    private final void C0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        g40.l lVar = this.binding;
        if (lVar != null && (recyclerView3 = lVar.moduleListvw) != null) {
            recyclerView3.setHasFixedSize(true);
            recyclerView3.setItemAnimator(new androidx.recyclerview.widget.g());
            recyclerView3.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            Context context = recyclerView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.disney.wdpro.park.hubcampaign.f0 f0Var = new com.disney.wdpro.park.hubcampaign.f0(context);
            this.hubItemDecoration = f0Var;
            recyclerView3.addItemDecoration(f0Var);
        }
        g40.l lVar2 = this.binding;
        RecyclerView.n itemAnimator = (lVar2 == null || (recyclerView2 = lVar2.moduleListvw) == null) ? null : recyclerView2.getItemAnimator();
        androidx.recyclerview.widget.y yVar = itemAnimator instanceof androidx.recyclerview.widget.y ? (androidx.recyclerview.widget.y) itemAnimator : null;
        if (yVar != null) {
            yVar.setSupportsChangeAnimations(false);
        }
        CardAdapter cardAdapter = new CardAdapter(this, (Transformation) null, 2, (DefaultConstructorMarker) null);
        this.moduleAdapter = cardAdapter;
        g40.l lVar3 = this.binding;
        if (lVar3 == null || (recyclerView = lVar3.moduleListvw) == null) {
            return;
        }
        recyclerView.setAdapter(cardAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D0(e1 e1Var) {
        com.disney.wdpro.park.hubcampaign.a0 a0Var = (com.disney.wdpro.park.hubcampaign.a0) e1Var.getViewModel();
        String str = e1Var.campaignId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("campaignId");
            str = null;
        }
        a0Var.O0(str);
        return Unit.INSTANCE;
    }

    private final View E0(ErrorScreen errorScreen) {
        g40.l lVar = this.binding;
        if (lVar != null) {
            TextView textView = lVar.errorPageIcon;
            String hexCharacter = errorScreen.getIcon().getHexCharacter();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            String strQ = com.disney.wdpro.support.util.l.q(hexCharacter, contextRequireContext, -1);
            if (strQ == null) {
                strQ = "";
            }
            textView.setText(strQ);
            TextView textView2 = lVar.errorPageIcon;
            ColorUI iconColor = errorScreen.getIcon().getIconColor();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView2.setTextColor(iconColor.getColor(contextRequireContext2, s6.black));
            lVar.errorPageIcon.setAlpha(0.6f);
            lVar.errorPageTitle.setText(errorScreen.getTitle().getText());
            TextView textView3 = lVar.errorPageTitle;
            ColorUI colorUIB = com.disney.wdpro.support.util.l.b(errorScreen.getTitle().getTextColor());
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            textView3.setTextColor(colorUIB.getColor(contextRequireContext3, s6.black));
            lVar.errorPageSubtitle.setText(errorScreen.getSubtitle().getText());
            TextView textView4 = lVar.errorPageSubtitle;
            ColorUI colorUIB2 = com.disney.wdpro.support.util.l.b(errorScreen.getSubtitle().getTextColor());
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            textView4.setTextColor(colorUIB2.getColor(contextRequireContext4, s6.black));
            ConstraintLayout constraintLayout = lVar.errorPage;
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            ColorUI backgroundColor = errorScreen.getBackgroundColor();
            Context contextRequireContext5 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
            constraintLayout.setBackground(new GradientDrawable(orientation, ColorUI.getColorArray$default(backgroundColor, contextRequireContext5, 0, 2, (Object) null)));
        }
        g40.l lVar2 = this.binding;
        if (lVar2 != null) {
            return lVar2.errorPage;
        }
        return null;
    }

    private final void F0() {
        Window window = requireActivity().getWindow();
        Pair<Integer, Integer> pair = this.originalStatusBarColors;
        if (pair != null) {
            androidx.fragment.app.r activity = getActivity();
            if (activity != null) {
                com.disney.wdpro.commons.utils.k.g(activity, ((Number) pair.getFirst()).intValue());
            }
            window.getDecorView().setSystemUiVisibility(((Number) pair.getSecond()).intValue());
        }
    }

    private final void G0() {
        String str = this.campaignId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("campaignId");
            str = null;
        }
        z0().a(VIEWED_LUISA + str, null);
    }

    private final void K0(BackgroundColors background) {
        if (background != null) {
            Window window = requireActivity().getWindow();
            androidx.fragment.app.r activity = getActivity();
            if (activity != null) {
                ColorUI statusBarColor = background.getStatusBarColor();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                com.disney.wdpro.commons.utils.k.g(activity, ColorUI.getColor$default(statusBarColor, contextRequireContext, 0, 2, (Object) null));
            }
            String statusBarTextStyle = background.getStatusBarTextStyle();
            window.getDecorView().setSystemUiVisibility((Intrinsics.areEqual(statusBarTextStyle, STATUS_BAR_TEXT_STYLE_DARK) || !Intrinsics.areEqual(statusBarTextStyle, STATUS_BAR_TEXT_STYLE_LIGHT)) ? 8192 : 0);
        }
    }

    private final void L0() {
        String string = requireArguments().getString("campaignId");
        Intrinsics.checkNotNull(string);
        this.campaignId = string;
        if (string == null) {
            Intrinsics.throwUninitializedPropertyAccessException("campaignId");
            string = null;
        }
        setDynamicScreenId(string);
        this.tabID = requireArguments().getString(HubCampaignActivity.TAB_ID);
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).i0().observe(getViewLifecycleOwner(), new f1.a(new Function1() { // from class: com.disney.wdpro.park.fragments.v0
            public final Object invoke(Object obj) {
                return e1.M0(this.a, (BackgroundColors) obj);
            }
        }));
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).c1().observe(getViewLifecycleOwner(), new f1.a(new Function1() { // from class: com.disney.wdpro.park.fragments.w0
            public final Object invoke(Object obj) {
                return e1.O0(this.a, (ErrorScreen) obj);
            }
        }));
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).y0().observe(getViewLifecycleOwner(), new f1.a(new Function1() { // from class: com.disney.wdpro.park.fragments.x0
            public final Object invoke(Object obj) {
                return e1.Q0(this.a, (AnimatedImageCardItem) obj);
            }
        }));
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).Q0().observe(getViewLifecycleOwner(), new f1.a(new Function1() { // from class: com.disney.wdpro.park.fragments.y0
            public final Object invoke(Object obj) {
                return e1.R0(this.a, (TabColors) obj);
            }
        }));
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).T0().observe(getViewLifecycleOwner(), new f1.a(new Function1() { // from class: com.disney.wdpro.park.fragments.z0
            public final Object invoke(Object obj) {
                return e1.S0(this.a, (List) obj);
            }
        }));
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).F0().observe(getViewLifecycleOwner(), new f1.a(new Function1() { // from class: com.disney.wdpro.park.fragments.a1
            public final Object invoke(Object obj) {
                return e1.T0(this.a, (List) obj);
            }
        }));
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).S0().observe(getViewLifecycleOwner(), new f1.a(new Function1() { // from class: com.disney.wdpro.park.fragments.b1
            public final Object invoke(Object obj) {
                return e1.U0(this.a, (Integer) obj);
            }
        }));
        com.disney.wdpro.commons.livedata.b<String> bVarI0 = ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).I0();
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        bVarI0.observe(viewLifecycleOwner, new f1.a(new Function1() { // from class: com.disney.wdpro.park.fragments.c1
            public final Object invoke(Object obj) {
                return e1.W0(this.a, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M0(e1 e1Var, BackgroundColors backgroundColors) {
        int color;
        RecyclerView recyclerView;
        ColorUI shadowColor;
        LoadingView loadingView;
        g40.l lVar = e1Var.binding;
        com.disney.wdpro.park.hubcampaign.f0 f0Var = null;
        if (((lVar == null || (loadingView = lVar.loadingVw) == null) ? null : loadingView.getContentState()) != LoadingView.b.ERROR) {
            com.disney.wdpro.park.hubcampaign.f0 f0Var2 = e1Var.hubItemDecoration;
            if (f0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hubItemDecoration");
            } else {
                f0Var = f0Var2;
            }
            if (backgroundColors == null || (shadowColor = backgroundColors.getShadowColor()) == null) {
                color = androidx.core.content.a.getColor(e1Var.requireContext(), s6.black);
            } else {
                Context contextRequireContext = e1Var.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                color = shadowColor.getColor(contextRequireContext, s6.black);
            }
            f0Var.setShadowColor(Integer.valueOf(color));
            g40.l lVar2 = e1Var.binding;
            if (lVar2 != null && (recyclerView = lVar2.moduleListvw) != null) {
                recyclerView.invalidateItemDecorations();
            }
            e1Var.hubStatusBarColors = backgroundColors;
            e1Var.K0(backgroundColors);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O0(final e1 e1Var, ErrorScreen errorScreen) {
        Intrinsics.checkNotNull(errorScreen);
        View viewE0 = e1Var.E0(errorScreen);
        if (viewE0 != null) {
            e1Var.w0(new View[]{viewE0}, new Function0() { // from class: com.disney.wdpro.park.fragments.u0
                public final Object invoke() {
                    return e1.P0(this.a);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P0(e1 e1Var) {
        ((com.disney.wdpro.park.hubcampaign.a0) e1Var.getViewModel()).V0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q0(e1 e1Var, AnimatedImageCardItem animatedImageCardItem) {
        HeroImageView heroImageView;
        g40.l lVar = e1Var.binding;
        if (lVar != null && (heroImageView = lVar.headerVw) != null) {
            HeroImageView.setImage$default(heroImageView, animatedImageCardItem, 0, 2, (Object) null);
            heroImageView.setContentDescription(animatedImageCardItem.getAccessibility());
        }
        View[] viewArr = e1Var.contentViews;
        if (viewArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViews");
            viewArr = null;
        }
        x0(e1Var, (View[]) Arrays.copyOf(viewArr, viewArr.length), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R0(e1 e1Var, TabColors tabColors) {
        if (tabColors != null) {
            e1Var.X0(tabColors);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S0(e1 e1Var, List list) {
        HyperionTabLayout hyperionTabLayout;
        com.disney.wdpro.park.hubcampaign.i iVar = e1Var.hubCampaignTabsAdapter;
        if (iVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hubCampaignTabsAdapter");
            iVar = null;
        }
        iVar.b0(list.size());
        RecyclerView.h hVar = e1Var.hubCampaignTabsAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hubCampaignTabsAdapter");
            hVar = null;
        }
        hVar.notifyDataSetChanged();
        View[] viewArr = e1Var.contentViews;
        if (viewArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViews");
            viewArr = null;
        }
        x0(e1Var, (View[]) Arrays.copyOf(viewArr, viewArr.length), null, 2, null);
        g40.l lVar = e1Var.binding;
        if (lVar != null && (hyperionTabLayout = lVar.tabsVw) != null) {
            hyperionTabLayout.setVisibility(list.size() > 1 ? 0 : 8);
        }
        com.disney.wdpro.park.hubcampaign.a0.v0((com.disney.wdpro.park.hubcampaign.a0) e1Var.getViewModel(), e1Var.tabID, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T0(e1 e1Var, List list) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        g40.l lVar = e1Var.binding;
        if (lVar != null && (recyclerView2 = lVar.moduleListvw) != null) {
            recyclerView2.invalidateItemDecorations();
        }
        androidx.recyclerview.widget.r rVar = e1Var.moduleAdapter;
        if (rVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleAdapter");
            rVar = null;
        }
        rVar.submitList(list);
        g40.l lVar2 = e1Var.binding;
        if (lVar2 != null && (recyclerView = lVar2.moduleListvw) != null) {
            recyclerView.setVisibility(list.isEmpty() ? 8 : 0);
            recyclerView.postDelayed(new d(recyclerView), 300L);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U0(final e1 e1Var, final Integer num) {
        ViewPager2 viewPager2;
        ViewPager2 viewPager3;
        g40.l lVar = e1Var.binding;
        if (lVar != null && (viewPager3 = lVar.tabContentPagerVw) != null) {
            Intrinsics.checkNotNull(num);
            viewPager3.m(num.intValue(), true);
        }
        g40.l lVar2 = e1Var.binding;
        if (lVar2 != null && (viewPager2 = lVar2.tabContentPagerVw) != null) {
            viewPager2.post(new Runnable() { // from class: com.disney.wdpro.park.fragments.t0
                @Override // java.lang.Runnable
                public final void run() {
                    e1.V0(this.a, num);
                }
            });
        }
        e1Var.tabID = null;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V0(e1 e1Var, Integer num) {
        com.disney.wdpro.park.hubcampaign.a0 a0Var = (com.disney.wdpro.park.hubcampaign.a0) e1Var.getViewModel();
        Intrinsics.checkNotNull(num);
        a0Var.b1(num.intValue(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W0(e1 e1Var, String str) {
        Intrinsics.checkNotNullParameter(str, "destiny");
        if (Patterns.WEB_URL.matcher(str).matches()) {
            ((com.disney.wdpro.commons.f) e1Var).childNavigator.t(Uri.parse(str)).l().navigate();
        } else {
            com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) e1Var).childNavigator;
            Context contextRequireContext = e1Var.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            cVar.t(com.disney.wdpro.commons.deeplink.q0.a(contextRequireContext, str)).navigate();
        }
        return Unit.INSTANCE;
    }

    private final void X0(TabColors tabColors) {
        HyperionTabLayout hyperionTabLayout;
        g40.l lVar = this.binding;
        if (lVar == null || (hyperionTabLayout = lVar.tabsVw) == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        f1.a(hyperionTabLayout, contextRequireContext, tabColors.getTextColorActive(), tabColors.getTextColorInactive(), tabColors.getBackgroundColorActive(), tabColors.getBackgroundColorInactive(), tabColors.getTabBarColorActive(), tabColors.getTabBarColorInactive());
    }

    private final void initViews() {
        g40.l lVar = this.binding;
        if (lVar != null) {
            View view = lVar.headerVw;
            Intrinsics.checkNotNullExpressionValue(view, "headerVw");
            View view2 = lVar.moduleListvw;
            Intrinsics.checkNotNullExpressionValue(view2, "moduleListvw");
            View view3 = lVar.tabsVw;
            Intrinsics.checkNotNullExpressionValue(view3, "tabsVw");
            View view4 = lVar.tabContentPagerVw;
            Intrinsics.checkNotNullExpressionValue(view4, "tabContentPagerVw");
            this.contentViews = new View[]{view, view2, view3, view4};
            lVar.loadingVw.t();
            lVar.loadingVw.setVisibility(8);
            View[] viewArr = this.contentViews;
            if (viewArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentViews");
                viewArr = null;
            }
            for (View view5 : viewArr) {
                view5.setVisibility(8);
            }
            C0();
            lVar.errorPage.setVisibility(8);
        }
    }

    public static final /* synthetic */ com.disney.wdpro.park.hubcampaign.a0 v0(e1 e1Var) {
        return (com.disney.wdpro.park.hubcampaign.a0) e1Var.getViewModel();
    }

    private final void w0(View[] views, final Function0<Unit> onDataDisplayed) {
        LoadingView loadingView;
        LoadingView loadingView2;
        g40.l lVar = this.binding;
        LoadingView.b contentState = (lVar == null || (loadingView2 = lVar.loadingVw) == null) ? null : loadingView2.getContentState();
        int i = contentState == null ? -1 : c.$EnumSwitchMapping$0[contentState.ordinal()];
        if (i != 1) {
            if (i == 2 && onDataDisplayed != null) {
                onDataDisplayed.invoke();
                return;
            }
            return;
        }
        g40.l lVar2 = this.binding;
        if (lVar2 == null || (loadingView = lVar2.loadingVw) == null) {
            return;
        }
        LoadingView.r(loadingView, (View[]) Arrays.copyOf(views, views.length), 0L, new Function0() { // from class: com.disney.wdpro.park.fragments.d1
            public final Object invoke() {
                return e1.y0(onDataDisplayed);
            }
        }, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void x0(e1 e1Var, View[] viewArr, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        e1Var.w0(viewArr, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final LiveConfigurations A0() {
        LiveConfigurations liveConfigurations = this.liveConfigurations;
        if (liveConfigurations != null) {
            return liveConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveConfigurations");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.hubcampaign.a0 getOrCreateViewModel(@NotNull androidx.lifecycle.u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (com.disney.wdpro.park.hubcampaign.a0) androidx.lifecycle.v1.f(requireActivity(), factory).a(com.disney.wdpro.park.hubcampaign.a0.class);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public /* bridge */ void handleAction(@NotNull Action action, @Nullable Map<String, String> map, @NotNull Set<String> set) {
        super.handleAction(action, map, set);
    }

    public void onConfigureTab(@NotNull TabLayout.f tab, int position) {
        TabView tabView;
        g40.l lVar;
        HyperionTabLayout hyperionTabLayout;
        Intrinsics.checkNotNullParameter(tab, "tab");
        List<TabView> listT0 = ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).t0();
        if (listT0 == null || (tabView = (TabView) CollectionsKt.getOrNull(listT0, position)) == null || (lVar = this.binding) == null || (hyperionTabLayout = lVar.tabsVw) == null) {
            return;
        }
        HyperionTabLayout.j(hyperionTabLayout, tab, tabView.getTitle().getText(), (String) null, 4, (Object) null);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NestedScrollView nestedScrollViewB;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        g40.l lVarC = g40.l.c(inflater, container, false);
        this.binding = lVarC;
        return (lVarC == null || (nestedScrollViewB = lVarC.getRoot()) == null) ? inflater.inflate(x6.fragment_hub_campaign, container, false) : nestedScrollViewB;
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this.binding = null;
    }

    public void onPause() {
        F0();
        super/*com.disney.wdpro.commons.f*/.onPause();
    }

    public void onResume() {
        ViewPager2 viewPager2;
        super/*com.disney.wdpro.commons.f*/.onResume();
        K0(this.hubStatusBarColors);
        if (((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).D0()) {
            com.disney.wdpro.park.hubcampaign.a0 a0Var = (com.disney.wdpro.park.hubcampaign.a0) getViewModel();
            g40.l lVar = this.binding;
            a0Var.W0((lVar == null || (viewPager2 = lVar.tabContentPagerVw) == null) ? 0 : viewPager2.getCurrentItem());
        }
        G0();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        e1 e1Var;
        LoadingView loadingView;
        LoadingView loadingView2;
        HyperionTabLayout hyperionTabLayout;
        ViewPager2 viewPager2;
        ViewPager2 viewPager3;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        initViews();
        L0();
        Window window = requireActivity().getWindow();
        this.originalStatusBarColors = new Pair<>(Integer.valueOf(window.getStatusBarColor()), Integer.valueOf(window.getDecorView().getSystemUiVisibility()));
        com.disney.wdpro.park.hubcampaign.i iVar = new com.disney.wdpro.park.hubcampaign.i(this);
        this.hubCampaignTabsAdapter = iVar;
        g40.l lVar = this.binding;
        if (lVar != null && (viewPager3 = lVar.tabContentPagerVw) != null) {
            viewPager3.setAdapter(iVar);
        }
        g40.l lVar2 = this.binding;
        if (lVar2 != null && (hyperionTabLayout = lVar2.tabsVw) != null) {
            if (lVar2 != null && (viewPager2 = lVar2.tabContentPagerVw) != null) {
                new com.google.android.material.tabs.d(hyperionTabLayout, viewPager2, this).a();
            }
            hyperionTabLayout.addOnTabSelectedListener(new b());
        }
        g40.l lVar3 = this.binding;
        if (lVar3 == null || (loadingView2 = lVar3.loadingVw) == null) {
            e1Var = this;
        } else {
            LiveConfigurations liveConfigurationsA0 = A0();
            String str = this.campaignId;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("campaignId");
                str = null;
            }
            e1Var = this;
            LoadingView.j(loadingView2, e1Var, liveConfigurationsA0, false, "Nativehub_" + str, (String) null, (com.disney.wdpro.analytics.t.c) null, (com.disney.wdpro.analytics.t.b) null, (Map) null, new Function0() { // from class: com.disney.wdpro.park.fragments.s0
                public final Object invoke() {
                    return e1.D0(this.a);
                }
            }, 244, (Object) null);
        }
        g40.l lVar4 = e1Var.binding;
        if (lVar4 == null || (loadingView = lVar4.loadingVw) == null) {
            return;
        }
        loadingView.u();
    }

    @NotNull
    public final com.disney.wdpro.park.braze.c z0() {
        com.disney.wdpro.park.braze.c cVar = this.brazeHelper;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("brazeHelper");
        return null;
    }

    public void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics) {
        Intrinsics.checkNotNullParameter(action, "action");
        ((com.disney.wdpro.park.hubcampaign.a0) getViewModel()).w0(action, analytics);
    }
}
