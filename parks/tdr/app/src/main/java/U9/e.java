package U9;

import Ka.q;
import L8.k0;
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
import java.util.Date;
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
import p049qa.h;
import p079za.G;

/* JADX INFO: compiled from: DownloadPhotoListRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0011B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R*\u0010<\u001a\u0002042\u0006\u00105\u001a\u0002048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R6\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR \u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010N\u001a\u00020J8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bK\u0010MR\u001a\u0010Q\u001a\u0002048\u0016X\u0096D¢\u0006\f\n\u0004\bO\u00107\u001a\u0004\bP\u00109R\u001a\u0010S\u001a\u0002048\u0016X\u0096D¢\u0006\f\n\u0004\b.\u00107\u001a\u0004\bR\u00109R\u001c\u0010V\u001a\b\u0012\u0004\u0012\u00020T0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010>R\u0014\u0010W\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010AR\u0014\u0010X\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u000e¨\u0006Y"}, d2 = {"LU9/e;", "LS9/O0;", "Lqa/e;", "LU9/b;", "Landroid/content/Context;", "context", "LS9/N;", "photoItemListener", "LS9/L;", "photoGroupListener", "<init>", "(Landroid/content/Context;LS9/N;LS9/L;)V", "", "getItemCount", "()I", "position", "", "a", "(I)J", "Landroid/view/ViewGroup;", "parent", "H", "(Landroid/view/ViewGroup;)LU9/b;", "viewholder", "Lza/G;", "G", "(LU9/b;I)V", "", "LS9/M;", "o", "(I)Ljava/util/List;", "photo", "p", "(LS9/M;)I", "Landroidx/recyclerview/widget/RecyclerView;", "attachedRecyclerView", "w", "(LS9/M;Landroidx/recyclerview/widget/RecyclerView;)V", "v", "(Landroidx/recyclerview/widget/RecyclerView;)V", "e", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "f", "LS9/N;", "m", "()LS9/N;", "g", "LS9/L;", "E", "()LS9/L;", "", "value", "h", "Z", "u", "()Z", "y", "(Z)V", "isSelectMode", "i", "Ljava/util/List;", "getPhotos", "()Ljava/util/List;", "I", "(Ljava/util/List;)V", "photos", "Lqa/h;", "j", "Lqa/h;", "D", "()Lqa/h;", "decoration", "Landroidx/recyclerview/widget/RecyclerView$t;", "k", "Landroidx/recyclerview/widget/RecyclerView$t;", "()Landroidx/recyclerview/widget/RecyclerView$t;", "headerTouchListener", "l", "r", "showPurchaseLabel", "t", "useWatermarkImage", "LU9/c;", "n", "photoGroups", "headerHeight", "headersHeight", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class e extends O0 implements p049qa.e<U9.b> {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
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
    private final h<U9.b> decoration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final RecyclerView.t headerTouchListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean showPurchaseLabel;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final boolean useWatermarkImage;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private List<DownloadPhotoListGroup> photoGroups;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final int headerHeight;

    /* JADX INFO: renamed from: U9.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DownloadPhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LU9/e$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "LS9/M;", "currentPhotos", "LS9/N;", "photoItemListener", "LS9/L;", "photoGroupListener", "LS9/O0;", "adapter", "LU9/e;", "a", "(Landroid/content/Context;Ljava/util/List;LS9/N;LS9/L;LS9/O0;)LU9/e;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final e a(Context context, List<PhotoItem> currentPhotos, N photoItemListener, L photoGroupListener, O0 adapter) {
            C1346t.f(context, "context");
            C1346t.f(currentPhotos, "currentPhotos");
            C1346t.f(photoItemListener, "photoItemListener");
            C1346t.f(photoGroupListener, "photoGroupListener");
            C1346t.f(adapter, "adapter");
            e eVar = new e(context, photoItemListener, photoGroupListener);
            eVar.A(adapter.getThumbnailType());
            eVar.y(adapter.getIsSelectMode());
            eVar.I(currentPhotos);
            eVar.z(adapter.q());
            return eVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ U9.b a;
        final /* synthetic */ e b;

        public b(U9.b bVar, e eVar) {
            this.a = bVar;
            this.b = eVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Object tag = this.a.f().o().getTag();
            C1346t.d(tag, "null cannot be cast to non-null type kotlin.Int");
            List<PhotoItem> listD = ((DownloadPhotoListGroup) this.b.photoGroups.get(((Integer) tag).intValue())).d();
            this.b.getPhotoGroupListener().a(!this.b.q().containsAll(listD), listD);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, N photoItemListener, L photoGroupListener) {
        super(context);
        C1346t.f(context, "context");
        C1346t.f(photoItemListener, "photoItemListener");
        C1346t.f(photoGroupListener, "photoGroupListener");
        this.context = context;
        this.photoItemListener = photoItemListener;
        this.photoGroupListener = photoGroupListener;
        this.photos = C1321q.k();
        this.decoration = new h<>(this, false);
        k0 k0Var = new k0(context, getDecoration());
        k0Var.h(new q() { // from class: U9.d
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e.F((View) obj, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
            }
        });
        this.headerTouchListener = k0Var;
        this.photoGroups = C1321q.k();
        this.headerHeight = (int) context.getResources().getDimension(R.dimen.photo_list_header_height);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(View itemView, float f, float f2) {
        C1346t.f(itemView, "itemView");
        TextView textView = (TextView) itemView.findViewById(R.id.select_text);
        int left = textView.getLeft();
        int right = textView.getRight();
        int i = (int) f;
        if (left <= i && i <= right) {
            textView.performClick();
        }
        return G.a;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public h<U9.b> getDecoration() {
        return this.decoration;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public L getPhotoGroupListener() {
        return this.photoGroupListener;
    }

    @Override // p049qa.e
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void g(U9.b viewholder, int position) {
        C1346t.f(viewholder, "viewholder");
        boolean zContainsAll = q().containsAll(this.photoGroups.get(position).d());
        viewholder.f().o().setTag(Integer.valueOf(position));
        viewholder.h(this.photoGroups.get(position), getIsSelectMode(), zContainsAll);
    }

    @Override // p049qa.e
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public U9.b f(ViewGroup parent) {
        C1346t.f(parent, "parent");
        U9.b bVar = new U9.b(parent);
        TextView selectText = bVar.f().y;
        C1346t.e(selectText, "selectText");
        selectText.setOnClickListener(new b(bVar, this));
        return bVar;
    }

    public void I(List<PhotoItem> value) {
        Date dateJ;
        C1346t.f(value, "value");
        this.photos = value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : value) {
            Date downloadOrderDateTime = ((PhotoItem) obj).getDownloadOrderDateTime();
            Long lValueOf = Long.valueOf((downloadOrderDateTime == null || (dateJ = C1940p.j(downloadOrderDateTime)) == null) ? Long.MIN_VALUE : dateJ.getTime());
            Object arrayList = linkedHashMap.get(lValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList2.add(new DownloadPhotoListGroup((List) ((Map.Entry) it.next()).getValue()));
        }
        this.photoGroups = arrayList2;
        notifyDataSetChanged();
    }

    @Override // p049qa.e
    public long a(int position) {
        return this.photoGroups.get(position).getHeaderId();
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
    /* JADX INFO: renamed from: l, reason: from getter */
    public int getHeaderHeight() {
        return this.headerHeight;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: m, reason: from getter */
    public N getPhotoItemListener() {
        return this.photoItemListener;
    }

    @Override // S9.O0
    public List<PhotoItem> o(int position) {
        return this.photoGroups.get(position).d();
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
        } while (!((DownloadPhotoListGroup) next).d().contains(photo));
        DownloadPhotoListGroup downloadPhotoListGroup = (DownloadPhotoListGroup) next;
        if (downloadPhotoListGroup == null) {
            return 0;
        }
        return this.photoGroups.indexOf(downloadPhotoListGroup);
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
        getDecoration().o(attachedRecyclerView);
    }

    @Override // S9.O0
    public void w(PhotoItem photo, RecyclerView attachedRecyclerView) {
        C1346t.f(photo, "photo");
        C1346t.f(attachedRecyclerView, "attachedRecyclerView");
        x(photo, attachedRecyclerView, 0);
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
