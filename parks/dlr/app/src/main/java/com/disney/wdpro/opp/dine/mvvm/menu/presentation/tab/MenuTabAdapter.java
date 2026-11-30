package com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.kaleidoscope.Kaleidoscope;
import com.disney.wdpro.opp.dine.databinding.OppDineMenuTabViewBinding;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.lottie.KaleidoscopeMenuExtKt;
import com.disney.wdpro.opp.dine.ui.util.LottieAnimationViewExtKt;
import com.disney.wdpro.opp.dine.ui.util.ViewAnimationExtensionKt;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u000e\b\u0017\u0018\u0000 02\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003012B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\t2\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001b\u001a\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\tH\u0014¢\u0006\u0004\b \u0010\u001eJ\u001d\u0010#\u001a\u00020\t2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00020\t2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0%H\u0014¢\u0006\u0004\b'\u0010\u001cJ\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00190%H\u0001¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\f¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010.R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010/¨\u00063"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter$OppMenuTabViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter$OppMenuTabClickListener;", "listener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter$OppMenuTabClickListener;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isPlayEnterAnimation", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toggleAnimationStatus", "(Z)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter$OppMenuTabViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter$OppMenuTabViewHolder;I)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabModel;", "items", "setItems", "(Ljava/util/List;)V", "setupEnterAnimation", "()V", "setupExitAnimation", "adapterNotifyDataSetChanged", "prevCategoryPosition", "currentCategoryPosition", "selectCategoryByPosition", "(II)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "itemPosToUpdate", "notifyItemsChanged", "getItems$opp_dine_ui_release", "()Ljava/util/List;", "getItems", "index", "getItemAtIndex", "(I)Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabModel;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter$OppMenuTabClickListener;", "Ljava/util/List;", "Companion", "OppMenuTabClickListener", "OppMenuTabViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuTabAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuTabAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n1869#2,2:211\n1869#2,2:213\n*S KotlinDebug\n*F\n+ 1 MenuTabAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter\n*L\n72#1:211,2\n119#1:213,2\n*E\n"})
public class MenuTabAdapter extends RecyclerView.h<OppMenuTabViewHolder> {
    private static final long ANIMATION_DURATION = 200;
    private static final long ANIMATION_DURATION_BLUE_LINE_FADE_OUT = 50;
    private static final long ANIMATION_DURATION_BLUE_LINE_START_FADE_IN = 500;

    @NotNull
    private List<MenuTabModel> items;

