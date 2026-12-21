package com.go.disney.disneycruise.util;

import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ImeInsetHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0007JE\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0013J\u001e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eJ\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/util/ImeInsetHelper;", "", "<init>", "()V", "applyImeInsets", "", "container", "Landroid/view/View;", "strategy", "Lcom/go/disney/disneycruise/util/ImeInsetHelper$BottomInsetStrategy;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "handleInsetsChange", "originalBottom", "", "imeBottom", "navBarsBottom", "state", "Lcom/go/disney/disneycruise/util/ImeInsetHelper$InsetState;", "handleInsetsChange$dcl_commons_release", "applyBottomPadding", "bottomInset", "scrollFocusedItemIntoView", "computeBottomInset", "shouldScrollToFocus", "", "BottomInsetStrategy", "InsetState", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ImeInsetHelper {
    public static final ImeInsetHelper INSTANCE = new ImeInsetHelper();

    /* JADX INFO: compiled from: ImeInsetHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/util/ImeInsetHelper$BottomInsetStrategy;", "", "<init>", "(Ljava/lang/String;I)V", "CHAT", "AUTHENTICATION", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum BottomInsetStrategy {
        CHAT,
        AUTHENTICATION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: compiled from: ImeInsetHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BottomInsetStrategy.values().length];
            try {
                iArr[BottomInsetStrategy.CHAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BottomInsetStrategy.AUTHENTICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean shouldScrollToFocus(int imeBottom, int navBarsBottom) {
        return imeBottom > navBarsBottom;
    }

    private ImeInsetHelper() {
    }

    @JvmStatic
    public static final void applyImeInsets(final View container, final BottomInsetStrategy strategy) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (Build.VERSION.SDK_INT < 36) {
            return;
        }
        final int paddingBottom = container.getPaddingBottom();
        final InsetState insetState = new InsetState(0, 1, null);
        final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.go.disney.disneycruise.util.ImeInsetHelper$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() throws NoWhenBranchMatchedException {
                ImeInsetHelper.applyImeInsets$lambda$0(container, strategy, insetState, paddingBottom);
            }
        };
        container.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        container.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.go.disney.disneycruise.util.ImeInsetHelper.applyImeInsets.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                v.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void applyImeInsets$lambda$0(View view, BottomInsetStrategy bottomInsetStrategy, InsetState insetState, int i) throws NoWhenBranchMatchedException {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return;
        }
        Insets insets = rootWindowInsets.getInsets(WindowInsets.Type.ime());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        Insets insets2 = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ImeInsetHelper imeInsetHelper = INSTANCE;
        int iComputeBottomInset = imeInsetHelper.computeBottomInset(insets.bottom, insets2.bottom, bottomInsetStrategy);
        if (iComputeBottomInset != insetState.getLastApplied()) {
            insetState.setLastApplied(iComputeBottomInset);
            imeInsetHelper.applyBottomPadding(view, i, iComputeBottomInset);
        }
    }

    @JvmStatic
    public static final void applyImeInsets(final View container, final RecyclerView recyclerView, final BottomInsetStrategy strategy) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (Build.VERSION.SDK_INT < 36) {
            return;
        }
        final int paddingBottom = container.getPaddingBottom();
        final InsetState insetState = new InsetState(0, 1, null);
        final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.go.disney.disneycruise.util.ImeInsetHelper$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() throws NoWhenBranchMatchedException {
                ImeInsetHelper.applyImeInsets$lambda$1(container, recyclerView, paddingBottom, insetState, strategy);
            }
        };
        container.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        container.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.go.disney.disneycruise.util.ImeInsetHelper.applyImeInsets.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                v.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void applyImeInsets$lambda$1(View view, RecyclerView recyclerView, int i, InsetState insetState, BottomInsetStrategy bottomInsetStrategy) throws NoWhenBranchMatchedException {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return;
        }
        Insets insets = rootWindowInsets.getInsets(WindowInsets.Type.ime());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        Insets insets2 = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        INSTANCE.handleInsetsChange$dcl_commons_release(view, recyclerView, i, insets.bottom, insets2.bottom, insetState, bottomInsetStrategy);
    }

    /* JADX INFO: compiled from: ImeInsetHelper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/util/ImeInsetHelper$InsetState;", "", "lastApplied", "", "<init>", "(I)V", "getLastApplied", "()I", "setLastApplied", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class InsetState {
        private int lastApplied;

        public InsetState() {
            this(0, 1, null);
        }

        public InsetState(int i) {
            this.lastApplied = i;
        }

        public /* synthetic */ InsetState(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i);
        }

        public final int getLastApplied() {
            return this.lastApplied;
        }

        public final void setLastApplied(int i) {
            this.lastApplied = i;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleInsetsChange$dcl_commons_release(View container, final RecyclerView recyclerView, int originalBottom, int imeBottom, int navBarsBottom, InsetState state, BottomInsetStrategy strategy) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        int iComputeBottomInset = computeBottomInset(imeBottom, navBarsBottom, strategy);
        if (iComputeBottomInset != state.getLastApplied()) {
            state.setLastApplied(iComputeBottomInset);
            applyBottomPadding(container, originalBottom, iComputeBottomInset);
            if (shouldScrollToFocus(imeBottom, navBarsBottom)) {
                container.post(new Runnable() { // from class: com.go.disney.disneycruise.util.ImeInsetHelper$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImeInsetHelper.handleInsetsChange$lambda$2(recyclerView);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleInsetsChange$lambda$2(RecyclerView recyclerView) {
        INSTANCE.scrollFocusedItemIntoView(recyclerView);
    }

    public final void applyBottomPadding(View container, int originalBottom, int bottomInset) {
        Intrinsics.checkNotNullParameter(container, "container");
        container.setPadding(container.getPaddingLeft(), container.getPaddingTop(), container.getPaddingRight(), originalBottom + bottomInset);
    }

    public final void scrollFocusedItemIntoView(RecyclerView recyclerView) {
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder;
        int bindingAdapterPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        View viewFindFocus = recyclerView.findFocus();
        if (viewFindFocus == null || (viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(viewFindFocus)) == null || (bindingAdapterPosition = viewHolderFindContainingViewHolder.getBindingAdapterPosition()) == -1) {
            return;
        }
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(bindingAdapterPosition, 0);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int computeBottomInset(int imeBottom, int navBarsBottom, BottomInsetStrategy strategy) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        int i = WhenMappings.$EnumSwitchMapping$0[strategy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return Math.max(imeBottom - navBarsBottom, 0);
        }
        if (imeBottom > 0) {
            return RangesKt.coerceAtLeast(imeBottom - navBarsBottom, 0);
        }
        return 0;
    }
}
