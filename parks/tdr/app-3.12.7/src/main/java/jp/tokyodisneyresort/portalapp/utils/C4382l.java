package jp.tokyodisneyresort.portalapp.utils;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ButterKnife.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a+\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\n2\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\f\"t\u0010\u0016\u001aV\u0012\u0004\u0012\u00020\u000e\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00000\rj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000`\u000f0\rj*\u0012\u0004\u0012\u00020\u000e\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00000\rj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000`\u000f`\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroid/view/View;", "V", "Landroid/app/Activity;", "", "idRes", "Lza/k;", "d", "(Landroid/app/Activity;I)Lza/k;", "e", "(Landroid/view/View;I)Lza/k;", "Landroidx/recyclerview/widget/RecyclerView$F;", "f", "(Landroidx/recyclerview/widget/RecyclerView$F;I)Lza/k;", "Ljava/util/HashMap;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "getFragmentCache", "()Ljava/util/HashMap;", "getFragmentCache$annotations", "()V", "fragmentCache", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C4382l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<Fragment, HashMap<Integer, View>> f46930a = new HashMap<>();

    public static final <V extends View> p337za.k<V> d(final Activity activity, final int i10) {
        C4448t.f(activity, "<this>");
        return p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.k
            @Override // Ka.a
            public final Object invoke() {
                return C4382l.g(activity, i10);
            }
        });
    }

    public static final <V extends View> p337za.k<V> e(final View view, final int i10) {
        C4448t.f(view, "<this>");
        return p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.i
            @Override // Ka.a
            public final Object invoke() {
                return C4382l.h(view, i10);
            }
        });
    }

    public static final <V extends View> p337za.k<V> f(final RecyclerView.F f10, final int i10) {
        C4448t.f(f10, "<this>");
        return p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.j
            @Override // Ka.a
            public final Object invoke() {
                return C4382l.i(f10, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View g(Activity activity, int i10) {
        View viewFindViewById = activity.findViewById(i10);
        C4448t.e(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View h(View view, int i10) {
        View viewFindViewById = view.findViewById(i10);
        C4448t.e(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View i(RecyclerView.F f10, int i10) {
        View viewFindViewById = f10.itemView.findViewById(i10);
        C4448t.e(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }
}
