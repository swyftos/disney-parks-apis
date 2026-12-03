package U7;

import O7.E0;
import O7.L;
import Ua.s;
import android.content.Context;
import android.text.SpannableString;
import android.text.Spanned;
import io.realm.W;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5;
import jp.tokyodisneyresort.portalapp.utils.M;
import l0.b;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p054s9.j;

/* JADX INFO: compiled from: SnapPhotoExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u000e\u001a\u0004\u0018\u00010\t*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\u0001*\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0015\u001a\u00020\u0014*\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a-\u0010\u0017\u001a\u0004\u0018\u00010\u0014*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a-\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010\u001f\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u001f\u0010 \"\u0015\u0010#\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "", "shouldShowCondition", "Ljava/util/Date;", "targetDate", "", "m", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;ZLjava/util/Date;)Ljava/lang/Integer;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoOperatingV5;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;Z)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoConditionV5;", "isIgnoreOperatingStatus", "j", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoConditionV5;ZLjava/util/Date;Z)Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoOperatingV5;", "o", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoOperatingV5;)Z", "Landroid/content/Context;", "context", "", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoOperatingV5;Landroid/content/Context;)Ljava/lang/String;", "g", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;Landroid/content/Context;ZLjava/util/Date;)Ljava/lang/String;", "Landroid/text/Spanned;", "c", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;Landroid/content/Context;ZLjava/util/Date;)Landroid/text/Spanned;", "Landroid/text/SpannableString;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;Landroid/content/Context;ZLjava/util/Date;)Landroid/text/SpannableString;", "l", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;Landroid/content/Context;Z)Ljava/lang/String;", "i", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;)Z", "hasFacilityStatusMessage", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a1 {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((SnapPhotoOperatingV5) t).dn(), ((SnapPhotoOperatingV5) t2).dn());
        }
    }

    public static final String a(SnapPhotoOperatingV5 snapPhotoOperatingV5, Context context) {
        C1346t.f(snapPhotoOperatingV5, "<this>");
        C1346t.f(context, "context");
        if (snapPhotoOperatingV5.en()) {
            String string = context.getString(R.string.end_time_sunset);
            C1346t.e(string, "getString(...)");
            return string;
        }
        Date dateZm = snapPhotoOperatingV5.Zm();
        String string2 = context.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        return M.a(dateZm, string2);
    }

    public static final List<SnapPhotoOperatingV5> b(SnapPhoto snapPhoto, boolean z) {
        W wDn;
        List<SnapPhotoOperatingV5> listT0;
        C1346t.f(snapPhoto, "<this>");
        if (!z || i(snapPhoto)) {
            return C1321q.k();
        }
        SnapPhotoConditionV5 snapPhotoConditionV5An = snapPhoto.an();
        return (snapPhotoConditionV5An == null || (wDn = snapPhotoConditionV5An.dn()) == null || (listT0 = C1321q.T0(wDn, new a())) == null) ? C1321q.k() : listT0;
    }

    public static final Spanned c(SnapPhoto snapPhoto, Context context, boolean z, Date targetDate) {
        Integer numM;
        C1346t.f(snapPhoto, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        if (i(snapPhoto) || (numM = m(snapPhoto, z, targetDate)) == null) {
            return null;
        }
        String string = context.getString(R.string.label_stand_by_time, Integer.valueOf(numM.intValue()));
        C1346t.e(string, "getString(...)");
        return b.a(string, 63);
    }

    public static /* synthetic */ Spanned d(SnapPhoto snapPhoto, Context context, boolean z, Date date, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        return c(snapPhoto, context, z, date);
    }

    public static final SpannableString e(SnapPhoto snapPhoto, Context context, boolean z, Date targetDate) {
        C1346t.f(snapPhoto, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        C1338k c1338k = null;
        if (!z) {
            return null;
        }
        SnapPhotoConditionV5 snapPhotoConditionV5An = snapPhoto.an();
        SnapPhotoOperatingV5 snapPhotoOperatingV5J = snapPhotoConditionV5An != null ? j(snapPhotoConditionV5An, z, targetDate, true) : null;
        int i = 2;
        int i2 = 0;
        if (i(snapPhoto)) {
            SnapPhotoConditionV5 snapPhotoConditionV5An2 = snapPhoto.an();
            return new j.StatusMessage(snapPhotoConditionV5An2 != null ? snapPhotoConditionV5An2.bn() : null, i2, i, c1338k).a(context);
        }
        if (snapPhotoOperatingV5J != null) {
            return new j.StatusMessage(snapPhotoOperatingV5J.bn(), i2, i, c1338k).a(context);
        }
        return null;
    }

    public static /* synthetic */ SpannableString f(SnapPhoto snapPhoto, Context context, boolean z, Date date, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        return e(snapPhoto, context, z, date);
    }

    public static final String g(SnapPhoto snapPhoto, Context context, boolean z, Date targetDate) {
        boolean z2;
        SnapPhotoOperatingV5 snapPhotoOperatingV5K;
        C1346t.f(snapPhoto, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        SnapPhotoConditionV5 snapPhotoConditionV5An = snapPhoto.an();
        if (snapPhotoConditionV5An != null) {
            z2 = z;
            snapPhotoOperatingV5K = k(snapPhotoConditionV5An, z2, targetDate, false, 4, null);
        } else {
            z2 = z;
            snapPhotoOperatingV5K = null;
        }
        if (z2 && snapPhotoConditionV5An != null) {
            if (i(snapPhoto)) {
                return snapPhotoConditionV5An.bn();
            }
            if ((snapPhotoOperatingV5K != null ? snapPhotoOperatingV5K.an() : null) == L.c && snapPhotoConditionV5An.fn() == E0.c) {
                return context.getString(R.string.label_details_stand_by_time_fixed_at_attraction);
            }
        }
        return null;
    }

    public static /* synthetic */ String h(SnapPhoto snapPhoto, Context context, boolean z, Date date, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        return g(snapPhoto, context, z, date);
    }

    public static final boolean i(SnapPhoto snapPhoto) {
        C1346t.f(snapPhoto, "<this>");
        SnapPhotoConditionV5 snapPhotoConditionV5An = snapPhoto.an();
        String strBn = snapPhotoConditionV5An != null ? snapPhotoConditionV5An.bn() : null;
        return !(strBn == null || s.i0(strBn));
    }

    public static final SnapPhotoOperatingV5 j(SnapPhotoConditionV5 snapPhotoConditionV5, boolean z, Date targetDate, boolean z2) {
        C1346t.f(snapPhotoConditionV5, "<this>");
        C1346t.f(targetDate, "targetDate");
        Object next = null;
        if (!z) {
            return null;
        }
        W wDn = snapPhotoConditionV5.dn();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wDn) {
            SnapPhotoOperatingV5 snapPhotoOperatingV5 = (SnapPhotoOperatingV5) obj;
            if (snapPhotoOperatingV5.Zm().after(targetDate) || (targetDate.after(snapPhotoOperatingV5.dn()) && snapPhotoOperatingV5.en())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            SnapPhotoOperatingV5 snapPhotoOperatingV6 = (SnapPhotoOperatingV5) obj2;
            if (!z2) {
                C1346t.c(snapPhotoOperatingV6);
                if (o(snapPhotoOperatingV6)) {
                }
            }
            arrayList2.add(obj2);
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Date dateDn = ((SnapPhotoOperatingV5) next).dn();
                do {
                    Object next2 = it.next();
                    Date dateDn2 = ((SnapPhotoOperatingV5) next2).dn();
                    if (dateDn.compareTo(dateDn2) > 0) {
                        next = next2;
                        dateDn = dateDn2;
                    }
                } while (it.hasNext());
            }
        }
        return (SnapPhotoOperatingV5) next;
    }

    public static /* synthetic */ SnapPhotoOperatingV5 k(SnapPhotoConditionV5 snapPhotoConditionV5, boolean z, Date date, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return j(snapPhotoConditionV5, z, date, z2);
    }

    public static final String l(SnapPhoto snapPhoto, Context context, boolean z) {
        String strAn;
        CameramanConditionV2 cameramanConditionV2Zm;
        C1346t.f(snapPhoto, "<this>");
        C1346t.f(context, "context");
        if (!z) {
            String string = context.getString(R.string.label_snap_photo_status_available);
            C1346t.c(string);
            return string;
        }
        SnapPhotoConditionV5 snapPhotoConditionV5An = snapPhoto.an();
        CameramanOperatingV2 cameramanOperatingV2B = (snapPhotoConditionV5An == null || (cameramanConditionV2Zm = snapPhotoConditionV5An.Zm()) == null) ? null : C1922f.b(cameramanConditionV2Zm, z, null, 2, null);
        if (cameramanOperatingV2B != null && (strAn = cameramanOperatingV2B.an()) != null) {
            String str = s.i0(strAn) ? null : strAn;
            if (str != null) {
                return str;
            }
        }
        String string2 = context.getString(R.string.label_snap_photo_status_suspended);
        C1346t.e(string2, "getString(...)");
        return string2;
    }

    public static final Integer m(SnapPhoto snapPhoto, boolean z, Date targetDate) {
        C1346t.f(snapPhoto, "<this>");
        C1346t.f(targetDate, "targetDate");
        SnapPhotoConditionV5 snapPhotoConditionV5An = snapPhoto.an();
        if (snapPhotoConditionV5An == null) {
            return null;
        }
        SnapPhotoOperatingV5 snapPhotoOperatingV5K = k(snapPhotoConditionV5An, z, targetDate, false, 4, null);
        if ((snapPhotoOperatingV5K != null ? snapPhotoOperatingV5K.an() : null) == L.c && snapPhotoConditionV5An.fn() == E0.b) {
            return snapPhotoConditionV5An.en();
        }
        return null;
    }

    public static /* synthetic */ Integer n(SnapPhoto snapPhoto, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return m(snapPhoto, z, date);
    }

    public static final boolean o(SnapPhotoOperatingV5 snapPhotoOperatingV5) {
        C1346t.f(snapPhotoOperatingV5, "<this>");
        return snapPhotoOperatingV5.an() != L.d;
    }
}
