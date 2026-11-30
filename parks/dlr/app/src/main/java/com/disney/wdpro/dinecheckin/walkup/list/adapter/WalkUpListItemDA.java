package com.disney.wdpro.dinecheckin.walkup.list.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.monitor.ImageViewExtKt;
import com.disney.wdpro.commons.monitor.TextViewExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.WalkUpStatus;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInWalkUpListItemBinding;
import com.disney.wdpro.dinecheckin.dine.adapter.da.BindableViewHolder;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.google.common.base.p;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00192\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u001a\u001b\u001c\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Actions;", "actions", "<init>", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Actions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$ViewHolder;Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;)V", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "getCopyProvider", "()Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Actions;", "getActions", "()Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Actions;", "Companion", "ViewHolder", "Model", "Actions", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpListItemDA implements c<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1401;

    @NotNull
    private final Actions actions;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Actions;", "", "onRestaurantClicked", "", "model", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;", "onJoinWalkUpListClicked", "ctaButton", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onJoinWalkUpListClicked(@NotNull Model model, @NotNull String ctaButton);

        void onRestaurantClicked(@NotNull Model model);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0002J\u0012\u0010\u0010\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0002¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/BindableViewHolder;", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInWalkUpListItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA;Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInWalkUpListItemBinding;)V", "onBind", "", "item", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;", "displayWaitTimes", "getWaitTimeText", "", "displayUnavailableSection", "hideTooFarMessage", "displayTooFarMessage", "setLocationImage", "imageURL", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends BindableViewHolder<DineCheckInWalkUpListItemBinding> {
        final /* synthetic */ WalkUpListItemDA this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WalkUpStatus.values().length];
                try {
                    iArr[WalkUpStatus.AVAILABLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WalkUpStatus.UNAVAILABLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WalkUpStatus.OUT_OF_REACH.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull WalkUpListItemDA walkUpListItemDA, DineCheckInWalkUpListItemBinding dineCheckInWalkUpListItemBinding) {
            super(dineCheckInWalkUpListItemBinding);
            Intrinsics.checkNotNullParameter(dineCheckInWalkUpListItemBinding, "binding");
            this.this$0 = walkUpListItemDA;
        }

        private final void displayTooFarMessage() {
            Button button = getBinding().joinWalkUpListButton;
            Intrinsics.checkNotNullExpressionValue(button, "joinWalkUpListButton");
            ViewExtKt.setAsGone(button);
            TextView textView = getBinding().unavailableTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "unavailableTextView");
            ViewExtKt.setAsGone(textView);
            ConstraintLayout constraintLayout = getBinding().tooFarViewGroup;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "tooFarViewGroup");
            ViewExtKt.setAsVisible(constraintLayout);
            TextView textView2 = getBinding().tooFarIcon;
            Intrinsics.checkNotNullExpressionValue(textView2, "tooFarIcon");
            ViewExtKt.setAsVisible(textView2);
            TextView textView3 = getBinding().tooFarTextView;
            Intrinsics.checkNotNullExpressionValue(textView3, "tooFarTextView");
            ViewExtKt.setAsVisible(textView3);
            getBinding().tooFarTextView.setText(this.this$0.getCopyProvider().getWalkUpReservationTooFarMessage());
            getBinding().tooFarTextView.setContentDescription(this.this$0.getCopyProvider().getWalkUpReservationTooFarMessageAccessibility());
        }

        private final void displayUnavailableSection() {
            hideTooFarMessage();
            TextView textView = getBinding().partySizeTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "partySizeTextView");
            ViewExtKt.setAsGone(textView);
            Button button = getBinding().joinWalkUpListButton;
            Intrinsics.checkNotNullExpressionValue(button, "joinWalkUpListButton");
            ViewExtKt.setAsGone(button);
            TextView textView2 = getBinding().waitTimeLabelTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "waitTimeLabelTextView");
            ViewExtKt.setAsGone(textView2);
            TextView textView3 = getBinding().waitTimeTextView;
            Intrinsics.checkNotNullExpressionValue(textView3, "waitTimeTextView");
            ViewExtKt.setAsGone(textView3);
            TextView textView4 = getBinding().unavailableTextView;
            Intrinsics.checkNotNullExpressionValue(textView4, "unavailableTextView");
            ViewExtKt.setAsVisible(textView4);
            getBinding().unavailableTextView.setText(this.this$0.getCopyProvider().getWalkUpReservationUnavailableMessage());
            getBinding().unavailableTextView.setContentDescription(this.this$0.getCopyProvider().getWalkUpReservationUnavailableMessageAccessibility());
        }

        private final void displayWaitTimes(Model item) {
            TextView textView = getBinding().waitTimeLabelTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "waitTimeLabelTextView");
            ViewExtKt.setAsVisible(textView);
            TextView textView2 = getBinding().waitTimeTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "waitTimeTextView");
            ViewExtKt.setAsVisible(textView2);
            TextView textView3 = getBinding().waitTimeTextView;
            String waitTimeLabel = item.getWaitTimeLabel();
            if (waitTimeLabel.length() == 0) {
                waitTimeLabel = getWaitTimeText(item);
            }
            textView3.setText(waitTimeLabel);
            TextView textView4 = getBinding().partySizeTextView;
            Intrinsics.checkNotNullExpressionValue(textView4, "partySizeTextView");
            TextViewExtKt.setTextWithVisibility(textView4, item.getPartySizeDisclaimer());
        }

        private final String getWaitTimeText(Model item) {
            p waitMinutes;
            String min;
            WaitTimeStatus waitTimeStatus = item.getWaitTimeStatus();
            return (waitTimeStatus == null || (waitMinutes = waitTimeStatus.getWaitMinutes()) == null || (min = this.this$0.getCopyProvider().formatMin(String.valueOf(waitMinutes.c()))) == null) ? "" : min;
        }

        private final void hideTooFarMessage() {
            ConstraintLayout constraintLayout = getBinding().tooFarViewGroup;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "tooFarViewGroup");
            ViewExtKt.setAsGone(constraintLayout);
            TextView textView = getBinding().tooFarIcon;
            Intrinsics.checkNotNullExpressionValue(textView, "tooFarIcon");
            ViewExtKt.setAsGone(textView);
            TextView textView2 = getBinding().tooFarTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "tooFarTextView");
            ViewExtKt.setAsGone(textView2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(WalkUpListItemDA walkUpListItemDA, Model model, View view) {
            walkUpListItemDA.getActions().onRestaurantClicked(model);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$1(WalkUpListItemDA walkUpListItemDA, Model model, ViewHolder viewHolder, View view) {
            walkUpListItemDA.getActions().onJoinWalkUpListClicked(model, viewHolder.getBinding().joinWalkUpListButton.getText().toString());
        }

        private final void setLocationImage(String imageURL) {
            if (imageURL == null || imageURL.length() <= 0) {
                ImageView imageView = getBinding().locationImage;
                Intrinsics.checkNotNullExpressionValue(imageView, "locationImage");
                ImageViewExtKt.loadRoundedImageFromDrawable(imageView, R.drawable.default_avatar);
            } else {
                ImageView imageView2 = getBinding().locationImage;
                Intrinsics.checkNotNullExpressionValue(imageView2, "locationImage");
                ImageViewExtKt.loadRoundedImageFromUrl(imageView2, imageURL);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void onBind(@NotNull final Model item) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(item, "item");
            getBinding().locationNameTextView.setText(item.getLocationName());
            getBinding().landParkTextView.setText(item.getLandPark());
            getBinding().facetStringTextView.setText(item.getFacetString());
            ConstraintLayout root = getBinding().getRoot();
            final WalkUpListItemDA walkUpListItemDA = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.list.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalkUpListItemDA.ViewHolder.onBind$lambda$0(walkUpListItemDA, item, view);
                }
            });
            setLocationImage(item.getImageUrl());
            int i = WhenMappings.$EnumSwitchMapping$0[item.getStatus().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    displayUnavailableSection();
                    return;
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    displayWaitTimes(item);
                    displayTooFarMessage();
                    return;
                }
            }
            displayWaitTimes(item);
            Button button = getBinding().joinWalkUpListButton;
            Intrinsics.checkNotNullExpressionValue(button, "joinWalkUpListButton");
            ViewExtKt.setAsVisible(button);
            Button button2 = getBinding().joinWalkUpListButton;
            final WalkUpListItemDA walkUpListItemDA2 = this.this$0;
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.list.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalkUpListItemDA.ViewHolder.onBind$lambda$1(walkUpListItemDA2, item, this, view);
                }
            });
            TextView textView = getBinding().unavailableTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "unavailableTextView");
            ViewExtKt.setAsGone(textView);
            hideTooFarMessage();
        }
    }

    @Inject
    public WalkUpListItemDA(@NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull Actions actions) {
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.copyProvider = dineCheckInCopyProvider;
        this.actions = actions;
    }

    @NotNull
    public final Actions getActions() {
        return this.actions;
    }

    @NotNull
    public final DineCheckInCopyProvider getCopyProvider() {
        return this.copyProvider;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DineCheckInWalkUpListItemBinding dineCheckInWalkUpListItemBindingInflate = DineCheckInWalkUpListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(dineCheckInWalkUpListItemBindingInflate, "inflate(...)");
        return new ViewHolder(this, dineCheckInWalkUpListItemBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.onBind(item);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b#\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "locationName", "landPark", "facetString", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "waitTimeStatus", "waitTimeLabel", "partySizeDisclaimer", "Lcom/disney/wdpro/dinecheckin/WalkUpStatus;", EventConstantsKt.CHECK_IN_STATUS, "imageUrl", "headerSection", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/WaitTimeStatus;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/WalkUpStatus;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getLocationName", "getLandPark", "getFacetString", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "getWaitTimeStatus", "()Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "getWaitTimeLabel", "getPartySizeDisclaimer", "Lcom/disney/wdpro/dinecheckin/WalkUpStatus;", "getStatus", "()Lcom/disney/wdpro/dinecheckin/WalkUpStatus;", "getImageUrl", "getHeaderSection", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {
        public static final int $stable = 8;

        @NotNull
        private final String facetString;

        @NotNull
        private final String facilityId;

        @NotNull
        private final String headerSection;

        @Nullable
        private final String imageUrl;

        @NotNull
        private final String landPark;

        @NotNull
        private final String locationName;

        @NotNull
        private final String partySizeDisclaimer;

        @NotNull
        private final WalkUpStatus status;

        @NotNull
        private final String waitTimeLabel;

        @Nullable
        private final WaitTimeStatus waitTimeStatus;

        public Model(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable WaitTimeStatus waitTimeStatus, @NotNull String str5, @NotNull String str6, @NotNull WalkUpStatus walkUpStatus, @Nullable String str7, @NotNull String str8) {
            Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
            Intrinsics.checkNotNullParameter(str2, "locationName");
            Intrinsics.checkNotNullParameter(str3, "landPark");
            Intrinsics.checkNotNullParameter(str4, "facetString");
            Intrinsics.checkNotNullParameter(str5, "waitTimeLabel");
            Intrinsics.checkNotNullParameter(str6, "partySizeDisclaimer");
            Intrinsics.checkNotNullParameter(walkUpStatus, EventConstantsKt.CHECK_IN_STATUS);
            Intrinsics.checkNotNullParameter(str8, "headerSection");
            this.facilityId = str;
            this.locationName = str2;
            this.landPark = str3;
            this.facetString = str4;
            this.waitTimeStatus = waitTimeStatus;
            this.waitTimeLabel = str5;
            this.partySizeDisclaimer = str6;
            this.status = walkUpStatus;
            this.imageUrl = str7;
            this.headerSection = str8;
        }

        @NotNull
        public final String getFacetString() {
            return this.facetString;
        }

        @NotNull
        public final String getFacilityId() {
            return this.facilityId;
        }

        @NotNull
        public final String getHeaderSection() {
            return this.headerSection;
        }

        @Nullable
        public final String getImageUrl() {
            return this.imageUrl;
        }

        @NotNull
        public final String getLandPark() {
            return this.landPark;
        }

        @NotNull
        public final String getLocationName() {
            return this.locationName;
        }

        @NotNull
        public final String getPartySizeDisclaimer() {
            return this.partySizeDisclaimer;
        }

        @NotNull
        public final WalkUpStatus getStatus() {
            return this.status;
        }

        public int getViewType() {
            return 1401;
        }

        @NotNull
        public final String getWaitTimeLabel() {
            return this.waitTimeLabel;
        }

        @Nullable
        public final WaitTimeStatus getWaitTimeStatus() {
            return this.waitTimeStatus;
        }

        public /* synthetic */ Model(String str, String str2, String str3, String str4, WaitTimeStatus waitTimeStatus, String str5, String str6, WalkUpStatus walkUpStatus, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i & 16) != 0 ? null : waitTimeStatus, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? WalkUpStatus.UNAVAILABLE : walkUpStatus, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? "" : str8);
        }
    }
}
