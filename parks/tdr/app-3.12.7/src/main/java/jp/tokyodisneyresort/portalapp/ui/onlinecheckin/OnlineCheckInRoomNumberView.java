package jp.tokyodisneyresort.portalapp.ui.onlinecheckin;

import L7.EnumC1439f;
import L7.EnumC1461v;
import Pa.e;
import Pa.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$array;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$dimen;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.K;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4943f2;
import p311xa.R0;
import p311xa.f1;
import p311xa.t1;

/* JADX INFO: compiled from: OnlineCheckInRoomNumberView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\b\u0001\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00172\u0006\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001a\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInRoomNumberView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "roomNumber", "LL7/v;", "hotelCode", "LL7/f;", "buildingCode", "Lza/G;", "J", "(ILL7/v;LL7/f;)V", "I", "hotelTextColorRes", "setHotelTextColor", "(I)V", "drawableArrayRes", "", "H", "(II)Ljava/util/List;", "M", "(Ljava/lang/Integer;LL7/v;LL7/f;Ljava/lang/Integer;)V", "K", "(Ljava/lang/Integer;LL7/v;LL7/f;)V", "Lt7/f2;", "y", "Lt7/f2;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInRoomNumberView extends ConstraintLayout {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4943f2 binding;

    /* JADX INFO: compiled from: OnlineCheckInRoomNumberView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45442a;

        static {
            int[] iArr = new int[EnumC1461v.values().length];
            try {
                iArr[EnumC1461v.DAH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1461v.DHM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1461v.TDH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1461v.TSH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1461v.DCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1461v.FSH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f45442a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInRoomNumberView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final List<Integer> H(int roomNumber, int drawableArrayRes) {
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(drawableArrayRes);
        C4448t.e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        e eVarK = f.k(0, typedArrayObtainTypedArray.length());
        ArrayList arrayList = new ArrayList(C4423q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(((K) it).a(), 0)));
        }
        typedArrayObtainTypedArray.recycle();
        String strValueOf = String.valueOf(roomNumber);
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < strValueOf.length(); i10++) {
            arrayList2.add(arrayList.get(Integer.parseInt(String.valueOf(strValueOf.charAt(i10)))));
        }
        return arrayList2;
    }

    private final void I(int roomNumber, EnumC1461v hotelCode, EnumC1439f buildingCode) {
        int i10;
        switch (a.f45442a[hotelCode.ordinal()]) {
            case 1:
                i10 = R$array.online_check_in_hotel_room_no_amb_native_blue;
                break;
            case 2:
                i10 = R$array.online_check_in_hotel_room_no_dhm_native_blue;
                break;
            case 3:
                i10 = R$array.online_check_in_hotel_room_no_tdh_native_blue;
                break;
            case 4:
                i10 = R$array.online_check_in_hotel_room_no_tsh_native_blue;
                break;
            case 5:
                i10 = buildingCode != EnumC1439f.WISH ? R$array.online_check_in_hotel_room_no_dch_discover_native_blue : R$array.online_check_in_hotel_room_no_dch_wish_native_blue;
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                i10 = R$array.online_check_in_hotel_room_no_fsh_native_blue;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.binding.f53366w.removeAllViews();
        Iterator<T> it = H(roomNumber, i10).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(iIntValue);
            int i11 = R$dimen.online_check_in_room_number_card_height;
            Context context = imageView.getContext();
            C4448t.e(context, "getContext(...)");
            imageView.setLayoutParams(new ConstraintLayout.b(-2, R0.c(i11, context)));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.binding.f53366w.addView(imageView);
        }
    }

    private final void J(int roomNumber, EnumC1461v hotelCode, EnumC1439f buildingCode) {
        int i10;
        switch (a.f45442a[hotelCode.ordinal()]) {
            case 1:
                i10 = R$array.online_check_in_hotel_room_no_amb_card;
                break;
            case 2:
                i10 = R$array.online_check_in_hotel_room_no_dhm_card;
                break;
            case 3:
                i10 = R$array.online_check_in_hotel_room_no_tdh_card;
                break;
            case 4:
                i10 = R$array.online_check_in_hotel_room_no_tsh_card;
                break;
            case 5:
                i10 = buildingCode != EnumC1439f.WISH ? R$array.online_check_in_hotel_room_no_dch_discover_card : R$array.online_check_in_hotel_room_no_dch_wish_card;
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                i10 = R$array.online_check_in_hotel_room_no_fsh_card;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.binding.f53366w.removeAllViews();
        Iterator<T> it = H(roomNumber, i10).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(iIntValue);
            this.binding.f53366w.addView(imageView);
        }
    }

    public static /* synthetic */ void L(OnlineCheckInRoomNumberView onlineCheckInRoomNumberView, Integer num, EnumC1461v enumC1461v, EnumC1439f enumC1439f, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            enumC1439f = null;
        }
        onlineCheckInRoomNumberView.K(num, enumC1461v, enumC1439f);
    }

    private final void setHotelTextColor(int hotelTextColorRes) {
        LinearLayoutCompat roomNumberLayout = this.binding.f53366w;
        C4448t.e(roomNumberLayout, "roomNumberLayout");
        if (t1.a(roomNumberLayout)) {
            TextView textView = this.binding.f53367x;
            C4448t.c(textView);
            textView.setVisibility(0);
            f1.d(textView, hotelTextColorRes);
        }
    }

    public final void K(Integer roomNumber, EnumC1461v hotelCode, EnumC1439f buildingCode) {
        if (roomNumber == null || hotelCode == null) {
            return;
        }
        I(roomNumber.intValue(), hotelCode, buildingCode);
        setHotelTextColor(R$color.f37726b4);
    }

    public final void M(Integer roomNumber, EnumC1461v hotelCode, EnumC1439f buildingCode, Integer hotelTextColorRes) {
        if (roomNumber == null || hotelCode == null || hotelTextColorRes == null) {
            return;
        }
        J(roomNumber.intValue(), hotelCode, buildingCode);
        setHotelTextColor(hotelTextColorRes.intValue());
    }

    public /* synthetic */ OnlineCheckInRoomNumberView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInRoomNumberView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.binding = AbstractC4943f2.D(LayoutInflater.from(context), this, true);
    }
}
