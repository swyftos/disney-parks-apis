package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend;

import O7.f;
import O7.v;
import U7.P0;
import U7.r1;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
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

/* JADX INFO: compiled from: OnlineCheckInFloorNumberView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0017\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/OnlineCheckInFloorNumberView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "roomFloor", "LO7/v;", "hotelCode", "LO7/f;", "buildingCode", "Landroidx/appcompat/widget/LinearLayoutCompat;", "G", "(ILO7/v;LO7/f;)Landroidx/appcompat/widget/LinearLayoutCompat;", "drawableArrayRes", "", "H", "(II)Ljava/util/List;", "Lza/G;", "I", "(Ljava/lang/Integer;LO7/v;LO7/f;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInFloorNumberView extends ConstraintLayout {

    /* JADX INFO: compiled from: OnlineCheckInFloorNumberView.kt */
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
    public OnlineCheckInFloorNumberView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final LinearLayoutCompat G(int roomFloor, v hotelCode, f buildingCode) {
        int i;
        int i2;
        switch (a.a[hotelCode.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                i = R.array.online_check_in_hotel_floor_amb;
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                i = R.array.online_check_in_hotel_floor_dhm;
                break;
            case 3:
                i = R.array.online_check_in_hotel_floor_tdh;
                break;
            case 4:
                i = R.array.online_check_in_hotel_floor_tsh;
                break;
            case 5:
                i = buildingCode != f.b ? R.array.online_check_in_hotel_floor_dch_discover : R.array.online_check_in_hotel_floor_dch_wish;
                break;
            case 6:
                i = R.array.online_check_in_hotel_floor_fsh;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext());
        int i3 = R.dimen.online_check_in_floor_number_padding_top;
        Context context = linearLayoutCompat.getContext();
        C1346t.e(context, "getContext(...)");
        linearLayoutCompat.setPadding(0, P0.c(i3, context), 0, 0);
        Iterator<T> it = H(roomFloor, i).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
            appCompatImageView.setImageResource(iIntValue);
            linearLayoutCompat.addView(appCompatImageView);
        }
        if (r1.a(linearLayoutCompat)) {
            switch (a.a[hotelCode.ordinal()]) {
                case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                    i2 = R.drawable.ic_hotelfloorambf;
                    break;
                case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                    i2 = R.drawable.ic_hotelfloordhmf;
                    break;
                case 3:
                    i2 = R.drawable.ic_hotelfloortdhf;
                    break;
                case 4:
                    i2 = R.drawable.ic_hotelfloortshf;
                    break;
                case 5:
                    i2 = buildingCode != f.b ? R.drawable.ic_hotelfloordchdiscoverf : R.drawable.ic_hotelfloordchwishf;
                    break;
                case 6:
                    i2 = R.drawable.ic_hotelfloorfshf;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            AppCompatImageView appCompatImageView2 = new AppCompatImageView(getContext());
            appCompatImageView2.setImageResource(i2);
            linearLayoutCompat.addView(appCompatImageView2);
        }
        return linearLayoutCompat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Integer> H(int roomFloor, int drawableArrayRes) {
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(drawableArrayRes);
        C1346t.e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        Pa.e eVarK = Pa.f.k(0, typedArrayObtainTypedArray.length());
        ArrayList arrayList = new ArrayList(C1321q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(((K) it).a(), 0)));
        }
        typedArrayObtainTypedArray.recycle();
        String strValueOf = String.valueOf(roomFloor);
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < strValueOf.length(); i++) {
            arrayList2.add(arrayList.get(Integer.parseInt(String.valueOf(strValueOf.charAt(i)))));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(Integer roomFloor, v hotelCode, f buildingCode) {
        removeAllViews();
        if (roomFloor == null || hotelCode == null) {
            setVisibility(8);
        } else {
            addView(G(roomFloor.intValue(), hotelCode, buildingCode));
        }
    }

    public /* synthetic */ OnlineCheckInFloorNumberView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInFloorNumberView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
    }
}
