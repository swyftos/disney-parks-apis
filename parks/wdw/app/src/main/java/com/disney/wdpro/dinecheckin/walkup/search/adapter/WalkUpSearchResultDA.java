package com.disney.wdpro.dinecheckin.walkup.search.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.monitor.FinderExtKt;
import com.disney.wdpro.commons.monitor.ImageViewExtKt;
import com.disney.wdpro.commons.monitor.TextViewExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.WalkUpStatus;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInSearchResultLayoutBinding;
import com.disney.wdpro.dinecheckin.dine.KParcelable;
import com.disney.wdpro.dinecheckin.dine.adapter.da.BindableViewHolder;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.google.common.base.p;
import gp.x;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00192\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u001a\u001b\u001c\u0019B\u001b\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ActionListener;", "actionListener", "<init>", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ActionListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ViewHolder;Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "getCopyProvider", "()Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ActionListener;", "getActionListener", "()Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ActionListener;", "Companion", "ViewHolder", "Model", "ActionListener", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpSearchResultDA implements c<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1601;

    @Nullable
    private final ActionListener actionListener;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ActionListener;", "", "onResultCardSelected", "", "item", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "onJoinWalkUpListSelected", "ctaButton", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void onJoinWalkUpListSelected(@NotNull Model item, @NotNull String ctaButton);

        void onResultCardSelected(@NotNull Model item);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0002J\b\u0010\u0012\u001a\u00020\u0007H\u0002J\u0012\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0002¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/BindableViewHolder;", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInSearchResultLayoutBinding;", "binding", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA;Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInSearchResultLayoutBinding;)V", "onBind", "", "item", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "getWaitTimeText", "", "displayWaitTimes", "hideJoinWalkUpCTA", "displayAvailableSection", "hideUnavailableMessage", "displayUnavailableSection", "hideTooFarMessage", "displayOutOfReachSection", "setLocationImage", "imageURL", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends BindableViewHolder<DineCheckInSearchResultLayoutBinding> {
        final /* synthetic */ WalkUpSearchResultDA this$0;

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
        public ViewHolder(@NotNull WalkUpSearchResultDA walkUpSearchResultDA, DineCheckInSearchResultLayoutBinding dineCheckInSearchResultLayoutBinding) {
            super(dineCheckInSearchResultLayoutBinding);
            Intrinsics.checkNotNullParameter(dineCheckInSearchResultLayoutBinding, "binding");
            this.this$0 = walkUpSearchResultDA;
        }

        private final void displayAvailableSection(final Model item) {
            hideUnavailableMessage();
            hideTooFarMessage();
            final Button button = getBinding().joinWalkUpListButton;
            final WalkUpSearchResultDA walkUpSearchResultDA = this.this$0;
            Intrinsics.checkNotNull(button);
            ViewExtKt.setAsVisible(button);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.search.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalkUpSearchResultDA.ViewHolder.displayAvailableSection$lambda$0$0(walkUpSearchResultDA, item, button, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void displayAvailableSection$lambda$0$0(WalkUpSearchResultDA walkUpSearchResultDA, Model model, Button button, View view) {
            ActionListener actionListener = walkUpSearchResultDA.getActionListener();
            if (actionListener != null) {
                actionListener.onJoinWalkUpListSelected(model, button.getText().toString());
            }
        }

        private final void displayOutOfReachSection() {
            hideJoinWalkUpCTA();
            hideUnavailableMessage();
            LinearLayout linearLayout = getBinding().tooFarToJoinLinearLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "tooFarToJoinLinearLayout");
            ViewExtKt.setAsVisible(linearLayout);
            getBinding().tooFarTextView.setText(this.this$0.getCopyProvider().getWalkUpReservationTooFarMessage());
            getBinding().tooFarTextView.setContentDescription(this.this$0.getCopyProvider().getWalkUpReservationTooFarMessageAccessibility());
        }

        private final void displayUnavailableSection() {
            hideJoinWalkUpCTA();
            hideTooFarMessage();
            LinearLayout linearLayout = getBinding().timeWalkUpListTimeLinearLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "timeWalkUpListTimeLinearLayout");
            ViewExtKt.setAsGone(linearLayout);
            TextView textView = getBinding().unavailableTextView;
            WalkUpSearchResultDA walkUpSearchResultDA = this.this$0;
            Intrinsics.checkNotNull(textView);
            ViewExtKt.setAsVisible(textView);
            textView.setText(walkUpSearchResultDA.getCopyProvider().getWalkUpReservationUnavailableMessage());
            textView.setContentDescription(walkUpSearchResultDA.getCopyProvider().getWalkUpReservationUnavailableMessageAccessibility());
        }

        private final void displayWaitTimes(Model item) {
            LinearLayout linearLayout = getBinding().timeWalkUpListTimeLinearLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "timeWalkUpListTimeLinearLayout");
            ViewExtKt.setAsVisible(linearLayout);
            TextView textView = getBinding().minutesWalkUpListTimeTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "minutesWalkUpListTimeTextView");
            TextViewExtKt.setTextWithVisibility(textView, getWaitTimeText(item));
        }

        private final String getWaitTimeText(Model item) {
            p waitMinutes;
            WaitTimeStatus waitTimeStatus = item.getWaitTimeStatus();
            if (waitTimeStatus == null || (waitMinutes = waitTimeStatus.getWaitMinutes()) == null) {
                return null;
            }
            return this.this$0.getCopyProvider().formatMin(String.valueOf(waitMinutes.c()));
        }

        private final void hideJoinWalkUpCTA() {
            Button button = getBinding().joinWalkUpListButton;
            Intrinsics.checkNotNullExpressionValue(button, "joinWalkUpListButton");
            ViewExtKt.setAsGone(button);
        }

        private final void hideTooFarMessage() {
            LinearLayout linearLayout = getBinding().tooFarToJoinLinearLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "tooFarToJoinLinearLayout");
            ViewExtKt.setAsGone(linearLayout);
        }

        private final void hideUnavailableMessage() {
            TextView textView = getBinding().unavailableTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "unavailableTextView");
            ViewExtKt.setAsGone(textView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(WalkUpSearchResultDA walkUpSearchResultDA, Model model, View view) {
            ActionListener actionListener = walkUpSearchResultDA.getActionListener();
            if (actionListener != null) {
                actionListener.onResultCardSelected(model);
            }
        }

        private final void setLocationImage(String imageURL) {
            if (imageURL == null || imageURL.length() <= 0) {
                ImageView imageView = getBinding().ivDineSearchResultReservationImage;
                Intrinsics.checkNotNullExpressionValue(imageView, "ivDineSearchResultReservationImage");
                ImageViewExtKt.loadRoundedImageFromDrawable(imageView, R.drawable.default_avatar);
            } else {
                ImageView imageView2 = getBinding().ivDineSearchResultReservationImage;
                Intrinsics.checkNotNullExpressionValue(imageView2, "ivDineSearchResultReservationImage");
                ImageViewExtKt.loadRoundedImageFromUrl(imageView2, imageURL);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void onBind(@NotNull final Model item) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(item, "item");
            x finderItem = item.getFinderItem();
            getBinding().tvDineSearchResultRestaurantName.setText(finderItem.getName());
            TextView textView = getBinding().tvDineSearchResultRestaurantPark;
            Intrinsics.checkNotNullExpressionValue(textView, "tvDineSearchResultRestaurantPark");
            TextViewExtKt.setTextWithVisibility(textView, FinderExtKt.getAncestorParkOrEmpty(finderItem));
            TextView textView2 = getBinding().tvDineSearchResultRestaurantLocation;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvDineSearchResultRestaurantLocation");
            TextViewExtKt.setTextWithVisibility(textView2, FinderExtKt.getAncestorLandOrEmpty(finderItem));
            setLocationImage(finderItem.getSmallImageUrl());
            View view = ((RecyclerView.g0) this).itemView;
            final WalkUpSearchResultDA walkUpSearchResultDA = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.search.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WalkUpSearchResultDA.ViewHolder.onBind$lambda$0(walkUpSearchResultDA, item, view2);
                }
            });
            int i = WhenMappings.$EnumSwitchMapping$0[item.getStatus().ordinal()];
            if (i == 1) {
                displayWaitTimes(item);
                displayAvailableSection(item);
            } else if (i == 2) {
                displayUnavailableSection();
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                displayWaitTimes(item);
                displayOutOfReachSection();
            }
        }
    }

    @Inject
    public WalkUpSearchResultDA(@NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @Nullable ActionListener actionListener) {
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        this.copyProvider = dineCheckInCopyProvider;
        this.actionListener = actionListener;
    }

    @Nullable
    public final ActionListener getActionListener() {
        return this.actionListener;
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
        DineCheckInSearchResultLayoutBinding dineCheckInSearchResultLayoutBindingInflate = DineCheckInSearchResultLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(dineCheckInSearchResultLayoutBindingInflate, "inflate(...)");
        return new ViewHolder(this, dineCheckInSearchResultLayoutBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.onBind(item);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001%B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "Lcom/disney/wdpro/dinecheckin/dine/KParcelable;", "Lcom/disney/wdpro/commons/adapter/g;", "Lgp/x;", "finderItem", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "waitTimeStatus", "Lcom/disney/wdpro/dinecheckin/WalkUpStatus;", EventConstantsKt.CHECK_IN_STATUS, "<init>", "(Lgp/x;Lcom/disney/wdpro/facility/model/WaitTimeStatus;Lcom/disney/wdpro/dinecheckin/WalkUpStatus;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "getViewType", "()I", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lgp/x;", "getFinderItem", "()Lgp/x;", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "getWaitTimeStatus", "()Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "Lcom/disney/wdpro/dinecheckin/WalkUpStatus;", "getStatus", "()Lcom/disney/wdpro/dinecheckin/WalkUpStatus;", "", "headerSection", "Ljava/lang/String;", "getHeaderSection", "()Ljava/lang/String;", "setHeaderSection", "(Ljava/lang/String;)V", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWalkUpSearchResultDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpSearchResultDA.kt\ncom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model\n+ 2 ParcelableExt.kt\ncom/disney/wdpro/dinecheckin/ext/ParcelableExtKt\n*L\n1#1,179:1\n12#2,4:180\n*S KotlinDebug\n*F\n+ 1 WalkUpSearchResultDA.kt\ncom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model\n*L\n166#1:180,4\n*E\n"})
    public static final class Model implements KParcelable, g {

        @NotNull
        private final x finderItem;

        @NotNull
        private String headerSection;

        @NotNull
        private final WalkUpStatus status;

        @Nullable
        private final WaitTimeStatus waitTimeStatus;
        public static final int $stable = 8;

        @JvmField
        @NotNull
        public static final Parcelable.Creator<Model> CREATOR = new Parcelable.Creator<Model>() { // from class: com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA$Model$special$$inlined$parcelableCreator$1
            @Override // android.os.Parcelable.Creator
            public WalkUpSearchResultDA.Model createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new WalkUpSearchResultDA.Model(source);
            }

            @Override // android.os.Parcelable.Creator
            public WalkUpSearchResultDA.Model[] newArray(int size) {
                return new WalkUpSearchResultDA.Model[size];
            }
        };

        public Model(@NotNull x xVar, @Nullable WaitTimeStatus waitTimeStatus, @NotNull WalkUpStatus walkUpStatus) {
            Intrinsics.checkNotNullParameter(xVar, "finderItem");
            Intrinsics.checkNotNullParameter(walkUpStatus, EventConstantsKt.CHECK_IN_STATUS);
            this.finderItem = xVar;
            this.waitTimeStatus = waitTimeStatus;
            this.status = walkUpStatus;
            this.headerSection = "";
        }

        @NotNull
        public final x getFinderItem() {
            return this.finderItem;
        }

        @NotNull
        public final String getHeaderSection() {
            return this.headerSection;
        }

        @NotNull
        public final WalkUpStatus getStatus() {
            return this.status;
        }

        public int getViewType() {
            return 1601;
        }

        @Nullable
        public final WaitTimeStatus getWaitTimeStatus() {
            return this.waitTimeStatus;
        }

        public final void setHeaderSection(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.headerSection = str;
        }

        @Override // com.disney.wdpro.dinecheckin.dine.KParcelable, android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeSerializable(this.finderItem);
            parcel.writeSerializable(this.waitTimeStatus);
            parcel.writeSerializable(this.status);
        }

        public /* synthetic */ Model(x xVar, WaitTimeStatus waitTimeStatus, WalkUpStatus walkUpStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(xVar, (i & 2) != 0 ? null : waitTimeStatus, (i & 4) != 0 ? WalkUpStatus.UNAVAILABLE : walkUpStatus);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Model(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            x serializable = parcel.readSerializable();
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FinderItem");
            WaitTimeStatus serializable2 = parcel.readSerializable();
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.disney.wdpro.facility.model.WaitTimeStatus");
            Serializable serializable3 = parcel.readSerializable();
            Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.WalkUpStatus");
            this(serializable, serializable2, (WalkUpStatus) serializable3);
        }
    }
}
