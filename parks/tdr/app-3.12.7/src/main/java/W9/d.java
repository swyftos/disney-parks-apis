package W9;

import K8.j0;
import R9.L;
import R9.N;
import R9.O0;
import R9.PhotoItem;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$id;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5737p;

/* JADX INFO: compiled from: PurchasePhotoListRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 _2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0001\u0012B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\"2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R*\u0010A\u001a\u0002092\u0006\u0010:\u001a\u0002098\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R6\u0010H\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR&\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010S\u001a\u00020O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bP\u0010RR\u001a\u0010V\u001a\u0002098\u0016X\u0096D¢\u0006\f\n\u0004\bT\u0010<\u001a\u0004\bU\u0010>R\u001a\u0010X\u001a\u0002098\u0016X\u0096D¢\u0006\f\n\u0004\b3\u0010<\u001a\u0004\bW\u0010>R\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020Y0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010CR\u0014\u0010\\\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010FR\u0014\u0010]\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010FR\u0014\u0010^\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010\u000f¨\u0006`"}, d2 = {"LW9/d;", "LR9/O0;", "Lpa/a;", "LW9/b;", "LW9/f;", "Landroid/content/Context;", "context", "LR9/N;", "photoItemListener", "LR9/L;", "photoGroupListener", "<init>", "(Landroid/content/Context;LR9/N;LR9/L;)V", "", "getItemCount", "()I", "position", "", "a", "(I)J", "e", "Landroid/view/ViewGroup;", "parent", "G", "(Landroid/view/ViewGroup;)LW9/b;", "H", "(Landroid/view/ViewGroup;)LW9/f;", "viewholder", "Lza/G;", "E", "(LW9/b;I)V", "F", "(LW9/f;I)V", "", "LR9/M;", "o", "(I)Ljava/util/List;", "photo", "p", "(LR9/M;)I", "Landroidx/recyclerview/widget/RecyclerView;", "attachedRecyclerView", "w", "(LR9/M;Landroidx/recyclerview/widget/RecyclerView;)V", "v", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "f", "LR9/N;", "m", "()LR9/N;", "g", "LR9/L;", "D", "()LR9/L;", "", "value", "h", "Z", "u", "()Z", "y", "(Z)V", "isSelectMode", "i", "Ljava/util/List;", "getPhotos", "()Ljava/util/List;", "I", "(Ljava/util/List;)V", "photos", "Lpa/d;", "j", "Lpa/d;", "C", "()Lpa/d;", "decoration", "Landroidx/recyclerview/widget/RecyclerView$t;", "k", "Landroidx/recyclerview/widget/RecyclerView$t;", "()Landroidx/recyclerview/widget/RecyclerView$t;", "headerTouchListener", "l", "r", "showPurchaseLabel", "t", "useWatermarkImage", "LW9/c;", "n", "photoGroups", "headerHeight", "subHeaderHeight", "headersHeight", "q", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends O0 implements p207pa.a<W9.b, f> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final N photoItemListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final L photoGroupListener;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isSelectMode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final p207pa.d<W9.b, f> decoration;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final RecyclerView.t headerTouchListener;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean showPurchaseLabel;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final boolean useWatermarkImage;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private List<PurchasePhotoListGroup> photoGroups;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int headerHeight;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int subHeaderHeight;

    /* JADX INFO: renamed from: W9.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PurchasePhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LW9/d$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "LR9/M;", "currentPhotos", "LR9/N;", "photoItemListener", "LR9/L;", "photoGroupListener", "LR9/O0;", "adapter", "LW9/d;", "a", "(Landroid/content/Context;Ljava/util/List;LR9/N;LR9/L;LR9/O0;)LW9/d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final d a(Context context, List<PhotoItem> currentPhotos, N photoItemListener, L photoGroupListener, O0 adapter) {
            C4448t.f(context, "context");
            C4448t.f(currentPhotos, "currentPhotos");
            C4448t.f(photoItemListener, "photoItemListener");
            C4448t.f(photoGroupListener, "photoGroupListener");
            C4448t.f(adapter, "adapter");
            d dVar = new d(context, photoItemListener, photoGroupListener);
            dVar.A(adapter.getThumbnailType());
            dVar.y(adapter.getIsSelectMode());
            dVar.I(currentPhotos);
            dVar.z(adapter.q());
            return dVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PurchasePhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"W9/d$b", "LK8/j0$a;", "Landroid/view/View;", "header", "", "x", "Lza/G;", "b", "(Landroid/view/View;F)V", "subHeader", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements j0.a {
        b() {
        }

        @Override // K8.j0.a
        public void b(View header, float x10) {
            C4448t.f(header, "header");
        }

        @Override // K8.j0.a
        public void f(View subHeader, float x10) {
            C4448t.f(subHeader, "subHeader");
            TextView textView = (TextView) subHeader.findViewById(R$id.select_text);
            int left = textView.getLeft();
            int right = textView.getRight();
            int i10 = (int) x10;
            if (left > i10 || i10 > right) {
                return;
            }
            textView.performClick();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f12804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f12805b;

        public c(f fVar, d dVar) {
            this.f12804a = fVar;
            this.f12805b = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Object tag = this.f12804a.f().o().getTag();
            C4448t.d(tag, "null cannot be cast to non-null type kotlin.Int");
            List<PhotoItem> listF = ((PurchasePhotoListGroup) this.f12805b.photoGroups.get(((Integer) tag).intValue())).f();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                if (((PhotoItem) obj).z()) {
                    arrayList.add(obj);
                }
            }
            this.f12805b.getPhotoGroupListener().a(!this.f12805b.q().containsAll(arrayList), arrayList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, N photoItemListener, L photoGroupListener) {
        super(context);
        C4448t.f(context, "context");
        C4448t.f(photoItemListener, "photoItemListener");
        C4448t.f(photoGroupListener, "photoGroupListener");
        this.context = context;
        this.photoItemListener = photoItemListener;
        this.photoGroupListener = photoGroupListener;
        this.photos = C4423q.k();
        this.decoration = new p207pa.d<>(this, false);
        j0 j0Var = new j0(context, getDecoration());
        j0Var.f(new b());
        this.headerTouchListener = j0Var;
        this.showPurchaseLabel = true;
        this.useWatermarkImage = true;
        this.photoGroups = C4423q.k();
        this.headerHeight = (int) context.getResources().getDimension(R$dimen.photo_list_header_height);
        this.subHeaderHeight = (int) context.getResources().getDimension(R$dimen.photo_list_sub_header_height);
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public p207pa.d<W9.b, f> getDecoration() {
        return this.decoration;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public L getPhotoGroupListener() {
        return this.photoGroupListener;
    }

    @Override // p207pa.a
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void h(W9.b viewholder, int position) {
        C4448t.f(viewholder, "viewholder");
        viewholder.h(this.photoGroups.get(position), false, false);
    }

    @Override // p207pa.a
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void b(f viewholder, int position) {
        boolean z10;
        C4448t.f(viewholder, "viewholder");
        PurchasePhotoListGroup purchasePhotoListGroup = this.photoGroups.get(position);
        List<PhotoItem> listQ = q();
        List<PhotoItem> listF = purchasePhotoListGroup.f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (((PhotoItem) obj).z()) {
                arrayList.add(obj);
            }
        }
        boolean zContainsAll = listQ.containsAll(arrayList);
        viewholder.f().o().setTag(Integer.valueOf(position));
        List<PhotoItem> listF2 = purchasePhotoListGroup.f();
        if (listF2 != null && listF2.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator<T> it = listF2.iterator();
        while (true) {
            if (it.hasNext()) {
                if (((PhotoItem) it.next()).z()) {
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        viewholder.h(purchasePhotoListGroup, getIsSelectMode() && z10, zContainsAll);
    }

    @Override // p207pa.a
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public W9.b i(ViewGroup parent) {
        C4448t.f(parent, "parent");
        return new W9.b(parent);
    }

    @Override // p207pa.a
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public f c(ViewGroup parent) {
        C4448t.f(parent, "parent");
        f fVar = new f(parent);
        TextView selectText = fVar.f().f52582y;
        C4448t.e(selectText, "selectText");
        selectText.setOnClickListener(new c(fVar, this));
        return fVar;
    }

    public void I(List<PhotoItem> value) {
        C4448t.f(value, "value");
        this.photos = value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : value) {
            PhotoItem photoItem = (PhotoItem) obj;
            String str = C5737p.j(photoItem.getShootingDateTime()).getTime() + photoItem.getFacilityName();
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList2.add(new PurchasePhotoListGroup((List) ((Map.Entry) it.next()).getValue()));
        }
        this.photoGroups = arrayList2;
        notifyDataSetChanged();
    }

    @Override // p207pa.a
    public long a(int position) {
        return this.photoGroups.get(position).getHeaderId();
    }

    @Override // p207pa.a
    public long e(int position) {
        return this.photoGroups.get(position).getSubHeaderId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return this.photoGroups.size();
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: k, reason: from getter */
    public RecyclerView.t getHeaderTouchListener() {
        return this.headerTouchListener;
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: l */
    public int getHeadersHeight() {
        return this.headerHeight + this.subHeaderHeight;
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: m, reason: from getter */
    public N getPhotoItemListener() {
        return this.photoItemListener;
    }

    @Override // R9.O0
    public List<PhotoItem> o(int position) {
        return this.photoGroups.get(position).f();
    }

    @Override // R9.O0
    public int p(PhotoItem photo) {
        Object next;
        C4448t.f(photo, "photo");
        Iterator<T> it = this.photoGroups.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((PurchasePhotoListGroup) next).f().contains(photo));
        PurchasePhotoListGroup purchasePhotoListGroup = (PurchasePhotoListGroup) next;
        if (purchasePhotoListGroup == null) {
            return 0;
        }
        return this.photoGroups.indexOf(purchasePhotoListGroup);
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: r, reason: from getter */
    public boolean getShowPurchaseLabel() {
        return this.showPurchaseLabel;
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: t, reason: from getter */
    public boolean getUseWatermarkImage() {
        return this.useWatermarkImage;
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: u, reason: from getter */
    public boolean getIsSelectMode() {
        return this.isSelectMode;
    }

    @Override // R9.O0
    public void v(RecyclerView attachedRecyclerView) {
        C4448t.f(attachedRecyclerView, "attachedRecyclerView");
        getDecoration().w(attachedRecyclerView);
    }

    @Override // R9.O0
    public void w(PhotoItem photo, RecyclerView attachedRecyclerView) {
        Object obj;
        Object next;
        C4448t.f(photo, "photo");
        C4448t.f(attachedRecyclerView, "attachedRecyclerView");
        Iterator<T> it = this.photoGroups.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((PurchasePhotoListGroup) next).getHeaderId() != C5737p.j(photo.getShootingDateTime()).getTime());
        PurchasePhotoListGroup purchasePhotoListGroup = (PurchasePhotoListGroup) next;
        for (Object obj2 : this.photoGroups) {
            if (((PurchasePhotoListGroup) obj2).f().contains(photo)) {
                obj = obj2;
                break;
            }
        }
        x(photo, attachedRecyclerView, -(C4448t.a((PurchasePhotoListGroup) obj, purchasePhotoListGroup) ? 0 : this.headerHeight));
    }

    @Override // R9.O0
    public void y(boolean z10) {
        if (this.isSelectMode == z10) {
            return;
        }
        this.isSelectMode = z10;
        notifyItemRangeChanged(0, this.photoGroups.size(), "payload_show_check_box");
    }
}
