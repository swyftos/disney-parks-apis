package com.disney.wdpro.mmdp.changetheme.custom;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.e0;
import androidx.lifecycle.s0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.changetheme.adapter.ChangeThemeAdapter;
import com.disney.wdpro.mmdp.changetheme.custom.scroll.HeaderShadowBehavior;
import com.disney.wdpro.mmdp.changetheme.custom.selection.DesignChoiceChangeHandler;
import com.disney.wdpro.mmdp.changetheme.di.MmdpChangeDesignModule;
import com.disney.wdpro.mmdp.changetheme.di.MmdpChangeThemeSubComponent;
import com.disney.wdpro.mmdp.changetheme.model.ChangeDesignScreenModel;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.AccessibilityExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.AnimationConstant;
import com.disney.wdpro.mmdp.common.ext.LiveDataExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import com.disney.wdpro.mmdp.di.noheader.NoHeaderActivityComponentProvider;
import com.disney.wdpro.mmdp.errors.ComponentProviderNotFoundException;
import com.disney.wdpro.mmdp.errors.LifeCycleOwnerNotFoundException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 l2\u00020\u0001:\u0005mnoplB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u001b\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001d\u0010\fJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\n¢\u0006\u0004\b\"\u0010\fJ\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010\fJ\u000f\u0010$\u001a\u00020\nH\u0014¢\u0006\u0004\b$\u0010\fR$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010VR\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010WR\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010XR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010]\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010a\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010^R(\u0010d\u001a\u0004\u0018\u00010b2\b\u0010c\u001a\u0004\u0018\u00010b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020i0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006q"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initViewModel", "()V", "initDependencyInjection", "initChildViews", "subscribeToData", "Lcom/disney/wdpro/mmdp/changetheme/model/ChangeDesignScreenModel;", "screenModel", "handleModelUpdates", "(Lcom/disney/wdpro/mmdp/changetheme/model/ChangeDesignScreenModel;)V", "", "startingDesignId", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "selectedGuest", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "flowType", "passId", "initWithGuestData", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;Lcom/disney/wdpro/mmdp/common/model/FlowType;Ljava/lang/String;)V", "onAttachedToWindow", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "slideIn", "slideOut", "onDetachedFromWindow", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnStateChangedObserver;", "onStateChangedObserver", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnStateChangedObserver;", "getOnStateChangedObserver", "()Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnStateChangedObserver;", "setOnStateChangedObserver", "(Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnStateChangedObserver;)V", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnSubmitObserver;", "onSubmitObserver", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnSubmitObserver;", "getOnSubmitObserver", "()Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnSubmitObserver;", "setOnSubmitObserver", "(Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnSubmitObserver;)V", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel;", "bottomSheetModel", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel;", "getBottomSheetModel$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel;", "setBottomSheetModel$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel;)V", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ChangeThemeAdapter;", "recyclerViewAdapter", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ChangeThemeAdapter;", "getRecyclerViewAdapter$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/changetheme/adapter/ChangeThemeAdapter;", "setRecyclerViewAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/changetheme/adapter/ChangeThemeAdapter;)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "recyclerLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getRecyclerLayoutManager$mmdp_lib_release", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setRecyclerLayoutManager$mmdp_lib_release", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignChoiceChangeHandler;", "selectionHandler", "Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignChoiceChangeHandler;", "getSelectionHandler$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignChoiceChangeHandler;", "setSelectionHandler$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignChoiceChangeHandler;)V", "Lcom/disney/wdpro/mmdp/changetheme/custom/scroll/HeaderShadowBehavior;", "headerShadowTogglingHandler", "Lcom/disney/wdpro/mmdp/changetheme/custom/scroll/HeaderShadowBehavior;", "getHeaderShadowTogglingHandler$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/changetheme/custom/scroll/HeaderShadowBehavior;", "setHeaderShadowTogglingHandler$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/changetheme/custom/scroll/HeaderShadowBehavior;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "Landroidx/recyclerview/widget/RecyclerView;", "designCategoryListRecycler", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/TextView;", "submitChangesButton", "Landroid/widget/TextView;", "headerContainer", "Landroid/widget/FrameLayout;", "selectThemeTitle", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState;", "value", "visibilityState", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState;", "setVisibilityState", "(Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState;)V", "Landroidx/lifecycle/s0;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState;", "screensStateObserver", "Landroidx/lifecycle/s0;", "Companion", "OnStateChangedObserver", "OnSubmitObserver", "VisibilityState", "DesignSubmission", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpChangeThemeBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpChangeThemeBottomSheet.kt\ncom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,254:1\n228#2:255\n1#3:256\n29#4:257\n85#4,18:258\n29#4:276\n85#4,18:277\n*S KotlinDebug\n*F\n+ 1 MmdpChangeThemeBottomSheet.kt\ncom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet\n*L\n109#1:255\n109#1:256\n219#1:257\n219#1:258,18\n228#1:276\n228#1:277,18\n*E\n"})
public final class MmdpChangeThemeBottomSheet extends FrameLayout {
    public static final long SLIDE_DOWN_DURATION = 300;
    public static final long SLIDE_UP_DURATION = 500;

