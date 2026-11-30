package com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter;

import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.w0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListCellBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListDividerBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListHeaderBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListNoticeBarBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListSectionBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListTabSectionBinding;
import com.disney.commerce.hkdlcommercelib.extensions.ImageViewXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.model.OnePlatformSection;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.model.OnePlatformSectionItem;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLMultiBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.views.d0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0017\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0084\u0001\u0012!\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r\u00126\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0004\b\u0013\u0010\u0014R)\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\t0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/OnePlatformListAdapter;", "Lcom/disney/hkdlcore/views/bases/HKDLMultiBaseAdapter;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem;", "onClickNoticeBar", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ParameterName;", "name", MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "onClickSelectButton", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Product;", "onClickHeader", "Lkotlin/Function0;", "onClickTab", "Lkotlin/Function2;", C4Constants.LogDomain.DEFAULT, "index", "tabName", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOnePlatformListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/OnePlatformListAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,365:1\n257#2,2:366\n257#2,2:368\n255#2,4:370\n257#2,2:374\n257#2,2:376\n*S KotlinDebug\n*F\n+ 1 OnePlatformListAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/OnePlatformListAdapter\n*L\n66#1:366,2\n68#1:368,2\n73#1:370,4\n85#1:374,2\n86#1:376,2\n*E\n"})
public class OnePlatformListAdapter extends HKDLMultiBaseAdapter<OnePlatformSectionItem> {
    private final Function0<Unit> onClickHeader;
    private final Function1<String, Unit> onClickNoticeBar;
    private final Function1<OnePlatformSectionItem.Product, Unit> onClickSelectButton;
    private final Function2<Integer, String, Unit> onClickTab;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = HKDLMultiBaseAdapter.$stable;

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J^\u0010\u0004\u001a\u00020\u000526\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00050\u00072\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u001e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019J*\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00050 ¨\u0006!"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/OnePlatformListAdapter$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "invalidateFilterTabSection", C4Constants.LogDomain.DEFAULT, "onClickTab", "Lkotlin/Function2;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ParameterName;", "name", "index", C4Constants.LogDomain.DEFAULT, "tabName", "list", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSection;", "tabListScrollView", "Landroid/widget/HorizontalScrollView;", "tabListContainer", "Landroid/widget/LinearLayout;", "setFilterTabSelection", "currentSelectedIndex", "sectionContentView", "isAtTheBottomOfList", C4Constants.LogDomain.DEFAULT, "bindProduct", "binding", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceOnePlatformListCellBinding;", "model", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Product;", "onClickCallback", "Lkotlin/Function1;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nOnePlatformListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/OnePlatformListAdapter$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,365:1\n1878#2,3:366\n295#2,2:369\n257#3,2:371\n257#3,2:373\n*S KotlinDebug\n*F\n+ 1 OnePlatformListAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/OnePlatformListAdapter$Companion\n*L\n130#1:366,3\n174#1:369,2\n335#1:371,2\n352#1:373,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invalidateFilterTabSection$lambda$0$0(Function2 function2, int i, String str, View view) {
            function2.invoke(Integer.valueOf(i), str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invalidateFilterTabSection$lambda$2(LinearLayout linearLayout, int i, HorizontalScrollView horizontalScrollView) {
            int i2 = 0;
            int width = 0;
            for (View view : w0.a(linearLayout)) {
                int i3 = i2 + 1;
                if (view instanceof LinearLayout) {
                    if (i2 == i) {
                        break;
                    } else {
                        width += ((LinearLayout) view).getWidth();
                    }
                }
                i2 = i3;
            }
            horizontalScrollView.smoothScrollTo(width, 0);
        }

        public final void bindProduct(CommerceOnePlatformListCellBinding binding, final OnePlatformSectionItem.Product model, final Function1<? super OnePlatformSectionItem.Product, Unit> onClickCallback) {
            String price;
            ImageView imageView;
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(onClickCallback, "onClickCallback");
            Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("{productTag}", model.getProductTag()), TuplesKt.to("{productCode}", model.getProductCode())});
            LinearLayout linearLayout = binding.viewContainer;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "viewContainer");
            ViewXKt.setContentDesc(linearLayout, AutomationID.ONE_PLATFORM_LISTING_PRODUCT_ROW, mapMapOf);
            ImageView imageView2 = binding.imageView;
            Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
            ViewXKt.setContentDesc(imageView2, AutomationID.ONE_PLATFORM_LISTING_PRODUCT_IMAGE, mapMapOf);
            TextView textView = binding.productName;
            Intrinsics.checkNotNullExpressionValue(textView, "productName");
            ViewXKt.setContentDesc(textView, AutomationID.ONE_PLATFORM_LISTING_PRODUCT_LABEL_TITLE, mapMapOf);
            TextView textView2 = binding.productDesc;
            Intrinsics.checkNotNullExpressionValue(textView2, "productDesc");
            ViewXKt.setContentDesc(textView2, AutomationID.ONE_PLATFORM_LISTING_PRODUCT_LABEL_DESCR, mapMapOf);
            TextView textView3 = binding.productPrice;
            Intrinsics.checkNotNullExpressionValue(textView3, "productPrice");
            ViewXKt.setContentDesc(textView3, AutomationID.ONE_PLATFORM_LISTING_PRODUCT_LABEL_PRICE, mapMapOf);
            TextView textView4 = binding.productUnit;
            Intrinsics.checkNotNullExpressionValue(textView4, "productUnit");
            ViewXKt.setContentDesc(textView4, AutomationID.ONE_PLATFORM_LISTING_PRODUCT_LABEL_UNIT, mapMapOf);
            binding.productName.setText(model.getTitle());
            binding.productDesc.setText(model.getDesc());
            Context context = binding.productPrice.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strLocalize = ViewKt.localize(context, "page_detail.label.hkd.text");
            TextView textView5 = binding.productPrice;
            if (StringsKt.isBlank(strLocalize)) {
                price = model.getPrice();
            } else {
                price = strLocalize + model.getPrice();
            }
            textView5.setText(price);
            String unit = model.getUnit();
            if (unit == null || !(!StringsKt.isBlank(unit))) {
                binding.productUnit.setText((CharSequence) null);
                binding.productUnit.setVisibility(8);
            } else {
                binding.productUnit.setText(" " + model.getUnit());
                binding.productUnit.setVisibility(0);
            }
            try {
                Result.Companion companion = Result.Companion;
                String imageUrl = model.getImageUrl();
                if (imageUrl == null || !(!StringsKt.isBlank(imageUrl))) {
                    binding.imageView.setImageDrawable(null);
                    imageView = Unit.INSTANCE;
                } else {
                    imageView = binding.imageView;
                    Intrinsics.checkNotNull(imageView);
                    String imageUrl2 = model.getImageUrl();
                    if (imageUrl2 == null) {
                        imageUrl2 = C4Constants.LogDomain.DEFAULT;
                    }
                    ImageViewXKt.load$default(imageView, imageUrl2, null, 2, null);
                    Intrinsics.checkNotNull(imageView);
                }
                Result.constructor-impl(imageView);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            ImageView imageView3 = binding.selectButtonAdd;
            imageView3.setContentDescription(model.getPlusButtonContentDescriptionValue());
            Intrinsics.checkNotNull(imageView3);
            imageView3.setVisibility(!model.isSelectButton() && !model.isDimmed() ? 0 : 8);
            imageView3.setColorFilter(androidx.core.content.a.getColor(imageView3.getContext(), model.isMaxQuantityReached() ? j70.c.hyperion_blue_300 : j70.c.hyperion_blue_700));
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    onClickCallback.invoke(model);
                }
            });
            TextView textView6 = binding.selectButton;
            textView6.setContentDescription(model.getSelectButtonContentDescriptionValue());
            Intrinsics.checkNotNull(textView6);
            textView6.setVisibility(model.isSelectButton() && !model.isDimmed() ? 0 : 8);
            Context context2 = binding.selectButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView6.setText(ViewKt.localize(context2, "page.btn.select.text"));
            textView6.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    onClickCallback.invoke(model);
                }
            });
            if (model.isDimmed()) {
                binding.viewContainer.setAlpha(0.7f);
            } else {
                binding.viewContainer.setAlpha(1.0f);
            }
        }

        public final void invalidateFilterTabSection(final Function2<? super Integer, ? super String, Unit> onClickTab, List<OnePlatformSection> list, final HorizontalScrollView tabListScrollView, final LinearLayout tabListContainer) {
            Intrinsics.checkNotNullParameter(onClickTab, "onClickTab");
            Intrinsics.checkNotNullParameter(tabListScrollView, "tabListScrollView");
            Intrinsics.checkNotNullParameter(tabListContainer, "tabListContainer");
            if (list == null) {
                return;
            }
            tabListContainer.removeAllViews();
            List<OnePlatformSection> list2 = list;
            Iterator<T> it = list2.iterator();
            final int i = 0;
            while (true) {
                Object obj = null;
                if (!it.hasNext()) {
                    for (Object obj2 : list2) {
                        if (((OnePlatformSection) obj2).isSelected()) {
                            obj = obj2;
                            break;
                        }
                    }
                    OnePlatformSection onePlatformSection = (OnePlatformSection) obj;
                    final int sectionIndex = onePlatformSection != null ? onePlatformSection.getSectionIndex() : 0;
                    setFilterTabSelection(sectionIndex, tabListContainer, sectionIndex == list.size() - 1);
                    tabListContainer.post(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            OnePlatformListAdapter.Companion.invalidateFilterTabSection$lambda$2(tabListContainer, sectionIndex, tabListScrollView);
                        }
                    });
                    return;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                OnePlatformSection onePlatformSection2 = (OnePlatformSection) next;
                View viewInflate = LayoutInflater.from(tabListContainer.getContext()).inflate(R.layout.commerce_one_platform_list_section_cell, (ViewGroup) tabListContainer, false);
                LinearLayout linearLayout = viewInflate instanceof LinearLayout ? (LinearLayout) viewInflate : null;
                if (linearLayout == null) {
                    return;
                }
                HyperionButton hyperionButtonFindViewById = linearLayout.findViewById(R.id.btnSection);
                Context context = hyperionButtonFindViewById.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final String strLocalize = ViewKt.localize(context, onePlatformSection2.getTitle());
                hyperionButtonFindViewById.setText(strLocalize);
                hyperionButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        OnePlatformListAdapter.Companion.invalidateFilterTabSection$lambda$0$0(onClickTab, i, strLocalize, view);
                    }
                });
                View viewFindViewById = linearLayout.findViewById(R.id.startSpace);
                View viewFindViewById2 = linearLayout.findViewById(R.id.endSpace);
                if (i == 0) {
                    viewFindViewById.setVisibility(0);
                    viewFindViewById2.setVisibility(8);
                } else if (i == list.size() - 1) {
                    viewFindViewById.setVisibility(8);
                    viewFindViewById2.setVisibility(0);
                } else {
                    viewFindViewById.setVisibility(8);
                    viewFindViewById2.setVisibility(8);
                }
                tabListContainer.addView(linearLayout);
                ViewXKt.setContentDesc(linearLayout, AutomationID.ONE_PLATFORM_LISTING_FILTER, MapsKt.mapOf(TuplesKt.to("{productTag}", onePlatformSection2.getProductTag())));
                i = i2;
            }
        }

        public final void setFilterTabSelection(int currentSelectedIndex, LinearLayout sectionContentView, boolean isAtTheBottomOfList) {
            Intrinsics.checkNotNullParameter(sectionContentView, "sectionContentView");
            int childCount = sectionContentView.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = sectionContentView.getChildAt(i2);
                LinearLayout linearLayout = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
                View childAt2 = linearLayout != null ? linearLayout.getChildAt(1) : null;
                HyperionButton hyperionButton = childAt2 instanceof HyperionButton ? (HyperionButton) childAt2 : null;
                if (hyperionButton != null) {
                    if (i == (isAtTheBottomOfList ? sectionContentView.getChildCount() - 1 : currentSelectedIndex)) {
                        hyperionButton.v(new d0(androidx.core.content.a.getColor(hyperionButton.getContext(), j70.c.hyperion_blue_900), -1, 0, 4, (DefaultConstructorMarker) null), new d0(androidx.core.content.a.getColor(hyperionButton.getContext(), j70.c.white), androidx.core.content.a.getColor(hyperionButton.getContext(), j70.c.hyperion_blue_900), 0, 4, (DefaultConstructorMarker) null), new d0(androidx.core.content.a.getColor(hyperionButton.getContext(), j70.c.hyperion_blue_900), androidx.core.content.a.getColor(hyperionButton.getContext(), j70.c.hyperion_blue_900), 0, 4, (DefaultConstructorMarker) null));
                    } else {
                        hyperionButton.v(new d0(-1, androidx.core.content.a.getColor(hyperionButton.getContext(), j70.c.hyperion_blue_900), 0, 4, (DefaultConstructorMarker) null), new d0(androidx.core.content.a.getColor(hyperionButton.getContext(), j70.c.hyperion_blue_700), androidx.core.content.a.getColor(hyperionButton.getContext(), j70.c.white), 0, 4, (DefaultConstructorMarker) null), new d0(androidx.core.content.a.getColor(hyperionButton.getContext(), j70.c.hyperion_blue_700), androidx.core.content.a.getColor(hyperionButton.getContext(), j70.c.hyperion_blue_700), 0, 4, (DefaultConstructorMarker) null));
                    }
                    i++;
                }
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OnePlatformListAdapter(final Function1<? super String, Unit> function1, final Function1<? super OnePlatformSectionItem.Product, Unit> function2, final Function0<Unit> function0, final Function2<? super Integer, ? super String, Unit> function3) {
        super(false, null, null, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter.d
            public final Object invoke(Object obj) {
                return OnePlatformListAdapter._init_$lambda$0((LayoutInflater) obj);
            }
        }, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter.e
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return OnePlatformListAdapter._init_$lambda$1(function2, function0, function1, function3, (HKDLViewHolder) obj, (OnePlatformSectionItem) obj2, ((Integer) obj3).intValue());
            }
        }, 7, null);
        Intrinsics.checkNotNullParameter(function1, "onClickNoticeBar");
        Intrinsics.checkNotNullParameter(function2, "onClickSelectButton");
        Intrinsics.checkNotNullParameter(function0, "onClickHeader");
        Intrinsics.checkNotNullParameter(function3, "onClickTab");
        this.onClickNoticeBar = function1;
        this.onClickSelectButton = function2;
        this.onClickHeader = function0;
        this.onClickTab = function3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map _init_$lambda$0(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(0, CommerceOnePlatformListCellBinding.inflate(layoutInflater)), TuplesKt.to(1, CommerceOnePlatformListSectionBinding.inflate(layoutInflater)), TuplesKt.to(2, CommerceOnePlatformListDividerBinding.inflate(layoutInflater)), TuplesKt.to(3, CommerceOnePlatformListHeaderBinding.inflate(layoutInflater)), TuplesKt.to(4, CommerceOnePlatformListNoticeBarBinding.inflate(layoutInflater)), TuplesKt.to(5, CommerceOnePlatformListTabSectionBinding.inflate(layoutInflater))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(Function1 function1, final Function0 function0, final Function1 function2, Function2 function3, HKDLViewHolder hKDLViewHolder, OnePlatformSectionItem onePlatformSectionItem, int i) {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(onePlatformSectionItem, "model");
        if (onePlatformSectionItem instanceof OnePlatformSectionItem.Product) {
            Companion companion = INSTANCE;
            s9.a binding = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListCellBinding");
            companion.bindProduct((CommerceOnePlatformListCellBinding) binding, (OnePlatformSectionItem.Product) onePlatformSectionItem, function1);
        } else if (onePlatformSectionItem instanceof OnePlatformSectionItem.Section) {
            s9.a binding2 = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding2, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListSectionBinding");
            CommerceOnePlatformListSectionBinding commerceOnePlatformListSectionBinding = (CommerceOnePlatformListSectionBinding) binding2;
            TextView textView = commerceOnePlatformListSectionBinding.title;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            OnePlatformSectionItem.Section section = (OnePlatformSectionItem.Section) onePlatformSectionItem;
            textView.setText(ViewKt.localize(context, section.getTitle()));
            TextView textView2 = commerceOnePlatformListSectionBinding.title;
            Intrinsics.checkNotNullExpressionValue(textView2, "title");
            ViewXKt.setContentDesc(textView2, AutomationID.ONE_PLATFORM_LISTING_PRODUCT_SECTION_LABEL_TITLE, MapsKt.mapOf(TuplesKt.to("{productTag}", section.getProductTag())));
        } else if (onePlatformSectionItem instanceof OnePlatformSectionItem.Header) {
            s9.a binding3 = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding3, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListHeaderBinding");
            final CommerceOnePlatformListHeaderBinding commerceOnePlatformListHeaderBinding = (CommerceOnePlatformListHeaderBinding) binding3;
            commerceOnePlatformListHeaderBinding.headerLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    function0.invoke();
                }
            });
            OnePlatformSectionItem.Header header = (OnePlatformSectionItem.Header) onePlatformSectionItem;
            commerceOnePlatformListHeaderBinding.heading.setText(header.getHeading());
            TextView textView3 = commerceOnePlatformListHeaderBinding.heading;
            Intrinsics.checkNotNullExpressionValue(textView3, "heading");
            boolean z = true;
            textView3.setVisibility(StringsKt.isBlank(header.getHeading()) ^ true ? 0 : 8);
            commerceOnePlatformListHeaderBinding.desc.setText(header.getDesc());
            TextView textView4 = commerceOnePlatformListHeaderBinding.desc;
            Intrinsics.checkNotNullExpressionValue(textView4, "desc");
            textView4.setVisibility(StringsKt.isBlank(header.getDesc()) ^ true ? 0 : 8);
            commerceOnePlatformListHeaderBinding.desc.setMaxLines(header.getDescMaxLines());
            commerceOnePlatformListHeaderBinding.showMore.setText(header.getShowMoreText());
            if (commerceOnePlatformListHeaderBinding.desc.getLayout() != null) {
                TextView textView5 = commerceOnePlatformListHeaderBinding.showMore;
                Intrinsics.checkNotNullExpressionValue(textView5, "showMore");
                TextView textView6 = commerceOnePlatformListHeaderBinding.desc;
                Intrinsics.checkNotNullExpressionValue(textView6, "desc");
                textView5.setVisibility(textView6.getVisibility() == 0 && commerceOnePlatformListHeaderBinding.desc.getLayout().getLineCount() > 2 ? 0 : 8);
            } else {
                commerceOnePlatformListHeaderBinding.showMore.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter.OnePlatformListAdapter$2$2$2
                    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        boolean z2;
                        commerceOnePlatformListHeaderBinding.showMore.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        TextView textView7 = commerceOnePlatformListHeaderBinding.showMore;
                        Intrinsics.checkNotNullExpressionValue(textView7, "showMore");
                        TextView textView8 = commerceOnePlatformListHeaderBinding.desc;
                        Intrinsics.checkNotNullExpressionValue(textView8, "desc");
                        if (textView8.getVisibility() != 0) {
                            z2 = false;
                        } else {
                            Layout layout = commerceOnePlatformListHeaderBinding.desc.getLayout();
                            if ((layout != null ? layout.getLineCount() : 0) > 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        textView7.setVisibility(z2 ? 0 : 8);
                    }
                });
            }
            commerceOnePlatformListHeaderBinding.waitTime.setText(header.getWaitTime());
            commerceOnePlatformListHeaderBinding.pickupMethodTxt.setText(header.getPickUpMethod());
            LinearLayout linearLayout = commerceOnePlatformListHeaderBinding.waitTimeContainer;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "waitTimeContainer");
            String waitTime = header.getWaitTime();
            linearLayout.setVisibility(!(waitTime == null || StringsKt.isBlank(waitTime)) ? 0 : 8);
            LinearLayout linearLayout2 = commerceOnePlatformListHeaderBinding.pickupMethodContainer;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "pickupMethodContainer");
            String pickUpMethod = header.getPickUpMethod();
            if (pickUpMethod != null && !StringsKt.isBlank(pickUpMethod)) {
                z = false;
            }
            linearLayout2.setVisibility(z ? 8 : 0);
            TextView textView7 = commerceOnePlatformListHeaderBinding.heading;
            Intrinsics.checkNotNullExpressionValue(textView7, "heading");
            ViewXKt.setContentDesc$default(textView7, AutomationID.PRODUCT_LISTING_TITLE, null, 2, null);
            LinearLayout linearLayout3 = commerceOnePlatformListHeaderBinding.pickupMethodContainer;
            Intrinsics.checkNotNullExpressionValue(linearLayout3, "pickupMethodContainer");
            ViewXKt.setContentDesc$default(linearLayout3, AutomationID.PRODUCT_LISTING_CONTAINER_SERVICE_TYPE, null, 2, null);
            ImageView imageView = commerceOnePlatformListHeaderBinding.iconMobileOrder;
            Intrinsics.checkNotNullExpressionValue(imageView, "iconMobileOrder");
            ViewXKt.setContentDesc$default(imageView, AutomationID.PRODUCT_LISTING_ICON_SERVICE_TYPE, null, 2, null);
            TextView textView8 = commerceOnePlatformListHeaderBinding.pickupMethodTxt;
            Intrinsics.checkNotNullExpressionValue(textView8, "pickupMethodTxt");
            ViewXKt.setContentDesc$default(textView8, AutomationID.PRODUCT_LISTING_TEXT_SERVICE_TYPE, null, 2, null);
            TextView textView9 = commerceOnePlatformListHeaderBinding.waitTime;
            Intrinsics.checkNotNullExpressionValue(textView9, "waitTime");
            ViewXKt.setContentDesc$default(textView9, AutomationID.PRODUCT_LISTING_TEXT_WAIT_TIME, null, 2, null);
            TextView textView10 = commerceOnePlatformListHeaderBinding.desc;
            Intrinsics.checkNotNullExpressionValue(textView10, "desc");
            ViewXKt.setContentDesc$default(textView10, AutomationID.GENERAL_CON_MAIN_LBL_DESCR, null, 2, null);
        } else if (onePlatformSectionItem instanceof OnePlatformSectionItem.NoticeBar) {
            s9.a binding4 = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding4, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListNoticeBarBinding");
            ((CommerceOnePlatformListNoticeBarBinding) binding4).noticeBar.bind(((OnePlatformSectionItem.NoticeBar) onePlatformSectionItem).getNoticeBarDisplayModel(), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter.c
                public final Object invoke(Object obj) {
                    return OnePlatformListAdapter._init_$lambda$1$2$0$0(function2, (String) obj);
                }
            });
        } else if (onePlatformSectionItem instanceof OnePlatformSectionItem.ItemFilterTabSection) {
            s9.a binding5 = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding5, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListTabSectionBinding");
            CommerceOnePlatformListTabSectionBinding commerceOnePlatformListTabSectionBinding = (CommerceOnePlatformListTabSectionBinding) binding5;
            Companion companion2 = INSTANCE;
            List<OnePlatformSection> list = ((OnePlatformSectionItem.ItemFilterTabSection) onePlatformSectionItem).getList();
            HorizontalScrollView horizontalScrollView = commerceOnePlatformListTabSectionBinding.sectionScrollView;
            Intrinsics.checkNotNullExpressionValue(horizontalScrollView, "sectionScrollView");
            LinearLayout linearLayout4 = commerceOnePlatformListTabSectionBinding.tabScrollContentView;
            Intrinsics.checkNotNullExpressionValue(linearLayout4, "tabScrollContentView");
            companion2.invalidateFilterTabSection(function3, list, horizontalScrollView, linearLayout4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1$2$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }
}
