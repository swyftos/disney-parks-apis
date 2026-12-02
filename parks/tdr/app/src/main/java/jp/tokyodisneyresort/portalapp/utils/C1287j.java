package jp.tokyodisneyresort.portalapp.utils;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ButterKnife.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a+\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\n2\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\f\"t\u0010\u0016\u001aV\u0012\u0004\u0012\u00020\u000e\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00000\rj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000`\u000f0\rj*\u0012\u0004\u0012\u00020\u000e\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00000\rj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000`\u000f`\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroid/view/View;", "V", "Landroid/app/Activity;", "", "idRes", "Lza/k;", "d", "(Landroid/app/Activity;I)Lza/k;", "e", "(Landroid/view/View;I)Lza/k;", "Landroidx/recyclerview/widget/RecyclerView$F;", "f", "(Landroidx/recyclerview/widget/RecyclerView$F;I)Lza/k;", "Ljava/util/HashMap;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "getFragmentCache", "()Ljava/util/HashMap;", "getFragmentCache$annotations", "()V", "fragmentCache", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1287j {
    private static final HashMap<Fragment, HashMap<Integer, View>> a = new HashMap<>();

    public static final <V extends View> p079za.k<V> d(final Activity activity, final int i) {
        C1346t.f(activity, "<this>");
        return p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.i
            @Override // Ka.a
            public final Object invoke() {
                return C1287j.g(activity, i);
            }
        });
    }

    public static final <V extends View> p079za.k<V> e(final View view, final int i) {
        C1346t.f(view, "<this>");
        return p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.g
            @Override // Ka.a
            public final Object invoke() {
                return C1287j.h(view, i);
            }
        });
    }

    public static final <V extends View> p079za.k<V> f(final RecyclerView.F f, final int i) {
        C1346t.f(f, "<this>");
        return p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.h
            @Override // Ka.a
            public final Object invoke() {
                return C1287j.i(f, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View g(Activity activity, int i) {
        View viewFindViewById = activity.findViewById(i);
        C1346t.e(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View h(View view, int i) {
        View viewFindViewById = view.findViewById(i);
        C1346t.e(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View i(RecyclerView.F f, int i) {
        View viewFindViewById = f.itemView.findViewById(i);
        C1346t.e(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }
}
