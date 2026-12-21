package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend;

import L7.EnumC1439f;
import L7.EnumC1461v;
import Pa.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$array;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$drawable;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.K;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.R0;
import p311xa.t1;

/* JADX INFO: compiled from: OnlineCheckInFloorNumberView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0017\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/OnlineCheckInFloorNumberView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "roomFloor", "LL7/v;", "hotelCode", "LL7/f;", "buildingCode", "Landroidx/appcompat/widget/LinearLayoutCompat;", "H", "(ILL7/v;LL7/f;)Landroidx/appcompat/widget/LinearLayoutCompat;", "drawableArrayRes", "", "I", "(II)Ljava/util/List;", "Lza/G;", "J", "(Ljava/lang/Integer;LL7/v;LL7/f;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInFloorNumberView extends ConstraintLayout {

    /* JADX INFO: compiled from: OnlineCheckInFloorNumberView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45500a;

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
            f45500a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInFloorNumberView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final LinearLayoutCompat H(int roomFloor, EnumC1461v hotelCode, EnumC1439f buildingCode) {
        int i10;
        int i11;
        switch (a.f45500a[hotelCode.ordinal()]) {
            case 1:
                i10 = R$array.online_check_in_hotel_floor_amb;
                break;
            case 2:
                i10 = R$array.online_check_in_hotel_floor_dhm;
                break;
            case 3:
                i10 = R$array.online_check_in_hotel_floor_tdh;
                break;
            case 4:
                i10 = R$array.online_check_in_hotel_floor_tsh;
                break;
            case 5:
                i10 = buildingCode != EnumC1439f.WISH ? R$array.online_check_in_hotel_floor_dch_discover : R$array.online_check_in_hotel_floor_dch_wish;
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                i10 = R$array.online_check_in_hotel_floor_fsh;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext());
        int i12 = R$dimen.online_check_in_floor_number_padding_top;
        Context context = linearLayoutCompat.getContext();
        C4448t.e(context, "getContext(...)");
        linearLayoutCompat.setPadding(0, R0.c(i12, context), 0, 0);
        Iterator<T> it = I(roomFloor, i10).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
            appCompatImageView.setImageResource(iIntValue);
            linearLayoutCompat.addView(appCompatImageView);
        }
        if (t1.a(linearLayoutCompat)) {
            switch (a.f45500a[hotelCode.ordinal()]) {
                case 1:
                    i11 = R$drawable.ic_hotelfloorambf;
                    break;
                case 2:
                    i11 = R$drawable.ic_hotelfloordhmf;
                    break;
                case 3:
                    i11 = R$drawable.ic_hotelfloortdhf;
                    break;
                case 4:
                    i11 = R$drawable.ic_hotelfloortshf;
                    break;
                case 5:
                    i11 = buildingCode != EnumC1439f.WISH ? R$drawable.ic_hotelfloordchdiscoverf : R$drawable.ic_hotelfloordchwishf;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    i11 = R$drawable.ic_hotelfloorfshf;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            AppCompatImageView appCompatImageView2 = new AppCompatImageView(getContext());
            appCompatImageView2.setImageResource(i11);
            linearLayoutCompat.addView(appCompatImageView2);
        }
        return linearLayoutCompat;
    }

    private final List<Integer> I(int roomFloor, int drawableArrayRes) {
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(drawableArrayRes);
        C4448t.e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        Pa.e eVarK = f.k(0, typedArrayObtainTypedArray.length());
        ArrayList arrayList = new ArrayList(C4423q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(((K) it).a(), 0)));
        }
        typedArrayObtainTypedArray.recycle();
        String strValueOf = String.valueOf(roomFloor);
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < strValueOf.length(); i10++) {
            arrayList2.add(arrayList.get(Integer.parseInt(String.valueOf(strValueOf.charAt(i10)))));
        }
        return arrayList2;
    }

    public final void J(Integer roomFloor, EnumC1461v hotelCode, EnumC1439f buildingCode) {
        removeAllViews();
        if (roomFloor == null || hotelCode == null) {
            setVisibility(8);
        } else {
            addView(H(roomFloor.intValue(), hotelCode, buildingCode));
        }
    }

    public /* synthetic */ OnlineCheckInFloorNumberView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInFloorNumberView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
    }
}
