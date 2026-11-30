package com.disney.wdpro.dine.mvvm.common.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.databinding.DineUiBinderHorizontalGrayLineViewBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$Model;)V", "Companion", "ViewHolder", "Model", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HorizontalGrayLineDA implements c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 607;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B7\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "marginTop", "marginBottom", "marginStart", "marginEnd", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getViewType", "()I", "Ljava/lang/Integer;", "getMarginTop", "()Ljava/lang/Integer;", "getMarginBottom", "getMarginStart", "getMarginEnd", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {

        @Nullable
        private final Integer marginBottom;

        @Nullable
        private final Integer marginEnd;

        @Nullable
        private final Integer marginStart;

        @Nullable
        private final Integer marginTop;

        public Model() {
            this(null, null, null, null, 15, null);
        }

        @Nullable
        public final Integer getMarginBottom() {
            return this.marginBottom;
        }

        @Nullable
        public final Integer getMarginEnd() {
            return this.marginEnd;
        }

        @Nullable
        public final Integer getMarginStart() {
            return this.marginStart;
        }

        @Nullable
        public final Integer getMarginTop() {
            return this.marginTop;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 607;
        }

        public Model(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
            this.marginTop = num;
            this.marginBottom = num2;
            this.marginStart = num3;
            this.marginEnd = num4;
        }

        public /* synthetic */ Model(Integer num, Integer num2, Integer num3, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiBinderHorizontalGrayLineViewBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$Model;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHorizontalGrayLineDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HorizontalGrayLineDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n20#2:49\n1#3:50\n*S KotlinDebug\n*F\n+ 1 HorizontalGrayLineDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$ViewHolder\n*L\n24#1:49\n*E\n"})
    public static final class ViewHolder extends LayoutViewHolder<DineUiBinderHorizontalGrayLineViewBinding> {
        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiBinderHorizontalGrayLineViewBinding dineUiBinderHorizontalGrayLineViewBindingInflate = DineUiBinderHorizontalGrayLineViewBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiBinderHorizontalGrayLineViewBindingInflate, "create(...)");
            super(dineUiBinderHorizontalGrayLineViewBindingInflate);
        }

        public final void bind$dine_ui_release(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            RecyclerView.r layoutParams = getBinding().getRoot().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.r rVar = layoutParams;
            Integer marginTop = item.getMarginTop();
            if (marginTop != null) {
                ((ViewGroup.MarginLayoutParams) rVar).topMargin = marginTop.intValue();
            }
            Integer marginBottom = item.getMarginBottom();
            if (marginBottom != null) {
                ((ViewGroup.MarginLayoutParams) rVar).bottomMargin = marginBottom.intValue();
            }
            Integer marginStart = item.getMarginStart();
            if (marginStart != null) {
                rVar.setMarginStart(marginStart.intValue());
            }
            Integer marginEnd = item.getMarginEnd();
            if (marginEnd != null) {
                rVar.setMarginEnd(marginEnd.intValue());
            }
        }
    }

    @Inject
    public HorizontalGrayLineDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
