package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.MMEConstants;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.databinding.RoomInfoBinding;
import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAccessibilityUtils;
import com.disney.wdpro.eservices_ui.databinding.FinderitemRowOlciShowRoomBinding;
import com.disney.wdpro.eservices_ui.databinding.ResortRoomNumberContainerBinding;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.RoomNumberAdapterPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.RoomNumberItem;
import com.disney.wdpro.eservices_ui.resort.ui.animations.HeightResizeAnimation;
import com.disney.wdpro.eservices_ui.resort.utils.DelayedCommand;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \\2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003]^\\B!\b\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u0015J!\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00132\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00132\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b.\u0010/J)\u0010.\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u000200H\u0016¢\u0006\u0004\b.\u00103J!\u00104\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u00102\u001a\u000200H\u0016¢\u0006\u0004\b4\u00105J=\u00109\u001a\u00020\u00132\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u0001062\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u000200H\u0016¢\u0006\u0004\b9\u0010:J-\u0010;\u001a\u00020\u00132\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u0001062\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b=\u0010\u0019J\u000f\u0010>\u001a\u00020\u0013H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0013H\u0016¢\u0006\u0004\b@\u0010?J\u0019\u0010A\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\bA\u0010/J\u0019\u0010B\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bB\u0010\u0019J\u0019\u0010C\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bC\u0010\u0019J\u0019\u0010E\u001a\u00020D2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0013H\u0016¢\u0006\u0004\bG\u0010?J\r\u0010H\u001a\u00020\u0013¢\u0006\u0004\bH\u0010?R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010IR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010JR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010KR\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010UR$\u0010V\u001a\u0004\u0018\u00010D8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[¨\u0006_"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/RoomNumberItem;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortRoomNumberView;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomNumberAdapterPresenter;", "presenter", "Lcom/disney/wdpro/eservices_ui/resort/utils/DelayedCommand$Factory;", "delayedCommandFactory", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomNumberAdapterPresenter;Lcom/disney/wdpro/eservices_ui/resort/utils/DelayedCommand$Factory;)V", "holder", "Lcom/disney/wdpro/eservices_ui/commons/databinding/RoomInfoBinding;", "getRoomInfoBinding", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;)Lcom/disney/wdpro/eservices_ui/commons/databinding/RoomInfoBinding;", "Landroid/view/View;", "viewToFocus", "", "sendAccessibilityEvent", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "parentView", "executeHeightResizeAnimation", "(Landroid/view/ViewGroup;)V", "executeRoomLayoutsAnimations", "updateDividersVisibility", "roomSectionLayout", "displayRoomSectionAnimation", "initializeRoomSectionLayout", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;", MMEConstants.ML_MODEL, "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/RoomNumberItem;)V", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$ResortRoomNumberListener;", "listener", "setListener", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$ResortRoomNumberListener;)V", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "roomDetails", "updateRoomDetails", "(Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;)V", "showCheckBackLaterView", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;)V", "", "roomIndex", "totalRooms", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;II)V", "showCheckBackLaterMultiRoomView", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;I)V", "", "roomNumber", "roomLocation", "showMultiRoomNumberView", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;II)V", "showSingleRoomNumberView", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;)V", "showRoomNumberCTA", "hideRoomNumberCTA", "()V", "showLoading", "hideLoading", "animateLayoutHeightChange", "animateRoomNumberView", "", "isShowingMultipleRooms", "(Landroid/view/ViewGroup;)Z", "onSeeRoomNumberPressed", "retryShowRoomNumber", "Landroid/content/Context;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomNumberAdapterPresenter;", "Lcom/disney/wdpro/eservices_ui/resort/utils/DelayedCommand$Factory;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$ResortRoomNumberListener;", "showRoomNumberButtonContainer", "Landroid/view/View;", "Landroid/widget/Button;", ResortConfigurationModel.SHOW_ROOM_NUMBER_BUTTON_KEY, "Landroid/widget/Button;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "radialLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroid/view/ViewGroup;", "shouldSendAccessibilityEvent", "Ljava/lang/Boolean;", "getShouldSendAccessibilityEvent", "()Ljava/lang/Boolean;", "setShouldSendAccessibilityEvent", "(Ljava/lang/Boolean;)V", "Companion", "ResortRoomNumberListener", "FacilityRoomNumberViewHolder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortRoomNumberAdapter implements com.disney.wdpro.commons.adapter.c<FacilityRoomNumberViewHolder, RoomNumberItem>, ResortRoomNumberView {
    private static final int BASE_PARENT_RESIZE_ANIMATION_DURATION_MILLIS = 200;
    private static final long MULTI_ROOM_ANIMATION_DELAY_MILLIS = 50;
    private static final long MULTI_ROOM_ANIMATION_INITIAL_DELAY = 150;
    private static final long TASK_PERIOD_MILLIS = 1000;

    @NotNull
    private final Context context;

    @NotNull
    private final DelayedCommand.Factory delayedCommandFactory;

    @Nullable
    private ResortRoomNumberListener listener;

    @Nullable
    private ViewGroup parentView;

    @NotNull
    private final RoomNumberAdapterPresenter presenter;

    @Nullable
    private VistaRadialLoader radialLoader;

    @Nullable
    private Boolean shouldSendAccessibilityEvent;

    @Nullable
    private Button showRoomNumberButton;

    @Nullable
    private View showRoomNumberButtonContainer;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\t8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/databinding/ResortRoomNumberContainerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/databinding/ResortRoomNumberContainerBinding;)V", "Landroid/view/ViewGroup;", "getRoomNumberSectionParentLayout", "()Landroid/view/ViewGroup;", "Landroid/widget/LinearLayout;", "roomNumberSectionParentLayout", "Landroid/widget/LinearLayout;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class FacilityRoomNumberViewHolder extends RecyclerView.g0 {

        @NotNull
        private LinearLayout roomNumberSectionParentLayout;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityRoomNumberViewHolder(@NotNull ResortRoomNumberContainerBinding resortRoomNumberContainerBinding) {
            super(resortRoomNumberContainerBinding.getRoot());
            Intrinsics.checkNotNullParameter(resortRoomNumberContainerBinding, "binding");
            LinearLayout linearLayout = resortRoomNumberContainerBinding.resortRoomNumberAndLocationLayoutParent;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "resortRoomNumberAndLocationLayoutParent");
            this.roomNumberSectionParentLayout = linearLayout;
        }

        @NotNull
        public ViewGroup getRoomNumberSectionParentLayout() {
            return this.roomNumberSectionParentLayout;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$ResortRoomNumberListener;", "", "onSeeRoomNumberTap", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ResortRoomNumberListener {
        void onSeeRoomNumberTap();
    }

    @Inject
    public ResortRoomNumberAdapter(@NotNull Context context, @NotNull RoomNumberAdapterPresenter roomNumberAdapterPresenter, @NotNull DelayedCommand.Factory factory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomNumberAdapterPresenter, "presenter");
        Intrinsics.checkNotNullParameter(factory, "delayedCommandFactory");
        this.context = context;
        this.presenter = roomNumberAdapterPresenter;
        this.delayedCommandFactory = factory;
        roomNumberAdapterPresenter.setView(this);
    }

    private final void displayRoomSectionAnimation(View roomSectionLayout) {
        roomSectionLayout.setVisibility(0);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.context, R.anim.room_section_animation);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "loadAnimation(...)");
        roomSectionLayout.startAnimation(animationLoadAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeHeightResizeAnimation(ViewGroup parentView) {
        if (parentView != null) {
            int measuredHeight = parentView.getMeasuredHeight();
            parentView.startAnimation(new HeightResizeAnimation.Builder().setView(parentView).setStartHeight(measuredHeight / parentView.getChildCount()).setTargetHeight(measuredHeight).setDurationMillis(parentView.getChildCount() * 200).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeRoomLayoutsAnimations(ViewGroup parentView) {
        if (parentView != null) {
            DelayedCommand delayedCommandCreateInstance = this.delayedCommandFactory.createInstance(MULTI_ROOM_ANIMATION_DELAY_MILLIS, isShowingMultipleRooms(parentView) ? MULTI_ROOM_ANIMATION_INITIAL_DELAY : 0L);
            int childCount = parentView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                final View childAt = parentView.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                delayedCommandCreateInstance.addReceiver(new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.i
                    public final Object invoke() {
                        return ResortRoomNumberAdapter.executeRoomLayoutsAnimations$lambda$0$0(this.a, childAt);
                    }
                });
            }
            delayedCommandCreateInstance.execute();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeRoomLayoutsAnimations$lambda$0$0(ResortRoomNumberAdapter resortRoomNumberAdapter, View view) {
        resortRoomNumberAdapter.displayRoomSectionAnimation(view);
        return Unit.INSTANCE;
    }

    private final RoomInfoBinding getRoomInfoBinding(FacilityRoomNumberViewHolder holder) {
        RoomInfoBinding roomInfoBindingInflate = RoomInfoBinding.inflate(LayoutInflater.from(this.context), holder != null ? holder.getRoomNumberSectionParentLayout() : null, false);
        Intrinsics.checkNotNullExpressionValue(roomInfoBindingInflate, "inflate(...)");
        return roomInfoBindingInflate;
    }

    private final void initializeRoomSectionLayout(View roomSectionLayout, ViewGroup parentView) {
        if ((parentView != null ? parentView.getParent() : null) != null) {
            roomSectionLayout.setVisibility(4);
        }
    }

    private final void sendAccessibilityEvent(final View viewToFocus) {
        Runnable runnable = new Runnable() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.j
            @Override // java.lang.Runnable
            public final void run() {
                ResortRoomNumberAdapter.sendAccessibilityEvent$lambda$0(viewToFocus, this);
            }
        };
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor(...)");
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(runnable, 1000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendAccessibilityEvent$lambda$0(View view, ResortRoomNumberAdapter resortRoomNumberAdapter) {
        if (view == null || view.isAccessibilityFocused() || !Intrinsics.areEqual(resortRoomNumberAdapter.getShouldSendAccessibilityEvent(), Boolean.TRUE)) {
            return;
        }
        view.sendAccessibilityEvent(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRoomNumberCTA$lambda$0$0(ResortRoomNumberAdapter resortRoomNumberAdapter, View view) {
        resortRoomNumberAdapter.presenter.onShowRoomNumberCTAClicked();
    }

    private final void updateDividersVisibility(ViewGroup parentView) {
        int childCount;
        if (parentView == null || (childCount = parentView.getChildCount()) <= 0) {
            return;
        }
        int i = childCount - 1;
        for (int i2 = 0; i2 < i; i2++) {
            View viewFindViewById = parentView.getChildAt(i2).findViewById(R.id.room_bottom_divider);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        }
        View viewFindViewById2 = parentView.getChildAt(i).findViewById(R.id.room_bottom_divider);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateRoomDetails$lambda$0(ResortRoomNumberAdapter resortRoomNumberAdapter) {
        resortRoomNumberAdapter.presenter.hideLoader();
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void animateLayoutHeightChange(@Nullable final ViewGroup parentView) {
        final ViewTreeObserver viewTreeObserver = parentView != null ? parentView.getViewTreeObserver() : null;
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortRoomNumberAdapter.animateLayoutHeightChange.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnGlobalLayoutListener(this);
                        this.executeHeightResizeAnimation(parentView);
                    }
                }
            });
        }
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void animateRoomNumberView(@Nullable final ViewGroup parentView) {
        updateDividersVisibility(parentView);
        final ViewTreeObserver viewTreeObserver = parentView != null ? parentView.getViewTreeObserver() : null;
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortRoomNumberAdapter.animateRoomNumberView.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnGlobalLayoutListener(this);
                        this.executeRoomLayoutsAnimations(parentView);
                    }
                }
            });
        }
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    @Nullable
    public Boolean getShouldSendAccessibilityEvent() {
        return this.shouldSendAccessibilityEvent;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void hideLoading(@Nullable FacilityRoomNumberViewHolder holder) {
        ViewGroup roomNumberSectionParentLayout;
        VistaRadialLoader vistaRadialLoader = this.radialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        VistaRadialLoader vistaRadialLoader2 = this.radialLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.setVisibility(8);
        }
        if (holder == null || (roomNumberSectionParentLayout = holder.getRoomNumberSectionParentLayout()) == null) {
            return;
        }
        roomNumberSectionParentLayout.removeView(this.showRoomNumberButtonContainer);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void hideRoomNumberCTA() {
        Button button = this.showRoomNumberButton;
        if (button == null || button == null) {
            return;
        }
        button.setVisibility(8);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public boolean isShowingMultipleRooms(@Nullable ViewGroup parentView) {
        return parentView != null && parentView.getChildCount() >= 2;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void onSeeRoomNumberPressed() {
        ResortRoomNumberListener resortRoomNumberListener = this.listener;
        if (resortRoomNumberListener == null || resortRoomNumberListener == null) {
            return;
        }
        resortRoomNumberListener.onSeeRoomNumberTap();
    }

    public final void retryShowRoomNumber() {
        ViewGroup viewGroup = this.parentView;
        if (viewGroup != null) {
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            showRoomNumberCTA(this.parentView);
            this.presenter.onShowRoomNumberCTAClicked();
        }
    }

    public final void setListener(@Nullable ResortRoomNumberListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void setShouldSendAccessibilityEvent(@Nullable Boolean bool) {
        this.shouldSendAccessibilityEvent = bool;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void showCheckBackLaterMultiRoomView(@Nullable FacilityRoomNumberViewHolder holder, int totalRooms) {
        int i = 1;
        if (1 > totalRooms) {
            return;
        }
        while (true) {
            showCheckBackLaterView(holder, i, totalRooms);
            if (i == totalRooms) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void showCheckBackLaterView(@Nullable FacilityRoomNumberViewHolder holder) {
        ViewGroup roomNumberSectionParentLayout;
        RoomInfoBinding roomInfoBinding = getRoomInfoBinding(holder);
        roomInfoBinding.roomNumberLabel.setText(GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.room_number_label)));
        roomInfoBinding.roomNumberValue.setText(GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.room_number_empty)));
        roomInfoBinding.roomLocationValue.setText(GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.room_check_back_label)));
        roomInfoBinding.getRoot().setContentDescription(GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.check_back_later_accessibility)));
        LinearLayout root = roomInfoBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        initializeRoomSectionLayout(root, holder != null ? holder.getRoomNumberSectionParentLayout() : null);
        sendAccessibilityEvent(roomInfoBinding.getRoot());
        if (holder != null && (roomNumberSectionParentLayout = holder.getRoomNumberSectionParentLayout()) != null) {
            roomNumberSectionParentLayout.addView(roomInfoBinding.getRoot());
        }
        roomInfoBinding.roomBottomDivider.setVisibility(8);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void showLoading() {
        VistaRadialLoader vistaRadialLoader = this.radialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, new com.disney.wdpro.support.radial_spinner.i(GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.retrieving_reservation)), (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.SMALL, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("ResortReservationShowRoomNumber", ResortRoomNumberAdapter.class.getName(), t.c.ESERVICES, t.b.PARTIAL, MapsKt.emptyMap()));
            vistaRadialLoader.setVisibility(0);
            vistaRadialLoader.u();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void showMultiRoomNumberView(@Nullable String roomNumber, @Nullable String roomLocation, @Nullable FacilityRoomNumberViewHolder holder, int roomIndex, int totalRooms) {
        ViewGroup roomNumberSectionParentLayout;
        RoomInfoBinding roomInfoBinding = getRoomInfoBinding(holder);
        roomInfoBinding.roomNumberValue.setText(roomNumber);
        roomInfoBinding.roomNumberLabel.setText(GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.room_number_label)));
        roomInfoBinding.roomLocationValue.setText(roomLocation);
        roomInfoBinding.getRoot().setContentDescription(m.e(this.context.getString(R.string.multi_room_assigned_accessibility), new Object[]{CommonAccessibilityUtils.getReadableNumber(roomNumber), roomLocation, Integer.valueOf(roomIndex), Integer.valueOf(totalRooms)}));
        LinearLayout root = roomInfoBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        initializeRoomSectionLayout(root, holder != null ? holder.getRoomNumberSectionParentLayout() : null);
        if (roomIndex == 1) {
            sendAccessibilityEvent(roomInfoBinding.getRoot());
        }
        if (holder == null || (roomNumberSectionParentLayout = holder.getRoomNumberSectionParentLayout()) == null) {
            return;
        }
        roomNumberSectionParentLayout.addView(roomInfoBinding.getRoot());
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void showRoomNumberCTA(@Nullable ViewGroup parentView) {
        Context context;
        FinderitemRowOlciShowRoomBinding finderitemRowOlciShowRoomBindingInflate = FinderitemRowOlciShowRoomBinding.inflate(LayoutInflater.from(this.context), parentView, false);
        Intrinsics.checkNotNullExpressionValue(finderitemRowOlciShowRoomBindingInflate, "inflate(...)");
        this.radialLoader = finderitemRowOlciShowRoomBindingInflate.loaderRooms;
        this.showRoomNumberButtonContainer = finderitemRowOlciShowRoomBindingInflate.finderDetailOlciShowRoom;
        Button button = finderitemRowOlciShowRoomBindingInflate.finderDetailModifyShowRoomNumberButton;
        button.setTypeface(com.disney.wdpro.support.font.a.d(this.context));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ResortRoomNumberAdapter.showRoomNumberCTA$lambda$0$0(this.a, view);
            }
        });
        this.showRoomNumberButton = button;
        button.setText(GlueTextUtilKt.asEServicesGlueText((parentView == null || (context = parentView.getContext()) == null) ? null : context.getString(R.string.show_room_number_button)));
        if (parentView != null) {
            parentView.addView(this.showRoomNumberButtonContainer);
        }
        this.parentView = parentView;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void showSingleRoomNumberView(@Nullable String roomNumber, @Nullable String roomLocation, @Nullable FacilityRoomNumberViewHolder holder) {
        ViewGroup roomNumberSectionParentLayout;
        RoomInfoBinding roomInfoBinding = getRoomInfoBinding(holder);
        roomInfoBinding.roomNumberValue.setText(roomNumber);
        roomInfoBinding.roomLocationValue.setText(roomLocation);
        roomInfoBinding.roomNumberLabel.setText(GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.room_number_label)));
        roomInfoBinding.getRoot().setContentDescription(m.e(this.context.getString(R.string.single_room_assigned_accessibility), new Object[]{CommonAccessibilityUtils.getReadableNumber(roomNumber), roomLocation}));
        LinearLayout root = roomInfoBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        initializeRoomSectionLayout(root, holder != null ? holder.getRoomNumberSectionParentLayout() : null);
        sendAccessibilityEvent(roomInfoBinding.getRoot());
        if (holder == null || (roomNumberSectionParentLayout = holder.getRoomNumberSectionParentLayout()) == null) {
            return;
        }
        roomNumberSectionParentLayout.addView(roomInfoBinding.getRoot());
    }

    public final void updateRoomDetails(@Nullable RoomDetails roomDetails) {
        this.presenter.onUpdateRoomDetails(roomDetails, new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.g
            public final Object invoke() {
                return ResortRoomNumberAdapter.updateRoomDetails$lambda$0(this.a);
            }
        });
    }

    @NotNull
    public FacilityRoomNumberViewHolder onCreateViewHolder(@Nullable ViewGroup parent) {
        ResortRoomNumberContainerBinding resortRoomNumberContainerBindingInflate = ResortRoomNumberContainerBinding.inflate(LayoutInflater.from(parent != null ? parent.getContext() : null), parent, false);
        Intrinsics.checkNotNullExpressionValue(resortRoomNumberContainerBindingInflate, "inflate(...)");
        return new FacilityRoomNumberViewHolder(resortRoomNumberContainerBindingInflate);
    }

    public void onBindViewHolder(@NotNull FacilityRoomNumberViewHolder holder, @NotNull RoomNumberItem model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        if (holder.getRoomNumberSectionParentLayout().getChildCount() == 0) {
            this.presenter.setModelAndHolder(model.getResortReservationModel(), holder);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView
    public void showCheckBackLaterView(@Nullable FacilityRoomNumberViewHolder holder, int roomIndex, int totalRooms) {
        ViewGroup roomNumberSectionParentLayout;
        RoomInfoBinding roomInfoBinding = getRoomInfoBinding(holder);
        roomInfoBinding.roomNumberLabel.setText(GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.room_number_label)));
        roomInfoBinding.roomNumberValue.setText(GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.room_number_empty)));
        roomInfoBinding.roomLocationValue.setText(GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.room_check_back_label)));
        roomInfoBinding.getRoot().setContentDescription(GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.multi_room_check_back_later_accessibility), new Object[]{Integer.valueOf(roomIndex), Integer.valueOf(totalRooms)}));
        LinearLayout root = roomInfoBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        initializeRoomSectionLayout(root, holder != null ? holder.getRoomNumberSectionParentLayout() : null);
        if (roomIndex == 1) {
            sendAccessibilityEvent(roomInfoBinding.getRoot());
        }
        if (holder != null && (roomNumberSectionParentLayout = holder.getRoomNumberSectionParentLayout()) != null) {
            roomNumberSectionParentLayout.addView(roomInfoBinding.getRoot());
        }
        roomInfoBinding.roomBottomDivider.setVisibility(8);
    }
}