    @NotNull
    private final OppMenuTabClickListener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J&\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter$OppMenuTabClickListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onTabClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryPosition", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryName", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onCategoryIconLoadError", "url", "categoryId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OppMenuTabClickListener {
        void onCategoryIconLoadError(@Nullable String url, @Nullable String categoryName, @Nullable String categoryId);

        void onTabClicked(int categoryPosition, @NotNull String categoryName);
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter$OppMenuTabViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuTabViewBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter;Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuTabViewBinding;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onTabSelected", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabModel;)V", "onTabDeselected", "()V", "cancelAllRunningAnimations", "setAccessibility", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryPosition", "bind", "(ILcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabModel;)V", "Landroid/widget/TextView;", "name", "Landroid/widget/TextView;", "Landroid/view/View;", "blueLine", "Landroid/view/View;", "Lcom/airbnb/lottie/LottieAnimationView;", "tabLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/animation/ObjectAnimator;", "blueLineFadeIn", "Landroid/animation/ObjectAnimator;", "blueLineFadeOut", "Landroid/animation/AnimatorSet;", "lineExpandAnim", "Landroid/animation/AnimatorSet;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenuTabAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuTabAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter$OppMenuTabViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1#2:211\n*E\n"})
    public final class OppMenuTabViewHolder extends RecyclerView.g0 {

        @NotNull
        private final View blueLine;

        @NotNull
        private final ObjectAnimator blueLineFadeIn;

        @NotNull
        private final ObjectAnimator blueLineFadeOut;

        @NotNull
        private final AnimatorSet lineExpandAnim;

        @NotNull
        private final TextView name;

        @NotNull
        private final LottieAnimationView tabLottieView;
        final /* synthetic */ MenuTabAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OppMenuTabViewHolder(@NotNull MenuTabAdapter menuTabAdapter, OppDineMenuTabViewBinding oppDineMenuTabViewBinding) {
            super(oppDineMenuTabViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineMenuTabViewBinding, "binding");
            this.this$0 = menuTabAdapter;
            TextView textView = oppDineMenuTabViewBinding.oppDineMenuTabTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "oppDineMenuTabTitle");
            this.name = textView;
            View view = oppDineMenuTabViewBinding.oppDineMenuTabBottomBlueLine;
            Intrinsics.checkNotNullExpressionValue(view, "oppDineMenuTabBottomBlueLine");
            this.blueLine = view;
            LottieAnimationView lottieAnimationView = oppDineMenuTabViewBinding.oppDineMenuTabIcon;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "oppDineMenuTabIcon");
            this.tabLottieView = lottieAnimationView;
            ObjectAnimator objectAnimatorAnimatorFadeIn$default = ViewAnimationExtensionKt.animatorFadeIn$default(view, 0L, 0.0f, 0.0f, 7, (Object) null);
            objectAnimatorAnimatorFadeIn$default.setStartDelay(MenuTabAdapter.ANIMATION_DURATION_BLUE_LINE_START_FADE_IN);
            this.blueLineFadeIn = objectAnimatorAnimatorFadeIn$default;
            this.blueLineFadeOut = ViewAnimationExtensionKt.animatorFadeOut$default(view, MenuTabAdapter.ANIMATION_DURATION_BLUE_LINE_FADE_OUT, 0.0f, 0.0f, 6, (Object) null);
            this.lineExpandAnim = ViewAnimationExtensionKt.scaleSequentially(view, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), 0L), TuplesKt.to(Float.valueOf(1.0f), Long.valueOf(MenuTabAdapter.ANIMATION_DURATION))});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(MenuTabAdapter menuTabAdapter, int i, String str, View view) {
            menuTabAdapter.listener.onTabClicked(i, str);
        }

        private final void cancelAllRunningAnimations() {
            ViewAnimationExtensionKt.cancelIfRunning(this.blueLineFadeIn);
            ViewAnimationExtensionKt.cancelIfRunning(this.blueLineFadeOut);
            ViewAnimationExtensionKt.cancelIfRunning(this.lineExpandAnim);
        }

        private final void onTabDeselected() {
            if (this.tabLottieView.s()) {
                this.tabLottieView.l();
            }
            LottieAnimationViewExtKt.setInitialProgress(this.tabLottieView);
            ViewExtensionKt.scaleDown(this.blueLine);
        }

        private final void onTabSelected(MenuTabModel model) {
            if (model.getWasAnimated()) {
                ViewExtensionKt.scaleUp(this.blueLine);
                LottieAnimationViewExtKt.setFullProgress(this.tabLottieView);
            } else {
                model.setWasAnimated$opp_dine_ui_release(true);
                this.tabLottieView.u();
                this.lineExpandAnim.start();
            }
            if (model.getPlayEnterAnimation()) {
                model.setPlayEnterAnimation$opp_dine_ui_release(false);
                this.blueLineFadeIn.start();
            } else if (model.getPlayExitAnimation()) {
                model.setPlayExitAnimation$opp_dine_ui_release(false);
                this.blueLineFadeOut.start();
            }
        }

        private final void setAccessibility(MenuTabModel model) {
            View view = ((RecyclerView.g0) this).itemView;
            view.setContentDescription(new com.disney.wdpro.support.accessibility.d(view.getContext()).f(model.getName()).k(R.string.opp_dine_accessibility_menu_tabs_button).p());
        }

        public final void bind(final int categoryPosition, @NotNull final MenuTabModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            cancelAllRunningAnimations();
            setAccessibility(model);
            final String name = model.getName();
            this.name.setText(name);
            LottieAnimationView lottieAnimationView = this.tabLottieView;
            String lottieUrl = model.getLottieUrl();
            final MenuTabAdapter menuTabAdapter = this.this$0;
            KaleidoscopeMenuExtKt.loadLottieOrDefault(lottieAnimationView, lottieUrl, new Kaleidoscope.Listener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabAdapter$OppMenuTabViewHolder$bind$1
                public void onError(String url) {
                    menuTabAdapter.listener.onCategoryIconLoadError(model.getLottieUrl(), model.getName(), model.getId());
                }
            });
            View view = ((RecyclerView.g0) this).itemView;
            final MenuTabAdapter menuTabAdapter2 = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MenuTabAdapter.OppMenuTabViewHolder.bind$lambda$0(menuTabAdapter2, categoryPosition, name, view2);
                }
            });
            if (model.getIsSelected()) {
                onTabSelected(model);
            } else {
                onTabDeselected();
            }
        }
    }

    public MenuTabAdapter(@NotNull OppMenuTabClickListener oppMenuTabClickListener) {
        Intrinsics.checkNotNullParameter(oppMenuTabClickListener, "listener");
        this.listener = oppMenuTabClickListener;
        this.items = new ArrayList();
    }

    private final void toggleAnimationStatus(boolean isPlayEnterAnimation) {
        for (MenuTabModel menuTabModel : this.items) {
            if (menuTabModel.getIsSelected()) {
                menuTabModel.setPlayEnterAnimation$opp_dine_ui_release(isPlayEnterAnimation);
                menuTabModel.setPlayExitAnimation$opp_dine_ui_release(!isPlayEnterAnimation);
            } else {
                menuTabModel.setPlayEnterAnimation$opp_dine_ui_release(false);
                menuTabModel.setPlayExitAnimation$opp_dine_ui_release(false);
            }
        }
        adapterNotifyDataSetChanged();
    }

    protected void adapterNotifyDataSetChanged() {
        notifyDataSetChanged();
    }

    @NotNull
    public final MenuTabModel getItemAtIndex(int index) {
        return this.items.get(index);
    }

    public int getItemCount() {
        return this.items.size();
    }

    @NotNull
    public final List<MenuTabModel> getItems$opp_dine_ui_release() {
        return this.items;
    }

    protected void notifyItemsChanged(@NotNull List<Integer> itemPosToUpdate) {
        Intrinsics.checkNotNullParameter(itemPosToUpdate, "itemPosToUpdate");
        Iterator<T> it = itemPosToUpdate.iterator();
        while (it.hasNext()) {
            notifyItemChanged(((Number) it.next()).intValue());
        }
    }

    public final void selectCategoryByPosition(int prevCategoryPosition, int currentCategoryPosition) {
        if (this.items.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (MenuTabModel menuTabModel : this.items) {
            int i2 = i + 1;
            if (i == prevCategoryPosition) {
                menuTabModel.setSelected(false);
                arrayList.add(Integer.valueOf(i));
            } else if (i == currentCategoryPosition) {
                menuTabModel.setSelected(true);
                arrayList.add(Integer.valueOf(i));
            } else if (menuTabModel.getIsSelected()) {
                menuTabModel.setSelected(false);
                arrayList.add(Integer.valueOf(i));
            }
            menuTabModel.setWasAnimated$opp_dine_ui_release(false);
            i = i2;
        }
        notifyItemsChanged(arrayList);
    }

    public final void setItems(@NotNull List<MenuTabModel> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        List<MenuTabModel> list = this.items;
        list.clear();
        list.addAll(items);
    }

    public final void setupEnterAnimation() {
        toggleAnimationStatus(true);
    }

    public final void setupExitAnimation() {
        toggleAnimationStatus(false);
    }

    public void onBindViewHolder(@NotNull OppMenuTabViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(position, this.items.get(position));
    }

    @NotNull
    public OppMenuTabViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineMenuTabViewBinding oppDineMenuTabViewBindingInflate = OppDineMenuTabViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineMenuTabViewBindingInflate, "inflate(...)");
        return new OppMenuTabViewHolder(this, oppDineMenuTabViewBindingInflate);
    }
}
