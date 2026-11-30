package com.disney.commerce.hkdlcommercelib.features.mypurchase.record;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaBasketItemBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaItemLocationRemainingBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaItemLocationTitleBinding;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLMultiBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItemAdapter;", "Lcom/disney/hkdlcore/views/bases/HKDLMultiBaseAdapter;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDPAPurchaseRecordLocationAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DPAPurchaseRecordLocationAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItemAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,64:1\n1869#2,2:65\n216#3,2:67\n*S KotlinDebug\n*F\n+ 1 DPAPurchaseRecordLocationAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItemAdapter\n*L\n40#1:65,2\n51#1:67,2\n*E\n"})
public final class DPAPurchaseRecordLocationItemAdapter extends HKDLMultiBaseAdapter<DPAPurchaseRecordLocationItem> {
    public static final int $stable = HKDLMultiBaseAdapter.$stable;

    public DPAPurchaseRecordLocationItemAdapter() {
        super(false, null, null, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.m
            public final Object invoke(Object obj) {
                return DPAPurchaseRecordLocationItemAdapter._init_$lambda$0((LayoutInflater) obj);
            }
        }, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return DPAPurchaseRecordLocationItemAdapter._init_$lambda$1((HKDLViewHolder) obj, (DPAPurchaseRecordLocationItem) obj2, ((Integer) obj3).intValue());
            }
        }, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map _init_$lambda$0(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(0, CommerceDpaItemLocationTitleBinding.inflate(layoutInflater)), TuplesKt.to(1, CommerceDpaBasketItemBinding.inflate(layoutInflater)), TuplesKt.to(2, CommerceDpaItemLocationRemainingBinding.inflate(layoutInflater))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit _init_$lambda$1(HKDLViewHolder hKDLViewHolder, DPAPurchaseRecordLocationItem dPAPurchaseRecordLocationItem, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(dPAPurchaseRecordLocationItem, "model");
        if (dPAPurchaseRecordLocationItem instanceof DPAPurchaseRecordLocationItem.Item) {
            s9.a binding = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaBasketItemBinding");
            CommerceDpaBasketItemBinding commerceDpaBasketItemBinding = (CommerceDpaBasketItemBinding) binding;
            TextView textView = commerceDpaBasketItemBinding.tvLocation;
            Intrinsics.checkNotNullExpressionValue(textView, "tvLocation");
            DPAPurchaseRecordLocationItem.Item item = (DPAPurchaseRecordLocationItem.Item) dPAPurchaseRecordLocationItem;
            ViewXKt.setContentDesc(textView, AutomationID.DPA_LABEL_PRODUCT_DETAIL_LAND, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(item.getItem().getPosition()))));
            TextView textView2 = commerceDpaBasketItemBinding.tvName;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvName");
            ViewXKt.setContentDesc(textView2, AutomationID.DPA_LABEL_PRODUCT_DETAIL_NAME, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(item.getItem().getPosition()))));
            TextView textView3 = commerceDpaBasketItemBinding.tvDescription;
            Intrinsics.checkNotNullExpressionValue(textView3, "tvDescription");
            ViewXKt.setContentDesc(textView3, AutomationID.DPA_LABEL_PRODUCT_DETAIL_DURATION, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(item.getItem().getPosition()))));
            TextView textView4 = commerceDpaBasketItemBinding.tvDescriptionHint;
            Intrinsics.checkNotNullExpressionValue(textView4, "tvDescriptionHint");
            ViewXKt.setContentDesc(textView4, AutomationID.DPA_LABEL_PRODUCT_DETAIL_SHOW_DESCRIPTION, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(item.getItem().getPosition()))));
            ImageView imageView = commerceDpaBasketItemBinding.imageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            ViewXKt.setContentDesc(imageView, AutomationID.DPA_IMAGE_PRODUCT_DETAIL, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(item.getItem().getPosition()))));
            ViewXKt.bind(commerceDpaBasketItemBinding, item.getItem());
            View view = commerceDpaBasketItemBinding.vSeparatorTop;
            Intrinsics.checkNotNullExpressionValue(view, "vSeparatorTop");
            ViewKt.visibleGone(view, item.getIndex() > 0);
            boolean zIsAvailable = item.isAvailable();
            for (Pair pair : CollectionsKt.listOf(new Pair[]{TuplesKt.to(commerceDpaBasketItemBinding.tvLocation, Integer.valueOf(zIsAvailable ? R.color.hyperion_cool_gray_700 : R.color.hyperion_cool_gray_400)), TuplesKt.to(commerceDpaBasketItemBinding.tvName, Integer.valueOf(zIsAvailable ? R.color.hyperion_slate_900 : R.color.hyperion_cool_gray_400)), TuplesKt.to(commerceDpaBasketItemBinding.tvDescription, Integer.valueOf(zIsAvailable ? R.color.hyperion_cool_gray_700 : R.color.hyperion_cool_gray_400)), TuplesKt.to(commerceDpaBasketItemBinding.tvDescriptionHint, Integer.valueOf(zIsAvailable ? R.color.hyperion_slate_900 : R.color.hyperion_cool_gray_400))})) {
                Object objComponent1 = pair.component1();
                Intrinsics.checkNotNullExpressionValue(objComponent1, "component1(...)");
                TextView textView5 = (TextView) objComponent1;
                textView5.setTextColor(androidx.core.content.a.getColor(textView5.getContext(), ((Number) pair.component2()).intValue()));
                CharSequence text = textView5.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                ViewKt.visibleGone(textView5, text.length() > 0);
            }
        } else if (dPAPurchaseRecordLocationItem instanceof DPAPurchaseRecordLocationItem.Remains) {
            s9.a binding2 = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding2, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaItemLocationRemainingBinding");
            CommerceDpaItemLocationRemainingBinding commerceDpaItemLocationRemainingBinding = (CommerceDpaItemLocationRemainingBinding) binding2;
            TextView textView6 = commerceDpaItemLocationRemainingBinding.tvRemainingAccess;
            Context context = textView6.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Pair pair2 = TuplesKt.to(textView6, ViewKt.localize(context, "my_purchases_detail_remaining_access"));
            DPAPurchaseRecordLocationItem.Remains remains = (DPAPurchaseRecordLocationItem.Remains) dPAPurchaseRecordLocationItem;
            Pair pair3 = TuplesKt.to(commerceDpaItemLocationRemainingBinding.tvRemainingCount, remains.getRemains() + " / " + remains.getTotal());
            TextView textView7 = commerceDpaItemLocationRemainingBinding.tvRemainingContent;
            Context context2 = textView7.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            for (Map.Entry entry : MapsKt.mapOf(new Pair[]{pair2, pair3, TuplesKt.to(textView7, StringsKt.replace$default(ViewKt.localize(context2, "my_purchases_detail_remaining_access_message"), "{{x}}", "2", false, 4, (Object) null))}).entrySet()) {
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                ((TextView) key).setText((String) entry.getValue());
            }
            CardView cardView = commerceDpaItemLocationRemainingBinding.card;
            Intrinsics.checkNotNullExpressionValue(cardView, "card");
            ViewKt.visibleGone(cardView, false);
        } else {
            if (!(dPAPurchaseRecordLocationItem instanceof DPAPurchaseRecordLocationItem.Title)) {
                throw new NoWhenBranchMatchedException();
            }
            s9.a binding3 = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding3, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaItemLocationTitleBinding");
            CommerceDpaItemLocationTitleBinding commerceDpaItemLocationTitleBinding = (CommerceDpaItemLocationTitleBinding) binding3;
            TextView textView8 = commerceDpaItemLocationTitleBinding.tvContent;
            Intrinsics.checkNotNullExpressionValue(textView8, "tvContent");
            ViewXKt.setContentDesc(textView8, AutomationID.DPA_LABEL_LOCATION, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(i))));
            DPAPurchaseRecordLocationItem.Title title = (DPAPurchaseRecordLocationItem.Title) dPAPurchaseRecordLocationItem;
            commerceDpaItemLocationTitleBinding.tvContent.setText(title.getTitle());
            View view2 = commerceDpaItemLocationTitleBinding.vSeparatorTop;
            Intrinsics.checkNotNullExpressionValue(view2, "vSeparatorTop");
            ViewKt.visibleGone(view2, title.getShowTopSeparator() && title.getTotal() > 0);
            TextView textView9 = commerceDpaItemLocationTitleBinding.tvContent;
            Intrinsics.checkNotNullExpressionValue(textView9, "tvContent");
            ViewKt.visibleGone(textView9, title.getTotal() > 0);
        }
        return Unit.INSTANCE;
    }
}
