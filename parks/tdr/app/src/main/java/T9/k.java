package T9;

import S9.N;
import S9.PhotoItem;
import S9.R0;
import S9.V0;
import U7.P0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.detail.PhotoDetailViewPager;
import n0.J;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.t2;

/* JADX INFO: compiled from: PhotoDetailScreenView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001lB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\fJ\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\fJ\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\fR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bR.\u0010*\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R4\u00104\u001a\u0014\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\n0+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R.\u0010<\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\n058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R(\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010\u0017\u001a\u0004\b>\u0010\u0019\"\u0004\b?\u0010\u001bR*\u0010H\u001a\u00020A2\u0006\u0010#\u001a\u00020A8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010N\u001a\u00020,2\u0006\u0010#\u001a\u00020,8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010\u000b\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR6\u0010V\u001a\b\u0012\u0004\u0012\u00020-0O2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020-0O8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR.\u0010]\u001a\u0004\u0018\u00010-2\b\u0010#\u001a\u0004\u0018\u00010-8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R6\u0010a\u001a\b\u0012\u0004\u0012\u00020-0O2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020-0O8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010Q\u001a\u0004\b_\u0010S\"\u0004\b`\u0010UR\"\u0010e\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010\u000b\u001a\u0004\bc\u0010K\"\u0004\bd\u0010MR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0011\u0010k\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\bj\u0010K¨\u0006m"}, d2 = {"LT9/k;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "Z", "()V", "Y", "", "alpha", "P", "(F)V", "Q", "W", "X", "Lkotlin/Function0;", "y", "LKa/a;", "getOnClose", "()LKa/a;", "setOnClose", "(LKa/a;)V", "onClose", "LS9/V0;", "z", "getProvidePhotoView", "setProvidePhotoView", "providePhotoView", "Landroidx/appcompat/widget/Toolbar$h;", "value", "A", "Landroidx/appcompat/widget/Toolbar$h;", "getOnMenuItemClickListener", "()Landroidx/appcompat/widget/Toolbar$h;", "setOnMenuItemClickListener", "(Landroidx/appcompat/widget/Toolbar$h;)V", "onMenuItemClickListener", "Lkotlin/Function2;", "", "LS9/M;", "B", "LKa/p;", "getOnChangePhotoCheckState", "()LKa/p;", "setOnChangePhotoCheckState", "(LKa/p;)V", "onChangePhotoCheckState", "Lkotlin/Function1;", "C", "LKa/l;", "getOnChangePhotoFocused", "()LKa/l;", "setOnChangePhotoFocused", "(LKa/l;)V", "onChangePhotoFocused", "D", "getOnClickAnchorText", "setOnClickAnchorText", "onClickAnchorText", "LS9/R0;", "E", "LS9/R0;", "getPhotoListType", "()LS9/R0;", "setPhotoListType", "(LS9/R0;)V", "photoListType", "F", "getPhotoSelectMode", "()Z", "setPhotoSelectMode", "(Z)V", "photoSelectMode", "", "G", "Ljava/util/List;", "getPhotos", "()Ljava/util/List;", "setPhotos", "(Ljava/util/List;)V", "photos", "H", "LS9/M;", "getFocusedPhoto", "()LS9/M;", "setFocusedPhoto", "(LS9/M;)V", "focusedPhoto", "I", "getSelectedPhotos", "setSelectedPhotos", "selectedPhotos", "J", "getShowImmediate", "setShowImmediate", "showImmediate", "Lx7/t2;", "V", "Lx7/t2;", "binding", "R", "isOpenAnimationStarted", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class k extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Toolbar.h onMenuItemClickListener;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Ka.p<? super Boolean, ? super PhotoItem, G> onChangePhotoCheckState;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private Ka.l<? super PhotoItem, G> onChangePhotoFocused;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private Ka.a<G> onClickAnchorText;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private R0 photoListType;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private boolean photoSelectMode;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private PhotoItem focusedPhoto;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private List<PhotoItem> selectedPhotos;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private boolean showImmediate;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final t2 binding;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private Ka.a<G> onClose;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Ka.a<V0> providePhotoView;

    /* JADX INFO: compiled from: PhotoDetailScreenView.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"T9/k$a", "LS9/N;", "LS9/M;", "photoItem", "Lza/G;", "c", "(LS9/M;)V", "", "isChecked", "b", "(ZLS9/M;)V", "Landroid/view/View;", "view", "a", "(Landroid/view/View;LS9/M;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements N {
        a() {
        }

        @Override // S9.N
        public void a(View view, PhotoItem photoItem) {
            C1346t.f(view, "view");
            C1346t.f(photoItem, "photoItem");
        }

        @Override // S9.N
        public void b(boolean isChecked, PhotoItem photoItem) {
            C1346t.f(photoItem, "photoItem");
            k.this.getOnChangePhotoCheckState().invoke(Boolean.valueOf(isChecked), photoItem);
        }

        @Override // S9.N
        public void c(PhotoItem photoItem) {
            C1346t.f(photoItem, "photoItem");
            if (C1346t.a(photoItem, k.this.getFocusedPhoto())) {
                k.this.Z();
            }
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class d implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ k b;
        final /* synthetic */ PhotoItem c;

        public d(View view, k kVar, PhotoItem photoItem) {
            this.a = view;
            this.b = kVar;
            this.c = photoItem;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.binding.z.R(this.c);
        }
    }

    /* JADX INFO: compiled from: PhotoDetailScreenView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class e implements Ka.a {
        public static final e a = new e();

        e() {
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            k.this.getOnClickAnchorText().invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            k.this.Y();
        }
    }

    public /* synthetic */ k(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static G K(k kVar) {
        kVar.Y();
        return G.a;
    }

    public static G L(k kVar, float f2) {
        float f3 = 1.0f - ((1.0f - f2) * 3);
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        kVar.P(f3);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(boolean z, PhotoItem photoItem) {
        C1346t.f(photoItem, "<unused var>");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(PhotoItem it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y() {
        new n(this, this.binding.z.getPagerAdapter().getPrimaryView(), this.providePhotoView.invoke()).g(this.onClose);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z() {
        this.binding.z.setAlpha(1.0f);
        if (this.showImmediate) {
            P(1.0f);
        } else {
            new n(this, this.binding.z.getPagerAdapter().getPrimaryView(), this.providePhotoView.invoke()).i();
            setFocusedPhoto(null);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void P(float alpha) {
        this.binding.x.setAlpha(alpha);
        this.binding.y.setAlpha(alpha);
        u primaryView = this.binding.z.getPagerAdapter().getPrimaryView();
        if (primaryView != null) {
            primaryView.setAlphaWithoutPhoto(alpha);
        }
        this.binding.w.setAlpha(alpha);
    }

    public final void Q() {
        Y();
    }

    public final boolean R() {
        return this.focusedPhoto == null;
    }

    public final void W() {
        u primaryView = this.binding.z.getPagerAdapter().getPrimaryView();
        if (primaryView != null) {
            primaryView.T();
        }
    }

    public final void X() {
        u primaryView = this.binding.z.getPagerAdapter().getPrimaryView();
        if (primaryView != null) {
            primaryView.W();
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
            C1346t.e(viewO, "getRoot(...)");
            J.a(viewO, new d(viewO, this, photoItem));
        }
    }

    public final void setOnChangePhotoCheckState(Ka.p<? super Boolean, ? super PhotoItem, G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.onChangePhotoCheckState = pVar;
    }

    public final void setOnChangePhotoFocused(Ka.l<? super PhotoItem, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onChangePhotoFocused = lVar;
    }

    public final void setOnClickAnchorText(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickAnchorText = aVar;
    }

    public final void setOnClose(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClose = aVar;
    }

    public final void setOnMenuItemClickListener(Toolbar.h hVar) {
        this.onMenuItemClickListener = hVar;
        this.binding.y.setOnMenuItemClickListener(hVar);
    }

    public final void setPhotoListType(R0 value) {
        C1346t.f(value, "value");
        this.photoListType = value;
        T9.d pagerAdapter = this.binding.z.getPagerAdapter();
        R0 r0 = this.photoListType;
        R0 r1 = R0.PURCHASE;
        pagerAdapter.I(r0 == r1);
        this.binding.z.getPagerAdapter().J(this.photoListType == r1);
        this.binding.w.setPhotoListType(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View, java.lang.Object, jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListAnchorTextView] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setPhotoSelectMode(boolean z) {
        this.photoSelectMode = z;
        this.binding.y.setTitle(getContext().getString(z ? R.string.title_photo_list_select : R.string.title_photo_list_my));
        int i = z ? R.menu.toolbar_photo_list_cancel : R.menu.toolbar_menu_info;
        this.binding.y.getMenu().clear();
        this.binding.y.x(i);
        this.binding.z.getPagerAdapter().H(z);
        ?? r3 = this.binding.w;
        C1346t.c(r3);
        r3.setVisibility(z ? 0 : 8);
        r3.setPhotoSelectMode(z);
    }

    public final void setPhotos(List<PhotoItem> value) {
        C1346t.f(value, "value");
        this.photos = value;
        this.binding.z.getPagerAdapter().F(value);
        this.binding.w.setPhotos(value);
    }

    public final void setProvidePhotoView(Ka.a<V0> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.providePhotoView = aVar;
    }

    public final void setSelectedPhotos(List<PhotoItem> value) {
        C1346t.f(value, "value");
        this.selectedPhotos = value;
        this.binding.z.getPagerAdapter().G(value);
        this.binding.w.setSelectedPhotos(value);
    }

    public final void setShowImmediate(boolean z) {
        this.showImmediate = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onClose = new Ka.a() { // from class: T9.e
            @Override // Ka.a
            public final Object invoke() {
                return k.V();
            }
        };
        this.providePhotoView = e.a;
        this.onChangePhotoCheckState = new Ka.p() { // from class: T9.f
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return k.S(((Boolean) obj).booleanValue(), (PhotoItem) obj2);
            }
        };
        this.onChangePhotoFocused = new Ka.l() { // from class: T9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return k.T((PhotoItem) obj);
            }
        };
        this.onClickAnchorText = new Ka.a() { // from class: T9.h
            @Override // Ka.a
            public final Object invoke() {
                return k.U();
            }
        };
        this.photoListType = R0.PURCHASE;
        this.photos = C1321q.k();
        this.selectedPhotos = C1321q.k();
        t2 t2VarE = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_photo_detail, this, true);
        this.binding = t2VarE;
        OlcToolbar toolbar = t2VarE.y;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new g());
        PhotoDetailViewPager photoDetailViewPager = t2VarE.z;
        photoDetailViewPager.setPageMargin(P0.c(R.dimen.photo_detail_pager_margin, context));
        T9.d dVar = new T9.d(context);
        dVar.D(new Ka.a() { // from class: T9.i
            @Override // Ka.a
            public final Object invoke() {
                return k.K(this.a);
            }
        });
        dVar.C(new Ka.l() { // from class: T9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return k.L(this.a, ((Float) obj).floatValue());
            }
        });
        dVar.E(new a());
        photoDetailViewPager.setPagerAdapter(dVar);
        C1346t.c(photoDetailViewPager);
        photoDetailViewPager.c(new c());
        AppCompatTextView anchorText = t2VarE.w;
        C1346t.e(anchorText, "anchorText");
        anchorText.setOnClickListener(new f());
        t2VarE.z.setAlpha(0.0f);
        P(0.0f);
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"T9/k$c", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements ViewPager.j {
        public c() {
        }

        public void f(int position) {
            k.this.getOnChangePhotoFocused().invoke(k.this.binding.z.getPagerAdapter().x().get(position));
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
