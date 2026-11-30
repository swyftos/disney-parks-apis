package com.disney.commerce.hkdlcommercelib.features.mypurchase.guest;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommercePurchaseItemQrCodeBinding;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseProductGuest;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestQRCodeAdapter;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductGuest;", "guestSize", C4Constants.LogDomain.DEFAULT, "<init>", "(I)V", "onCreateViewHolder", "Lcom/disney/hkdlcore/views/bases/HKDLViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GuestQRCodeAdapter extends HKDLBaseAdapter<MyPurchaseProductGuest> {
    public static final int $stable = HKDLBaseAdapter.$stable;
    private final int guestSize;

    public GuestQRCodeAdapter(final int i) {
        super(false, null, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.i
            public final Object invoke(Object obj, Object obj2) {
                return GuestQRCodeAdapter._init_$lambda$0((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, null, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.j
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return GuestQRCodeAdapter._init_$lambda$1(i, (HKDLViewHolder) obj, (MyPurchaseProductGuest) obj2, ((Integer) obj3).intValue());
            }
        }, 11, null);
        this.guestSize = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a _init_$lambda$0(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        CommercePurchaseItemQrCodeBinding commercePurchaseItemQrCodeBindingInflate = CommercePurchaseItemQrCodeBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commercePurchaseItemQrCodeBindingInflate, "inflate(...)");
        return commercePurchaseItemQrCodeBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(int i, HKDLViewHolder hKDLViewHolder, final MyPurchaseProductGuest myPurchaseProductGuest, int i2) {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(myPurchaseProductGuest, "model");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommercePurchaseItemQrCodeBinding");
        final CommercePurchaseItemQrCodeBinding commercePurchaseItemQrCodeBinding = (CommercePurchaseItemQrCodeBinding) binding;
        commercePurchaseItemQrCodeBinding.imgQRCode.setImageResource(R.drawable.qrcode_placeholder);
        try {
            ImageView imageView = commercePurchaseItemQrCodeBinding.imgQRCode;
            Intrinsics.checkNotNullExpressionValue(imageView, "imgQRCode");
            ViewXKt.loadBase64(imageView, myPurchaseProductGuest.getBase64QrCode());
        } catch (Exception unused) {
            commercePurchaseItemQrCodeBinding.imgQRCode.setImageResource(R.drawable.qrcode_placeholder);
        }
        ImageView imageView2 = commercePurchaseItemQrCodeBinding.imgQRCode;
        Intrinsics.checkNotNullExpressionValue(imageView2, "imgQRCode");
        ViewXKt.setContentDesc(imageView2, AutomationID.DPA_IMAGE_QRCODE, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(i2))));
        TextView textView = commercePurchaseItemQrCodeBinding.tvVID;
        Intrinsics.checkNotNullExpressionValue(textView, "tvVID");
        ViewXKt.setContentDesc(textView, AutomationID.DPA_LABEL_VID, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(i2))));
        TextView textView2 = commercePurchaseItemQrCodeBinding.tvGuest;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvGuest");
        ViewXKt.setContentDesc(textView2, AutomationID.DPA_LABEL_GUEST_NAME, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(i2))));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        TextView textView3 = commercePurchaseItemQrCodeBinding.tvVID;
        Context context = textView3.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView3.setText(GuestQRCodeAdapterKt.getMemberId(context, myPurchaseProductGuest.getVid(), booleanRef.element));
        TextView textView4 = commercePurchaseItemQrCodeBinding.tvGuest;
        Context context2 = textView4.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView4.setText(StringsKt.replace$default(ViewKt.localize(context2, "my_purchases_detail_Guest"), "{{#}}", String.valueOf(i2 + 1), false, 4, (Object) null));
        TextView textView5 = commercePurchaseItemQrCodeBinding.tvVID;
        Intrinsics.checkNotNullExpressionValue(textView5, "tvVID");
        CharSequence text = commercePurchaseItemQrCodeBinding.tvVID.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        ViewKt.visibleGone(textView5, text.length() > 0);
        TextView textView6 = commercePurchaseItemQrCodeBinding.tvGuest;
        Intrinsics.checkNotNullExpressionValue(textView6, "tvGuest");
        CharSequence text2 = commercePurchaseItemQrCodeBinding.tvGuest.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        ViewKt.visibleGone(textView6, text2.length() > 0 && i > 1);
        commercePurchaseItemQrCodeBinding.tvVID.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GuestQRCodeAdapter._init_$lambda$1$0$0(booleanRef, commercePurchaseItemQrCodeBinding, myPurchaseProductGuest, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1$0$0(Ref.BooleanRef booleanRef, CommercePurchaseItemQrCodeBinding commercePurchaseItemQrCodeBinding, MyPurchaseProductGuest myPurchaseProductGuest, View view) {
        booleanRef.element = !booleanRef.element;
        TextView textView = commercePurchaseItemQrCodeBinding.tvVID;
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(GuestQRCodeAdapterKt.getMemberId(context, myPurchaseProductGuest.getVid(), booleanRef.element));
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseAdapter
    public HKDLViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        HKDLViewHolder hKDLViewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, viewType);
        hKDLViewHolderOnCreateViewHolder.getBinding().getRoot().setLayoutParams(new RecyclerView.r((parent.getWidth() * 327) / 375, -2));
        return hKDLViewHolderOnCreateViewHolder;
    }
}
