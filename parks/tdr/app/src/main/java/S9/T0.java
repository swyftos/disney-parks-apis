package S9;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.GlideException;
import com.google.android.flexbox.FlexboxLayout;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PhotoSmallViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 02\u00020\u00012\u00020\u0002:\u0001$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0012\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010\u001d\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010\u000b2\u0006\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010)\u001a\n '*\u0004\u0018\u00010&0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010*R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"LS9/T0;", "Landroidx/recyclerview/widget/RecyclerView$F;", "LS9/W0;", "Landroid/view/View;", "view", "LS9/N;", "photoItemListener", "<init>", "(Landroid/view/View;LS9/N;)V", "", "index", "LS9/M;", "j", "(I)LS9/M;", "", "photos", "parentWidth", "Lza/G;", "h", "(Ljava/util/List;I)V", "Landroid/view/ViewGroup;", "parent", "i", "(Landroid/view/ViewGroup;)Landroid/view/View;", "", "isShowCheckBox", "selectedPhotos", "showPurchaseLabel", "useWatermarkImage", "b", "(Ljava/util/List;ZLjava/util/List;ZZ)V", "d", "(Ljava/util/List;)V", "c", "(Z)V", "headersHeight", "a", "LS9/N;", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "context", "I", "Lcom/google/android/flexbox/FlexboxLayout;", "Lcom/google/android/flexbox/FlexboxLayout;", "flexboxLayout", "e", "Ljava/util/List;", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class T0 extends RecyclerView.F implements W0 {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final N photoItemListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int parentWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FlexboxLayout flexboxLayout;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX INFO: renamed from: S9.T0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoSmallViewHolder.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"LS9/T0$a;", "", "<init>", "()V", "", "parentWidth", "index", "Lcom/google/android/flexbox/FlexboxLayout$a;", "b", "(II)Lcom/google/android/flexbox/FlexboxLayout$a;", "", "FLEX_BASIS_PERCENT", "F", "SPACE_BASIS_PERCENT", "COLUMN", "I", "END_ITEM_REMAINDERS", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final FlexboxLayout.a b(int parentWidth, int index) {
            FlexboxLayout.a aVar = new FlexboxLayout.a(-1, -2);
            aVar.a(0.33f);
            if (index % 3 == 2) {
                return aVar;
            }
            aVar.setMarginEnd((int) (parentWidth * 0.005f));
            return aVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PhotoSmallViewHolder.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"S9/T0$b", "LN3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LO3/i;", "target", "", "isFirstResource", "k", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LO3/i;Z)Z", "resource", "Lx3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LO3/i;Lx3/a;Z)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements N3.h<Drawable> {
        final /* synthetic */ int b;
        final /* synthetic */ PhotoItem c;
        final /* synthetic */ V0 d;

        b(int i, PhotoItem photoItem, V0 v0) {
            this.b = i;
            this.c = photoItem;
            this.d = v0;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean f(Drawable resource, Object model, O3.i<Drawable> target, x3.a dataSource, boolean isFirstResource) {
            C1346t.f(resource, "resource");
            C1346t.f(model, "model");
            C1346t.f(target, "target");
            C1346t.f(dataSource, "dataSource");
            PhotoItem photoItemJ = T0.this.j(this.b);
            if (!C1346t.a(photoItemJ != null ? photoItemJ.p() : null, this.c.p())) {
                return false;
            }
            photoItemJ.C(true);
            this.d.getCheckBox().setShowUnavailableCheck(C1346t.a(photoItemJ.getCancelRidePhotoLink(), Boolean.TRUE));
            this.d.getCheckBox().setAvailable(photoItemJ.z());
            T0.this.photoItemListener.c(this.c);
            return false;
        }

        public boolean k(GlideException e, Object model, O3.i<Drawable> target, boolean isFirstResource) {
            C1346t.f(target, "target");
            PhotoItem photoItemJ = T0.this.j(this.b);
            if (!C1346t.a(photoItemJ != null ? photoItemJ.p() : null, this.c.p())) {
                return false;
            }
            T0.this.photoItemListener.c(photoItemJ);
            return false;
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

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ V0 b;
        final /* synthetic */ T0 c;

        public d(ViewGroup viewGroup, V0 v0, T0 t0) {
            this.a = viewGroup;
            this.b = v0;
            this.c = t0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int iIndexOfChild = this.a.indexOfChild(this.b);
            N n = this.c.photoItemListener;
            ImageView thumbnail = this.b.getThumbnail();
            List list = this.c.photos;
            if (list == null) {
                C1346t.w("photos");
                list = null;
            }
            n.a(thumbnail, (PhotoItem) list.get(iIndexOfChild));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ V0 a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ T0 c;

        public e(V0 v0, ViewGroup viewGroup, T0 t0) {
            this.a = v0;
            this.b = viewGroup;
            this.c = t0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean zE = this.a.getCheckBox().e();
            int iIndexOfChild = this.b.indexOfChild(this.a);
            N n = this.c.photoItemListener;
            List list = this.c.photos;
            if (list == null) {
                C1346t.w("photos");
                list = null;
            }
            n.b(zE, (PhotoItem) list.get(iIndexOfChild));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T0(View view, N photoItemListener) {
        super(view);
        C1346t.f(view, "view");
        C1346t.f(photoItemListener, "photoItemListener");
        this.photoItemListener = photoItemListener;
        Context context = view.getContext();
        this.context = context;
        C1346t.e(context, "context");
        int iIntValue = jp.tokyodisneyresort.portalapp.utils.J0.a(context).a().intValue();
        this.parentWidth = iIntValue;
        FlexboxLayout flexboxLayout = (FlexboxLayout) view;
        flexboxLayout.setLayoutParams(new RecyclerView.q(iIntValue, -2));
        this.flexboxLayout = flexboxLayout;
    }

    private final void h(List<PhotoItem> photos, int parentWidth) {
        int childCount = this.flexboxLayout.getChildCount();
        int size = photos.size() - this.flexboxLayout.getChildCount();
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                FlexboxLayout flexboxLayout = this.flexboxLayout;
                flexboxLayout.addView(i(flexboxLayout), INSTANCE.b(parentWidth, childCount + i));
            }
            return;
        }
        if (size < 0) {
            Iterator<Integer> it = Pa.f.i(this.flexboxLayout.getChildCount() - 1, this.flexboxLayout.getChildCount() + size).iterator();
            while (it.hasNext()) {
                View childAt = this.flexboxLayout.getChildAt(((p032kotlin.collections.K) it).a());
                C1346t.e(childAt, "getChildAt(...)");
                childAt.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [S9.V0, android.view.View] */
    private final View i(ViewGroup parent) {
        Context context = this.context;
        C1346t.e(context, "context");
        ?? v0 = new V0(context, null, 0, 6, null);
        v0.setOnClickListener(new d(parent, v0, this));
        v0.getCheckBox().setOnClickListener(new e(v0, parent, this));
        return v0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhotoItem j(int index) {
        List<PhotoItem> list = this.photos;
        if (list == null) {
            C1346t.w("photos");
            list = null;
        }
        return (PhotoItem) C1321q.o0(list, index);
    }

    @Override // S9.W0
    public PhotoItem a(int headersHeight) {
        Object next;
        int bottom = this.flexboxLayout.getBottom();
        List<PhotoItem> list = null;
        if (bottom <= headersHeight) {
            return null;
        }
        int height = this.flexboxLayout.getHeight() - (bottom - headersHeight);
        Iterator it = n0.W.a(this.flexboxLayout).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            View view = (View) next;
            if (view.getVisibility() == 0 && view.getTop() >= height) {
                break;
            }
        }
        View view2 = (View) next;
        if (view2 == null) {
            return null;
        }
        List<PhotoItem> list2 = this.photos;
        if (list2 == null) {
            C1346t.w("photos");
        } else {
            list = list2;
        }
        return (PhotoItem) C1321q.o0(list, this.flexboxLayout.indexOfChild(view2));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b9  */
    /* JADX WARN: Type inference failed for: r7v2, types: [S9.V0, android.view.View] */
    @Override // S9.W0
    public void b(List<PhotoItem> photos, boolean isShowCheckBox, List<PhotoItem> selectedPhotos, boolean showPurchaseLabel, boolean useWatermarkImage) {
        boolean z;
        C1346t.f(photos, "photos");
        C1346t.f(selectedPhotos, "selectedPhotos");
        this.photos = photos;
        h(photos, this.parentWidth);
        int i = 0;
        for (Object obj : photos) {
            int i2 = i + 1;
            if (i < 0) {
                C1321q.u();
            }
            PhotoItem photoItem = (PhotoItem) obj;
            Object childAt = this.flexboxLayout.getChildAt(i);
            C1346t.d(childAt, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoThumbnailView");
            ?? r7 = (V0) childAt;
            r7.setVisibility(0);
            r7.setId(photoItem.p());
            if (photoItem.y()) {
                r7.getThumbnail().setImageResource(R.drawable.img_photo_op_small_in_preparation);
                this.photoItemListener.c(photoItem);
            } else {
                U7.J.i(r7.getThumbnail(), C1346t.a(photoItem.getCancelRidePhotoLink(), Boolean.TRUE) ? photoItem.getFacilityImageUrl() : useWatermarkImage ? photoItem.getPhotoImageUrl() : photoItem.getPhotoImageWithoutWaterMarkUrl(), R.drawable.img_photo_op_small_in_preparation, new b(i, photoItem, r7), new N3.i().k0(R.drawable.img_photo_op_small_in_preparation), false, 16, null);
            }
            TextView purchasedText = r7.getPurchasedText();
            if (showPurchaseLabel) {
                Boolean boughtDownLoad = photoItem.getBoughtDownLoad();
                Boolean bool = Boolean.TRUE;
                if (C1346t.a(boughtDownLoad, bool) || C1346t.a(photoItem.getBoughtCd(), bool)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            int i3 = 8;
            purchasedText.setVisibility(z ? 0 : 8);
            r7.getDiscardedPhotoText().setVisibility(8);
            Boolean cancelRidePhotoLink = photoItem.getCancelRidePhotoLink();
            Boolean bool2 = Boolean.TRUE;
            if (C1346t.a(cancelRidePhotoLink, bool2)) {
                ImageView thumbnail = r7.getThumbnail();
                int i4 = R.color.black_alpha50;
                Context context = r7.getContext();
                C1346t.e(context, "getContext(...)");
                thumbnail.setColorFilter(U7.P0.a(i4, context));
            } else {
                r7.getThumbnail().setColorFilter((ColorFilter) null);
            }
            OlcCheckBox checkBox = r7.getCheckBox();
            if (isShowCheckBox) {
                i3 = 0;
            }
            checkBox.setVisibility(i3);
            checkBox.setChecked(selectedPhotos.contains(photoItem));
            checkBox.setShowUnavailableCheck(C1346t.a(photoItem.getCancelRidePhotoLink(), bool2));
            checkBox.setAvailable(photoItem.z());
            checkBox.setError(photoItem.q());
            i = i2;
        }
    }

    @Override // S9.W0
    public void c(boolean isShowCheckBox) {
        Ta.j jVarY = Ta.m.y(n0.W.a(this.flexboxLayout), c.a);
        C1346t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Iterator it = jVarY.iterator();
        while (it.hasNext()) {
            ((V0) it.next()).getCheckBox().setVisibility(isShowCheckBox ? 0 : 8);
        }
    }

    @Override // S9.W0
    public void d(List<PhotoItem> selectedPhotos) {
        C1346t.f(selectedPhotos, "selectedPhotos");
        List<PhotoItem> list = this.photos;
        if (list == null) {
            C1346t.w("photos");
            list = null;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                C1321q.u();
            }
            PhotoItem photoItem = (PhotoItem) obj;
            Object childAt = this.flexboxLayout.getChildAt(i);
            C1346t.d(childAt, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoThumbnailView");
            V0 v0 = (V0) childAt;
            v0.getCheckBox().setChecked(selectedPhotos.contains(photoItem));
            v0.getCheckBox().setError(photoItem.q());
            i = i2;
        }
    }
}
