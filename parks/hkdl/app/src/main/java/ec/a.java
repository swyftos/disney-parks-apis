package ec;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity;
import ed.k0;
import ed.t;
import id.h;
import id.m;
import id.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md.d;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020!0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%¨\u0006("}, d2 = {"Lec/a;", "", "Led/b;", "appContextService", "<init>", "(Led/b;)V", "Landroid/content/Context;", "context", "", "resource", "Landroid/graphics/Bitmap;", "a", "(Landroid/content/Context;I)Landroid/graphics/Bitmap;", "", "e", "()V", "b", "d", "", "c", "()Z", "connected", "f", "(Z)V", "Landroid/graphics/Bitmap;", "backupGraphic", "initialGraphic", "Lmd/d;", "Lmd/d;", "floatingButtonSettings", "Lmd/b;", "Lmd/b;", "floatingButtonEventListener", "Lid/h;", "Lid/h;", "floatingButtonPresentation", "Lid/m;", "Lid/m;", "floatingButtonPresentable", "g", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a {
    private static final C0040a g = new C0040a(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Bitmap backupGraphic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Bitmap initialGraphic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final d floatingButtonSettings;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final md.b floatingButtonEventListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final h floatingButtonPresentation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final m<h> floatingButtonPresentable;

    /* JADX INFO: renamed from: ec.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lec/a$a;", "", "<init>", "()V", "", "GRAPHIC_CORNER_RADIUS", "F", "", "GRAPHIC_HEIGHT_DP", "I", "GRAPHIC_WIDTH_DP", "", "LOG_TAG", "Ljava/lang/String;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class C0040a {
        public /* synthetic */ C0040a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0040a() {
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\n\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0007J\u001d\u0010\r\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0007J\u001d\u0010\u000e\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0007J\u001d\u0010\u000f\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"ec/a$b", "Lmd/b;", "Lid/m;", "Lid/h;", "presentable", "", "a", "(Lid/m;)V", "Lid/p;", "error", "f", "(Lid/m;Lid/p;)V", "b", "e", "d", "h", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class b implements md.b {
        b() {
        }

        @Override // id.q
        public void a(m<h> presentable) {
            Intrinsics.checkNotNullParameter(presentable, "presentable");
        }

        @Override // id.q
        public void b(m<h> presentable) {
            Intrinsics.checkNotNullParameter(presentable, "presentable");
        }

        @Override // id.q
        public void d(m<h> presentable) {
            Intrinsics.checkNotNullParameter(presentable, "presentable");
        }

        @Override // md.b
        public void e(m<h> presentable) {
            Intrinsics.checkNotNullParameter(presentable, "presentable");
        }

        @Override // id.q
        public void f(m<h> presentable, p error) {
            Intrinsics.checkNotNullParameter(presentable, "presentable");
            Intrinsics.checkNotNullParameter(error, "error");
        }

        @Override // md.b
        public void h(m<h> presentable) {
            Unit unit;
            Intrinsics.checkNotNullParameter(presentable, "presentable");
            Application applicationG = MobileCore.g();
            Intent intent = new Intent(applicationG, (Class<?>) AssuranceActivity.class);
            intent.addFlags(65536);
            intent.addFlags(131072);
            intent.addFlags(268435456);
            if (applicationG != null) {
                applicationG.startActivity(intent);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                t.a("Assurance", "AssuranceFloatingButton", "Failed to launch Assurance activity on floating button tap. Host application is null", new Object[0]);
            }
        }
    }

    public a(ed.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "appContextService");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(1, 1, Bitmap.Config.ARGB_8888)");
        this.backupGraphic = bitmapCreateBitmap;
        Bitmap bitmapA = a(bVar.getApplicationContext(), ac.a.a);
        this.initialGraphic = bitmapA;
        d dVarA = new d.a().c(80).e(80).b(10.0f).d(bitmapA).a();
        this.floatingButtonSettings = dVarA;
        b bVar2 = new b();
        this.floatingButtonEventListener = bVar2;
        h hVar = new h(dVarA, bVar2);
        this.floatingButtonPresentation = hVar;
        this.floatingButtonPresentable = k0.f().i().a(hVar, new td.d());
    }

    private final Bitmap a(Context context, int resource) {
        if (context == null) {
            t.a("Assurance", "AssuranceFloatingButton", "Failed to get Assurance floating button graphic. Application context is null", new Object[0]);
            return this.backupGraphic;
        }
        Drawable drawableB = j.a.b(context, resource);
        if (drawableB != null) {
            return j4.b.b(drawableB, 0, 0, (Bitmap.Config) null, 7, (Object) null);
        }
        t.a("Assurance", "AssuranceFloatingButton", "Failed to get Assurance floating button graphic. Drawable is null", new Object[0]);
        return this.backupGraphic;
    }

    public final void b() {
        this.floatingButtonPresentable.hide();
    }

    public final boolean c() {
        return this.floatingButtonPresentable.getState() != m.a.DETACHED;
    }

    public final void d() {
        this.floatingButtonPresentable.dismiss();
    }

    public final void e() {
        this.floatingButtonPresentable.show();
    }

    public final void f(boolean connected) {
        Unit unit;
        Context applicationContext = k0.f().a().getApplicationContext();
        if (applicationContext != null) {
            ((h) this.floatingButtonPresentable.a()).c().a(a(applicationContext, connected ? ac.a.a : ac.a.b));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            t.a("Assurance", "AssuranceFloatingButton", "Failed to update Assurance floating button graphic. Application context is null", new Object[0]);
        }
    }
}
