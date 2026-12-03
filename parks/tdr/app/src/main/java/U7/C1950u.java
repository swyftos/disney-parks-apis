package U7;

import O7.l;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.u, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: FacilityCategoryExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, d2 = {"LO7/l;", "", "a", "(LO7/l;)I", "iconRes", "b", "selectedIconRes", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1950u {

    /* JADX INFO: renamed from: ya.u$a */
    /* JADX INFO: compiled from: FacilityCategoryExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[l.c.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public static final int a(l lVar) {
        C1346t.f(lVar, "<this>");
        int i = a.a[lVar.ordinal()];
        if (i == 1) {
            return R.drawable.icon_attraction_01;
        }
        if (i == 2) {
            return R.drawable.icon_character_greeting_01;
        }
        if (i == 3) {
            return R.drawable.icon_shopping_01;
        }
        if (i == 4) {
            return R.drawable.icon_eating_01;
        }
        if (i == 5) {
            return R.drawable.icon_showparade_01;
        }
        throw new IllegalStateException("Unknown facilityCategory: " + lVar);
    }

    public static final int b(l lVar) {
        C1346t.f(lVar, "<this>");
        int i = a.a[lVar.ordinal()];
        if (i == 1) {
            return R.drawable.icon_attraction_02;
        }
        if (i == 2) {
            return R.drawable.icon_character_greeting_02;
        }
        if (i == 3) {
            return R.drawable.icon_shopping_04;
        }
        if (i == 4) {
            return R.drawable.icon_eating_03;
        }
        if (i == 5) {
            return R.drawable.icon_showparade_02;
        }
        throw new IllegalStateException("Unknown facilityCategory: " + lVar);
    }
}
