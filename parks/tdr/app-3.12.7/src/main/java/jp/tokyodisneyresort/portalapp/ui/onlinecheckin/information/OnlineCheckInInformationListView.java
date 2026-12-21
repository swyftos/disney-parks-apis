package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information;

import I9.h;
import I9.l;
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
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information.OnlineCheckInInformationListView;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4961h2;
import p311xa.R0;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: OnlineCheckInInformationListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/information/OnlineCheckInInformationListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onAttachedToWindow", "()V", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "setOnlineCheckInInformationListData", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "tabPosition", "J", "(I)V", "Lt7/h2;", "y", "Lt7/h2;", "binding", "LI9/l;", "z", "LI9/l;", "getOnlineCheckInNoticeAdapter", "()LI9/l;", "onlineCheckInNoticeAdapter", "LI9/h;", "A", "LI9/h;", "getOnlineCheckInGuideAdapter", "()LI9/h;", "onlineCheckInGuideAdapter", "Lkotlin/Function0;", "B", "LKa/a;", "getOnRefreshListener", "()LKa/a;", "setOnRefreshListener", "(LKa/a;)V", "onRefreshListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInInformationListView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final h onlineCheckInGuideAdapter;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onRefreshListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4961h2 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final l onlineCheckInNoticeAdapter;

    /* JADX INFO: compiled from: OnlineCheckInInformationListView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45613a;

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
            f45613a = iArr;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Integer.valueOf(((OnlineCheckInNoticeInfo) t10).Gn()), Integer.valueOf(((OnlineCheckInNoticeInfo) t11).Gn()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Integer.valueOf(((OnlineCheckinGuide) t10).Kn()), Integer.valueOf(((OnlineCheckinGuide) t11).Kn()));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInInformationListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(OnlineCheckInInformationListView onlineCheckInInformationListView) {
        onlineCheckInInformationListView.onRefreshListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L() {
        return G.f62060a;
    }

    public final void J(int tabPosition) {
        q qVar;
        for (OnlineCheckInInformationFragment.a aVar : OnlineCheckInInformationFragment.a.values()) {
            if (aVar.getTabPosition() == tabPosition) {
                int i10 = a.f45613a[aVar.ordinal()];
                if (i10 == 1) {
                    this.binding.f53456w.setAdapter(this.onlineCheckInNoticeAdapter);
                    qVar = new q(Boolean.valueOf(this.onlineCheckInNoticeAdapter.getGlobalSize() < 1), getContext().getString(R$string.label_online_check_in_information_notice_empty));
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.binding.f53456w.setAdapter(this.onlineCheckInGuideAdapter);
                    qVar = new q(Boolean.valueOf(this.onlineCheckInGuideAdapter.getGlobalSize() < 1), getContext().getString(R$string.label_online_check_in_information_guide_empty));
                }
                boolean zBooleanValue = ((Boolean) qVar.a()).booleanValue();
                Object objB = qVar.b();
                C4448t.e(objB, "component2(...)");
                this.binding.f53458y.setText((String) objB);
                RecyclerView recyclerView = this.binding.f53456w;
                C4448t.e(recyclerView, "recyclerView");
                recyclerView.setVisibility(!zBooleanValue ? 0 : 8);
                TextView textEmpty = this.binding.f53458y;
                C4448t.e(textEmpty, "textEmpty");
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

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.binding.f53456w.setAdapter(this.onlineCheckInNoticeAdapter);
        i iVar = new i(getContext(), 1);
        int i10 = R$drawable.divider_line;
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        Drawable drawableB = R0.b(i10, context);
        if (drawableB != null) {
            iVar.i(drawableB);
        }
        this.binding.f53456w.o(iVar);
        this.binding.f53457x.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: I9.i
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void onRefresh() {
                OnlineCheckInInformationListView.K(this.f3012a);
            }
        });
    }

    public final void setOnRefreshListener(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onRefreshListener = aVar;
    }

    public final void setOnlineCheckInInformationListData(SmartKeyRealmObject smartKey) {
        C4448t.f(smartKey, "smartKey");
        this.onlineCheckInNoticeAdapter.m(C4423q.T0(smartKey.Yn(), new b()));
        this.onlineCheckInGuideAdapter.m(C4423q.T0(smartKey.Mn(), new c()));
        this.binding.f53457x.setRefreshing(false);
    }

    public /* synthetic */ OnlineCheckInInformationListView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInInformationListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onRefreshListener = new Ka.a() { // from class: I9.j
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInInformationListView.L();
            }
        };
        this.binding = (AbstractC4961h2) f.e(LayoutInflater.from(context), R$layout.custom_online_check_in_information_list, this, true);
        this.onlineCheckInNoticeAdapter = new l(context);
        this.onlineCheckInGuideAdapter = new h(context);
    }
}
