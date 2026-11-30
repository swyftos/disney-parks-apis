package com.disney.wdpro.eservices_ui.olci.ui.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.databinding.ViewTimeSlideBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.TimeAccessibilityActions;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.TimeAccessibilityDelegate;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.TimeSliderItem;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \b\u0007\u0018\u0000 N2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0006OPQRSNB\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u00060\u0002R\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J#\u0010'\u001a\u00020\r2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010&\u001a\u00020\u0010H\u0016¢\u0006\u0004\b'\u0010(J#\u0010,\u001a\u00060\u0002R\u00020\u00002\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010\u001bJ\u001d\u00102\u001a\u00020\r2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/H\u0007¢\u0006\u0004\b2\u00103J\u0017\u0010\u0015\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b\u0015\u00106J\u0017\u00107\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b7\u00106J\u000f\u00108\u001a\u00020\rH\u0016¢\u0006\u0004\b8\u0010\u0019J\u000f\u00109\u001a\u00020\rH\u0016¢\u0006\u0004\b9\u0010\u0019J\u000f\u0010:\u001a\u00020\rH\u0016¢\u0006\u0004\b:\u0010\u0019J\u000f\u0010;\u001a\u00020\rH\u0016¢\u0006\u0004\b;\u0010\u0019J\u0017\u0010=\u001a\u00020\r2\u0006\u0010<\u001a\u00020\u001eH\u0016¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010@R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010AR\u0016\u0010\u0017\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010BR\u0016\u0010C\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010BR\u001c\u0010D\u001a\b\u0012\u0004\u0012\u0002000/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010FR\u0017\u0010G\u001a\u00020\u00108\u0007¢\u0006\f\n\u0004\bG\u0010B\u001a\u0004\bH\u0010\u001bR\u0016\u0010I\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010BR\u0016\u0010J\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0011\u0010M\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bL\u0010\u001b¨\u0006T"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/TimeAccessibilityActions;", "Landroid/content/Context;", "context", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/TimeAccessibilityDelegate;", "timeAccessibilityDelegate", "<init>", "(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView;Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/TimeAccessibilityDelegate;)V", "viewHolder", "", "initAccessibility", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeHolder;)V", "", "index", "", "indexTagExists", "(I)Z", "scrollToItem", "(I)V", "selectedIndex", "focusAccessibilityItem", "()V", "calculateOffset", "()I", "calculateOffsetForFirstLoad", "(I)I", "Landroid/view/View;", "view", "getPreviousTimeVisiblePart", "(Landroid/view/View;)I", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeSliderAdapterListener;", "listener", "setListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeSliderAdapterListener;)V", "position", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeHolder;", "getItemCount", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItem;", "items", "setItems", "(Ljava/util/List;)V", "", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "selectTime", "goToLastItem", "goToFirstItem", "goToSelectedItemWithIndex", "goToResortStandardTime", "host", "goToNextItem", "(Landroid/view/View;)V", "Landroid/content/Context;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/TimeAccessibilityDelegate;", "I", "defaultIndex", "timeSliderItems", "Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeSliderAdapterListener;", "timeHolderResourceId", "getTimeHolderResourceId", "focusView", "firstLoad", "Z", "getPreviousSelectedIndex", "previousSelectedIndex", "Companion", "Interval", "AccessibilityPosition", "TimeSliderAdapterListener", "TimeHolder", "TimeSliderScrollListener", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeSliderAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSliderAdapter.kt\ncom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,311:1\n1869#2,2:312\n1869#2,2:314\n*S KotlinDebug\n*F\n+ 1 TimeSliderAdapter.kt\ncom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter\n*L\n158#1:312,2\n174#1:314,2\n*E\n"})
public final class TimeSliderAdapter extends RecyclerView.h<TimeHolder> implements TimeAccessibilityActions {
    private static final float PREVIOUS_TIME_VISIBILITY_PERCENTAGE = 0.75f;
    private static final int UNDEFINED_POSITION = -1;

    @NotNull
    private final Context context;
    private int defaultIndex;
    private boolean firstLoad;
    private int focusView;

