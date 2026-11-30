package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.databinding.ResortArrivalSectionBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.TimeSliderAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.TimeAccessibilityDelegate;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.TimeSliderItem;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.TimeSliderItemsBuilder;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\u001d\u001e\u001fB\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J)\u0010\u0013\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010\u00162\u0006\u0010\u000b\u001a\u0002H\u00152\u0006\u0010\u0017\u001a\u0002H\u0016H\u0016¢\u0006\u0002\u0010\u0018J\u0012\u0010\u0019\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u001a\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0002X\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredArrivalAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredArrivalAdapter$ArrivalTimeViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeSliderAdapterListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredArrivalAdapter$ArrivalTimeListener;", "holder", BuildConfig.FLAVOR, "", "getKey", "()I", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "VH", "T", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "setListener", "onTimeClicked", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItem;", "onAccessibilityTimeClicked", "ArrivalTimeListener", "ArrivalTimeViewHolder", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class RequiredArrivalAdapter implements RequiredDelegateAdapter<ArrivalTimeViewHolder, RequiredViewModel>, TimeSliderAdapter.TimeSliderAdapterListener {
    private static final long DELAY_PERIOD_MILLIS = 3500;
    public static final int END_TIME = 24;
    public static final int START_TIME = 7;

    @NotNull
    private final Context context;

    @Nullable
    private ArrivalTimeViewHolder holder;

    @Nullable
    private ArrivalTimeListener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredArrivalAdapter$ArrivalTimeListener;", "", "onArrivalTimeChanged", "", "timeSliderItem", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItem;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ArrivalTimeListener {
        void onArrivalTimeChanged(@Nullable TimeSliderItem timeSliderItem);
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredArrivalAdapter$ArrivalTimeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ResortArrivalSectionBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/databinding/ResortArrivalSectionBinding;)V", "Landroid/content/Context;", "context", "", "initAccessibility", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "requiredViewModel", "", "getArrivalTimeDescription", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;Landroid/content/Context;)Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredArrivalAdapter;", "arrivalTimeAdapter", "initContent", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredArrivalAdapter;Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;)V", "focusStandardResortCheckInTime", "()V", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "expectedArrivalDate", "standardCheckInTime", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter;", "adapter", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter;", "getAdapter", "()Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter;", "setAdapter", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/TimeAccessibilityDelegate;", "timeAccessibilityDelegate", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/TimeAccessibilityDelegate;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ArrivalTimeViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @Nullable
        private TimeSliderAdapter adapter;

        @NotNull
        private final TextView expectedArrivalDate;

        @NotNull
        private final RecyclerView recycler;

        @NotNull
        private final TextView standardCheckInTime;
        private TimeAccessibilityDelegate timeAccessibilityDelegate;

        @NotNull
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ArrivalTimeViewHolder(@NotNull ResortArrivalSectionBinding resortArrivalSectionBinding) {
            super(resortArrivalSectionBinding.getRoot());
            Intrinsics.checkNotNullParameter(resortArrivalSectionBinding, "binding");
            TextView textView = resortArrivalSectionBinding.txtArrivalTimeSectionTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "txtArrivalTimeSectionTitle");
            this.title = textView;
            TextView textView2 = resortArrivalSectionBinding.txtExpectedArrivalDate;
            Intrinsics.checkNotNullExpressionValue(textView2, "txtExpectedArrivalDate");
            this.expectedArrivalDate = textView2;
            TextView textView3 = resortArrivalSectionBinding.txtStandardCheckinTime;
            Intrinsics.checkNotNullExpressionValue(textView3, "txtStandardCheckinTime");
            this.standardCheckInTime = textView3;
            RecyclerView recyclerView = resortArrivalSectionBinding.timeSelectorRecyclerview;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "timeSelectorRecyclerview");
            this.recycler = recyclerView;
        }

        private final String getArrivalTimeDescription(RequiredViewModel requiredViewModel, Context context) {
            return "";
        }

        private final void initAccessibility(Context context) {
            Object systemService = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                TextView textView = this.expectedArrivalDate;
                TimeAccessibilityDelegate timeAccessibilityDelegate = this.timeAccessibilityDelegate;
                TimeAccessibilityDelegate timeAccessibilityDelegate2 = null;
                if (timeAccessibilityDelegate == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timeAccessibilityDelegate");
                    timeAccessibilityDelegate = null;
                }
                r0.n0(textView, timeAccessibilityDelegate);
                TextView textView2 = this.standardCheckInTime;
                TimeAccessibilityDelegate timeAccessibilityDelegate3 = this.timeAccessibilityDelegate;
                if (timeAccessibilityDelegate3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timeAccessibilityDelegate");
                } else {
                    timeAccessibilityDelegate2 = timeAccessibilityDelegate3;
                }
                r0.n0(textView2, timeAccessibilityDelegate2);
            }
        }

        public final void focusStandardResortCheckInTime() {
            this.standardCheckInTime.sendAccessibilityEvent(8);
            this.standardCheckInTime.sendAccessibilityEvent(32768);
        }

        @Nullable
        public final TimeSliderAdapter getAdapter() {
            return this.adapter;
        }

        public final void initContent(@NotNull Context context, @Nullable RequiredArrivalAdapter arrivalTimeAdapter, @NotNull RequiredViewModel requiredViewModel) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(requiredViewModel, "requiredViewModel");
            this.standardCheckInTime.setText(getArrivalTimeDescription(requiredViewModel, context));
            this.timeAccessibilityDelegate = new TimeAccessibilityDelegate();
            RecyclerView recyclerView = this.recycler;
            TimeAccessibilityDelegate timeAccessibilityDelegate = this.timeAccessibilityDelegate;
            TimeAccessibilityDelegate timeAccessibilityDelegate2 = null;
            if (timeAccessibilityDelegate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeAccessibilityDelegate");
                timeAccessibilityDelegate = null;
            }
            this.adapter = new TimeSliderAdapter(context, recyclerView, timeAccessibilityDelegate);
            TimeAccessibilityDelegate timeAccessibilityDelegate3 = this.timeAccessibilityDelegate;
            if (timeAccessibilityDelegate3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeAccessibilityDelegate");
            } else {
                timeAccessibilityDelegate2 = timeAccessibilityDelegate3;
            }
            TimeSliderAdapter timeSliderAdapter = this.adapter;
            Intrinsics.checkNotNull(timeSliderAdapter, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.TimeAccessibilityActions");
            timeAccessibilityDelegate2.setActions(timeSliderAdapter);
            initAccessibility(context);
            this.recycler.setLayoutManager(new LinearLayoutManager(context, 0, false));
            List<TimeSliderItem> listBuild = new TimeSliderItemsBuilder().build();
            TimeSliderAdapter timeSliderAdapter2 = this.adapter;
            if (timeSliderAdapter2 != null) {
                timeSliderAdapter2.setItems(listBuild);
            }
            if (requiredViewModel.getHasPreselectedArrivalTime()) {
                TimeSliderAdapter timeSliderAdapter3 = this.adapter;
                if (timeSliderAdapter3 != null) {
                    timeSliderAdapter3.selectTime(requiredViewModel.getArrivalTime());
                }
            } else {
                TimeSliderAdapter timeSliderAdapter4 = this.adapter;
                if (timeSliderAdapter4 != null) {
                    timeSliderAdapter4.scrollToItem(requiredViewModel.getDefaultArrivalTime());
                }
            }
            TimeSliderAdapter timeSliderAdapter5 = this.adapter;
            if (timeSliderAdapter5 != null) {
                timeSliderAdapter5.setListener(arrivalTimeAdapter);
            }
            this.recycler.setAdapter(this.adapter);
        }

        public final void setAdapter(@Nullable TimeSliderAdapter timeSliderAdapter) {
            this.adapter = timeSliderAdapter;
        }
    }

    @Inject
    public RequiredArrivalAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAccessibilityTimeClicked$lambda$0(RequiredArrivalAdapter requiredArrivalAdapter) {
        ArrivalTimeViewHolder arrivalTimeViewHolder = requiredArrivalAdapter.holder;
        if (arrivalTimeViewHolder != null) {
            arrivalTimeViewHolder.focusStandardResortCheckInTime();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public int getKey() {
        return 2;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.TimeSliderAdapter.TimeSliderAdapterListener
    public void onAccessibilityTimeClicked() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.a
            @Override // java.lang.Runnable
            public final void run() {
                RequiredArrivalAdapter.onAccessibilityTimeClicked$lambda$0(this.a);
            }
        }, DELAY_PERIOD_MILLIS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredArrivalAdapter.ArrivalTimeViewHolder");
        ArrivalTimeViewHolder arrivalTimeViewHolder = (ArrivalTimeViewHolder) holder;
        this.holder = arrivalTimeViewHolder;
        Context context = this.context;
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel");
        arrivalTimeViewHolder.initContent(context, this, (RequiredViewModel) item);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.TimeSliderAdapter.TimeSliderAdapterListener
    public void onTimeClicked(@Nullable TimeSliderItem item) {
        TimeSliderAdapter adapter;
        ArrivalTimeListener arrivalTimeListener = this.listener;
        if (arrivalTimeListener != null) {
            arrivalTimeListener.onArrivalTimeChanged(item);
            ArrivalTimeViewHolder arrivalTimeViewHolder = this.holder;
            if (arrivalTimeViewHolder == null || (adapter = arrivalTimeViewHolder.getAdapter()) == null) {
                return;
            }
            adapter.goToSelectedItemWithIndex();
        }
    }

    public void setListener(@Nullable ArrivalTimeListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    @NotNull
    public ArrivalTimeViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ResortArrivalSectionBinding resortArrivalSectionBindingInflate = ResortArrivalSectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(resortArrivalSectionBindingInflate, "inflate(...)");
        return new ArrivalTimeViewHolder(resortArrivalSectionBindingInflate);
    }
}
