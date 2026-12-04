package X9;

import L8.i0;
import S9.L;
import S9.N;
import S9.O0;
import S9.PhotoItem;
import U7.C1940p;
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
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PurchasePhotoListRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 _2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0001\u0012B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\"2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R*\u0010A\u001a\u0002092\u0006\u0010:\u001a\u0002098\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R6\u0010H\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR&\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010S\u001a\u00020O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bP\u0010RR\u001a\u0010V\u001a\u0002098\u0016X\u0096D¢\u0006\f\n\u0004\bT\u0010<\u001a\u0004\bU\u0010>R\u001a\u0010X\u001a\u0002098\u0016X\u0096D¢\u0006\f\n\u0004\b3\u0010<\u001a\u0004\bW\u0010>R\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020Y0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010CR\u0014\u0010\\\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010FR\u0014\u0010]\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010FR\u0014\u0010^\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010\u000f¨\u0006`"}, d2 = {"LX9/d;", "LS9/O0;", "Lqa/a;", "LX9/b;", "LX9/f;", "Landroid/content/Context;", "context", "LS9/N;", "photoItemListener", "LS9/L;", "photoGroupListener", "<init>", "(Landroid/content/Context;LS9/N;LS9/L;)V", "", "getItemCount", "()I", "position", "", "a", "(I)J", "e", "Landroid/view/ViewGroup;", "parent", "G", "(Landroid/view/ViewGroup;)LX9/b;", "H", "(Landroid/view/ViewGroup;)LX9/f;", "viewholder", "Lza/G;", "E", "(LX9/b;I)V", "F", "(LX9/f;I)V", "", "LS9/M;", "o", "(I)Ljava/util/List;", "photo", "p", "(LS9/M;)I", "Landroidx/recyclerview/widget/RecyclerView;", "attachedRecyclerView", "w", "(LS9/M;Landroidx/recyclerview/widget/RecyclerView;)V", "v", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "f", "LS9/N;", "m", "()LS9/N;", "g", "LS9/L;", "D", "()LS9/L;", "", "value", "h", "Z", "u", "()Z", "y", "(Z)V", "isSelectMode", "i", "Ljava/util/List;", "getPhotos", "()Ljava/util/List;", "I", "(Ljava/util/List;)V", "photos", "Lqa/d;", "j", "Lqa/d;", "C", "()Lqa/d;", "decoration", "Landroidx/recyclerview/widget/RecyclerView$t;", "k", "Landroidx/recyclerview/widget/RecyclerView$t;", "()Landroidx/recyclerview/widget/RecyclerView$t;", "headerTouchListener", "l", "r", "showPurchaseLabel", "t", "useWatermarkImage", "LX9/c;", "n", "photoGroups", "headerHeight", "subHeaderHeight", "headersHeight", "q", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class d extends O0 implements p049qa.a<X9.b, f> {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final N photoItemListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final L photoGroupListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isSelectMode;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final p049qa.d<X9.b, f> decoration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final RecyclerView.t headerTouchListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean showPurchaseLabel;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final boolean useWatermarkImage;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private List<PurchasePhotoListGroup> photoGroups;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final int headerHeight;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final int subHeaderHeight;

    /* JADX INFO: renamed from: X9.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PurchasePhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LX9/d$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "LS9/M;", "currentPhotos", "LS9/N;", "photoItemListener", "LS9/L;", "photoGroupListener", "LS9/O0;", "adapter", "LX9/d;", "a", "(Landroid/content/Context;Ljava/util/List;LS9/N;LS9/L;LS9/O0;)LX9/d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final d a(Context context, List<PhotoItem> currentPhotos, N photoItemListener, L photoGroupListener, O0 adapter) {
            C1346t.f(context, "context");
            C1346t.f(currentPhotos, "currentPhotos");
            C1346t.f(photoItemListener, "photoItemListener");
            C1346t.f(photoGroupListener, "photoGroupListener");
            C1346t.f(adapter, "adapter");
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
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"X9/d$b", "LL8/i0$a;", "Landroid/view/View;", "header", "", "x", "Lza/G;", "b", "(Landroid/view/View;F)V", "subHeader", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements i0.a {
        b() {
        }

        @Override // L8.i0.a
        public void b(View header, float x) {
            C1346t.f(header, "header");
        }

        @Override // L8.i0.a
        public void f(View subHeader, float x) {
            C1346t.f(subHeader, "subHeader");
            TextView textView = (TextView) subHeader.findViewById(R.id.select_text);
            int left = textView.getLeft();
            int right = textView.getRight();
            int i = (int) x;
            if (left > i || i > right) {
                return;
            }
            textView.performClick();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ f a;
        final /* synthetic */ d b;

        public c(f fVar, d dVar) {
            this.a = fVar;
            this.b = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Object tag = this.a.f().o().getTag();
            C1346t.d(tag, "null cannot be cast to non-null type kotlin.Int");
            List<PhotoItem> listF = ((PurchasePhotoListGroup) this.b.photoGroups.get(((Integer) tag).intValue())).f();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                if (((PhotoItem) obj).z()) {
                    arrayList.add(obj);
                }
            }
            this.b.getPhotoGroupListener().a(!this.b.q().containsAll(arrayList), arrayList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, N photoItemListener, L photoGroupListener) {
        super(context);
        C1346t.f(context, "context");
        C1346t.f(photoItemListener, "photoItemListener");
        C1346t.f(photoGroupListener, "photoGroupListener");
        this.context = context;
        this.photoItemListener = photoItemListener;
        this.photoGroupListener = photoGroupListener;
        this.photos = C1321q.k();
        this.decoration = new p049qa.d<>(this, false);
        i0 i0Var = new i0(context, getDecoration());
        i0Var.f(new b());
        this.headerTouchListener = i0Var;
        this.showPurchaseLabel = true;
        this.useWatermarkImage = true;
        this.photoGroups = C1321q.k();
        this.headerHeight = (int) context.getResources().getDimension(R.dimen.photo_list_header_height);
        this.subHeaderHeight = (int) context.getResources().getDimension(R.dimen.photo_list_sub_header_height);
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public p049qa.d<X9.b, f> getDecoration() {
        return this.decoration;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public L getPhotoGroupListener() {
        return this.photoGroupListener;
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void h(X9.b viewholder, int position) {
        C1346t.f(viewholder, "viewholder");
        viewholder.h(this.photoGroups.get(position), false, false);
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void b(f viewholder, int position) {
        boolean z;
        C1346t.f(viewholder, "viewholder");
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
            z = false;
            break;
        }
        Iterator<T> it = listF2.iterator();
        while (true) {
            if (it.hasNext()) {
                if (((PhotoItem) it.next()).z()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        viewholder.h(purchasePhotoListGroup, getIsSelectMode() && z, zContainsAll);
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public X9.b i(ViewGroup parent) {
        C1346t.f(parent, "parent");
        return new X9.b(parent);
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public f c(ViewGroup parent) {
        C1346t.f(parent, "parent");
        f fVar = new f(parent);
        TextView selectText = fVar.f().y;
        C1346t.e(selectText, "selectText");
        selectText.setOnClickListener(new c(fVar, this));
        return fVar;
    }

    public void I(List<PhotoItem> value) {
        C1346t.f(value, "value");
        this.photos = value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : value) {
            PhotoItem photoItem = (PhotoItem) obj;
            String str = C1940p.j(photoItem.getShootingDateTime()).getTime() + photoItem.getFacilityName();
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

    @Override // p049qa.a
    public long a(int position) {
        return this.photoGroups.get(position).getHeaderId();
    }

    @Override // p049qa.a
    public long e(int position) {
        return this.photoGroups.get(position).getSubHeaderId();
    }

    public int getItemCount() {
        return this.photoGroups.size();
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: k, reason: from getter */
    public RecyclerView.t getHeaderTouchListener() {
        return this.headerTouchListener;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: l */
    public int getHeaderHeight() {
        return this.headerHeight + this.subHeaderHeight;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: m, reason: from getter */
    public N getPhotoItemListener() {
        return this.photoItemListener;
    }

    @Override // S9.O0
    public List<PhotoItem> o(int position) {
        return this.photoGroups.get(position).f();
    }

    @Override // S9.O0
    public int p(PhotoItem photo) {
        Object next;
        C1346t.f(photo, "photo");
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

    @Override // S9.O0
    /* JADX INFO: renamed from: r, reason: from getter */
    public boolean getShowPurchaseLabel() {
        return this.showPurchaseLabel;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: t, reason: from getter */
    public boolean getUseWatermarkImage() {
        return this.useWatermarkImage;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: u, reason: from getter */
    public boolean getIsSelectMode() {
        return this.isSelectMode;
    }

    @Override // S9.O0
    public void v(RecyclerView attachedRecyclerView) {
        C1346t.f(attachedRecyclerView, "attachedRecyclerView");
        getDecoration().w(attachedRecyclerView);
    }

    @Override // S9.O0
    public void w(PhotoItem photo, RecyclerView attachedRecyclerView) {
        Object obj;
        Object next;
        C1346t.f(photo, "photo");
        C1346t.f(attachedRecyclerView, "attachedRecyclerView");
        Iterator<T> it = this.photoGroups.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((PurchasePhotoListGroup) next).getHeaderId() != C1940p.j(photo.getShootingDateTime()).getTime());
        PurchasePhotoListGroup purchasePhotoListGroup = (PurchasePhotoListGroup) next;
        for (Object obj2 : this.photoGroups) {
            if (((PurchasePhotoListGroup) obj2).f().contains(photo)) {
                obj = obj2;
                break;
            }
        }
        x(photo, attachedRecyclerView, -(C1346t.a((PurchasePhotoListGroup) obj, purchasePhotoListGroup) ? 0 : this.headerHeight));
    }

    @Override // S9.O0
    public void y(boolean z) {
        if (this.isSelectMode == z) {
            return;
        }
        this.isSelectMode = z;
        notifyItemRangeChanged(0, this.photoGroups.size(), "payload_show_check_box");
    }
}