    @Nullable
    private TimeSliderAdapterListener listener;

    @NotNull
    private final RecyclerView recycler;
    private int selectedIndex;

    @NotNull
    private final TimeAccessibilityDelegate timeAccessibilityDelegate;
    private final int timeHolderResourceId;

    @NotNull
    private List<? extends TimeSliderItem> timeSliderItems;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$AccessibilityPosition;", "", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface AccessibilityPosition {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int FIRST_ITEM = 0;
        public static final int LAST_ITEM = 34;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$AccessibilityPosition$Companion;", "", "<init>", "()V", "FIRST_ITEM", "", "LAST_ITEM", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int FIRST_ITEM = 0;
            public static final int LAST_ITEM = 34;

            private Companion() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$Interval;", "", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Interval {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int FIFTEEN_MINUTES = 15;
        public static final int FIVE_MINUTES = 5;
        public static final int TEN_MINUTES = 10;
        public static final int THIRTY_MINUTES = 30;
        public static final int TWENTY_MINUTES = 20;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$Interval$Companion;", "", "<init>", "()V", "FIVE_MINUTES", "", "TEN_MINUTES", "FIFTEEN_MINUTES", "TWENTY_MINUTES", "THIRTY_MINUTES", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int FIFTEEN_MINUTES = 15;
            public static final int FIVE_MINUTES = 5;
            public static final int TEN_MINUTES = 10;
            public static final int THIRTY_MINUTES = 30;
            public static final int TWENTY_MINUTES = 20;

            private Companion() {
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View$OnClickListener;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ViewTimeSlideBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/ViewTimeSlideBinding;)V", "Landroid/view/View;", "v", "", "onClick", "(Landroid/view/View;)V", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ViewTimeSlideBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/ViewTimeSlideBinding;", "Landroid/widget/Button;", "timeSelector", "Landroid/widget/Button;", "getTimeSelector", "()Landroid/widget/Button;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TimeHolder extends RecyclerView.g0 implements View.OnClickListener {

        @NotNull
        private final ViewTimeSlideBinding binding;
        final /* synthetic */ TimeSliderAdapter this$0;

        @NotNull
        private final Button timeSelector;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimeHolder(@NotNull TimeSliderAdapter timeSliderAdapter, ViewTimeSlideBinding viewTimeSlideBinding) {
            super(viewTimeSlideBinding.getRoot());
            Intrinsics.checkNotNullParameter(viewTimeSlideBinding, "binding");
            this.this$0 = timeSliderAdapter;
            this.binding = viewTimeSlideBinding;
            AppCompatButton appCompatButton = viewTimeSlideBinding.modifyTimeButton;
            Intrinsics.checkNotNullExpressionValue(appCompatButton, "modifyTimeButton");
            this.timeSelector = appCompatButton;
            ((RecyclerView.g0) this).itemView.setOnClickListener(this);
            appCompatButton.setOnClickListener(this);
        }

        @NotNull
        public final ViewTimeSlideBinding getBinding() {
            return this.binding;
        }

