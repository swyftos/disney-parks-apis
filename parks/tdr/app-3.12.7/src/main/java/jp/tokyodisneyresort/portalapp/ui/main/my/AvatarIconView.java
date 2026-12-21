package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.GlideException;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.realm.AvatarImageRealmObject;
import jp.tokyodisneyresort.portalapp.ui.user.RadarView;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p272ua.C5337w;
import p311xa.C5713d;

/* JADX INFO: compiled from: AvatarIconView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010 \u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/AvatarIconView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "url", "", "isLoggedIn", "Lza/G;", "a", "(Ljava/lang/String;Z)V", "avatarUrl", "avatarAnimationUrl", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "c", "(Ljava/lang/String;)V", "setImageUrlWithCookies", "Landroid/widget/ImageView;", "Lza/k;", "getAvatarIcon", "()Landroid/widget/ImageView;", "avatarIcon", "Ljp/tokyodisneyresort/portalapp/ui/user/RadarView;", "getRadarView", "()Ljp/tokyodisneyresort/portalapp/ui/user/RadarView;", "radarView", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AvatarIconView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p337za.k avatarIcon;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p337za.k radarView;

    /* JADX INFO: compiled from: AvatarIconView.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J=\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/my/AvatarIconView$a", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "resource", "", "model", "LN3/i;", "target", "Lw3/a;", "dataSource", "", "isFirstResource", "c", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LN3/i;Lw3/a;Z)Z", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "d", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LN3/i;Z)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements M3.h<Drawable> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(io.realm.M m10, byte[] bArr, io.realm.M m11) {
            AvatarImageRealmObject avatarImageRealmObject = (AvatarImageRealmObject) m10.x1(AvatarImageRealmObject.class).x();
            if (avatarImageRealmObject == null) {
                avatarImageRealmObject = (AvatarImageRealmObject) m10.g1(AvatarImageRealmObject.class);
            }
            avatarImageRealmObject.Gn(bArr);
        }

        @Override // M3.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean b(Drawable resource, Object model, N3.i<Drawable> target, p291w3.a dataSource, boolean isFirstResource) throws IOException {
            Bitmap bitmap;
            C4448t.f(resource, "resource");
            C4448t.f(model, "model");
            C4448t.f(target, "target");
            C4448t.f(dataSource, "dataSource");
            BitmapDrawable bitmapDrawable = resource instanceof BitmapDrawable ? (BitmapDrawable) resource : null;
            if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
                return false;
            }
            final byte[] bArrA = C5713d.a(bitmap, Bitmap.CompressFormat.PNG, 100);
            final io.realm.M mC = jp.tokyodisneyresort.portalapp.utils.B0.f46809a.c();
            try {
                mC.k1(new io.realm.M.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.a
                    @Override // io.realm.M.a
                    public final void a(io.realm.M m10) {
                        AvatarIconView.a.e(mC, bArrA, m10);
                    }
                });
                p337za.G g10 = p337za.G.f62060a;
                Ia.b.a(mC, null);
                return false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(mC, th);
                    throw th2;
                }
            }
        }

        @Override // M3.h
        public boolean d(GlideException e10, Object model, N3.i<Drawable> target, boolean isFirstResource) {
            C4448t.f(target, "target");
            return false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AvatarIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final ImageView getAvatarIcon() {
        return (ImageView) this.avatarIcon.getValue();
    }

    private final RadarView getRadarView() {
        return (RadarView) this.radarView.getValue();
    }

    public final void a(String url, boolean isLoggedIn) {
        C4448t.f(url, "url");
        setVisibility(isLoggedIn ? 0 : 8);
        p311xa.K.k(getAvatarIcon(), url, R$drawable.img_no_avatar_01, new a());
    }

    public final void b(String avatarUrl, String avatarAnimationUrl) {
        C4448t.f(avatarUrl, "avatarUrl");
        setVisibility(0);
        C5337w.INSTANCE.b(getAvatarIcon(), avatarUrl, avatarAnimationUrl, R$drawable.img_no_avatar_01, getRadarView());
    }

    public final void c(String avatarAnimationUrl) {
        C4448t.f(avatarAnimationUrl, "avatarAnimationUrl");
        if (p230r7.g.f51057a.k().contains(avatarAnimationUrl)) {
            C5337w.Companion.d(C5337w.INSTANCE, getAvatarIcon(), avatarAnimationUrl, null, 4, null);
        }
    }

    public final void setImageUrlWithCookies(String url) {
        C4448t.f(url, "url");
        p311xa.K.l(getAvatarIcon(), url, R$drawable.img_no_avatar_01, null, 4, null);
    }

    public /* synthetic */ AvatarIconView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarIconView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.avatarIcon = C4382l.e(this, R$id.image_avatar_icon);
        this.radarView = C4382l.e(this, R$id.radar);
        View.inflate(context, R$layout.custom_avatar_icon, this);
    }
}
