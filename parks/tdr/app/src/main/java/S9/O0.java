package S9;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PhotoListRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\t2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010%J\u001f\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b'\u0010(J%\u0010*\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010)\u001a\u00020\t¢\u0006\u0004\b*\u0010+R*\u00104\u001a\u00020,2\u0006\u0010-\u001a\u00020,8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R6\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010@\u001a\n =*\u0004\u0018\u00010<0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u001c\u0010J\u001a\u00020E8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010T\u001a\u00020E8&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010GR\u0014\u0010V\u001a\u00020E8&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010GR\u0014\u0010Y\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006["}, d2 = {"LS9/O0;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "LS9/M;", "photo", "", "p", "(LS9/M;)I", "Landroidx/recyclerview/widget/RecyclerView;", "attachedRecyclerView", "Lza/G;", "w", "(LS9/M;Landroidx/recyclerview/widget/RecyclerView;)V", "v", "(Landroidx/recyclerview/widget/RecyclerView;)V", "position", "", "o", "(I)Ljava/util/List;", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "", "", "payloads", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;ILjava/util/List;)V", "viewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "LS9/V0;", "n", "(LS9/M;Landroidx/recyclerview/widget/RecyclerView;)LS9/V0;", "offSet", "x", "(LS9/M;Landroidx/recyclerview/widget/RecyclerView;I)V", "LS9/Q0;", "value", "a", "LS9/Q0;", "s", "()LS9/Q0;", "A", "(LS9/Q0;)V", "thumbnailType", "b", "Ljava/util/List;", "q", "()Ljava/util/List;", "z", "(Ljava/util/List;)V", "selectedPhotos", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "c", "Landroid/view/LayoutInflater;", "inflater", "LS9/N;", "m", "()LS9/N;", "photoItemListener", "", "u", "()Z", "y", "(Z)V", "isSelectMode", "Landroidx/recyclerview/widget/RecyclerView$o;", "j", "()Landroidx/recyclerview/widget/RecyclerView$o;", "decoration", "Landroidx/recyclerview/widget/RecyclerView$t;", "k", "()Landroidx/recyclerview/widget/RecyclerView$t;", "headerTouchListener", "r", "showPurchaseLabel", "t", "useWatermarkImage", "l", "()I", "headersHeight", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class O0 extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Q0 thumbnailType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<PhotoItem> selectedPhotos;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: compiled from: PhotoListRecyclerAdapter.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Q0.values().length];
            try {
                iArr[Q0.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Q0.LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements Ka.l<Object, Boolean> {
        public static final c a = new c();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof V0);
        }
    }

    public O0(Context context) {
        C1346t.f(context, "context");
        this.thumbnailType = Q0.SMALL;
        this.selectedPhotos = C1321q.k();
        this.inflater = LayoutInflater.from(context);
    }

    public final void A(Q0 value) {
        C1346t.f(value, "value");
        if (this.thumbnailType == value) {
            return;
        }
        this.thumbnailType = value;
        notifyDataSetChanged();
    }

    public int getItemViewType(int position) {
        int i = b.a[this.thumbnailType.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public abstract RecyclerView.o j();

    public abstract RecyclerView.t k();

    public abstract int l();

    public abstract N m();

    public final V0 n(PhotoItem photo, RecyclerView attachedRecyclerView) {
        C1346t.f(photo, "photo");
        C1346t.f(attachedRecyclerView, "attachedRecyclerView");
        RecyclerView.F fI0 = attachedRecyclerView.i0(p(photo));
        Object obj = null;
        if (!(fI0 instanceof T0)) {
            if (fI0 instanceof O) {
                return ((O) fI0).f().x.U1(photo);
            }
            return null;
        }
        View view = ((RecyclerView.F) ((T0) fI0)).itemView;
        C1346t.d(view, "null cannot be cast to non-null type android.view.ViewGroup");
        Ta.j jVarY = Ta.m.y(n0.W.a((ViewGroup) view), c.a);
        C1346t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        for (Object obj2 : jVarY) {
            if (C1346t.a(((V0) obj2).getId(), photo.p())) {
                obj = obj2;
                break;
            }
        }
        return (V0) obj;
    }

    public abstract List<PhotoItem> o(int position);

    public void onBindViewHolder(RecyclerView.F holder, int position, List<Object> payloads) {
        C1346t.f(holder, "holder");
        C1346t.f(payloads, "payloads");
        if (!C1321q.X(payloads) || !(holder instanceof W0)) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        for (Object obj : payloads) {
            if (C1346t.a(obj, "payload_selected_photo")) {
                ((W0) holder).d(this.selectedPhotos);
            } else if (C1346t.a(obj, "payload_show_check_box")) {
                ((W0) holder).c(u());
            }
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        if (viewType != 0) {
            if (viewType == 1) {
                return new O(parent, m());
            }
            throw new IllegalArgumentException();
        }
        View viewInflate = this.inflater.inflate(R.layout.list_item_photo_list_small, parent, false);
        C1346t.e(viewInflate, "inflate(...)");
        return new T0(viewInflate, m());
    }

    public abstract int p(PhotoItem photo);

    public final List<PhotoItem> q() {
        return this.selectedPhotos;
    }

    public abstract boolean r();

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Q0 getThumbnailType() {
        return this.thumbnailType;
    }

    public abstract boolean t();

    public abstract boolean u();

    public abstract void v(RecyclerView attachedRecyclerView);

    public abstract void w(PhotoItem photo, RecyclerView attachedRecyclerView);

    public final void x(PhotoItem photo, RecyclerView attachedRecyclerView, int offSet) {
        C1346t.f(photo, "photo");
        C1346t.f(attachedRecyclerView, "attachedRecyclerView");
        int iP = p(photo);
        LinearLayoutManager layoutManager = attachedRecyclerView.getLayoutManager();
        C1346t.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = layoutManager;
        linearLayoutManager.G1(iP);
        RecyclerView.F fI0 = attachedRecyclerView.i0(iP);
        if (fI0 instanceof T0) {
            ConstraintLayout constraintLayoutN = n(photo, attachedRecyclerView);
            if (constraintLayoutN == null) {
                return;
            }
            linearLayoutManager.J2(iP, -(offSet + constraintLayoutN.getTop()));
            return;
        }
        if (fI0 instanceof O) {
            linearLayoutManager.J2(iP, -offSet);
            ((O) fI0).f().x.V1(photo);
        }
    }

    public abstract void y(boolean z);

    public final void z(List<PhotoItem> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.selectedPhotos, value)) {
            return;
        }
        this.selectedPhotos = value;
        notifyItemRangeChanged(0, getItemCount(), "payload_selected_photo");
    }

    public void onBindViewHolder(RecyclerView.F viewHolder, int position) {
        C1346t.f(viewHolder, "viewHolder");
        List<PhotoItem> listO = o(position);
        if (viewHolder instanceof W0) {
            ((W0) viewHolder).b(listO, u(), this.selectedPhotos, r(), t());
        }
    }
}
