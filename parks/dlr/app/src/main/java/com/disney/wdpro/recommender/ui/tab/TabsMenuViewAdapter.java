package com.disney.wdpro.recommender.ui.tab;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.RecommenderViewAnimUtils;
import com.disney.wdpro.recommender.core.utils.ViewUtils;
import com.disney.wdpro.recommender.databinding.TabMenuItemViewBinding;
import com.disney.wdpro.recommender.ui.interfaces.TabMenuClickListener;
import com.disney.wdpro.recommender.ui.lottie.KaleidoscopeMenuExtKt;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l4.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 *2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002+*B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0007¢\u0006\u0004\b \u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter$TabMenuViewHolder;", "Lcom/disney/wdpro/recommender/ui/interfaces/TabMenuClickListener;", "listener", "<init>", "(Lcom/disney/wdpro/recommender/ui/interfaces/TabMenuClickListener;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter$TabMenuViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter$TabMenuViewHolder;I)V", "", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuModel;", "items", "setItems", "(Ljava/util/List;)V", "", "getItems$recommender_lib_release", "()Ljava/util/List;", "getItems", "index", "getItemAtIndex", "(I)Lcom/disney/wdpro/recommender/ui/tab/TabMenuModel;", "getSelectedItemPosition", "Lcom/disney/wdpro/recommender/ui/interfaces/TabMenuClickListener;", "Ljava/util/List;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Companion", "TabMenuViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabsMenuViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabsMenuViewAdapter.kt\ncom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,224:1\n360#2,7:225\n*S KotlinDebug\n*F\n+ 1 TabsMenuViewAdapter.kt\ncom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter\n*L\n59#1:225,7\n*E\n"})
public class TabsMenuViewAdapter extends RecyclerView.h<TabMenuViewHolder> {
    private static final long ANIMATION_DURATION = 200;
    private static final long ANIMATION_DURATION_SELECTION_LINE_FADE_OUT = 50;
    private static final long ANIMATION_DURATION_SELECTION_LINE_START_FADE_IN = 500;
    private static final float ICON_ANIMATION_SELECTED_STATE_PROGRESS = 0.8f;

    @NotNull
    private List<TabMenuModel> items;