    @Inject
    public MmdpChangeThemeViewModel bottomSheetModel;

    @Nullable
    private RecyclerView designCategoryListRecycler;
    private FlowType flowType;

    @Nullable
    private FrameLayout headerContainer;

    @Inject
    public HeaderShadowBehavior headerShadowTogglingHandler;

    @Nullable
    private OnStateChangedObserver onStateChangedObserver;

    @Nullable
    private OnSubmitObserver onSubmitObserver;

    @Nullable
    private String passId;

    @Inject
    public LinearLayoutManager recyclerLayoutManager;

    @Inject
    public ChangeThemeAdapter recyclerViewAdapter;

    @NotNull
    private final s0<MmdpChangeThemeViewModel.ChangeDesignDataState> screensStateObserver;

    @Nullable
    private TextView selectThemeTitle;
    private MmdpGuest selectedGuest;

    @Inject
    public DesignChoiceChangeHandler selectionHandler;

    @Nullable
    private String startingDesignId;

    @Nullable
    private TextView submitChangesButton;

    @Nullable
    private VisibilityState visibilityState;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$DesignSubmission;", "", "<init>", "()V", "DesignChanged", "DesignNotChanged", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$DesignSubmission$DesignChanged;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$DesignSubmission$DesignNotChanged;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class DesignSubmission {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$DesignSubmission$DesignChanged;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$DesignSubmission;", "designId", "", "<init>", "(Ljava/lang/String;)V", "getDesignId", "()Ljava/lang/String;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class DesignChanged extends DesignSubmission {

