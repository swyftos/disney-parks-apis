package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.virtualqueue.databinding.VqCommonLoadingBinding;
import com.disney.wdpro.virtualqueue.databinding.VqMyQueuesLoadingBinding;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.create_party.CreatePartyMainAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0005\u001d\u001e\u001f \u001cB/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$LoadingViewType;", "Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$LoadingStyleUI;", "loadingStyle", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "", "loaderTag", "loaderClassName", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$LoadingStyleUI;Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "item", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$LoadingViewType;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$LoadingStyleUI;", "Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Ljava/lang/String;", "Companion", "LoadingViewType", "CommonLoadingViewHolder", "MyQueueLoadingViewHolder", "LoadingStyleUI", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoadingAdapter implements com.disney.wdpro.commons.adapter.c<RecyclerView.g0, LoadingViewType> {

    @NotNull
    public static final String UNTRACKED_LOADER_TAG = "DefaultTag";
    public static final int VIEW_TYPE = 10000;

    @NotNull
    private final Context context;

    @NotNull
    private final String loaderClassName;

    @NotNull
    private final String loaderTag;

    @NotNull
    private final LoadingStyleUI loadingStyle;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$CommonLoadingViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$CreatePartyViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqCommonLoadingBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqCommonLoadingBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCommonLoadingBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CommonLoadingViewHolder extends CreatePartyMainAdapter.CreatePartyViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqCommonLoadingBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public CommonLoadingViewHolder(@NotNull VqCommonLoadingBinding vqCommonLoadingBinding) {
            Intrinsics.checkNotNullParameter(vqCommonLoadingBinding, "binding");
            FrameLayout root = vqCommonLoadingBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqCommonLoadingBinding;
        }

        @NotNull
        public final VqCommonLoadingBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$LoadingStyleUI;", "", "<init>", "(Ljava/lang/String;I)V", "MY_QUEUE_LOADING", "COMMON_LOADING", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum LoadingStyleUI {
        MY_QUEUE_LOADING,
        COMMON_LOADING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<LoadingStyleUI> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$LoadingViewType;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "loadingString", "", "<init>", "(Ljava/lang/String;)V", "getLoadingString", "()Ljava/lang/String;", "setLoadingString", "getViewType", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadingViewType extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private String loadingString;

        /* JADX WARN: Illegal instructions before constructor call */
        public LoadingViewType() {
            String str = null;
            this(str, 1, str);
        }

        @NotNull
        public final String getLoadingString() {
            return this.loadingString;
        }

        @Override // com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem
        public int getViewType() {
            return 10000;
        }

        public final void setLoadingString(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.loadingString = str;
        }

        public LoadingViewType(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "loadingString");
            this.loadingString = str;
        }

        public /* synthetic */ LoadingViewType(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/LoadingAdapter$MyQueueLoadingViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$CreatePartyViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqMyQueuesLoadingBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqMyQueuesLoadingBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqMyQueuesLoadingBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MyQueueLoadingViewHolder extends CreatePartyMainAdapter.CreatePartyViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqMyQueuesLoadingBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public MyQueueLoadingViewHolder(@NotNull VqMyQueuesLoadingBinding vqMyQueuesLoadingBinding) {
            Intrinsics.checkNotNullParameter(vqMyQueuesLoadingBinding, "binding");
            FrameLayout root = vqMyQueuesLoadingBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqMyQueuesLoadingBinding;
        }

        @NotNull
        public final VqMyQueuesLoadingBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadingStyleUI.values().length];
            try {
                iArr[LoadingStyleUI.COMMON_LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoadingStyleUI.MY_QUEUE_LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LoadingAdapter(@NotNull LoadingStyleUI loadingStyleUI, @NotNull Context context, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(loadingStyleUI, "loadingStyle");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(str, "loaderTag");
        Intrinsics.checkNotNullParameter(str2, "loaderClassName");
        this.loadingStyle = loadingStyleUI;
        this.context = context;
        this.vqThemer = virtualQueueThemer;
        this.loaderTag = str;
        this.loaderClassName = str2;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = WhenMappings.$EnumSwitchMapping$0[this.loadingStyle.ordinal()];
        if (i == 1) {
            VqCommonLoadingBinding vqCommonLoadingBindingInflate = VqCommonLoadingBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(vqCommonLoadingBindingInflate, "inflate(...)");
            return new CommonLoadingViewHolder(vqCommonLoadingBindingInflate);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        VqMyQueuesLoadingBinding vqMyQueuesLoadingBindingInflate = VqMyQueuesLoadingBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqMyQueuesLoadingBindingInflate, "inflate(...)");
        return new MyQueueLoadingViewHolder(vqMyQueuesLoadingBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, @NotNull LoadingViewType item) throws NoWhenBranchMatchedException {
        VqCommonLoadingBinding binding;
        VistaRadialLoader vistaRadialLoader;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int i = WhenMappings.$EnumSwitchMapping$0[this.loadingStyle.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        CommonLoadingViewHolder commonLoadingViewHolder = holder instanceof CommonLoadingViewHolder ? (CommonLoadingViewHolder) holder : null;
        if (commonLoadingViewHolder == null || (binding = commonLoadingViewHolder.getBinding()) == null || (vistaRadialLoader = binding.loader) == null) {
            return;
        }
        vistaRadialLoader.stop();
        vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, new com.disney.wdpro.support.radial_spinner.i(item.getLoadingString(), item.getLoadingString(), (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a(this.loaderTag, this.loaderClassName, com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.FULL, (Map) null, 16, (DefaultConstructorMarker) null));
        vistaRadialLoader.u();
    }
}