        @NotNull
        public final Button getTimeSelector() {
            return this.timeSelector;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            if (this.this$0.selectedIndex != -1) {
                ((TimeSliderItem) this.this$0.timeSliderItems.get(this.this$0.selectedIndex)).setSelected(false);
            }
            this.this$0.selectedIndex = getBindingAdapterPosition();
            TimeSliderItem timeSliderItem = (TimeSliderItem) this.this$0.timeSliderItems.get(this.this$0.selectedIndex);
            timeSliderItem.setSelected(true);
            v.announceForAccessibility("");
            TimeSliderAdapter timeSliderAdapter = this.this$0;
            timeSliderAdapter.notifyItemRangeChanged(0, timeSliderAdapter.timeSliderItems.size());
            TimeSliderAdapterListener timeSliderAdapterListener = this.this$0.listener;
            if (timeSliderAdapterListener != null) {
                timeSliderAdapterListener.onTimeClicked(timeSliderItem);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeSliderAdapterListener;", "", "onTimeClicked", "", "item", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItem;", "onAccessibilityTimeClicked", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TimeSliderAdapterListener {
        void onAccessibilityTimeClicked();

        void onTimeClicked(@Nullable TimeSliderItem item);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeSliderScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$v;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class TimeSliderScrollListener extends RecyclerView.v {
        public TimeSliderScrollListener() {
            TimeSliderAdapter.this.recycler.addOnScrollListener(TimeSliderAdapter.this.new TimeSliderScrollListener());
        }

        public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            if (TimeSliderAdapter.this.focusView == -1 || recyclerView.findViewHolderForAdapterPosition(TimeSliderAdapter.this.focusView) == null) {
                return;
            }
            if (TimeSliderAdapter.this.focusView == 0) {
                recyclerView.findViewWithTag(0).sendAccessibilityEvent(8);
                recyclerView.findViewWithTag(0).sendAccessibilityEvent(32768);
            } else if (TimeSliderAdapter.this.focusView == 34 && !TimeSliderAdapter.this.firstLoad) {
                recyclerView.findViewWithTag(34).sendAccessibilityEvent(8);
                recyclerView.findViewWithTag(34).sendAccessibilityEvent(32768);
            }
            TimeSliderAdapter.this.focusView = -1;
        }
    }

    public TimeSliderAdapter(@NotNull Context context, @NotNull RecyclerView recyclerView, @NotNull TimeAccessibilityDelegate timeAccessibilityDelegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recyclerView, "recycler");
        Intrinsics.checkNotNullParameter(timeAccessibilityDelegate, "timeAccessibilityDelegate");
        this.context = context;
        this.recycler = recyclerView;
        this.timeAccessibilityDelegate = timeAccessibilityDelegate;
        this.selectedIndex = -1;
        this.defaultIndex = -1;
        this.timeSliderItems = CollectionsKt.emptyList();
        this.timeHolderResourceId = R.layout.view_time_slide;
        this.focusView = -1;
        this.firstLoad = true;
    }

    private final int calculateOffset() {
        ViewGroup.LayoutParams layoutParams = this.recycler.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return (this.recycler.getPaddingLeft() + this.recycler.getPaddingRight()) - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
    }

    private final int calculateOffsetForFirstLoad(int index) {
        if (index > 0) {
            index--;
        }
        RecyclerView.q layoutManager = this.recycler.getLayoutManager();
        return getPreviousTimeVisiblePart(layoutManager != null ? layoutManager.findViewByPosition(index) : null);
    }

    private final void focusAccessibilityItem() {
        LinearLayoutManager layoutManager = this.recycler.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(this.focusView, calculateOffset());
        }
    }

    private final int getPreviousTimeVisiblePart(View view) {
        if (view != null) {
            return (int) (view.getMeasuredWidth() * PREVIOUS_TIME_VISIBILITY_PERCENTAGE);
        }
        return 0;
    }

    private final boolean indexTagExists(int index) {
        return this.recycler.findViewWithTag(Integer.valueOf(index)) != null;
    }

