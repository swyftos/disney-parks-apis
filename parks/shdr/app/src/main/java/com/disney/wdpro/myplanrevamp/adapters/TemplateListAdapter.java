package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.disney.wdpro.facilityui.views.CustomizeCropImageView;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.TemplateListItemLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.SectionInfo;
import com.disney.wdpro.myplanrevamp.model.TagFilter;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.google.android.material.textview.MaterialTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000bJ \u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/TemplateListAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "Lcom/disney/wdpro/myplanrevamp/model/SectionInfo;", "Lcom/disney/wdpro/myplanrevamp/databinding/TemplateListItemLayoutBinding;", "context", "Landroid/content/Context;", "dataList", "", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "onTagItemClick", "Lkotlin/Function1;", "", "setOnTagItemClickListener", "listener", "bindData", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "initTitleAndProjectTagView", "initTagView", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplateListAdapter extends ViewBindingBaseAdapter<SectionInfo, TemplateListItemLayoutBinding> {
    private final Context context;
    private Function1 onTagItemClick;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.adapters.TemplateListAdapter$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, TemplateListItemLayoutBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/myplanrevamp/databinding/TemplateListItemLayoutBinding;", 0);
        }

        public final TemplateListItemLayoutBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return TemplateListItemLayoutBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateListAdapter(Context context, List<SectionInfo> dataList) {
        super(context, AnonymousClass1.INSTANCE, dataList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.context = context;
    }

    private final void initTagView(TemplateListItemLayoutBinding binding, final SectionInfo item) {
        List<String> listEmptyList;
        binding.textFlowLayout.setSubViewMaxRows(2);
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        String colorValue = viewUtils.formatColorValue(item.getTagColor());
        if (colorValue != null) {
            binding.textFlowLayout.setSubTextColor(colorValue);
        }
        String colorValue2 = viewUtils.formatColorValue(item.getTagBackgroundColor());
        if (colorValue2 != null) {
            binding.textFlowLayout.setSubViewBackground(colorValue2);
        }
        binding.textFlowLayout.setSubTextSize(12.0f);
        List<TagFilter> buttonCardTag = item.getButtonCardTag();
        if (buttonCardTag != null) {
            listEmptyList = new ArrayList<>();
            Iterator<T> it = buttonCardTag.iterator();
            while (it.hasNext()) {
                String value = ((TagFilter) it.next()).getValue();
                if (value != null) {
                    listEmptyList.add(value);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        binding.textFlowLayout.initData(listEmptyList);
        binding.textFlowLayout.setOnTabClickListener(new TextFlowLayout.OnTabClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.TemplateListAdapter.initTagView.3
            @Override // com.disney.wdpro.support.widget.TextFlowLayout.OnTabClickListener
            public void onTabClick(int position, TextView textView) {
                Function1 function1 = TemplateListAdapter.this.onTagItemClick;
                if (function1 != null) {
                    function1.invoke(item);
                }
            }
        });
    }

    private final void initTitleAndProjectTagView(final TemplateListItemLayoutBinding binding, final SectionInfo item) {
        if (!TextUtils.isEmpty(item.getButtonCardTitle())) {
            binding.titleTv.post(new Runnable() { // from class: com.disney.wdpro.myplanrevamp.adapters.TemplateListAdapter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateListAdapter.initTitleAndProjectTagView$lambda$1(binding, item);
                }
            });
        }
        MaterialTextView materialTextView = binding.projectCountTv;
        String itemsNumber = item.getItemsNumber();
        if (itemsNumber == null) {
            itemsNumber = "";
        }
        materialTextView.setText(itemsNumber);
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        MaterialTextView projectCountTv = binding.projectCountTv;
        Intrinsics.checkNotNullExpressionValue(projectCountTv, "projectCountTv");
        viewUtils.setTextColorStr(projectCountTv, item.getTagColor());
        ImageView imageView = binding.projectCountIv;
        String itemsNumber2 = item.getItemsNumber();
        imageView.setVisibility((itemsNumber2 == null || itemsNumber2.length() == 0) ? 8 : 0);
        String itemsNumberIcon = item.getItemsNumberIcon();
        if (itemsNumberIcon == null || itemsNumberIcon.length() == 0) {
            return;
        }
        Glide.with(this.context).load(item.getItemsNumberIcon()).into(binding.projectCountIv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTitleAndProjectTagView$lambda$1(TemplateListItemLayoutBinding templateListItemLayoutBinding, SectionInfo sectionInfo) {
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        MaterialTextView titleTv = templateListItemLayoutBinding.titleTv;
        Intrinsics.checkNotNullExpressionValue(titleTv, "titleTv");
        viewUtils.setTextColorStr(titleTv, sectionInfo.getColorValue());
        try {
            MaterialTextView materialTextView = templateListItemLayoutBinding.titleTv;
            String buttonCardTitle = sectionInfo.getButtonCardTitle();
            Intrinsics.checkNotNull(buttonCardTitle);
            materialTextView.setText(viewUtils.buildHtmlDescription(buttonCardTitle));
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
    public void bindData(TemplateListItemLayoutBinding binding, SectionInfo item, int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        initTitleAndProjectTagView(binding, item);
        initTagView(binding, item);
        String buttonCardImage = item.getButtonCardImage();
        if (buttonCardImage != null && buttonCardImage.length() != 0) {
            Glide.with(this.context).load(item.getButtonCardImage()).placeholder(R.drawable.icon_template_list_defulat_bg).error(R.drawable.icon_template_list_defulat_bg).into(binding.templateIv);
            binding.templateIv.requestLayout();
        }
        CustomizeCropImageView customizeCropImageView = binding.templateIv;
        String buttonCardImage2 = item.getButtonCardImage();
        customizeCropImageView.setVisibility((buttonCardImage2 == null || buttonCardImage2.length() == 0) ? 8 : 0);
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        ConstraintLayout contentCl = binding.contentCl;
        Intrinsics.checkNotNullExpressionValue(contentCl, "contentCl");
        ViewUtils.setGradientBackground$default(viewUtils, contentCl, item.getButtonCardBackgroundImage(), item.getStartColor(), null, item.getEndColor(), item.getButtonCardBackgroundColorStyle(), 8, null);
        ViewGroup.LayoutParams layoutParams = binding.itemCardView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.context.getResources().getDimensionPixelSize(position == getItemCount() + (-1) ? com.disney.wdpro.support.R.dimen.margin_16 : com.disney.wdpro.support.R.dimen.zero_dimen);
    }

    public final void setOnTagItemClickListener(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTagItemClick = listener;
    }
}
