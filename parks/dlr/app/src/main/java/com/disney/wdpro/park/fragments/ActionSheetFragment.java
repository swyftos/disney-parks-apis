package com.disney.wdpro.park.fragments;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.feature.dashsecure.CtaDTO;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.actionsheet.adapter.ActionSheetAdapter;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.actionsheet.model.ActionSheetModel;
import com.disney.wdpro.park.actionsheet.viewmodels.ActionSheetViewModel;
import com.disney.wdpro.park.b7;
import com.disney.wdpro.park.model.ActionItem;
import com.disney.wdpro.park.model.DynamicActionItem;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.google.android.material.tabs.TabLayout;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 U2\u00020\u0001:\u0003UVWB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J#\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b \u0010!J-\u0010&\u001a\u0004\u0018\u00010\u000f2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010\u0003R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006X"}, d2 = {"Lcom/disney/wdpro/park/fragments/ActionSheetFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "", "x0", "observeLiveData", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/park/model/ActionItem;", "selectedItem", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "m0", "(Lkotlin/Pair;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lkotlin/Function2;", "Landroid/view/View;", "Landroid/view/MotionEvent;", "", "n0", "()Lkotlin/jvm/functions/Function2;", "close", "k0", "h0", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroy", "onPause", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "Lcom/disney/wdpro/park/util/o;", "l0", "()Lcom/disney/wdpro/park/util/o;", "setParkLibLocalizationUtils", "(Lcom/disney/wdpro/park/util/o;)V", "Lcom/disney/wdpro/park/actionsheet/viewmodels/ActionSheetViewModel;", "actionSheetViewModel", "Lcom/disney/wdpro/park/actionsheet/viewmodels/ActionSheetViewModel;", "Lcom/disney/wdpro/park/actionsheet/adapter/ActionSheetAdapter;", "adapter", "Lcom/disney/wdpro/park/actionsheet/adapter/ActionSheetAdapter;", "Lim/b;", "listener", "Lim/b;", "Lcom/disney/wdpro/park/actionsheet/anim/ActionSheetAnimator;", "animator", "Lcom/disney/wdpro/park/actionsheet/anim/ActionSheetAnimator;", "Lcom/disney/wdpro/park/fragments/ActionSheetFragment$AnimationsListener;", "animationsListener", "Lcom/disney/wdpro/park/fragments/ActionSheetFragment$AnimationsListener;", "Landroidx/recyclerview/widget/RecyclerView;", "actionSheetListView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/FrameLayout;", "btnCloseActionSheet", "Landroid/widget/FrameLayout;", "actionSheetContainer", "Landroid/widget/TextView;", "actionSheetTextCta", "Landroid/widget/TextView;", "Companion", "AnimationsListener", "OnChildAttachListener", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nActionSheetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionSheetFragment.kt\ncom/disney/wdpro/park/fragments/ActionSheetFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,318:1\n1563#2:319\n1634#2,3:320\n*S KotlinDebug\n*F\n+ 1 ActionSheetFragment.kt\ncom/disney/wdpro/park/fragments/ActionSheetFragment\n*L\n271#1:319\n271#1:320,3\n*E\n"})
public final class ActionSheetFragment extends androidx.fragment.app.l implements TraceFieldInterface {
    public Trace _nr_trace;

    @Nullable
    private FrameLayout actionSheetContainer;

    @Nullable
    private RecyclerView actionSheetListView;

    @Nullable
    private TextView actionSheetTextCta;
    private ActionSheetViewModel actionSheetViewModel;
    private ActionSheetAdapter adapter;

    @Nullable
    private AnimationsListener animationsListener;
    private ActionSheetAnimator animator;

    @Nullable
    private FrameLayout btnCloseActionSheet;
    private im.b listener;

    @Inject
    public com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final long DISMISS_DELAY = 1000;
    private static final long ACCESSIBILITY_FOCUS_DELAY = 1000;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/fragments/ActionSheetFragment$AnimationsListener;", "", "onEntryAnimationEnd", "", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AnimationsListener {
        void onEntryAnimationEnd();
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/park/fragments/ActionSheetFragment$Companion;", "", "<init>", "()V", "DISMISS_DELAY", "", "getDISMISS_DELAY", "()J", "ACCESSIBILITY_FOCUS_DELAY", "getACCESSIBILITY_FOCUS_DELAY", "newInstance", "Lcom/disney/wdpro/park/fragments/ActionSheetFragment;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long getACCESSIBILITY_FOCUS_DELAY() {
            return ActionSheetFragment.ACCESSIBILITY_FOCUS_DELAY;
        }

