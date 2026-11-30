package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facilityui.databinding.FinderitemRowImportantInfoBinding;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.disney.wdpro.support.views.CustomExpandableTextView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u001c\u0010\r\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u001c\u0010\u000f\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityImportInfoDelegateAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityImportInfoDelegateAdapter$FacilityImportantInfoViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "finderDetailViewModel", "onBindStickyHeaderViewHolder", "type", "setImportantInfo", MapController.ITEM_LAYER_TAG, "buildDefaultDescription", "Landroid/text/Spanned;", "buildHotPageDescription", "", "isHotPageType", "", "FacilityImportantInfoViewHolder", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityImportInfoDelegateAdapter implements StickyHeaderDelegateAdapter<FacilityImportantInfoViewHolder, FinderDetailViewModel> {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityImportInfoDelegateAdapter$FacilityImportantInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderitemRowImportantInfoBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/FacilityImportInfoDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderitemRowImportantInfoBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderitemRowImportantInfoBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class FacilityImportantInfoViewHolder extends RecyclerView.ViewHolder {
        private final FinderitemRowImportantInfoBinding binding;
        final /* synthetic */ FacilityImportInfoDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityImportantInfoViewHolder(FacilityImportInfoDelegateAdapter facilityImportInfoDelegateAdapter, FinderitemRowImportantInfoBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = facilityImportInfoDelegateAdapter;
            this.binding = binding;
        }

        public final FinderitemRowImportantInfoBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public FacilityImportInfoDelegateAdapter() {
    }

    private final Spanned buildDefaultDescription(FinderDetailViewModel item) {
        String importantInfoTitle = item.getFinderDetailModel().getImportantInfoTitle();
        Intrinsics.checkNotNullExpressionValue(importantInfoTitle, "getImportantInfoTitle(...)");
        String str = item.getFinderDetailModel().getimportantInfoContent();
        Intrinsics.checkNotNullExpressionValue(str, "getimportantInfoContent(...)");
        Spanned spannedFromHtml = Html.fromHtml(importantInfoTitle + "  " + StringsKt.replace$default(StringsKt.replace$default(StringsKt.trim(str).toString(), "<p>", "", false, 4, (Object) null), "</p>", "", false, 4, (Object) null), 63);
        Intrinsics.checkNotNull(spannedFromHtml);
        return spannedFromHtml;
    }

    private final CharSequence buildHotPageDescription(FinderDetailViewModel item) {
        String description = item.getFinderItem().getDescription();
        Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
        return TextUtils.isEmpty(description) ? "" : Html.fromHtml(description, 63);
    }

    private final boolean isHotPageType(FinderDetailViewModel item) {
        return FacilityDisplayInType.HOT_PAGE == item.getFacilityDisplayInType();
    }

    private final void setImportantInfo(FacilityImportantInfoViewHolder holder, FinderDetailViewModel item) {
        FinderitemRowImportantInfoBinding binding = holder.getBinding();
        binding.topDividerLine.setVisibility(FacilityDisplayInType.HOT_PAGE == item.getFacilityDisplayInType() ? 0 : 8);
        CustomExpandableTextView customExpandableTextView = binding.expandableTextView;
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        customExpandableTextView.initWidth(finderUtils.getScreenRealWidth(context));
        binding.expandableTextView.setMaxLines(3);
        binding.expandableTextView.setCloseInNewLine(true);
        binding.expandableTextView.setLinkColor(holder.itemView.getContext().getColor(R.color.shdr_mulan_activate_blue));
        binding.expandableTextView.setOpenSuffixColor(holder.itemView.getContext().getColor(R.color.shdr_mulan_activate_blue));
        binding.expandableTextView.setCloseSuffixColor(holder.itemView.getContext().getColor(R.color.shdr_mulan_activate_blue));
        binding.expandableTextView.setTitleColor(holder.itemView.getContext().getColor(R.color.shdr_mulan_gray_eighty));
        if (isHotPageType(item)) {
            binding.expandableTextView.setOriginalText(buildHotPageDescription(item));
            binding.dividerLine.setVisibility(0);
            return;
        }
        String importantInfoTitle = item.getFinderDetailModel().getImportantInfoTitle();
        Intrinsics.checkNotNullExpressionValue(importantInfoTitle, "getImportantInfoTitle(...)");
        binding.expandableTextView.setTitleSuffix(importantInfoTitle);
        binding.expandableTextView.setOriginalText(buildDefaultDescription(item));
        binding.dividerLine.setVisibility(8);
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(FacilityImportantInfoViewHolder holder, FinderDetailViewModel type) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(type, "type");
        onBindViewHolder(holder, type);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacilityImportantInfoViewHolder holder, FinderDetailViewModel finderDetailViewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(finderDetailViewModel, "finderDetailViewModel");
        setImportantInfo(holder, finderDetailViewModel);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public FacilityImportantInfoViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderitemRowImportantInfoBinding finderitemRowImportantInfoBindingInflate = FinderitemRowImportantInfoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderitemRowImportantInfoBindingInflate, "inflate(...)");
        return new FacilityImportantInfoViewHolder(this, finderitemRowImportantInfoBindingInflate);
    }
}
