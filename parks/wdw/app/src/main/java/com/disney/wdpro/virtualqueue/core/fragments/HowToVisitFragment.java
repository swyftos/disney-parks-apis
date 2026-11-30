package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.SharedPreferences;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingAttribute;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingEventName;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingScreenName;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentHowToVisitBinding;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQImageUrlType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegate;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegateKt;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0001ZB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001d\u0010Q\u001a\u0004\u0018\u00010L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR.\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020S0R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/HowToVisitFragment;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lbn/a;", "<init>", "()V", "", "updateQueueInfo", "showNextScreen", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "onBackPressed", "()Z", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVirtualQueueAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVirtualQueueAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "getPerformanceTracking", "()Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "setPerformanceTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;)V", "Landroid/graphics/Point;", "screenSize", "Landroid/graphics/Point;", "getScreenSize", "()Landroid/graphics/Point;", "setScreenSize", "(Landroid/graphics/Point;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentHowToVisitBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentHowToVisitBinding;", "binding", "", "", "eventAttributes", "Ljava/util/Map;", "getEventAttributes", "()Ljava/util/Map;", "setEventAttributes", "(Ljava/util/Map;)V", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HowToVisitFragment extends VirtualQueueBaseFragment implements bn.a {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, HowToVisitFragment$binding$2.INSTANCE);

    @NotNull
    private Map<String, Object> eventAttributes = new LinkedHashMap();

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public PerformanceTracking performanceTracking;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    @Named("ScreenSize")
    public Point screenSize;

    @Inject
    public SharedPreferences sharedPreferences;

    @Inject
    public VirtualQueueAnalytics virtualQueueAnalytics;

    @Inject
    public VirtualQueueManager virtualQueueManager;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(HowToVisitFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentHowToVisitBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/HowToVisitFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/HowToVisitFragment;", "data", "Landroid/os/Bundle;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HowToVisitFragment newInstance(@Nullable Bundle data) {
            HowToVisitFragment howToVisitFragment = new HowToVisitFragment();
            howToVisitFragment.setArguments(data);
            return howToVisitFragment;
        }

        private Companion() {
        }
    }

    private final VqFragmentHowToVisitBinding getBinding() {
        return (VqFragmentHowToVisitBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(HowToVisitFragment howToVisitFragment, View view) {
        howToVisitFragment.getSharedPreferences().edit().putBoolean(VirtualQueueConstants.HAS_SHOWN_OVERVIEW_PAGE, true).apply();
        howToVisitFragment.showNextScreen();
    }

    private final void showNextScreen() {
        String string;
        getVirtualQueueAnalytics().trackContinueOverview();
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString(VirtualQueueConstants.QUEUE_ID_PARAM, "")) != null) {
            str = string;
        }
        if (StringsKt.isBlank(str)) {
            ActivityActions.navigateTo$default(getActivityActions(), SelectQueueFragment.INSTANCE.newInstance(getArguments()), new com.disney.wdpro.support.anim.g(), false, false, false, 28, null);
        } else {
            ActivityActions.navigateTo$default(getActivityActions(), ReviewDetailsFragment.INSTANCE.newInstance(getArguments()), null, false, false, false, 30, null);
        }
    }

    private final void updateQueueInfo() {
        TextView textView;
        TextView textView2;
        Button button;
        ImageView imageView;
        TextView textView3;
        ImageView imageView2;
        ImageView imageView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        LinearLayout linearLayout;
        TextView textView10;
        LinearLayout linearLayout2;
        TextView textView11;
        LinearLayout linearLayout3;
        TextView textView12;
        TextView textView13;
        TextView textView14;
        TextView textView15;
        TextView textView16;
        TextView textView17;
        VirtualQueueThemer vqThemer = getVqThemer();
        VQStringType vQStringType = VQStringType.HowToVisitTitle;
        if (StringsKt.isBlank(VirtualQueueThemer.getString$default(vqThemer, vQStringType, null, false, 6, null))) {
            VqFragmentHowToVisitBinding binding = getBinding();
            if (binding != null && (textView = binding.title) != null) {
                textView.setVisibility(8);
            }
        } else {
            VqFragmentHowToVisitBinding binding2 = getBinding();
            if (binding2 != null && (textView17 = binding2.title) != null) {
                textView17.setText(VirtualQueueThemer.getString$default(vqThemer, vQStringType, null, false, 6, null));
            }
            VqFragmentHowToVisitBinding binding3 = getBinding();
            if (binding3 != null && (textView16 = binding3.title) != null) {
                textView16.setVisibility(0);
            }
        }
        VqFragmentHowToVisitBinding binding4 = getBinding();
        if (binding4 != null && (textView15 = binding4.joinBullet) != null) {
            textView15.setText(VirtualQueueThemer.getString$default(vqThemer, VQStringType.HowToVisitBullet1, null, false, 6, null));
        }
        VqFragmentHowToVisitBinding binding5 = getBinding();
        if (binding5 != null && (textView14 = binding5.notificationBullet) != null) {
            textView14.setText(VirtualQueueThemer.getString$default(vqThemer, VQStringType.HowToVisitBullet2, null, false, 6, null));
        }
        VqFragmentHowToVisitBinding binding6 = getBinding();
        if (binding6 != null && (textView13 = binding6.scanText) != null) {
            textView13.setText(VirtualQueueThemer.getString$default(vqThemer, VQStringType.HowToVisitBullet3, null, false, 6, null));
        }
        VqFragmentHowToVisitBinding binding7 = getBinding();
        if (binding7 != null && (linearLayout3 = binding7.joinWrapper) != null) {
            VqFragmentHowToVisitBinding binding8 = getBinding();
            linearLayout3.setContentDescription((binding8 == null || (textView12 = binding8.joinBullet) == null) ? null : textView12.getText());
        }
        VqFragmentHowToVisitBinding binding9 = getBinding();
        if (binding9 != null && (linearLayout2 = binding9.notificationWrapper) != null) {
            VqFragmentHowToVisitBinding binding10 = getBinding();
            linearLayout2.setContentDescription((binding10 == null || (textView11 = binding10.notificationBullet) == null) ? null : textView11.getText());
        }
        VqFragmentHowToVisitBinding binding11 = getBinding();
        if (binding11 != null && (linearLayout = binding11.scanWrapper) != null) {
            VqFragmentHowToVisitBinding binding12 = getBinding();
            linearLayout.setContentDescription((binding12 == null || (textView10 = binding12.scanText) == null) ? null : textView10.getText());
        }
        VqFragmentHowToVisitBinding binding13 = getBinding();
        if (binding13 != null && (textView9 = binding13.bullet1Icon) != null) {
            textView9.setText(VirtualQueueThemer.getPeptasiaIcon$default(vqThemer, VQIconType.HowToVisitBullet1Icon, null, 2, null));
        }
        VqFragmentHowToVisitBinding binding14 = getBinding();
        if (binding14 != null && (textView8 = binding14.notificationIcon) != null) {
            textView8.setText(VirtualQueueThemer.getPeptasiaIcon$default(vqThemer, VQIconType.HowToVisitBullet2Icon, null, 2, null));
        }
        VqFragmentHowToVisitBinding binding15 = getBinding();
        if (binding15 != null && (textView7 = binding15.bullet2Icon) != null) {
            textView7.setText(VirtualQueueThemer.getPeptasiaIcon$default(vqThemer, VQIconType.HowToVisitBullet3Icon, null, 2, null));
        }
        VqFragmentHowToVisitBinding binding16 = getBinding();
        if (binding16 != null && (textView6 = binding16.heroPlaceholder) != null) {
            textView6.setText(VirtualQueueThemer.getPeptasiaIcon$default(vqThemer, VQIconType.HowToVisitPlaceholderIcon, null, 2, null));
        }
        VQStringType vQStringType2 = VQStringType.HowToVisitDisclaimer;
        if (StringsKt.isBlank(VirtualQueueThemer.getString$default(vqThemer, vQStringType2, null, false, 6, null))) {
            VqFragmentHowToVisitBinding binding17 = getBinding();
            if (binding17 != null && (textView2 = binding17.disclaimerText) != null) {
                textView2.setVisibility(8);
            }
        } else {
            VqFragmentHowToVisitBinding binding18 = getBinding();
            if (binding18 != null && (textView5 = binding18.disclaimerText) != null) {
                textView5.setText(VirtualQueueThemer.getString$default(vqThemer, vQStringType2, null, false, 6, null));
            }
            VqFragmentHowToVisitBinding binding19 = getBinding();
            if (binding19 != null && (textView4 = binding19.disclaimerText) != null) {
                textView4.setVisibility(0);
            }
        }
        VqFragmentHowToVisitBinding binding20 = getBinding();
        if (binding20 != null && (imageView3 = binding20.heroImage) != null) {
            imageView3.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (getScreenSize().x * 0.5625f)));
        }
        VqFragmentHowToVisitBinding binding21 = getBinding();
        if (binding21 != null && (textView3 = binding21.heroPlaceholder) != null) {
            VqFragmentHowToVisitBinding binding22 = getBinding();
            textView3.setLayoutParams((binding22 == null || (imageView2 = binding22.heroImage) == null) ? null : imageView2.getLayoutParams());
        }
        VqFragmentHowToVisitBinding binding23 = getBinding();
        if (binding23 != null && (imageView = binding23.heroImage) != null) {
            PicassoUtils picassoUtils = getPicassoUtils();
            String imageUrl$default = VirtualQueueThemer.getImageUrl$default(vqThemer, VQImageUrlType.HowToVisitImageUrl, null, 2, null);
            VqFragmentHowToVisitBinding binding24 = getBinding();
            PicassoUtils.loadImage$default(picassoUtils, imageUrl$default, imageView, null, binding24 != null ? binding24.heroPlaceholder : null, null, 20, null);
        }
        ActivityActions.setTitle$default(getActivityActions(), VirtualQueueThemer.getString$default(vqThemer, VQStringType.HowToVisitHeader, null, false, 6, null), false, 2, null);
        VqFragmentHowToVisitBinding binding25 = getBinding();
        if (binding25 == null || (button = binding25.continueButton) == null) {
            return;
        }
        button.setText(VirtualQueueThemer.getString$default(vqThemer, VQStringType.HowToVisitMainCta, null, false, 6, null));
    }

    @Override // com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment
    @NotNull
    public String getAnalyticsPageName() {
        return "tools/virtualqueue/landing";
    }

    @NotNull
    public final Map<String, Object> getEventAttributes() {
        return this.eventAttributes;
    }

    @NotNull
    public final com.disney.wdpro.commons.n getParkAppConfiguration() {
        com.disney.wdpro.commons.n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    @NotNull
    public final PerformanceTracking getPerformanceTracking() {
        PerformanceTracking performanceTracking = this.performanceTracking;
        if (performanceTracking != null) {
            return performanceTracking;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTracking");
        return null;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    @NotNull
    public final Point getScreenSize() {
        Point point = this.screenSize;
        if (point != null) {
            return point;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenSize");
        return null;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    @NotNull
    public final VirtualQueueAnalytics getVirtualQueueAnalytics() {
        VirtualQueueAnalytics virtualQueueAnalytics = this.virtualQueueAnalytics;
        if (virtualQueueAnalytics != null) {
            return virtualQueueAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueAnalytics");
        return null;
    }

    @NotNull
    public final VirtualQueueManager getVirtualQueueManager() {
        VirtualQueueManager virtualQueueManager = this.virtualQueueManager;
        if (virtualQueueManager != null) {
            return virtualQueueManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueManager");
        return null;
    }

    public boolean onBackPressed() {
        getVirtualQueueAnalytics().trackCloseOverview();
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        return false;
    }

    @Override // com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.vq_fragment_how_to_visit, container, false);
    }

    public void onResume() {
        super.onResume();
        PerformanceTracking performanceTracking = getPerformanceTracking();
        PerformanceTrackingScreenName performanceTrackingScreenName = PerformanceTrackingScreenName.HOW_TO_VISIT_SCREEN;
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        PerformanceTracking.logLoadTime$default(performanceTracking, performanceTrackingScreenName, viewRequireView, "", true, false, 16, null);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Button button;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        VqFragmentHowToVisitBinding binding = getBinding();
        if (binding != null && (button = binding.continueButton) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.core.fragments.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HowToVisitFragment.onViewCreated$lambda$0(this.a, view2);
                }
            });
        }
        this.eventAttributes.put(PerformanceTrackingAttribute.LOAD_TIME_SCREEN_NAME.getAttrName(), PerformanceTrackingScreenName.HOW_TO_VISIT_SCREEN.getScreenName());
        getPerformanceTracking().logTimedActionStart(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        updateQueueInfo();
    }

    public final void setEventAttributes(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eventAttributes = map;
    }

    public final void setParkAppConfiguration(@NotNull com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.parkAppConfiguration = nVar;
    }

    public final void setPerformanceTracking(@NotNull PerformanceTracking performanceTracking) {
        Intrinsics.checkNotNullParameter(performanceTracking, "<set-?>");
        this.performanceTracking = performanceTracking;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setScreenSize(@NotNull Point point) {
        Intrinsics.checkNotNullParameter(point, "<set-?>");
        this.screenSize = point;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setVirtualQueueAnalytics(@NotNull VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "<set-?>");
        this.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public final void setVirtualQueueManager(@NotNull VirtualQueueManager virtualQueueManager) {
        Intrinsics.checkNotNullParameter(virtualQueueManager, "<set-?>");
        this.virtualQueueManager = virtualQueueManager;
    }
}