        public final long getDISMISS_DELAY() {
            return ActionSheetFragment.DISMISS_DELAY;
        }

        @JvmStatic
        @NotNull
        public final ActionSheetFragment newInstance() {
            return new ActionSheetFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/park/fragments/ActionSheetFragment$OnChildAttachListener;", "Landroidx/recyclerview/widget/RecyclerView$s;", "Landroid/widget/FrameLayout;", "button", "Lcom/disney/wdpro/park/actionsheet/anim/ActionSheetAnimator;", "animator", "", "totalItems", "Lcom/disney/wdpro/park/fragments/ActionSheetFragment$AnimationsListener;", "animationsListener", "<init>", "(Landroid/widget/FrameLayout;Lcom/disney/wdpro/park/actionsheet/anim/ActionSheetAnimator;ILcom/disney/wdpro/park/fragments/ActionSheetFragment$AnimationsListener;)V", "Landroid/view/View;", "view", "", "onChildViewDetachedFromWindow", "(Landroid/view/View;)V", "onChildViewAttachedToWindow", "Landroid/widget/FrameLayout;", "getButton", "()Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/park/actionsheet/anim/ActionSheetAnimator;", "getAnimator", "()Lcom/disney/wdpro/park/actionsheet/anim/ActionSheetAnimator;", "I", "getTotalItems", "()I", "Lcom/disney/wdpro/park/fragments/ActionSheetFragment$AnimationsListener;", "itemsSoFar", "", "items", "Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class OnChildAttachListener implements RecyclerView.s {

        @Nullable
        private final AnimationsListener animationsListener;

        @NotNull
        private final ActionSheetAnimator animator;

        @NotNull
        private final FrameLayout button;

        @NotNull
        private List<View> items;
        private int itemsSoFar;
        private final int totalItems;

        public OnChildAttachListener(@NotNull FrameLayout frameLayout, @NotNull ActionSheetAnimator actionSheetAnimator, int i, @Nullable AnimationsListener animationsListener) {
            Intrinsics.checkNotNullParameter(frameLayout, "button");
            Intrinsics.checkNotNullParameter(actionSheetAnimator, "animator");
            this.button = frameLayout;
            this.animator = actionSheetAnimator;
            this.totalItems = i;
            this.animationsListener = animationsListener;
            this.items = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onChildViewAttachedToWindow$lambda$0(OnChildAttachListener onChildAttachListener) {
            AnimationsListener animationsListener = onChildAttachListener.animationsListener;
            if (animationsListener != null) {
                animationsListener.onEntryAnimationEnd();
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final ActionSheetAnimator getAnimator() {
            return this.animator;
        }

        @NotNull
        public final FrameLayout getButton() {
            return this.button;
        }

        public final int getTotalItems() {
            return this.totalItems;
        }

        public void onChildViewAttachedToWindow(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.itemsSoFar++;
            this.items.add(view);
            if (this.itemsSoFar == this.totalItems) {
                this.animator.animateEntry(this.button, this.items, new Function0() { // from class: com.disney.wdpro.park.fragments.s
                    public final Object invoke() {
                        return ActionSheetFragment.OnChildAttachListener.onChildViewAttachedToWindow$lambda$0(this.a);
                    }
                });
            }
        }

        public void onChildViewDetachedFromWindow(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    private final void close() {
        RecyclerView recyclerView = this.actionSheetListView;
        if (recyclerView != null) {
            IntRange intRangeUntil = RangesKt.until(0, recyclerView.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            IntIterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(recyclerView.getChildAt(it.nextInt()));
            }
            FrameLayout frameLayout = this.btnCloseActionSheet;
            if (frameLayout != null) {
                ActionSheetAnimator actionSheetAnimator = this.animator;
                if (actionSheetAnimator == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("animator");
                    actionSheetAnimator = null;
                }
                actionSheetAnimator.animateExit(frameLayout, arrayList, new Function0() { // from class: com.disney.wdpro.park.fragments.r
                    public final Object invoke() {
                        return ActionSheetFragment.j0(this.a);
                    }
                });
            }
        }
    }

    private final void h0() {
        FrameLayout frameLayout = this.btnCloseActionSheet;
        if (frameLayout != null) {
            ActionSheetAnimator actionSheetAnimator = this.animator;
            if (actionSheetAnimator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animator");
                actionSheetAnimator = null;
            }
            actionSheetAnimator.animateEntry(frameLayout, CollectionsKt.emptyList(), new Function0() { // from class: com.disney.wdpro.park.fragments.i
                public final Object invoke() {
                    return ActionSheetFragment.i0(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(ActionSheetFragment actionSheetFragment) {
        AnimationsListener animationsListener = actionSheetFragment.animationsListener;
        if (animationsListener != null) {
            animationsListener.onEntryAnimationEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(ActionSheetFragment actionSheetFragment) {
        actionSheetFragment.k0();
        return Unit.INSTANCE;
    }

    private final void k0() {
        ActionSheetViewModel actionSheetViewModel = this.actionSheetViewModel;
        if (actionSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            actionSheetViewModel = null;
        }
        actionSheetViewModel.setExecuteDelayedClose(false);
        if (getActivity() != null) {
            dismissAllowingStateLoss();
        }
    }

    private final IntentNavigationEntry m0(Pair<Integer, ? extends ActionItem> selectedItem) {
        RecyclerView recyclerView = this.actionSheetListView;
        View childAt = recyclerView != null ? recyclerView.getChildAt(((Number) selectedItem.getFirst()).intValue()) : null;
        ActivityOptionsCompat activityOptionsCompatMakeClipRevealAnimation = childAt != null ? ActivityOptionsCompat.makeClipRevealAnimation(childAt, 0, 0, childAt.getWidth(), childAt.getHeight()) : null;
        IntentNavigationEntry navigationEntry = ((ActionItem) selectedItem.getSecond()).getNavigationEntry();
        Intrinsics.checkNotNull(navigationEntry, "null cannot be cast to non-null type com.disney.wdpro.aligator.IntentNavigationEntry");
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(navigationEntry);
        bVar.withAnimations((NavigationEntry.b) null);
        if (activityOptionsCompatMakeClipRevealAnimation != null) {
            bVar.t(activityOptionsCompatMakeClipRevealAnimation);
        }
        IntentNavigationEntry intentNavigationEntryM = bVar.m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final Function2<View, MotionEvent, Boolean> n0() {
        return new Function2() { // from class: com.disney.wdpro.park.fragments.q
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ActionSheetFragment.o0(this.a, (View) obj, (MotionEvent) obj2));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o0(ActionSheetFragment actionSheetFragment, View view, MotionEvent motionEvent) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        int action = motionEvent.getAction();
        ActionSheetAnimator actionSheetAnimator = null;
        ActionSheetViewModel actionSheetViewModel = null;
        if (action == 0) {
            FrameLayout frameLayout = actionSheetFragment.btnCloseActionSheet;
            if (frameLayout != null && (recyclerView = actionSheetFragment.actionSheetListView) != null) {
                ActionSheetAnimator actionSheetAnimator2 = actionSheetFragment.animator;
                if (actionSheetAnimator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("animator");
                } else {
                    actionSheetAnimator = actionSheetAnimator2;
                }
                actionSheetAnimator.moveUp(frameLayout, recyclerView);
            }
        } else if (action == 1) {
            ActionSheetViewModel actionSheetViewModel2 = actionSheetFragment.actionSheetViewModel;
            if (actionSheetViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            } else {
                actionSheetViewModel = actionSheetViewModel2;
            }
            actionSheetViewModel.closeActionSheet(true);
        }
        return true;
    }

    private final void observeLiveData() {
        ActionSheetViewModel actionSheetViewModel = this.actionSheetViewModel;
        ActionSheetViewModel actionSheetViewModel2 = null;
        if (actionSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            actionSheetViewModel = null;
        }
        actionSheetViewModel.actionSheetModel().observe(this, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.park.fragments.m
            public final void onChanged(Object obj) {
                ActionSheetFragment.p0(this.a, (ActionSheetModel) obj);
            }
        });
        ActionSheetViewModel actionSheetViewModel3 = this.actionSheetViewModel;
        if (actionSheetViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            actionSheetViewModel3 = null;
        }
        actionSheetViewModel3.selectedActionItem().observe(this, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.park.fragments.n
            public final void onChanged(Object obj) {
                ActionSheetFragment.q0(this.a, (Pair) obj);
            }
        });
        ActionSheetViewModel actionSheetViewModel4 = this.actionSheetViewModel;
        if (actionSheetViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
        } else {
            actionSheetViewModel2 = actionSheetViewModel4;
        }
        actionSheetViewModel2.actionSheetClosed().observe(this, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.park.fragments.o
            public final void onChanged(Object obj) {
                ActionSheetFragment.r0(this.a, (Unit) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(ActionSheetFragment actionSheetFragment, ActionSheetModel actionSheetModel) {
        RecyclerView recyclerView;
        ActionSheetAnimator actionSheetAnimator = actionSheetFragment.animator;
        Unit unit = null;
        if (actionSheetAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animator");
            actionSheetAnimator = null;
        }
        actionSheetAnimator.setNumberOfItems(actionSheetModel.getItems().size());
        if (actionSheetModel.getItems().isEmpty()) {
            actionSheetFragment.h0();
        } else {
            FrameLayout frameLayout = actionSheetFragment.btnCloseActionSheet;
            if (frameLayout != null && (recyclerView = actionSheetFragment.actionSheetListView) != null) {
                ActionSheetAnimator actionSheetAnimator2 = actionSheetFragment.animator;
                if (actionSheetAnimator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("animator");
                    actionSheetAnimator2 = null;
                }
                recyclerView.addOnChildAttachStateChangeListener(new OnChildAttachListener(frameLayout, actionSheetAnimator2, actionSheetModel.getItems().size(), actionSheetFragment.animationsListener));
            }
        }
        ActionSheetAdapter actionSheetAdapter = actionSheetFragment.adapter;
        if (actionSheetAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            actionSheetAdapter = null;
        }
        actionSheetAdapter.setActionItems(actionSheetModel.getItems());
        CtaDTO closeCta = actionSheetModel.getCloseCta();
        if (closeCta != null) {
            String title = closeCta.getTitle();
            if (title != null) {
                TextView textView = actionSheetFragment.actionSheetTextCta;
                if (textView != null) {
                    textView.setText(title);
                }
                TextView textView2 = actionSheetFragment.actionSheetTextCta;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                FrameLayout frameLayout2 = actionSheetFragment.btnCloseActionSheet;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
            } else {
                TextView textView3 = actionSheetFragment.actionSheetTextCta;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                FrameLayout frameLayout3 = actionSheetFragment.btnCloseActionSheet;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(8);
                }
            }
            String accessibility = closeCta.getAccessibility();
            if (accessibility != null) {
                com.disney.wdpro.support.util.b.z(actionSheetFragment.btnCloseActionSheet, new String[]{accessibility, actionSheetFragment.l0().c(a7.cb_accessibility_buttonSuffix)});
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        TextView textView4 = actionSheetFragment.actionSheetTextCta;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        FrameLayout frameLayout4 = actionSheetFragment.btnCloseActionSheet;
        if (frameLayout4 != null) {
            frameLayout4.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(ActionSheetFragment actionSheetFragment, Pair pair) {
        if (pair != null) {
            IntentNavigationEntry navigationEntry = ((DynamicActionItem) pair.getSecond()).getNavigationEntry();
            if (navigationEntry instanceof IntentNavigationEntry) {
                navigationEntry = actionSheetFragment.m0(pair);
            } else {
                ActionSheetViewModel actionSheetViewModel = actionSheetFragment.actionSheetViewModel;
                if (actionSheetViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
                    actionSheetViewModel = null;
                }
                ActionSheetViewModel.closeActionSheet$default(actionSheetViewModel, false, 1, null);
            }
            im.b bVar = actionSheetFragment.listener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
                bVar = null;
            }
            bVar.navigate((String) null, navigationEntry);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(ActionSheetFragment actionSheetFragment, Unit unit) {
        actionSheetFragment.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(ActionSheetFragment actionSheetFragment) {
        actionSheetFragment.k0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(ActionSheetFragment actionSheetFragment) {
        RecyclerView recyclerView = actionSheetFragment.actionSheetListView;
        if (recyclerView != null) {
            View childAt = recyclerView != null ? recyclerView.getChildAt(0) : null;
            if (childAt != null) {
                childAt.sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(ActionSheetFragment actionSheetFragment, View view, int i) {
        ActionSheetViewModel actionSheetViewModel = actionSheetFragment.actionSheetViewModel;
        if (actionSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            actionSheetViewModel = null;
        }
        actionSheetViewModel.selectActionItem(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v0(Function2 function2, View view, MotionEvent motionEvent) {
        return ((Boolean) function2.invoke(view, motionEvent)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w0(Function2 function2, View view, MotionEvent motionEvent) {
        return ((Boolean) function2.invoke(view, motionEvent)).booleanValue();
    }

    private final void x0() {
        androidx.fragment.app.r activity = getActivity();
        TabLayout tabLayout = activity != null ? (TabLayout) activity.findViewById(w6.bottomTabBar) : null;
        if (tabLayout == null) {
            tabLayout = null;
        }
        if (tabLayout != null) {
            TabLayout.f tabAt = tabLayout.getTabAt(2);
            View viewE = tabAt != null ? tabAt.e() : null;
            if (viewE != null) {
                viewE.sendAccessibilityEvent(8);
                viewE.sendAccessibilityEvent(8);
            }
        }
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.dash.couchbase.o l0() {
        com.disney.wdpro.dash.couchbase.o oVar = this.parkLibLocalizationUtils;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkLibLocalizationUtils");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        dagger.android.support.a.b(this);
        super.onAttach(context);
        com.google.common.base.s.F(context instanceof im.b, "activity must implement " + im.b.class.getName(), new Object[0]);
        this.listener = (im.b) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("ActionSheetFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "ActionSheetFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ActionSheetFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        this.actionSheetViewModel = (ActionSheetViewModel) androidx.lifecycle.v1.d(this, getViewModelFactory()).a(ActionSheetViewModel.class);
        observeLiveData();
        TraceMachine.exitMethod();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog alertDialogShow = new AlertDialog.Builder(getActivity(), b7.ActionSheetDialog).show();
        alertDialogShow.setCanceledOnTouchOutside(true);
        Window window = alertDialogShow.getWindow();
        Intrinsics.checkNotNull(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        Intrinsics.checkNotNull(alertDialogShow);
        return alertDialogShow;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ActionSheetFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ActionSheetFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(y6.fragment_action_sheet, (ViewGroup) null);
        this.actionSheetListView = viewInflate.findViewById(w6.actionSheetListView);
        this.btnCloseActionSheet = (FrameLayout) viewInflate.findViewById(w6.btnCloseActionSheet);
        this.actionSheetContainer = (FrameLayout) viewInflate.findViewById(w6.actionSheetContainer);
        this.actionSheetTextCta = (TextView) viewInflate.findViewById(w6.action_view_text_cta);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        x0();
    }

    public void onPause() {
        FrameLayout frameLayout;
        super/*androidx.fragment.app.Fragment*/.onPause();
        ActionSheetViewModel actionSheetViewModel = this.actionSheetViewModel;
        if (actionSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            actionSheetViewModel = null;
        }
        if (!actionSheetViewModel.getExecuteDelayedClose() || (frameLayout = this.btnCloseActionSheet) == null) {
            return;
        }
        frameLayout.postDelayed(new Runnable() { // from class: com.disney.wdpro.park.fragments.p
            @Override // java.lang.Runnable
            public final void run() {
                ActionSheetFragment.s0(this.a);
            }
        }, DISMISS_DELAY);
    }

    public void onResume() {
        RecyclerView recyclerView;
        super/*androidx.fragment.app.Fragment*/.onResume();
        RecyclerView recyclerView2 = this.actionSheetListView;
        if (recyclerView2 == null || recyclerView2.getVisibility() != 0 || (recyclerView = this.actionSheetListView) == null) {
            return;
        }
        recyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.park.fragments.l
            @Override // java.lang.Runnable
            public final void run() {
                ActionSheetFragment.t0(this.a);
            }
        }, ACCESSIBILITY_FOCUS_DELAY);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        com.disney.wdpro.support.views.g0 g0Var = new com.disney.wdpro.support.views.g0(getContext(), new com.disney.wdpro.support.views.g0.b() { // from class: com.disney.wdpro.park.fragments.h
            public final void a(View view2, int i) {
                ActionSheetFragment.u0(this.a, view2, i);
            }
        });
        this.animator = new ActionSheetAnimator(getContext());
        ActionSheetAdapter actionSheetAdapter = new ActionSheetAdapter();
        this.adapter = actionSheetAdapter;
        RecyclerView recyclerView = this.actionSheetListView;
        if (recyclerView != null) {
            recyclerView.setAdapter(actionSheetAdapter);
        }
        RecyclerView recyclerView2 = this.actionSheetListView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView3 = this.actionSheetListView;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
        }
        RecyclerView recyclerView4 = this.actionSheetListView;
        if (recyclerView4 != null) {
            recyclerView4.addOnItemTouchListener(g0Var);
        }
        FrameLayout frameLayout = this.btnCloseActionSheet;
        if (frameLayout != null) {
            final Function2<View, MotionEvent, Boolean> function2N0 = n0();
            frameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.park.fragments.j
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return ActionSheetFragment.v0(function2N0, view2, motionEvent);
                }
            });
        }
        FrameLayout frameLayout2 = this.actionSheetContainer;
        if (frameLayout2 != null) {
            final Function2<View, MotionEvent, Boolean> function2N1 = n0();
            frameLayout2.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.park.fragments.k
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return ActionSheetFragment.w0(function2N1, view2, motionEvent);
                }
            });
        }
    }
}
