package kotlin;

import Ka.l;
import Ua.s;
import kotlin.jvm.internal.t;
import p123z0.e;
import za.G;

/* JADX INFO: compiled from: NavOptionsBuilder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010 \u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00168F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR*\u0010'\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00048\u0006@@X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u0010.\u001a\u0004\u0018\u00010(2\b\u0010!\u001a\u0004\u0018\u00010(8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u0017R\u0016\u00101\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010\u0017¨\u00062"}, d2 = {"LO1/x;", "", "<init>", "()V", "", "id", "Lkotlin/Function1;", "LO1/F;", "Lza/G;", "popUpToBuilder", "c", "(ILKa/l;)V", "LO1/c;", "animBuilder", "a", "(LKa/l;)V", "LO1/w;", "b", "()LO1/w;", "LO1/w$a;", "LO1/w$a;", "builder", "", "Z", "getLaunchSingleTop", "()Z", "d", "(Z)V", "launchSingleTop", "<set-?>", "getRestoreState", "setRestoreState", "restoreState", "value", "I", "getPopUpToId", "()I", "e", "(I)V", "popUpToId", "", "Ljava/lang/String;", "getPopUpToRoute", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "popUpToRoute", "inclusive", "g", "saveState", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public final class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean launchSingleTop;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean restoreState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String popUpToRoute;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean inclusive;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean saveState;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w.a builder = new w.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int popUpToId = -1;

    private final void f(String str) {
        if (str != null) {
            if (s.i0(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.popUpToRoute = str;
            this.inclusive = false;
        }
    }

    public final void a(l<? super C0584c, G> animBuilder) {
        t.f(animBuilder, "animBuilder");
        C0584c c0584c = new C0584c();
        animBuilder.invoke(c0584c);
        this.builder.b(c0584c.getEnter()).c(c0584c.getExit()).e(c0584c.getPopEnter()).f(c0584c.getPopExit());
    }

    public final w b() {
        w.a aVar = this.builder;
        aVar.d(this.launchSingleTop);
        aVar.j(this.restoreState);
        String str = this.popUpToRoute;
        if (str != null) {
            aVar.h(str, this.inclusive, this.saveState);
        } else {
            aVar.g(this.popUpToId, this.inclusive, this.saveState);
        }
        return aVar.a();
    }

    public final void c(int id, l<? super F, G> popUpToBuilder) {
        t.f(popUpToBuilder, "popUpToBuilder");
        e(id);
        f(null);
        F f5 = new F();
        popUpToBuilder.invoke(f5);
        this.inclusive = f5.getInclusive();
        this.saveState = f5.getSaveState();
    }

    public final void d(boolean z4) {
        this.launchSingleTop = z4;
    }

    public final void e(int i5) {
        this.popUpToId = i5;
        this.inclusive = false;
    }
}
