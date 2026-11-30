package com.disney.wdpro.dine.mvvm.common.adapter;

import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.model.StringExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.databinding.DineUiSimpleTextItemBinding;
import com.disney.wdpro.dine.util.DineConstants;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextDelegateAdapter$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;)V", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SimpleTextDelegateAdapter implements c<ViewHolder, SimpleTextRecyclerModel> {
    public static final int VIEW_TYPE = 109;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSimpleTextItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSimpleTextDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleTextDelegateAdapter.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextDelegateAdapter$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n20#2:91\n1#3:92\n*S KotlinDebug\n*F\n+ 1 SimpleTextDelegateAdapter.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextDelegateAdapter$ViewHolder\n*L\n35#1:91\n*E\n"})
    public static final class ViewHolder extends LayoutViewHolder<DineUiSimpleTextItemBinding> {
        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiSimpleTextItemBinding dineUiSimpleTextItemBindingInflate = DineUiSimpleTextItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiSimpleTextItemBindingInflate, "create(...)");
            super(dineUiSimpleTextItemBindingInflate);
        }

        public final void bind$dine_ui_release(@NotNull SimpleTextRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            AppCompatTextView root = getBinding().getRoot();
            Intrinsics.checkNotNull(root);
            ViewExtensionsKt.setAsVisible(root);
            root.setMovementMethod(LinkMovementMethod.getInstance());
            root.setText(item.getScreenType() == d.STACK ? StringsKt.trim(StringExtensionsKt.toHtml(StringsKt.replace$default(StringsKt.replace$default(item.getText(), DineConstants.DEEP_LINK_QUERY_PARAMETER_FOUNDATION_TRUE, "", false, 4, (Object) null), DineConstants.DEEP_LINK_QUERY_PARAMETER_ENCODED_FOUNDATION_TRUE, "", false, 4, (Object) null))) : StringsKt.trim(StringExtensionsKt.toHtml(item.getText())));
            Integer color = item.getColor();
            if (color != null) {
                root.setTextColor(androidx.core.content.a.getColor(root.getContext(), color.intValue()));
            }
            Float textSize = item.getTextSize();
            if (textSize != null) {
                root.setTextSize(1, textSize.floatValue());
            }
            Integer marginTop = item.getMarginTop();
            if (marginTop != null) {
                int iIntValue = marginTop.intValue();
                ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = root.getResources().getDimensionPixelSize(iIntValue);
                root.setLayoutParams(marginLayoutParams);
            }
            Integer marginBottom = item.getMarginBottom();
            if (marginBottom != null) {
                int iIntValue2 = marginBottom.intValue();
                ViewGroup.LayoutParams layoutParams2 = root.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.bottomMargin = root.getResources().getDimensionPixelSize(iIntValue2);
                root.setLayoutParams(marginLayoutParams2);
            }
            Integer marginRight = item.getMarginRight();
            if (marginRight != null) {
                int iIntValue3 = marginRight.intValue();
                ViewGroup.LayoutParams layoutParams3 = root.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.rightMargin = root.getResources().getDimensionPixelSize(iIntValue3);
                root.setLayoutParams(marginLayoutParams3);
            }
            Integer marginLeft = item.getMarginLeft();
            if (marginLeft != null) {
                int iIntValue4 = marginLeft.intValue();
                ViewGroup.LayoutParams layoutParams4 = root.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                marginLayoutParams4.leftMargin = root.getResources().getDimensionPixelSize(iIntValue4);
                root.setLayoutParams(marginLayoutParams4);
            }
            Integer textStyle = item.getTextStyle();
            if (textStyle != null) {
                root.setTextAppearance(textStyle.intValue());
            }
        }
    }

    @Inject
    public SimpleTextDelegateAdapter() {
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
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull SimpleTextRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
