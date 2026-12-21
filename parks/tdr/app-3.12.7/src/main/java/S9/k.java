package S9;

import R9.N;
import R9.PhotoItem;
import R9.R0;
import R9.V0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$menu;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListAnchorTextView;
import jp.tokyodisneyresort.portalapp.ui.photo.list.detail.PhotoDetailViewPager;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p159m0.J;
import p256t7.AbstractC5050r2;
import p337za.G;

/* JADX INFO: compiled from: PhotoDetailScreenView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 l2\u00020\u0001:\u0001mB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\fJ\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\fJ\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\fR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bR.\u0010*\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R4\u00104\u001a\u0014\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\n0+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R.\u0010<\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\n058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R(\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010\u0017\u001a\u0004\b>\u0010\u0019\"\u0004\b?\u0010\u001bR*\u0010H\u001a\u00020A2\u0006\u0010#\u001a\u00020A8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010N\u001a\u00020,2\u0006\u0010#\u001a\u00020,8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0014\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR6\u0010V\u001a\b\u0012\u0004\u0012\u00020-0O2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020-0O8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR.\u0010]\u001a\u0004\u0018\u00010-2\b\u0010#\u001a\u0004\u0018\u00010-8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R6\u0010a\u001a\b\u0012\u0004\u0012\u00020-0O2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020-0O8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010Q\u001a\u0004\b_\u0010S\"\u0004\b`\u0010UR\"\u0010e\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010\u0014\u001a\u0004\bc\u0010K\"\u0004\bd\u0010MR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0011\u0010k\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\bj\u0010K¨\u0006n"}, d2 = {"LS9/k;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "b0", "()V", "a0", "", "alpha", "Q", "(F)V", "R", "Y", "Z", "Lkotlin/Function0;", "y", "LKa/a;", "getOnClose", "()LKa/a;", "setOnClose", "(LKa/a;)V", "onClose", "LR9/V0;", "z", "getProvidePhotoView", "setProvidePhotoView", "providePhotoView", "Landroidx/appcompat/widget/Toolbar$h;", "value", "A", "Landroidx/appcompat/widget/Toolbar$h;", "getOnMenuItemClickListener", "()Landroidx/appcompat/widget/Toolbar$h;", "setOnMenuItemClickListener", "(Landroidx/appcompat/widget/Toolbar$h;)V", "onMenuItemClickListener", "Lkotlin/Function2;", "", "LR9/M;", "B", "LKa/p;", "getOnChangePhotoCheckState", "()LKa/p;", "setOnChangePhotoCheckState", "(LKa/p;)V", "onChangePhotoCheckState", "Lkotlin/Function1;", "C", "LKa/l;", "getOnChangePhotoFocused", "()LKa/l;", "setOnChangePhotoFocused", "(LKa/l;)V", "onChangePhotoFocused", "D", "getOnClickAnchorText", "setOnClickAnchorText", "onClickAnchorText", "LR9/R0;", "E", "LR9/R0;", "getPhotoListType", "()LR9/R0;", "setPhotoListType", "(LR9/R0;)V", "photoListType", "F", "getPhotoSelectMode", "()Z", "setPhotoSelectMode", "(Z)V", "photoSelectMode", "", "G", "Ljava/util/List;", "getPhotos", "()Ljava/util/List;", "setPhotos", "(Ljava/util/List;)V", "photos", "H", "LR9/M;", "getFocusedPhoto", "()LR9/M;", "setFocusedPhoto", "(LR9/M;)V", "focusedPhoto", "I", "getSelectedPhotos", "setSelectedPhotos", "selectedPhotos", "J", "getShowImmediate", "setShowImmediate", "showImmediate", "Lt7/r2;", "V", "Lt7/r2;", "binding", "S", "isOpenAnimationStarted", "W", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private Toolbar.h onMenuItemClickListener;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private Ka.p<? super Boolean, ? super PhotoItem, G> onChangePhotoCheckState;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super PhotoItem, G> onChangePhotoFocused;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickAnchorText;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private R0 photoListType;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private boolean photoSelectMode;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private PhotoItem focusedPhoto;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private List<PhotoItem> selectedPhotos;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean showImmediate;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5050r2 binding;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClose;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private Ka.a<V0> providePhotoView;

    /* JADX INFO: compiled from: PhotoDetailScreenView.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"S9/k$a", "LR9/N;", "LR9/M;", "photoItem", "Lza/G;", "c", "(LR9/M;)V", "", "isChecked", "b", "(ZLR9/M;)V", "Landroid/view/View;", "view", "a", "(Landroid/view/View;LR9/M;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements N {
        a() {
        }

        @Override // R9.N
        public void a(View view, PhotoItem photoItem) {
            C4448t.f(view, "view");
            C4448t.f(photoItem, "photoItem");
        }

        @Override // R9.N
        public void b(boolean isChecked, PhotoItem photoItem) {
            C4448t.f(photoItem, "photoItem");
            k.this.getOnChangePhotoCheckState().invoke(Boolean.valueOf(isChecked), photoItem);
        }

        @Override // R9.N
        public void c(PhotoItem photoItem) {
            C4448t.f(photoItem, "photoItem");
            if (C4448t.a(photoItem, k.this.getFocusedPhoto())) {
                k.this.b0();
            }
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f11193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f11194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PhotoItem f11195c;

        public d(View view, k kVar, PhotoItem photoItem) {
            this.f11193a = view;
            this.f11194b = kVar;
            this.f11195c = photoItem;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f11194b.binding.f53978z.R(this.f11195c);
        }
    }

    /* JADX INFO: compiled from: PhotoDetailScreenView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class e implements Ka.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f11196a = new e();

        e() {
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            k.this.getOnClickAnchorText().invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            k.this.a0();
        }
    }

    public /* synthetic */ k(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static G L(k kVar) {
        kVar.a0();
        return G.f62060a;
    }

    public static G M(k kVar, float f10) {
        float f11 = 1.0f - ((1.0f - f10) * 3);
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        kVar.Q(f11);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(boolean z10, PhotoItem photoItem) {
        C4448t.f(photoItem, "<unused var>");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(PhotoItem it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0() {
        new n(this, this.binding.f53978z.getPagerAdapter().getPrimaryView(), this.providePhotoView.invoke()).g(this.onClose);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0() {
        this.binding.f53978z.setAlpha(1.0f);
        if (this.showImmediate) {
            Q(1.0f);
        } else {
            new n(this, this.binding.f53978z.getPagerAdapter().getPrimaryView(), this.providePhotoView.invoke()).i();
            setFocusedPhoto(null);
        }
    }

    public final void Q(float alpha) {
        this.binding.f53976x.setAlpha(alpha);
        this.binding.f53977y.setAlpha(alpha);
        u primaryView = this.binding.f53978z.getPagerAdapter().getPrimaryView();
        if (primaryView != null) {
            primaryView.setAlphaWithoutPhoto(alpha);
        }
        this.binding.f53975w.setAlpha(alpha);
    }

    public final void R() {
        a0();
    }

    public final boolean S() {
        return this.focusedPhoto == null;
    }

    public final void Y() {
        u primaryView = this.binding.f53978z.getPagerAdapter().getPrimaryView();
        if (primaryView != null) {
            primaryView.V();
        }
    }

    public final void Z() {
        u primaryView = this.binding.f53978z.getPagerAdapter().getPrimaryView();
        if (primaryView != null) {
            primaryView.Y();
        }
    }

    public final PhotoItem getFocusedPhoto() {
        return this.focusedPhoto;
    }

    public final Ka.p<Boolean, PhotoItem, G> getOnChangePhotoCheckState() {
        return this.onChangePhotoCheckState;
    }

    public final Ka.l<PhotoItem, G> getOnChangePhotoFocused() {
        return this.onChangePhotoFocused;
    }

    public final Ka.a<G> getOnClickAnchorText() {
        return this.onClickAnchorText;
    }

    public final Ka.a<G> getOnClose() {
        return this.onClose;
    }

    public final Toolbar.h getOnMenuItemClickListener() {
        return this.onMenuItemClickListener;
    }

    public final R0 getPhotoListType() {
        return this.photoListType;
    }

    public final boolean getPhotoSelectMode() {
        return this.photoSelectMode;
    }

    public final List<PhotoItem> getPhotos() {
        return this.photos;
    }

    public final Ka.a<V0> getProvidePhotoView() {
        return this.providePhotoView;
    }

    public final List<PhotoItem> getSelectedPhotos() {
        return this.selectedPhotos;
    }

    public final boolean getShowImmediate() {
        return this.showImmediate;
    }

    public final void setFocusedPhoto(PhotoItem photoItem) {
        this.focusedPhoto = photoItem;
        if (photoItem != null) {
            View viewO = this.binding.o();
            C4448t.e(viewO, "getRoot(...)");
            J.a(viewO, new d(viewO, this, photoItem));
        }
    }

    public final void setOnChangePhotoCheckState(Ka.p<? super Boolean, ? super PhotoItem, G> pVar) {
        C4448t.f(pVar, "<set-?>");
        this.onChangePhotoCheckState = pVar;
    }

    public final void setOnChangePhotoFocused(Ka.l<? super PhotoItem, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onChangePhotoFocused = lVar;
    }

    public final void setOnClickAnchorText(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onClickAnchorText = aVar;
    }

    public final void setOnClose(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onClose = aVar;
    }

    public final void setOnMenuItemClickListener(Toolbar.h hVar) {
        this.onMenuItemClickListener = hVar;
        this.binding.f53977y.setOnMenuItemClickListener(hVar);
    }

    public final void setPhotoListType(R0 value) {
        C4448t.f(value, "value");
        this.photoListType = value;
        S9.d pagerAdapter = this.binding.f53978z.getPagerAdapter();
        R0 r10 = this.photoListType;
        R0 r11 = R0.PURCHASE;
        pagerAdapter.I(r10 == r11);
        this.binding.f53978z.getPagerAdapter().J(this.photoListType == r11);
        this.binding.f53975w.setPhotoListType(value);
    }

    public final void setPhotoSelectMode(boolean z10) {
        this.photoSelectMode = z10;
        this.binding.f53977y.setTitle(getContext().getString(z10 ? R$string.title_photo_list_select : R$string.title_photo_list_my));
        int i10 = z10 ? R$menu.toolbar_photo_list_cancel : R$menu.toolbar_menu_info;
        this.binding.f53977y.getMenu().clear();
        this.binding.f53977y.x(i10);
        this.binding.f53978z.getPagerAdapter().H(z10);
        PhotoListAnchorTextView photoListAnchorTextView = this.binding.f53975w;
        C4448t.c(photoListAnchorTextView);
        photoListAnchorTextView.setVisibility(z10 ? 0 : 8);
        photoListAnchorTextView.setPhotoSelectMode(z10);
    }

    public final void setPhotos(List<PhotoItem> value) {
        C4448t.f(value, "value");
        this.photos = value;
        this.binding.f53978z.getPagerAdapter().F(value);
        this.binding.f53975w.setPhotos(value);
    }

    public final void setProvidePhotoView(Ka.a<V0> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.providePhotoView = aVar;
    }

    public final void setSelectedPhotos(List<PhotoItem> value) {
        C4448t.f(value, "value");
        this.selectedPhotos = value;
        this.binding.f53978z.getPagerAdapter().G(value);
        this.binding.f53975w.setSelectedPhotos(value);
    }

    public final void setShowImmediate(boolean z10) {
        this.showImmediate = z10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onClose = new Ka.a() { // from class: S9.e
            @Override // Ka.a
            public final Object invoke() {
                return k.X();
            }
        };
        this.providePhotoView = e.f11196a;
        this.onChangePhotoCheckState = new Ka.p() { // from class: S9.f
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return k.T(((Boolean) obj).booleanValue(), (PhotoItem) obj2);
            }
        };
        this.onChangePhotoFocused = new Ka.l() { // from class: S9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return k.V((PhotoItem) obj);
            }
        };
        this.onClickAnchorText = new Ka.a() { // from class: S9.h
            @Override // Ka.a
            public final Object invoke() {
                return k.W();
            }
        };
        this.photoListType = R0.PURCHASE;
        this.photos = C4423q.k();
        this.selectedPhotos = C4423q.k();
        AbstractC5050r2 abstractC5050r2 = (AbstractC5050r2) androidx.databinding.f.e(LayoutInflater.from(context), R$layout.custom_photo_detail, this, true);
        this.binding = abstractC5050r2;
        OlcToolbar toolbar = abstractC5050r2.f53977y;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new g());
        PhotoDetailViewPager photoDetailViewPager = abstractC5050r2.f53978z;
        photoDetailViewPager.setPageMargin(p311xa.R0.c(R$dimen.photo_detail_pager_margin, context));
        S9.d dVar = new S9.d(context);
        dVar.D(new Ka.a() { // from class: S9.i
            @Override // Ka.a
            public final Object invoke() {
                return k.L(this.f11175a);
            }
        });
        dVar.C(new Ka.l() { // from class: S9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return k.M(this.f11176a, ((Float) obj).floatValue());
            }
        });
        dVar.E(new a());
        photoDetailViewPager.setPagerAdapter(dVar);
        C4448t.c(photoDetailViewPager);
        photoDetailViewPager.c(new c());
        PhotoListAnchorTextView anchorText = abstractC5050r2.f53975w;
        C4448t.e(anchorText, "anchorText");
        anchorText.setOnClickListener(new f());
        abstractC5050r2.f53978z.setAlpha(0.0f);
        Q(0.0f);
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"S9/k$c", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements ViewPager.j {
        public c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void f(int position) {
            k.this.getOnChangePhotoFocused().invoke(k.this.binding.f53978z.getPagerAdapter().x().get(position));
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void e(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
