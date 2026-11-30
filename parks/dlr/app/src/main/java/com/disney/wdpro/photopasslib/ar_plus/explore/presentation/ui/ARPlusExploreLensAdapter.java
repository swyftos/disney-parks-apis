package com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasscommons.ext.j;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model.ARPlusExploreLensRecyclerViewItem;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model.ARPlusExploreLensViewHolderViewType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.databinding.ArPlusExploreLensGenieInfoItemBinding;
import com.disney.wdpro.photopasslib.databinding.ArPlusExploreLensItemBinding;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.extentions.ViewKt;
import com.disney.wdpro.photopasslib.ui.util.TextViewExtensionsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001f !B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0019\u001a\u00020\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001bR&\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u001cj\b\u0012\u0004\u0012\u00020\u0017`\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter$ARPlusExploreLensListener;", "listener", "<init>", "(Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter$ARPlusExploreLensListener;)V", "Landroid/view/ViewGroup;", "parent", "", ARPlusLensActivity.VIEW_TYPE, "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem;", "uiContent", "setExploreLensesUIContent", "(Ljava/util/List;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter$ARPlusExploreLensListener;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "ARPlusExploreLensListener", "ARPlusExploreLensGenieInfoViewHolder", "ARPlusExploreLensViewHolder", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ARPlusExploreLensAdapter extends RecyclerView.h<RecyclerView.g0> {
    public static final int $stable = 8;

    @NotNull
    private final ARPlusExploreLensListener listener;

    @NotNull
    private ArrayList<ARPlusExploreLensRecyclerViewItem> uiContent;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter$ARPlusExploreLensGenieInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/photopasslib/databinding/ArPlusExploreLensGenieInfoItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter;Lcom/disney/wdpro/photopasslib/databinding/ArPlusExploreLensGenieInfoItemBinding;)V", "", "navigateToGenieLegalDisclosure", "()V", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLensGenieInfo;", "genieInfo", "bind", "(Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLensGenieInfo;)V", "Lcom/disney/wdpro/photopasslib/databinding/ArPlusExploreLensGenieInfoItemBinding;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ARPlusExploreLensGenieInfoViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ArPlusExploreLensGenieInfoItemBinding binding;
        final /* synthetic */ ARPlusExploreLensAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ARPlusExploreLensGenieInfoViewHolder(@NotNull ARPlusExploreLensAdapter aRPlusExploreLensAdapter, ArPlusExploreLensGenieInfoItemBinding arPlusExploreLensGenieInfoItemBinding) {
            super(arPlusExploreLensGenieInfoItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(arPlusExploreLensGenieInfoItemBinding, "binding");
            this.this$0 = aRPlusExploreLensAdapter;
            this.binding = arPlusExploreLensGenieInfoItemBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void navigateToGenieLegalDisclosure() {
            this.this$0.listener.onNavigateToGenieLegalDisclosure();
        }

        public final void bind(@NotNull ARPlusExploreLensRecyclerViewItem.ARPlusExploreLensGenieInfo genieInfo) {
            Intrinsics.checkNotNullParameter(genieInfo, "genieInfo");
            ArPlusExploreLensGenieInfoItemBinding arPlusExploreLensGenieInfoItemBinding = this.binding;
            arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenie.setText(genieInfo.getDescription());
            arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieButton.setText(genieInfo.getPrimaryCTA());
            AppCompatButton appCompatButton = arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieButton;
            Intrinsics.checkNotNullExpressionValue(appCompatButton, "arPlusExploreLensesGenieButton");
            r.e(appCompatButton, !genieInfo.getHasGenieEntitlement());
            arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieRestrictions.setText(genieInfo.getDisclosureText());
            ImageView imageView = arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieRestrictionsButton;
            Intrinsics.checkNotNullExpressionValue(imageView, "arPlusExploreLensesGenieRestrictionsButton");
            j.b(imageView, genieInfo.getDisclosureIcon(), 0, 0, 6, (Object) null);
            r0.C0(arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieRestrictionsContainer, true);
            LinearLayoutCompat linearLayoutCompat = arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieRestrictionsContainer;
            String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.binding.getRoot().getContext().getString(R.string.button_accessibility)), Arrays.copyOf(new Object[]{genieInfo.getDisclosureText() + genieInfo.getDisclosureIconAccessibility()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            linearLayoutCompat.setContentDescription(str);
            arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieRestrictionsButton.setContentDescription(genieInfo.getDisclosureIconAccessibility());
            arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieRestrictionsContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.navigateToGenieLegalDisclosure();
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter$ARPlusExploreLensListener;", "", "onLensSelected", "", ARPlusLensActivity.LENS_ID, "", "onNavigateToGenieLegalDisclosure", "onNavigateToLearnAboutGenie", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ARPlusExploreLensListener {
        void onLensSelected(@NotNull String lensId);

        void onNavigateToGenieLegalDisclosure();

        void onNavigateToLearnAboutGenie();
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter$ARPlusExploreLensViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/photopasslib/databinding/ArPlusExploreLensItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter;Lcom/disney/wdpro/photopasslib/databinding/ArPlusExploreLensItemBinding;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLens;", "exploreLens", "", "bind", "(Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLens;)V", "Lcom/disney/wdpro/photopasslib/databinding/ArPlusExploreLensItemBinding;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ARPlusExploreLensViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ArPlusExploreLensItemBinding binding;
        final /* synthetic */ ARPlusExploreLensAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ARPlusExploreLensViewHolder(@NotNull ARPlusExploreLensAdapter aRPlusExploreLensAdapter, ArPlusExploreLensItemBinding arPlusExploreLensItemBinding) {
            super(arPlusExploreLensItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(arPlusExploreLensItemBinding, "binding");
            this.this$0 = aRPlusExploreLensAdapter;
            this.binding = arPlusExploreLensItemBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(ARPlusExploreLensAdapter aRPlusExploreLensAdapter, ARPlusExploreLensRecyclerViewItem.ARPlusExploreLens aRPlusExploreLens, View view) {
            aRPlusExploreLensAdapter.listener.onLensSelected(aRPlusExploreLens.getLensId());
        }

        public final void bind(@NotNull final ARPlusExploreLensRecyclerViewItem.ARPlusExploreLens exploreLens) {
            Intrinsics.checkNotNullParameter(exploreLens, "exploreLens");
            ArPlusExploreLensItemBinding arPlusExploreLensItemBinding = this.binding;
            final ARPlusExploreLensAdapter aRPlusExploreLensAdapter = this.this$0;
            StringBuilder sb = new StringBuilder();
            ImageView imageView = arPlusExploreLensItemBinding.arPlusExploreLensPreview;
            Intrinsics.checkNotNullExpressionValue(imageView, "arPlusExploreLensPreview");
            String lensPreview = exploreLens.getLensPreview();
            int i = R.drawable.ar_plus_explore_lens_loading;
            j.a(imageView, lensPreview, i, i);
            sb.append(exploreLens.getImageAccessibility());
            ImageView imageView2 = arPlusExploreLensItemBinding.arPlusExploreLensIcon;
            Intrinsics.checkNotNullExpressionValue(imageView2, "arPlusExploreLensIcon");
            j.b(imageView2, exploreLens.getIcon(), 0, 0, 6, (Object) null);
            arPlusExploreLensItemBinding.arPlusExploreLensTitle.setText(exploreLens.getTitle());
            sb.append(exploreLens.getTitle());
            if (exploreLens.getIsGeolocated()) {
                TextView textView = arPlusExploreLensItemBinding.arPlusExploreLensLocation;
                Intrinsics.checkNotNullExpressionValue(textView, "arPlusExploreLensLocation");
                r.g(textView, false, 0L, 3, (Object) null);
                TextView textView2 = arPlusExploreLensItemBinding.arPlusExploreLensLocation;
                Intrinsics.checkNotNullExpressionValue(textView2, "arPlusExploreLensLocation");
                TextViewExtensionsKt.setTextWithIcon(textView2, exploreLens.getLocationIcon(), exploreLens.getLocation(), R.dimen.explore_lenses_card_location_icon_width, R.dimen.explore_lenses_card_location_icon_height);
                sb.append(exploreLens.getLocation());
            } else {
                arPlusExploreLensItemBinding.arPlusExploreLensLocation.setVisibility(4);
            }
            arPlusExploreLensItemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ARPlusExploreLensAdapter.ARPlusExploreLensViewHolder.bind$lambda$0$0(aRPlusExploreLensAdapter, exploreLens, view);
                }
            });
            arPlusExploreLensItemBinding.getRoot().setContentDescription(sb.toString());
            ConstraintLayout root = arPlusExploreLensItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewKt.setAccessibilityRoleDescription(root, Button.class);
        }
    }

    public ARPlusExploreLensAdapter(@NotNull ARPlusExploreLensListener aRPlusExploreLensListener) {
        Intrinsics.checkNotNullParameter(aRPlusExploreLensListener, "listener");
        this.listener = aRPlusExploreLensListener;
        this.uiContent = new ArrayList<>();
    }

    public int getItemCount() {
        return this.uiContent.size();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getItemViewType(int position) throws NoWhenBranchMatchedException {
        ARPlusExploreLensRecyclerViewItem aRPlusExploreLensRecyclerViewItem = this.uiContent.get(position);
        if (aRPlusExploreLensRecyclerViewItem instanceof ARPlusExploreLensRecyclerViewItem.ARPlusExploreLensGenieInfo) {
            return ARPlusExploreLensViewHolderViewType.GENIE_INFO_VIEW_TYPE.ordinal();
        }
        if (aRPlusExploreLensRecyclerViewItem instanceof ARPlusExploreLensRecyclerViewItem.ARPlusExploreLens) {
            return ARPlusExploreLensViewHolderViewType.EXPLORE_LENSES_VIEW_TYPE.ordinal();
        }
        throw new NoWhenBranchMatchedException();
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ARPlusExploreLensGenieInfoViewHolder) {
            ARPlusExploreLensRecyclerViewItem aRPlusExploreLensRecyclerViewItem = this.uiContent.get(position);
            Intrinsics.checkNotNull(aRPlusExploreLensRecyclerViewItem, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model.ARPlusExploreLensRecyclerViewItem.ARPlusExploreLensGenieInfo");
            ((ARPlusExploreLensGenieInfoViewHolder) holder).bind((ARPlusExploreLensRecyclerViewItem.ARPlusExploreLensGenieInfo) aRPlusExploreLensRecyclerViewItem);
        } else if (holder instanceof ARPlusExploreLensViewHolder) {
            ARPlusExploreLensRecyclerViewItem aRPlusExploreLensRecyclerViewItem2 = this.uiContent.get(position);
            Intrinsics.checkNotNull(aRPlusExploreLensRecyclerViewItem2, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model.ARPlusExploreLensRecyclerViewItem.ARPlusExploreLens");
            ((ARPlusExploreLensViewHolder) holder).bind((ARPlusExploreLensRecyclerViewItem.ARPlusExploreLens) aRPlusExploreLensRecyclerViewItem2);
        }
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == ARPlusExploreLensViewHolderViewType.GENIE_INFO_VIEW_TYPE.ordinal()) {
            ArPlusExploreLensGenieInfoItemBinding arPlusExploreLensGenieInfoItemBindingInflate = ArPlusExploreLensGenieInfoItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(arPlusExploreLensGenieInfoItemBindingInflate, "inflate(...)");
            return new ARPlusExploreLensGenieInfoViewHolder(this, arPlusExploreLensGenieInfoItemBindingInflate);
        }
        if (viewType != ARPlusExploreLensViewHolderViewType.EXPLORE_LENSES_VIEW_TYPE.ordinal()) {
            throw new IllegalArgumentException("Invalid ViewType Provided");
        }
        ArPlusExploreLensItemBinding arPlusExploreLensItemBindingInflate = ArPlusExploreLensItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(arPlusExploreLensItemBindingInflate, "inflate(...)");
        return new ARPlusExploreLensViewHolder(this, arPlusExploreLensItemBindingInflate);
    }

    public final void setExploreLensesUIContent(@NotNull List<? extends ARPlusExploreLensRecyclerViewItem> uiContent) {
        Intrinsics.checkNotNullParameter(uiContent, "uiContent");
        this.uiContent = new ArrayList<>(uiContent);
        notifyDataSetChanged();
    }
}
