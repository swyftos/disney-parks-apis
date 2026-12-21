package R9;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$layout;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PhotoListRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\t2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010%J\u001f\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b'\u0010(J%\u0010*\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010)\u001a\u00020\t¢\u0006\u0004\b*\u0010+R*\u00104\u001a\u00020,2\u0006\u0010-\u001a\u00020,8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R6\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010@\u001a\n =*\u0004\u0018\u00010<0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u001c\u0010J\u001a\u00020E8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010T\u001a\u00020E8&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010GR\u0014\u0010V\u001a\u00020E8&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010GR\u0014\u0010Y\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006["}, d2 = {"LR9/O0;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "LR9/M;", "photo", "", "p", "(LR9/M;)I", "Landroidx/recyclerview/widget/RecyclerView;", "attachedRecyclerView", "Lza/G;", "w", "(LR9/M;Landroidx/recyclerview/widget/RecyclerView;)V", "v", "(Landroidx/recyclerview/widget/RecyclerView;)V", "position", "", "o", "(I)Ljava/util/List;", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "", "", "payloads", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;ILjava/util/List;)V", "viewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "LR9/V0;", "n", "(LR9/M;Landroidx/recyclerview/widget/RecyclerView;)LR9/V0;", "offSet", "x", "(LR9/M;Landroidx/recyclerview/widget/RecyclerView;I)V", "LR9/Q0;", "value", "a", "LR9/Q0;", "s", "()LR9/Q0;", "A", "(LR9/Q0;)V", "thumbnailType", "b", "Ljava/util/List;", "q", "()Ljava/util/List;", "z", "(Ljava/util/List;)V", "selectedPhotos", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "c", "Landroid/view/LayoutInflater;", "inflater", "LR9/N;", "m", "()LR9/N;", "photoItemListener", "", "u", "()Z", "y", "(Z)V", "isSelectMode", "Landroidx/recyclerview/widget/RecyclerView$o;", "j", "()Landroidx/recyclerview/widget/RecyclerView$o;", "decoration", "Landroidx/recyclerview/widget/RecyclerView$t;", "k", "()Landroidx/recyclerview/widget/RecyclerView$t;", "headerTouchListener", "r", "showPurchaseLabel", "t", "useWatermarkImage", "l", "()I", "headersHeight", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class O0 extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Q0 thumbnailType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<PhotoItem> selectedPhotos;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: compiled from: PhotoListRecyclerAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10816a;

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
            f10816a = iArr;
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Ka.l<Object, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10817a = new c();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof V0);
        }
    }

    public O0(Context context) {
        C4448t.f(context, "context");
        this.thumbnailType = Q0.SMALL;
        this.selectedPhotos = C4423q.k();
        this.inflater = LayoutInflater.from(context);
    }

    public final void A(Q0 value) {
        C4448t.f(value, "value");
        if (this.thumbnailType == value) {
            return;
        }
        this.thumbnailType = value;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int position) {
        int i10 = b.f10816a[this.thumbnailType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public abstract RecyclerView.o j();

    public abstract RecyclerView.t k();

    public abstract int l();

    public abstract N m();

    public final V0 n(PhotoItem photo, RecyclerView attachedRecyclerView) {
        C4448t.f(photo, "photo");
        C4448t.f(attachedRecyclerView, "attachedRecyclerView");
        RecyclerView.F fL0 = attachedRecyclerView.l0(p(photo));
        Object obj = null;
        if (!(fL0 instanceof T0)) {
            if (fL0 instanceof O) {
                return ((O) fL0).f().f52399x.U1(photo);
            }
            return null;
        }
        View view = ((T0) fL0).itemView;
        C4448t.d(view, "null cannot be cast to non-null type android.view.ViewGroup");
        Ta.j jVarY = Ta.m.y(p159m0.W.a((ViewGroup) view), c.f10817a);
        C4448t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        for (Object obj2 : jVarY) {
            if (C4448t.a(((V0) obj2).getId(), photo.p())) {
                obj = obj2;
                break;
            }
        }
        return (V0) obj;
    }

    public abstract List<PhotoItem> o(int position);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onBindViewHolder(RecyclerView.F holder, int position, List<Object> payloads) {
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        if (!C4423q.X(payloads) || !(holder instanceof W0)) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        for (Object obj : payloads) {
            if (C4448t.a(obj, "payload_selected_photo")) {
                ((W0) holder).d(this.selectedPhotos);
            } else if (C4448t.a(obj, "payload_show_check_box")) {
                ((W0) holder).c(u());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        if (viewType != 0) {
            if (viewType == 1) {
                return new O(parent, m());
            }
            throw new IllegalArgumentException();
        }
        View viewInflate = this.inflater.inflate(R$layout.list_item_photo_list_small, parent, false);
        C4448t.e(viewInflate, "inflate(...)");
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
        C4448t.f(photo, "photo");
        C4448t.f(attachedRecyclerView, "attachedRecyclerView");
        int iP = p(photo);
        RecyclerView.p layoutManager = attachedRecyclerView.getLayoutManager();
        C4448t.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        linearLayoutManager.G1(iP);
        RecyclerView.F fL0 = attachedRecyclerView.l0(iP);
        if (fL0 instanceof T0) {
            V0 v0N = n(photo, attachedRecyclerView);
            if (v0N == null) {
                return;
            }
            linearLayoutManager.J2(iP, -(offSet + v0N.getTop()));
            return;
        }
        if (fL0 instanceof O) {
            linearLayoutManager.J2(iP, -offSet);
            ((O) fL0).f().f52399x.V1(photo);
        }
    }

    public abstract void y(boolean z10);

    public final void z(List<PhotoItem> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.selectedPhotos, value)) {
            return;
        }
        this.selectedPhotos = value;
        notifyItemRangeChanged(0, getGlobalSize(), "payload_selected_photo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onBindViewHolder(RecyclerView.F viewHolder, int position) {
        C4448t.f(viewHolder, "viewHolder");
        List<PhotoItem> listO = o(position);
        if (viewHolder instanceof W0) {
            ((W0) viewHolder).b(listO, u(), this.selectedPhotos, r(), t());
        }
    }
}
