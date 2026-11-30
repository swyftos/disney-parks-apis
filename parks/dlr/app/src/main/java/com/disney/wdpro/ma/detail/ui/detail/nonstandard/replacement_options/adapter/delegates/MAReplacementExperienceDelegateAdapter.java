package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.adapter.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.ui.databinding.MaReplacementExperienceInfoBinding;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.widget.CircleImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "imageLoader", "<init>", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Companion", "ViewHolder", "Model", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MAReplacementExperienceDelegateAdapter implements c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 707;

    @NotNull
    private final MAImageLoader imageLoader;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0016J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\u0015\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J[\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010)\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020 HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "id", "", "type", "name", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "location", "contentDescription", "asset", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "onExperienceSelection", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Lkotlin/jvm/functions/Function1;)V", "getId", "()Ljava/lang/String;", "getType", "getName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLocation", "getContentDescription", "getAsset", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getOnExperienceSelection", "()Lkotlin/jvm/functions/Function1;", "compareContentTo", "", MADetailCMSLabelInfo.OTHER, "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "hashCode", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

        @NotNull
        private final MAImageAssetType asset;

        @NotNull
        private final TextWithAccessibility contentDescription;

        @NotNull
        private final String id;

        @NotNull
        private final TextWithAccessibility location;

        @NotNull
        private final TextWithAccessibility name;

        @NotNull
        private final Function1<Model, Unit> onExperienceSelection;

        @NotNull
        private final String type;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(@NotNull String str, @NotNull String str2, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull MAImageAssetType mAImageAssetType, @NotNull Function1<? super Model, Unit> function1) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "type");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "name");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "location");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "contentDescription");
            Intrinsics.checkNotNullParameter(mAImageAssetType, "asset");
            Intrinsics.checkNotNullParameter(function1, "onExperienceSelection");
            this.id = str;
            this.type = str2;
            this.name = textWithAccessibility;
            this.location = textWithAccessibility2;
            this.contentDescription = textWithAccessibility3;
            this.asset = mAImageAssetType;
            this.onExperienceSelection = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, String str, String str2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAImageAssetType mAImageAssetType, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.id;
            }
            if ((i & 2) != 0) {
                str2 = model.type;
            }
            if ((i & 4) != 0) {
                textWithAccessibility = model.name;
            }
            if ((i & 8) != 0) {
                textWithAccessibility2 = model.location;
            }
            if ((i & 16) != 0) {
                textWithAccessibility3 = model.contentDescription;
            }
            if ((i & 32) != 0) {
                mAImageAssetType = model.asset;
            }
            if ((i & 64) != 0) {
                function1 = model.onExperienceSelection;
            }
            MAImageAssetType mAImageAssetType2 = mAImageAssetType;
            Function1 function2 = function1;
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
            TextWithAccessibility textWithAccessibility5 = textWithAccessibility;
            return model.copy(str, str2, textWithAccessibility5, textWithAccessibility2, textWithAccessibility4, mAImageAssetType2, function2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getLocation() {
            return this.location;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MAImageAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final Function1<Model, Unit> component7() {
            return this.onExperienceSelection;
        }

        @NotNull
        public final Model copy(@NotNull String id, @NotNull String type, @NotNull TextWithAccessibility name, @NotNull TextWithAccessibility location, @NotNull TextWithAccessibility contentDescription, @NotNull MAImageAssetType asset, @NotNull Function1<? super Model, Unit> onExperienceSelection) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(onExperienceSelection, "onExperienceSelection");
            return new Model(id, type, name, location, contentDescription, asset, onExperienceSelection);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.id, model.id) && Intrinsics.areEqual(this.type, model.type) && Intrinsics.areEqual(this.name, model.name) && Intrinsics.areEqual(this.location, model.location) && Intrinsics.areEqual(this.contentDescription, model.contentDescription) && Intrinsics.areEqual(this.asset, model.asset) && Intrinsics.areEqual(this.onExperienceSelection, model.onExperienceSelection);
        }

        @NotNull
        public final MAImageAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final TextWithAccessibility getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final TextWithAccessibility getLocation() {
            return this.location;
        }

        @NotNull
        public final TextWithAccessibility getName() {
            return this.name;
        }

        @NotNull
        public final Function1<Model, Unit> getOnExperienceSelection() {
            return this.onExperienceSelection;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int getViewType() {
            return 707;
        }

        public int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.name.hashCode()) * 31) + this.location.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.asset.hashCode()) * 31) + this.onExperienceSelection.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return (other instanceof Model) && Intrinsics.areEqual(this.id, ((Model) other).id);
        }

        @NotNull
        public String toString() {
            return "Model(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", location=" + this.location + ", contentDescription=" + this.contentDescription + ", asset=" + this.asset + ", onExperienceSelection=" + this.onExperienceSelection + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/detail/ui/databinding/MaReplacementExperienceInfoBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter;Lcom/disney/wdpro/ma/detail/ui/databinding/MaReplacementExperienceInfoBinding;)V", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter$Model;)V", "Lcom/disney/wdpro/support/widget/CircleImageView;", "experienceImageView", "Lcom/disney/wdpro/support/widget/CircleImageView;", "Landroid/widget/TextView;", "experienceNameTextView", "Landroid/widget/TextView;", "experienceLocation", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final CircleImageView experienceImageView;

        @NotNull
        private final TextView experienceLocation;

        @NotNull
        private final TextView experienceNameTextView;
        final /* synthetic */ MAReplacementExperienceDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MAReplacementExperienceDelegateAdapter mAReplacementExperienceDelegateAdapter, MaReplacementExperienceInfoBinding maReplacementExperienceInfoBinding) {
            super(maReplacementExperienceInfoBinding.getRoot());
            Intrinsics.checkNotNullParameter(maReplacementExperienceInfoBinding, "binding");
            this.this$0 = mAReplacementExperienceDelegateAdapter;
            CircleImageView circleImageView = maReplacementExperienceInfoBinding.experienceImageView;
            Intrinsics.checkNotNullExpressionValue(circleImageView, "experienceImageView");
            this.experienceImageView = circleImageView;
            TextView textView = maReplacementExperienceInfoBinding.experienceNameTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "experienceNameTextView");
            this.experienceNameTextView = textView;
            TextView textView2 = maReplacementExperienceInfoBinding.experienceLocation;
            Intrinsics.checkNotNullExpressionValue(textView2, "experienceLocation");
            this.experienceLocation = textView2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model) {
            model.getOnExperienceSelection().invoke(model);
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.adapter.delegates.a
                public final Object invoke() {
                    return MAReplacementExperienceDelegateAdapter.ViewHolder.bind$lambda$0(model);
                }
            }, 1, (Object) null);
            this.experienceNameTextView.setText(model.getName().getText());
            this.experienceLocation.setText(model.getLocation().getText());
            MAImageLoader.load$default(this.this$0.imageLoader, model.getAsset(), this.experienceImageView, (MAImageCropStrategy) null, 4, (Object) null);
            ((RecyclerView.g0) this).itemView.setContentDescription(model.getContentDescription().getAccessibilityText());
        }
    }

    public MAReplacementExperienceDelegateAdapter(@NotNull MAImageLoader mAImageLoader) {
        Intrinsics.checkNotNullParameter(mAImageLoader, "imageLoader");
        this.imageLoader = mAImageLoader;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MaReplacementExperienceInfoBinding maReplacementExperienceInfoBindingInflate = MaReplacementExperienceInfoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(maReplacementExperienceInfoBindingInflate, "inflate(...)");
        return new ViewHolder(this, maReplacementExperienceInfoBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
