package p311xa;

import L7.EnumC1451l;
import jp.tokyodisneyresort.portalapp.R$drawable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: xa.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FacilityCategoryExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, d2 = {"LL7/l;", "", "a", "(LL7/l;)I", "iconRes", "b", "selectedIconRes", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5748v {

    /* JADX INFO: renamed from: xa.v$a */
    /* JADX INFO: compiled from: FacilityCategoryExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60674a;

        static {
            int[] iArr = new int[EnumC1451l.values().length];
            try {
                iArr[EnumC1451l.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1451l.GREETING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1451l.SHOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1451l.RESTAURANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1451l.ENTERTAINMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f60674a = iArr;
        }
    }

    public static final int a(EnumC1451l enumC1451l) {
        C4448t.f(enumC1451l, "<this>");
        int i10 = a.f60674a[enumC1451l.ordinal()];
        if (i10 == 1) {
            return R$drawable.icon_attraction_01;
        }
        if (i10 == 2) {
            return R$drawable.icon_character_greeting_01;
        }
        if (i10 == 3) {
            return R$drawable.icon_shopping_01;
        }
        if (i10 == 4) {
            return R$drawable.icon_eating_01;
        }
        if (i10 == 5) {
            return R$drawable.icon_showparade_01;
        }
        throw new IllegalStateException("Unknown facilityCategory: " + enumC1451l);
    }

    public static final int b(EnumC1451l enumC1451l) {
        C4448t.f(enumC1451l, "<this>");
        int i10 = a.f60674a[enumC1451l.ordinal()];
        if (i10 == 1) {
            return R$drawable.icon_attraction_02;
        }
        if (i10 == 2) {
            return R$drawable.icon_character_greeting_02;
        }
        if (i10 == 3) {
            return R$drawable.icon_shopping_04;
        }
        if (i10 == 4) {
            return R$drawable.icon_eating_03;
        }
        if (i10 == 5) {
            return R$drawable.icon_showparade_02;
        }
        throw new IllegalStateException("Unknown facilityCategory: " + enumC1451l);
    }
}
