package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information;

import J9.h;
import J9.l;
import U7.P0;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.util.Comparator;
import java.util.NoSuchElementException;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information.OnlineCheckInInformationListView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.q;
import x7.j2;

/* JADX INFO: compiled from: OnlineCheckInInformationListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/information/OnlineCheckInInformationListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onAttachedToWindow", "()V", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "setOnlineCheckInInformationListData", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "tabPosition", "I", "(I)V", "Lx7/j2;", "y", "Lx7/j2;", "binding", "LJ9/l;", "z", "LJ9/l;", "getOnlineCheckInNoticeAdapter", "()LJ9/l;", "onlineCheckInNoticeAdapter", "LJ9/h;", "A", "LJ9/h;", "getOnlineCheckInGuideAdapter", "()LJ9/h;", "onlineCheckInGuideAdapter", "Lkotlin/Function0;", "B", "LKa/a;", "getOnRefreshListener", "()LKa/a;", "setOnRefreshListener", "(LKa/a;)V", "onRefreshListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInInformationListView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final h onlineCheckInGuideAdapter;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Ka.a<G> onRefreshListener;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final j2 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final l onlineCheckInNoticeAdapter;

    /* JADX INFO: compiled from: OnlineCheckInInformationListView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OnlineCheckInInformationFragment.a.values().length];
            try {
                iArr[OnlineCheckInInformationFragment.a.TAB_NOTICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OnlineCheckInInformationFragment.a.TAB_GUIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Integer.valueOf(((OnlineCheckInNoticeInfo) t).an()), Integer.valueOf(((OnlineCheckInNoticeInfo) t2).an()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Integer.valueOf(((OnlineCheckinGuide) t).en()), Integer.valueOf(((OnlineCheckinGuide) t2).en()));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInInformationListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(OnlineCheckInInformationListView onlineCheckInInformationListView) {
        onlineCheckInInformationListView.onRefreshListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K() {
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(int tabPosition) {
        q qVar;
        for (OnlineCheckInInformationFragment.a aVar : OnlineCheckInInformationFragment.a.values()) {
            if (aVar.getTabPosition() == tabPosition) {
                int i = a.a[aVar.ordinal()];
                if (i == 1) {
                    this.binding.w.setAdapter(this.onlineCheckInNoticeAdapter);
                    qVar = new q(Boolean.valueOf(this.onlineCheckInNoticeAdapter.getItemCount() < 1), getContext().getString(R.string.label_online_check_in_information_notice_empty));
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.binding.w.setAdapter(this.onlineCheckInGuideAdapter);
                    qVar = new q(Boolean.valueOf(this.onlineCheckInGuideAdapter.getItemCount() < 1), getContext().getString(R.string.label_online_check_in_information_guide_empty));
                }
                boolean zBooleanValue = ((Boolean) qVar.a()).booleanValue();
                Object objB = qVar.b();
                C1346t.e(objB, "component2(...)");
                this.binding.y.setText((String) objB);
                RecyclerView recyclerView = this.binding.w;
                C1346t.e(recyclerView, "recyclerView");
                recyclerView.setVisibility(!zBooleanValue ? 0 : 8);
                TextView textEmpty = this.binding.y;
                C1346t.e(textEmpty, "textEmpty");
                textEmpty.setVisibility(zBooleanValue ? 0 : 8);
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final Ka.a<G> getOnRefreshListener() {
        return this.onRefreshListener;
    }

    public final h getOnlineCheckInGuideAdapter() {
        return this.onlineCheckInGuideAdapter;
    }

    public final l getOnlineCheckInNoticeAdapter() {
        return this.onlineCheckInNoticeAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        this.binding.w.setAdapter(this.onlineCheckInNoticeAdapter);
        i iVar = new i(getContext(), 1);
        int i = R.drawable.divider_line;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        Drawable drawableB = P0.b(i, context);
        if (drawableB != null) {
            iVar.i(drawableB);
        }
        this.binding.w.n(iVar);
        this.binding.x.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: J9.i
            public final void onRefresh() {
                OnlineCheckInInformationListView.J(this.a);
            }
        });
    }

    public final void setOnRefreshListener(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onRefreshListener = aVar;
    }

    public final void setOnlineCheckInInformationListData(SmartKeyRealmObject smartKey) {
        C1346t.f(smartKey, "smartKey");
        this.onlineCheckInNoticeAdapter.m(C1321q.T0(smartKey.sn(), new b()));
        this.onlineCheckInGuideAdapter.m(C1321q.T0(smartKey.gn(), new c()));
        this.binding.x.setRefreshing(false);
    }

    public /* synthetic */ OnlineCheckInInformationListView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckInInformationListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onRefreshListener = new Ka.a() { // from class: J9.j
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInInformationListView.K();
            }
        };
        this.binding = f.e(LayoutInflater.from(context), R.layout.custom_online_check_in_information_list, this, true);
        this.onlineCheckInNoticeAdapter = new l(context);
        this.onlineCheckInGuideAdapter = new h(context);
    }
}