            @NotNull
            private final String designId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DesignChanged(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "designId");
                this.designId = str;
            }

            @NotNull
            public final String getDesignId() {
                return this.designId;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$DesignSubmission$DesignNotChanged;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$DesignSubmission;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class DesignNotChanged extends DesignSubmission {

            @NotNull
            public static final DesignNotChanged INSTANCE = new DesignNotChanged();

            private DesignNotChanged() {
                super(null);
            }
        }

        public /* synthetic */ DesignSubmission(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private DesignSubmission() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnStateChangedObserver;", "", "onSateChanged", "", "visibilityState", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface OnStateChangedObserver {
        void onSateChanged(@NotNull VisibilityState visibilityState);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnSubmitObserver;", "", "onSubmit", "", "designSubmission", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$DesignSubmission;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface OnSubmitObserver {
        void onSubmit(@NotNull DesignSubmission designSubmission);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState;", "", "value", "", "<init>", "(I)V", "getValue", "()I", "Hidden", "Expanded", "SlidingIn", "SlidingOut", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState$Expanded;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState$Hidden;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState$SlidingIn;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState$SlidingOut;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class VisibilityState {
        private final int value;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState$Expanded;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class Expanded extends VisibilityState {

            @NotNull
            public static final Expanded INSTANCE = new Expanded();

            private Expanded() {
                super(1, null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState$Hidden;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class Hidden extends VisibilityState {

            @NotNull
            public static final Hidden INSTANCE = new Hidden();

            private Hidden() {
                super(0, null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState$SlidingIn;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class SlidingIn extends VisibilityState {

            @NotNull
            public static final SlidingIn INSTANCE = new SlidingIn();

            private SlidingIn() {
                super(2, null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState$SlidingOut;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class SlidingOut extends VisibilityState {

            @NotNull
            public static final SlidingOut INSTANCE = new SlidingOut();

            private SlidingOut() {
                super(3, null);
            }
        }

        public /* synthetic */ VisibilityState(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        public final int getValue() {
            return this.value;
        }

        private VisibilityState(int i) {
            this.value = i;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MmdpChangeThemeBottomSheet(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void handleModelUpdates(ChangeDesignScreenModel screenModel) {
        TextView textView;
        TextView textView2;
        MmdpAccessibilityText listTitle = screenModel.getListTitle();
        if (listTitle != null && (textView2 = this.selectThemeTitle) != null) {
            AccessibilityExtensionsKt.setTextWithContentDescriptionAsHeading(textView2, listTitle);
        }
        MmdpAccessibilityText saveCtaLabel = screenModel.getSaveCtaLabel();
        if (saveCtaLabel != null && (textView = this.submitChangesButton) != null) {
            AccessibilityExtensionsKt.setTextWithButtonContentDescription(textView, saveCtaLabel);
        }
        getRecyclerViewAdapter$mmdp_lib_release().setItemsAndNotify(screenModel.getScreenListComponents());
    }

    private final void initChildViews() {
        RecyclerView recyclerView = this.designCategoryListRecycler;
        if (recyclerView != null) {
            getSelectionHandler$mmdp_lib_release().initDesignChoiceHandler(recyclerView, getRecyclerLayoutManager$mmdp_lib_release(), getRecyclerViewAdapter$mmdp_lib_release());
        }
        getRecyclerViewAdapter$mmdp_lib_release().setSelectionInformationObserver(getSelectionHandler$mmdp_lib_release());
        getSelectionHandler$mmdp_lib_release().addSelectionObserver(getBottomSheetModel$mmdp_lib_release());
        RecyclerView recyclerView2 = this.designCategoryListRecycler;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getRecyclerViewAdapter$mmdp_lib_release());
        }
        RecyclerView recyclerView3 = this.designCategoryListRecycler;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(getRecyclerLayoutManager$mmdp_lib_release());
        }
        RecyclerView recyclerView4 = this.designCategoryListRecycler;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeBottomSheet.initChildViews.2
                public void onScrolled(RecyclerView recyclerView5, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView5, "recyclerView");
                    FrameLayout frameLayout = MmdpChangeThemeBottomSheet.this.headerContainer;
                    if (frameLayout != null) {
                        HeaderShadowBehavior headerShadowTogglingHandler$mmdp_lib_release = MmdpChangeThemeBottomSheet.this.getHeaderShadowTogglingHandler$mmdp_lib_release();
                        RecyclerView.q layoutManager = recyclerView5.getLayoutManager();
                        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        headerShadowTogglingHandler$mmdp_lib_release.onRecyclerScrolled((LinearLayoutManager) layoutManager, frameLayout);
                    }
                }
            });
        }
        TextView textView = this.submitChangesButton;
        if (textView != null) {
            ViewExtensionsKt.setOnDebouncedClickListener$default(textView, 0, new Function0() { // from class: com.disney.wdpro.mmdp.changetheme.custom.a
                public final Object invoke() {
                    return MmdpChangeThemeBottomSheet.initChildViews$lambda$1(this.a);
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initChildViews$lambda$1(MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet) {
        mmdpChangeThemeBottomSheet.getBottomSheetModel$mmdp_lib_release().submitClicked();
        return Unit.INSTANCE;
    }

    private final void initDependencyInjection() throws ComponentProviderNotFoundException {
        Object context = getContext();
        FlowType flowType = null;
        NoHeaderActivityComponentProvider noHeaderActivityComponentProvider = context instanceof NoHeaderActivityComponentProvider ? (NoHeaderActivityComponentProvider) context : null;
        if (noHeaderActivityComponentProvider == null) {
            throw new ComponentProviderNotFoundException();
        }
        MmdpChangeThemeSubComponent.Builder builderChangeDesignComponent = noHeaderActivityComponentProvider.getNoHeaderActivitySubComponent().changeDesignComponent();
        FlowType flowType2 = this.flowType;
        if (flowType2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
        } else {
            flowType = flowType2;
        }
        builderChangeDesignComponent.changeThemeModule(new MmdpChangeDesignModule(this, flowType)).build().inject(this);
    }

    private final void initViewModel() {
        MmdpChangeThemeViewModel bottomSheetModel$mmdp_lib_release = getBottomSheetModel$mmdp_lib_release();
        String str = this.startingDesignId;
        MmdpGuest mmdpGuest = this.selectedGuest;
        if (mmdpGuest == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedGuest");
            mmdpGuest = null;
        }
        bottomSheetModel$mmdp_lib_release.initViewModel(str, mmdpGuest, this.passId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void screensStateObserver$lambda$0(MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet, MmdpChangeThemeViewModel.ChangeDesignDataState changeDesignDataState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(changeDesignDataState, "viewModelState");
        if (changeDesignDataState instanceof MmdpChangeThemeViewModel.ChangeDesignDataState.DataRetrieved) {
            mmdpChangeThemeBottomSheet.handleModelUpdates(((MmdpChangeThemeViewModel.ChangeDesignDataState.DataRetrieved) changeDesignDataState).getDesignScreenModel());
            return;
        }
        if (changeDesignDataState instanceof MmdpChangeThemeViewModel.ChangeDesignDataState.SubmittedAndDesignChanged) {
            OnSubmitObserver onSubmitObserver = mmdpChangeThemeBottomSheet.onSubmitObserver;
            if (onSubmitObserver != null) {
                onSubmitObserver.onSubmit(new DesignSubmission.DesignChanged(((MmdpChangeThemeViewModel.ChangeDesignDataState.SubmittedAndDesignChanged) changeDesignDataState).getSubmittedDesignId()));
                return;
            }
            return;
        }
        if (!(changeDesignDataState instanceof MmdpChangeThemeViewModel.ChangeDesignDataState.SubmittedAndNoDesignChanged)) {
            if (!(changeDesignDataState instanceof MmdpChangeThemeViewModel.ChangeDesignDataState.ErrorRetrieving)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            OnSubmitObserver onSubmitObserver2 = mmdpChangeThemeBottomSheet.onSubmitObserver;
            if (onSubmitObserver2 != null) {
                onSubmitObserver2.onSubmit(DesignSubmission.DesignNotChanged.INSTANCE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVisibilityState(VisibilityState visibilityState) {
        OnStateChangedObserver onStateChangedObserver;
        this.visibilityState = visibilityState;
        if (visibilityState == null || (onStateChangedObserver = this.onStateChangedObserver) == null) {
            return;
        }
        onStateChangedObserver.onSateChanged(visibilityState);
    }

    private final void subscribeToData() throws LifeCycleOwnerNotFoundException {
        e0 context = getContext();
        e0 e0Var = context instanceof e0 ? context : null;
        if (e0Var == null) {
            throw new LifeCycleOwnerNotFoundException();
        }
        LiveDataExtensionsKt.removeObserverAndObserveAgain(getBottomSheetModel$mmdp_lib_release().getChangeDesignStateLiveData(), e0Var, this.screensStateObserver);
    }

    @NotNull
    public final MmdpChangeThemeViewModel getBottomSheetModel$mmdp_lib_release() {
        MmdpChangeThemeViewModel mmdpChangeThemeViewModel = this.bottomSheetModel;
        if (mmdpChangeThemeViewModel != null) {
            return mmdpChangeThemeViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetModel");
        return null;
    }

    @NotNull
    public final HeaderShadowBehavior getHeaderShadowTogglingHandler$mmdp_lib_release() {
        HeaderShadowBehavior headerShadowBehavior = this.headerShadowTogglingHandler;
        if (headerShadowBehavior != null) {
            return headerShadowBehavior;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerShadowTogglingHandler");
        return null;
    }

    @Nullable
    public final OnStateChangedObserver getOnStateChangedObserver() {
        return this.onStateChangedObserver;
    }

    @Nullable
    public final OnSubmitObserver getOnSubmitObserver() {
        return this.onSubmitObserver;
    }

    @NotNull
    public final LinearLayoutManager getRecyclerLayoutManager$mmdp_lib_release() {
        LinearLayoutManager linearLayoutManager = this.recyclerLayoutManager;
        if (linearLayoutManager != null) {
            return linearLayoutManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerLayoutManager");
        return null;
    }

    @NotNull
    public final ChangeThemeAdapter getRecyclerViewAdapter$mmdp_lib_release() {
        ChangeThemeAdapter changeThemeAdapter = this.recyclerViewAdapter;
        if (changeThemeAdapter != null) {
            return changeThemeAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerViewAdapter");
        return null;
    }

    @NotNull
    public final DesignChoiceChangeHandler getSelectionHandler$mmdp_lib_release() {
        DesignChoiceChangeHandler designChoiceChangeHandler = this.selectionHandler;
        if (designChoiceChangeHandler != null) {
            return designChoiceChangeHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectionHandler");
        return null;
    }

    public final void initWithGuestData(@Nullable String startingDesignId, @NotNull MmdpGuest selectedGuest, @NotNull FlowType flowType, @Nullable String passId) {
        Intrinsics.checkNotNullParameter(selectedGuest, "selectedGuest");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        this.startingDesignId = startingDesignId;
        this.passId = passId;
        this.selectedGuest = selectedGuest;
        this.flowType = flowType;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() throws ComponentProviderNotFoundException, LifeCycleOwnerNotFoundException {
        super.onAttachedToWindow();
        initDependencyInjection();
        initViewModel();
        initChildViews();
        subscribeToData();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSelectionHandler$mmdp_lib_release().clearObservers();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) throws NoWhenBranchMatchedException {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        VisibilityState visibilityState = this.visibilityState;
        if (visibilityState != null) {
            if (visibilityState instanceof VisibilityState.Hidden) {
                setTranslationY(getMeasuredHeight());
            } else if (visibilityState instanceof VisibilityState.Expanded) {
                setTranslationY(AnimationConstant.ALPHA_TRANSPARENT);
            } else if (!Intrinsics.areEqual(visibilityState, VisibilityState.SlidingIn.INSTANCE) && !Intrinsics.areEqual(visibilityState, VisibilityState.SlidingOut.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void setBottomSheetModel$mmdp_lib_release(@NotNull MmdpChangeThemeViewModel mmdpChangeThemeViewModel) {
        Intrinsics.checkNotNullParameter(mmdpChangeThemeViewModel, "<set-?>");
        this.bottomSheetModel = mmdpChangeThemeViewModel;
    }

    public final void setHeaderShadowTogglingHandler$mmdp_lib_release(@NotNull HeaderShadowBehavior headerShadowBehavior) {
        Intrinsics.checkNotNullParameter(headerShadowBehavior, "<set-?>");
        this.headerShadowTogglingHandler = headerShadowBehavior;
    }

    public final void setOnStateChangedObserver(@Nullable OnStateChangedObserver onStateChangedObserver) {
        this.onStateChangedObserver = onStateChangedObserver;
    }

    public final void setOnSubmitObserver(@Nullable OnSubmitObserver onSubmitObserver) {
        this.onSubmitObserver = onSubmitObserver;
    }

    public final void setRecyclerLayoutManager$mmdp_lib_release(@NotNull LinearLayoutManager linearLayoutManager) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "<set-?>");
        this.recyclerLayoutManager = linearLayoutManager;
    }

    public final void setRecyclerViewAdapter$mmdp_lib_release(@NotNull ChangeThemeAdapter changeThemeAdapter) {
        Intrinsics.checkNotNullParameter(changeThemeAdapter, "<set-?>");
        this.recyclerViewAdapter = changeThemeAdapter;
    }

    public final void setSelectionHandler$mmdp_lib_release(@NotNull DesignChoiceChangeHandler designChoiceChangeHandler) {
        Intrinsics.checkNotNullParameter(designChoiceChangeHandler, "<set-?>");
        this.selectionHandler = designChoiceChangeHandler;
    }

    public final void slideIn() {
        setVisibilityState(VisibilityState.SlidingIn.INSTANCE);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<MmdpChangeThemeBottomSheet, Float>) View.TRANSLATION_Y, getTranslationY(), AnimationConstant.ALPHA_TRANSPARENT);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(2.0f));
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeBottomSheet$slideIn$lambda$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.this$0.setVisibilityState(MmdpChangeThemeBottomSheet.VisibilityState.Expanded.INSTANCE);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        objectAnimatorOfFloat.start();
    }

    public final void slideOut() {
        setVisibilityState(VisibilityState.SlidingOut.INSTANCE);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<MmdpChangeThemeBottomSheet, Float>) View.TRANSLATION_Y, AnimationConstant.ALPHA_TRANSPARENT, getHeight());
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeBottomSheet$slideOut$lambda$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.this$0.setVisibilityState(MmdpChangeThemeBottomSheet.VisibilityState.Hidden.INSTANCE);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MmdpChangeThemeBottomSheet(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MmdpChangeThemeBottomSheet(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.screensStateObserver = new s0() { // from class: com.disney.wdpro.mmdp.changetheme.custom.b
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                MmdpChangeThemeBottomSheet.screensStateObserver$lambda$0(this.a, (MmdpChangeThemeViewModel.ChangeDesignDataState) obj);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MmdpChangeThemeBottomSheet, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i2 = R.styleable.MmdpChangeThemeBottomSheet_initialState;
        VisibilityState visibilityState = VisibilityState.Hidden.INSTANCE;
        setVisibilityState(typedArrayObtainStyledAttributes.getInt(i2, visibilityState.getValue()) != visibilityState.getValue() ? VisibilityState.Expanded.INSTANCE : visibilityState);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(context).inflate(R.layout.mmdp_change_design_bottom_sheet, (ViewGroup) this, true);
        this.designCategoryListRecycler = findViewById(R.id.designCategoryListRecycler);
        this.submitChangesButton = (TextView) findViewById(R.id.submitChangesButton);
        this.headerContainer = (FrameLayout) findViewById(R.id.headerContainer);
        this.selectThemeTitle = (TextView) findViewById(R.id.selectThemeTitle);
    }

    public /* synthetic */ MmdpChangeThemeBottomSheet(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