    private final void initAccessibility(TimeHolder viewHolder) {
        Object systemService = ((RecyclerView.g0) viewHolder).itemView.getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            r0.n0(((RecyclerView.g0) viewHolder).itemView, this.timeAccessibilityDelegate);
        }
    }

    private final void scrollToItem(int index) {
        LinearLayoutManager layoutManager = this.recycler.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(index, calculateOffsetForFirstLoad(index));
        }
    }

    private final void selectedIndex(int selectedIndex) {
        if (selectedIndex == 0) {
            this.recycler.scrollToPosition(selectedIndex);
        } else {
            this.recycler.scrollToPosition(selectedIndex - 1);
        }
    }

    public int getItemCount() {
        return this.timeSliderItems.size();
    }

    public final int getPreviousSelectedIndex() {
        int i = this.selectedIndex;
        return i > 0 ? i - 1 : i;
    }

    public final int getTimeHolderResourceId() {
        return this.timeHolderResourceId;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.TimeAccessibilityActions
    public void goToFirstItem() {
        this.focusView = 0;
        focusAccessibilityItem();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.TimeAccessibilityActions
    public void goToLastItem() {
        this.focusView = 34;
        focusAccessibilityItem();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.TimeAccessibilityActions
    public void goToNextItem(@NotNull View host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.focusView = this.recycler.getChildAdapterPosition(host);
        focusAccessibilityItem();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.TimeAccessibilityActions
    public void goToResortStandardTime() {
        TimeSliderAdapterListener timeSliderAdapterListener = this.listener;
        if (timeSliderAdapterListener != null) {
            timeSliderAdapterListener.onAccessibilityTimeClicked();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.TimeAccessibilityActions
    public void goToSelectedItemWithIndex() {
        View view;
        int i = this.selectedIndex;
        this.focusView = i;
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition = this.recycler.findViewHolderForAdapterPosition(i);
        if (g0VarFindViewHolderForAdapterPosition != null && (view = g0VarFindViewHolderForAdapterPosition.itemView) != null) {
            view.requestFocus();
        }
        focusAccessibilityItem();
    }

    public final void selectTime(@Nullable String key) {
        IntIterator it = CollectionsKt.getIndices(this.timeSliderItems).iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            TimeSliderItem timeSliderItem = this.timeSliderItems.get(iNextInt);
            if (Intrinsics.areEqual(timeSliderItem.getKey(), key)) {
                timeSliderItem.setSelected(true);
                this.selectedIndex = iNextInt;
                selectedIndex(iNextInt);
                notifyItemChanged(iNextInt);
            }
        }
        LinearLayoutManager layoutManager = this.recycler.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager != null) {
            RecyclerView recyclerView = this.recycler;
            int i = this.selectedIndex;
            if (i == -1) {
                i = 0;
            }
            linearLayoutManager.smoothScrollToPosition(recyclerView, (RecyclerView.c0) null, i);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setItems(@NotNull List<? extends TimeSliderItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.selectedIndex = -1;
        this.timeSliderItems = items;
        notifyDataSetChanged();
    }

    public final void setListener(@Nullable TimeSliderAdapterListener listener) {
        this.listener = listener;
    }

    public void onBindViewHolder(@NotNull TimeHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        TimeSliderItem timeSliderItem = this.timeSliderItems.get(viewHolder.getBindingAdapterPosition());
        Button timeSelector = viewHolder.getTimeSelector();
        timeSelector.setText(timeSliderItem.getTimeLabel());
        timeSelector.setTag(Integer.valueOf(viewHolder.getBindingAdapterPosition()));
        timeSelector.setSelected(timeSliderItem.getIsSelected());
        timeSelector.setContentDescription("");
        if (timeSliderItem.getIsSelected()) {
            this.selectedIndex = viewHolder.getBindingAdapterPosition();
        }
        if (this.focusView == -1 && this.firstLoad) {
            if (indexTagExists(this.selectedIndex)) {
                scrollToItem(this.selectedIndex);
                this.firstLoad = false;
            }
            if (indexTagExists(this.defaultIndex)) {
                scrollToItem(this.defaultIndex);
                this.defaultIndex = -1;
            }
        }
        initAccessibility(viewHolder);
    }

    @NotNull
    public TimeHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewTimeSlideBinding viewTimeSlideBindingInflate = ViewTimeSlideBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(viewTimeSlideBindingInflate, "inflate(...)");
        return new TimeHolder(this, viewTimeSlideBindingInflate);
    }

    public final void scrollToItem(@Nullable String key) {
        IntIterator it = CollectionsKt.getIndices(this.timeSliderItems).iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            if (Intrinsics.areEqual(this.timeSliderItems.get(iNextInt).getKey(), key)) {
                this.defaultIndex = iNextInt;
                this.recycler.scrollToPosition(iNextInt - 1);
            }
        }
        LinearLayoutManager layoutManager = this.recycler.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager != null) {
            RecyclerView recyclerView = this.recycler;
            int i = this.defaultIndex;
            if (i == -1) {
                i = 0;
            }
            linearLayoutManager.smoothScrollToPosition(recyclerView, (RecyclerView.c0) null, i);
        }
    }
}