    @NotNull
    private final TabMenuClickListener listener;
    public RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0017J\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\fJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter$TabMenuViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/TabMenuItemViewBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter;Lcom/disney/wdpro/recommender/databinding/TabMenuItemViewBinding;)V", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuModel;", "model", "", "setWidth", "(Lcom/disney/wdpro/recommender/ui/tab/TabMenuModel;)V", "animateIconSelect", "()V", "animateIconDeselect", "selectTab", "setTabSelected", "deselectTab", "setTabNeutral", "setTextSelected", "setTextDeselected", "", "categoryPosition", "setAccessibility", "(ILcom/disney/wdpro/recommender/ui/tab/TabMenuModel;)V", "bind", "position", "updateItem", "playEnterAnim", "playExitAnim", "Lcom/disney/wdpro/recommender/databinding/TabMenuItemViewBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/TabMenuItemViewBinding;", "Landroid/widget/TextView;", ServicesConstants.NAME, "Landroid/widget/TextView;", "Landroid/view/View;", "selectionLine", "Landroid/view/View;", "Lcom/airbnb/lottie/LottieAnimationView;", "tabLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/animation/ObjectAnimator;", "selectionLineFadeIn", "Landroid/animation/ObjectAnimator;", "selectionLineFadeOut", "Landroid/animation/AnimatorSet;", "lineExpandAnim", "Landroid/animation/AnimatorSet;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabsMenuViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabsMenuViewAdapter.kt\ncom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter$TabMenuViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,224:1\n1#2:225\n*E\n"})
    public final class TabMenuViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TabMenuItemViewBinding binding;

        @NotNull
        private final AnimatorSet lineExpandAnim;

        @NotNull
        private final TextView name;

        @NotNull
        private final View selectionLine;

        @NotNull
        private final ObjectAnimator selectionLineFadeIn;

        @NotNull
        private final ObjectAnimator selectionLineFadeOut;

        @NotNull
        private final LottieAnimationView tabLottieView;
        final /* synthetic */ TabsMenuViewAdapter this$0;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TabMenuState.values().length];
                try {
                    iArr[TabMenuState.JUST_SELECTED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TabMenuState.JUST_DESELECTED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TabMenuState.SELECTED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TabMenuState.NEUTRAL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TabMenuViewHolder(@NotNull TabsMenuViewAdapter tabsMenuViewAdapter, TabMenuItemViewBinding tabMenuItemViewBinding) {
            super(tabMenuItemViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(tabMenuItemViewBinding, "binding");
            this.this$0 = tabsMenuViewAdapter;
            this.binding = tabMenuItemViewBinding;
            TextView textView = tabMenuItemViewBinding.menuTabTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "menuTabTitle");
            this.name = textView;
            View view = tabMenuItemViewBinding.menuTabBottomSelectionLine;
            Intrinsics.checkNotNullExpressionValue(view, "menuTabBottomSelectionLine");
            this.selectionLine = view;
            LottieAnimationView lottieAnimationView = tabMenuItemViewBinding.menuTabIcon;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "menuTabIcon");
            this.tabLottieView = lottieAnimationView;
            ObjectAnimator objectAnimatorAnimatorFadeIn$default = RecommenderViewAnimUtils.animatorFadeIn$default(view, 0L, 0.0f, 0.0f, 7, (Object) null);
            objectAnimatorAnimatorFadeIn$default.setStartDelay(500L);
            this.selectionLineFadeIn = objectAnimatorAnimatorFadeIn$default;
            this.selectionLineFadeOut = RecommenderViewAnimUtils.animatorFadeOut$default(view, TabsMenuViewAdapter.ANIMATION_DURATION_SELECTION_LINE_FADE_OUT, 0.0f, 0.0f, 6, (Object) null);
            this.lineExpandAnim = RecommenderViewAnimUtils.scaleSequentially(view, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), 0L), TuplesKt.to(Float.valueOf(1.0f), Long.valueOf(TabsMenuViewAdapter.ANIMATION_DURATION))});
        }

        private final void animateIconDeselect() {
            this.tabLottieView.C(TabsMenuViewAdapter.ICON_ANIMATION_SELECTED_STATE_PROGRESS, 1.0f);
            this.tabLottieView.u();
        }

        private final void animateIconSelect() {
            this.tabLottieView.C(0.0f, TabsMenuViewAdapter.ICON_ANIMATION_SELECTED_STATE_PROGRESS);
            this.tabLottieView.u();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(String str, TabMenuViewHolder tabMenuViewHolder, TabsMenuViewAdapter tabsMenuViewAdapter, int i, View view) {
            tabMenuViewHolder.binding.getRoot().announceForAccessibility(tabsMenuViewAdapter.getRecommenderThemer().getString(MerlinStringType.CommonAccessibilitySelected, MapsKt.mapOf(TuplesKt.to("text", StringsKt.replace$default(str, "\n", " ", false, 4, (Object) null)))));
            tabsMenuViewAdapter.listener.onTabClicked(i, str);
        }

        private final void deselectTab(TabMenuModel model) {
            animateIconDeselect();
            RecommenderViewAnimUtils.cancelIfRunning(this.lineExpandAnim);
            ViewUtils.scaleDown(this.selectionLine);
            setTextDeselected();
            model.setState(TabMenuState.NEUTRAL);
        }

        private final void selectTab(TabMenuModel model) {
            animateIconSelect();
            this.lineExpandAnim.start();
            setTextSelected();
            model.setState(TabMenuState.SELECTED);
        }

        private final void setAccessibility(int categoryPosition, TabMenuModel model) {
            String string = this.this$0.getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", this.this$0.getRecommenderThemer().getString(MerlinStringType.ExperiencesAccessibilityTab, MapsKt.mapOf(new Pair[]{TuplesKt.to("text", StringsKt.replace$default(model.getName(), "\n", " ", false, 4, (Object) null)), TuplesKt.to("index", Integer.valueOf(categoryPosition + 1)), TuplesKt.to("total", Integer.valueOf(this.this$0.getItemCount()))})))));
            if (model.getState() == TabMenuState.SELECTED) {
                string = this.this$0.getRecommenderThemer().getString(MerlinStringType.CommonAccessibilitySelected, MapsKt.mapOf(TuplesKt.to("text", string)));
            }
            this.binding.getRoot().setContentDescription(string);
            if (categoryPosition != this.this$0.getItemCount() - 1) {
                ConstraintLayout root = this.binding.getRoot();
                CharSequence contentDescription = this.binding.getRoot().getContentDescription();
                root.setContentDescription(((Object) contentDescription) + ", " + this.this$0.getRecommenderThemer().getString(MerlinStringType.ExperiencesAccessibilityHint));
            }
        }

        private final void setTabNeutral(TabMenuModel model) {
            this.tabLottieView.C(0.0f, 1.0f);
            this.tabLottieView.setProgress(0.0f);
            RecommenderViewAnimUtils.cancelIfRunning(this.lineExpandAnim);
            ViewUtils.scaleDown(this.selectionLine);
            setTextDeselected();
        }

        private final void setTabSelected(TabMenuModel model) {
            this.tabLottieView.C(0.0f, 1.0f);
            this.tabLottieView.setProgress(TabsMenuViewAdapter.ICON_ANIMATION_SELECTED_STATE_PROGRESS);
            ViewUtils.scaleUp(this.selectionLine);
            setTextSelected();
        }

        private final void setTextDeselected() {
            this.name.setTextColor(h.d(this.binding.getRoot().getResources(), R.color.hyperion_cool_gray_800, (Resources.Theme) null));
            this.name.setTypeface(h.h(this.binding.getRoot().getContext(), R.font.twdc_font_light));
        }

        private final void setTextSelected() {
            this.name.setTextColor(h.d(this.binding.getRoot().getResources(), R.color.recommender_error_message_background_blue, (Resources.Theme) null));
            this.name.setTypeface(h.h(this.binding.getRoot().getContext(), R.font.twdc_font_heavy));
        }

        private final void setWidth(TabMenuModel model) {
            ViewGroup.LayoutParams layoutParams = this.binding.getRoot().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = model.getLeftMargin();
            marginLayoutParams.rightMargin = model.getRightMargin();
            if (model.getWidth() != 0) {
                marginLayoutParams.width = model.getWidth();
            }
            this.binding.getRoot().setLayoutParams(marginLayoutParams);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(final int categoryPosition, @NotNull TabMenuModel model) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(model, "model");
            final String name = model.getName();
            this.name.setText(name);
            KaleidoscopeMenuExtKt.loadLottieOrDefault$default(this.tabLottieView, model.getLottieUrl(), false, 2, null);
            ConstraintLayout root = this.binding.getRoot();
            final TabsMenuViewAdapter tabsMenuViewAdapter = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.tab.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabsMenuViewAdapter.TabMenuViewHolder.bind$lambda$0(name, this, tabsMenuViewAdapter, categoryPosition, view);
                }
            });
            updateItem(categoryPosition, model);
        }

        @NotNull
        public final TabMenuItemViewBinding getBinding() {
            return this.binding;
        }

        public final void playEnterAnim() {
            this.selectionLineFadeIn.start();
        }

        public final void playExitAnim() {
            this.selectionLineFadeOut.start();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void updateItem(int position, @NotNull TabMenuModel model) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(model, "model");
            setWidth(model);
            int i = WhenMappings.$EnumSwitchMapping$0[model.getState().ordinal()];
            if (i == 1) {
                selectTab(model);
            } else if (i == 2) {
                deselectTab(model);
            } else if (i == 3) {
                setTabSelected(model);
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                setTabNeutral(model);
            }
            setAccessibility(position, model);
        }
    }

    public TabsMenuViewAdapter(@NotNull TabMenuClickListener tabMenuClickListener) {
        Intrinsics.checkNotNullParameter(tabMenuClickListener, "listener");
        this.listener = tabMenuClickListener;
        this.items = new ArrayList();
    }

    @NotNull
    public final TabMenuModel getItemAtIndex(int index) {
        return this.items.get(index);
    }

    public int getItemCount() {
        return this.items.size();
    }

    @NotNull
    public final List<TabMenuModel> getItems$recommender_lib_release() {
        return this.items;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public final int getSelectedItemPosition() {
        Iterator<TabMenuModel> it = this.items.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().getState() == TabMenuState.SELECTED) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void setItems(@NotNull List<TabMenuModel> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        List<TabMenuModel> list = this.items;
        list.clear();
        list.addAll(items);
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull TabMenuViewHolder holder, int position) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(position, this.items.get(position));
    }

    @NotNull
    public TabMenuViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        TabMenuItemViewBinding tabMenuItemViewBindingInflate = TabMenuItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(tabMenuItemViewBindingInflate, "inflate(...)");
        return new TabMenuViewHolder(this, tabMenuItemViewBindingInflate);
    }
}
