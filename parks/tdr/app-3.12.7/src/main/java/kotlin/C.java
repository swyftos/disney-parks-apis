package kotlin;

import Ka.l;
import Ta.m;
import android.os.Bundle;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.r;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: Navigator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@p144kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002\u000b,B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00028\u0000H&¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0014\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0019\u001a\u00028\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010)R$\u0010/\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b,\u00100¨\u00061"}, d2 = {"LN1/C;", "LN1/r;", "D", "", "<init>", "()V", "LN1/E;", "state", "Lza/G;", "f", "(LN1/E;)V", "a", "()LN1/r;", "", "LN1/j;", "entries", "LN1/w;", "navOptions", "LN1/C$a;", "navigatorExtras", "e", "(Ljava/util/List;LN1/w;LN1/C$a;)V", "backStackEntry", "g", "(LN1/j;)V", "destination", "Landroid/os/Bundle;", "args", "d", "(LN1/r;Landroid/os/Bundle;LN1/w;LN1/C$a;)LN1/r;", "popUpTo", "", "savedState", "j", "(LN1/j;Z)V", "k", "()Z", "i", "()Landroid/os/Bundle;", "h", "(Landroid/os/Bundle;)V", "LN1/E;", "_state", "<set-?>", "b", "Z", "c", "isAttached", "()LN1/E;", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public abstract class C<D extends r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private E _state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isAttached;

    /* JADX INFO: compiled from: Navigator.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LN1/C$a;", "", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public interface a {
    }

    /* JADX INFO: compiled from: Navigator.kt */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @p144kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"LN1/C$b;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "()Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface b {
        String value();
    }

    /* JADX INFO: compiled from: Navigator.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"LN1/r;", "D", "LN1/j;", "backStackEntry", "a", "(LN1/j;)LN1/j;"}, k = 3, mv = {1, e.STRING_SET_FIELD_NUMBER, 0})
    static final class c extends AbstractC4450v implements l<j, j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C<D> f8977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w f8978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f8979c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C<D> c10, w wVar, a aVar) {
            super(1);
            this.f8977a = c10;
            this.f8978b = wVar;
            this.f8979c = aVar;
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j invoke(j backStackEntry) {
            r rVarD;
            C4448t.f(backStackEntry, "backStackEntry");
            r destination = backStackEntry.getDestination();
            if (destination == null) {
                destination = null;
            }
            if (destination == null || (rVarD = this.f8977a.d(destination, backStackEntry.getArguments(), this.f8978b, this.f8979c)) == null) {
                return null;
            }
            return C4448t.a(rVarD, destination) ? backStackEntry : this.f8977a.b().a(rVarD, rVarD.h(backStackEntry.getArguments()));
        }
    }

    /* JADX INFO: compiled from: Navigator.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"LN1/r;", "D", "LN1/x;", "Lza/G;", "a", "(LN1/x;)V"}, k = 3, mv = {1, e.STRING_SET_FIELD_NUMBER, 0})
    static final class d extends AbstractC4450v implements l<x, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f8980a = new d();

        d() {
            super(1);
        }

        public final void a(x navOptions) {
            C4448t.f(navOptions, "$this$navOptions");
            navOptions.d(true);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(x xVar) {
            a(xVar);
            return G.f62060a;
        }
    }

    public abstract D a();

    protected final E b() {
        E e10 = this._state;
        if (e10 != null) {
            return e10;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsAttached() {
        return this.isAttached;
    }

    public r d(D destination, Bundle args, w navOptions, a navigatorExtras) {
        C4448t.f(destination, "destination");
        return destination;
    }

    public void e(List<j> entries, w navOptions, a navigatorExtras) {
        C4448t.f(entries, "entries");
        Iterator it = m.A(m.I(C4423q.Y(entries), new c(this, navOptions, navigatorExtras))).iterator();
        while (it.hasNext()) {
            b().h((j) it.next());
        }
    }

    public void f(E state) {
        C4448t.f(state, "state");
        this._state = state;
        this.isAttached = true;
    }

    public void g(j backStackEntry) {
        C4448t.f(backStackEntry, "backStackEntry");
        r destination = backStackEntry.getDestination();
        if (destination == null) {
            destination = null;
        }
        if (destination == null) {
            return;
        }
        d(destination, null, Function1.a(d.f8980a), null);
        b().f(backStackEntry);
    }

    public void h(Bundle savedState) {
        C4448t.f(savedState, "savedState");
    }

    public Bundle i() {
        return null;
    }

    public void j(j popUpTo, boolean savedState) {
        C4448t.f(popUpTo, "popUpTo");
        List<j> value = b().b().getValue();
        if (!value.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + value).toString());
        }
        ListIterator<j> listIterator = value.listIterator(value.size());
        j jVarPrevious = null;
        while (k()) {
            jVarPrevious = listIterator.previous();
            if (C4448t.a(jVarPrevious, popUpTo)) {
                break;
            }
        }
        if (jVarPrevious != null) {
            b().g(jVarPrevious, savedState);
        }
    }

    public boolean k() {
        return true;
    }
}
