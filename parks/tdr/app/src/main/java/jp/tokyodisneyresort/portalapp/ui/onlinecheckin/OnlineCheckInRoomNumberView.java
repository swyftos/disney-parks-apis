package jp.tokyodisneyresort.portalapp.ui.onlinecheckin;

import O7.v;
import Pa.e;
import Pa.f;
import U7.P0;
import U7.d1;
import U7.r1;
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
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.K;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.h2;

/* JADX INFO: compiled from: OnlineCheckInRoomNumberView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\b\u0001\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00172\u0006\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001a\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInRoomNumberView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "roomNumber", "LO7/v;", "hotelCode", "LO7/f;", "buildingCode", "Lza/G;", "I", "(ILO7/v;LO7/f;)V", "H", "hotelTextColorRes", "setHotelTextColor", "(I)V", "drawableArrayRes", "", "G", "(II)Ljava/util/List;", "L", "(Ljava/lang/Integer;LO7/v;LO7/f;Ljava/lang/Integer;)V", "J", "(Ljava/lang/Integer;LO7/v;LO7/f;)V", "Lx7/h2;", "y", "Lx7/h2;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInRoomNumberView extends ConstraintLayout {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final h2 binding;

    /* JADX INFO: compiled from: OnlineCheckInRoomNumberView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v.values().length];
            try {
                iArr[v.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[v.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[v.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[v.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[v.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInRoomNumberView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Integer> G(int roomNumber, int drawableArrayRes) {
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(drawableArrayRes);
        C1346t.e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        e eVarK = f.k(0, typedArrayObtainTypedArray.length());
        ArrayList arrayList = new ArrayList(C1321q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(((K) it).a(), 0)));
        }
        typedArrayObtainTypedArray.recycle();
        String strValueOf = String.valueOf(roomNumber);
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < strValueOf.length(); i++) {
            arrayList2.add(arrayList.get(Integer.parseInt(String.valueOf(strValueOf.charAt(i)))));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void H(int roomNumber, v hotelCode, O7.f buildingCode) {
        int i;
        switch (a.a[hotelCode.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                i = R.array.online_check_in_hotel_room_no_amb_native_blue;
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                i = R.array.online_check_in_hotel_room_no_dhm_native_blue;
                break;
            case 3:
                i = R.array.online_check_in_hotel_room_no_tdh_native_blue;
                break;
            case 4:
                i = R.array.online_check_in_hotel_room_no_tsh_native_blue;
                break;
            case 5:
                i = buildingCode != O7.f.b ? R.array.online_check_in_hotel_room_no_dch_discover_native_blue : R.array.online_check_in_hotel_room_no_dch_wish_native_blue;
                break;
            case 6:
                i = R.array.online_check_in_hotel_room_no_fsh_native_blue;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.binding.w.removeAllViews();
        Iterator<T> it = G(roomNumber, i).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(iIntValue);
            int i2 = R.dimen.online_check_in_room_number_card_height;
            Context context = imageView.getContext();
            C1346t.e(context, "getContext(...)");
            imageView.setLayoutParams(new ConstraintLayout.b(-2, P0.c(i2, context)));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.binding.w.addView(imageView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void I(int roomNumber, v hotelCode, O7.f buildingCode) {
        int i;
        switch (a.a[hotelCode.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                i = R.array.online_check_in_hotel_room_no_amb_card;
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                i = R.array.online_check_in_hotel_room_no_dhm_card;
                break;
            case 3:
                i = R.array.online_check_in_hotel_room_no_tdh_card;
                break;
            case 4:
                i = R.array.online_check_in_hotel_room_no_tsh_card;
                break;
            case 5:
                i = buildingCode != O7.f.b ? R.array.online_check_in_hotel_room_no_dch_discover_card : R.array.online_check_in_hotel_room_no_dch_wish_card;
                break;
            case 6:
                i = R.array.online_check_in_hotel_room_no_fsh_card;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.binding.w.removeAllViews();
        Iterator<T> it = G(roomNumber, i).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(iIntValue);
            this.binding.w.addView(imageView);
        }
    }

    public static /* synthetic */ void K(OnlineCheckInRoomNumberView onlineCheckInRoomNumberView, Integer num, v vVar, O7.f fVar, int i, Object obj) {
        if ((i & 4) != 0) {
            fVar = null;
        }
        onlineCheckInRoomNumberView.J(num, vVar, fVar);
    }

    private final void setHotelTextColor(int hotelTextColorRes) {
        LinearLayoutCompat roomNumberLayout = this.binding.w;
        C1346t.e(roomNumberLayout, "roomNumberLayout");
        if (r1.a(roomNumberLayout)) {
            TextView textView = this.binding.x;
            C1346t.c(textView);
            textView.setVisibility(0);
            d1.d(textView, hotelTextColorRes);
        }
    }

    public final void J(Integer roomNumber, v hotelCode, O7.f buildingCode) {
        if (roomNumber == null || hotelCode == null) {
            return;
        }
        H(roomNumber.intValue(), hotelCode, buildingCode);
        setHotelTextColor(R.color.b4);
    }

    public final void L(Integer roomNumber, v hotelCode, O7.f buildingCode, Integer hotelTextColorRes) {
        if (roomNumber == null || hotelCode == null || hotelTextColorRes == null) {
            return;
        }
        I(roomNumber.intValue(), hotelCode, buildingCode);
        setHotelTextColor(hotelTextColorRes.intValue());
    }

    public /* synthetic */ OnlineCheckInRoomNumberView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckInRoomNumberView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = h2.D(LayoutInflater.from(context), this, true);
    }
}
