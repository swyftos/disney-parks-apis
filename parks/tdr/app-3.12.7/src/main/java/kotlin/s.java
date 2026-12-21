package kotlin;

import La.a;
import S.l;
import S.n;
import Ta.m;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.navigation.common.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: NavGraph.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@p144kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010)\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0016\u0018\u0000 J2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0001KB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\"\u0010#J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010$H\u0086\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020\u001e2\b\u0010-\u001a\u0004\u0018\u00010,H\u0096\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0016H\u0016¢\u0006\u0004\b0\u00101R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u0001028G¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0016\u0010'\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R.\u0010B\u001a\u0004\u0018\u00010\u001a2\b\u0010=\u001a\u0004\u0018\u00010\u001a8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010;\u001a\u0004\b?\u0010+\"\u0004\b@\u0010AR$\u0010E\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00168G@BX\u0086\u000e¢\u0006\f\u001a\u0004\bC\u00101\"\u0004\bD\u0010)R\u0014\u0010G\u001a\u00020\u001a8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010+R\u0011\u0010I\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\bH\u0010+¨\u0006L"}, d2 = {"LN1/s;", "LN1/r;", "", "LN1/C;", "navGraphNavigator", "<init>", "(LN1/C;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lza/G;", "y", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "LN1/q;", "navDeepLinkRequest", "LN1/r$b;", "x", "(LN1/q;)LN1/r$b;", "node", "J", "(LN1/r;)V", "", "resId", "K", "(I)LN1/r;", "", "route", "O", "(Ljava/lang/String;)LN1/r;", "", "searchParents", "M", "(IZ)LN1/r;", "P", "(Ljava/lang/String;Z)LN1/r;", "", "iterator", "()Ljava/util/Iterator;", "startDestId", "V", "(I)V", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "LS/l;", "l", "LS/l;", "Q", "()LS/l;", "nodes", "m", "I", "n", "Ljava/lang/String;", "startDestIdName", "startDestRoute", "o", "T", "X", "(Ljava/lang/String;)V", "startDestinationRoute", "S", "W", "startDestinationId", "s", "displayName", "R", "startDestDisplayName", "p", "a", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public class s extends r implements Iterable<r>, a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final l<r> nodes;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int startDestId;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private String startDestIdName;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String startDestinationRoute;

    /* JADX INFO: renamed from: N1.s$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavGraph.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LN1/s$a;", "", "<init>", "()V", "LN1/s;", "LN1/r;", "a", "(LN1/s;)LN1/r;", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: N1.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NavGraph.kt */
        @p144kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LN1/r;", "it", "a", "(LN1/r;)LN1/r;"}, k = 3, mv = {1, e.STRING_SET_FIELD_NUMBER, 0})
        static final class C0093a extends AbstractC4450v implements Ka.l<r, r> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0093a f9167a = new C0093a();

            C0093a() {
                super(1);
            }

            @Override // Ka.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final r invoke(r it) {
                C4448t.f(it, "it");
                if (!(it instanceof s)) {
                    return null;
                }
                s sVar = (s) it;
                return sVar.K(sVar.getStartDestId());
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final r a(s sVar) {
            C4448t.f(sVar, "<this>");
            return (r) m.H(m.p(sVar.K(sVar.getStartDestId()), C0093a.f9167a));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: NavGraph.kt */
    @p144kotlin.Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0016\u0010\u0010\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"N1/s$b", "", "LN1/r;", "", "hasNext", "()Z", "a", "()LN1/r;", "Lza/G;", "remove", "()V", "", "I", "index", "b", "Z", "wentToNext", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class b implements Iterator<r>, a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private int index = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean wentToNext;

        b() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public r next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.wentToNext = true;
            l<r> lVarQ = s.this.Q();
            int i10 = this.index + 1;
            this.index = i10;
            r rVarS = lVarQ.s(i10);
            C4448t.e(rVarS, "nodes.valueAt(++index)");
            return rVarS;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index + 1 < s.this.Q().r();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.wentToNext) {
                throw new IllegalStateException("You must call next() before you can remove an element");
            }
            l<r> lVarQ = s.this.Q();
            lVarQ.s(this.index).D(null);
            lVarQ.p(this.index);
            this.index--;
            this.wentToNext = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(C<? extends s> navGraphNavigator) {
        super(navGraphNavigator);
        C4448t.f(navGraphNavigator, "navGraphNavigator");
        this.nodes = new l<>();
    }

    private final void W(int i10) {
        if (i10 != getId()) {
            if (this.startDestinationRoute != null) {
                X(null);
            }
            this.startDestId = i10;
            this.startDestIdName = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i10 + " cannot use the same id as the graph " + this).toString());
    }

    private final void X(String str) {
        int iHashCode;
        if (str == null) {
            iHashCode = 0;
        } else {
            if (C4448t.a(str, getRoute())) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this).toString());
            }
            if (Ua.s.i0(str)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            iHashCode = r.INSTANCE.a(str).hashCode();
        }
        this.startDestId = iHashCode;
        this.startDestinationRoute = str;
    }

    public final void J(r node) {
        C4448t.f(node, "node");
        int id = node.getId();
        String route = node.getRoute();
        if (id == 0 && route == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if (getRoute() != null && C4448t.a(route, getRoute())) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same route as graph " + this).toString());
        }
        if (id == getId()) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same id as graph " + this).toString());
        }
        r rVarG = this.nodes.g(id);
        if (rVarG == node) {
            return;
        }
        if (node.getParent() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (rVarG != null) {
            rVarG.D(null);
        }
        node.D(this);
        this.nodes.o(node.getId(), node);
    }

    public final r K(int resId) {
        return M(resId, true);
    }

    public final r M(int resId, boolean searchParents) {
        r rVarG = this.nodes.g(resId);
        if (rVarG != null) {
            return rVarG;
        }
        if (!searchParents || getParent() == null) {
            return null;
        }
        s parent = getParent();
        C4448t.c(parent);
        return parent.K(resId);
    }

    public final r O(String route) {
        if (route == null || Ua.s.i0(route)) {
            return null;
        }
        return P(route, true);
    }

    public final r P(String route, boolean searchParents) {
        C4448t.f(route, "route");
        r rVarG = this.nodes.g(r.INSTANCE.a(route).hashCode());
        if (rVarG != null) {
            return rVarG;
        }
        if (!searchParents || getParent() == null) {
            return null;
        }
        s parent = getParent();
        C4448t.c(parent);
        return parent.O(route);
    }

    public final l<r> Q() {
        return this.nodes;
    }

    public final String R() {
        if (this.startDestIdName == null) {
            String strValueOf = this.startDestinationRoute;
            if (strValueOf == null) {
                strValueOf = String.valueOf(this.startDestId);
            }
            this.startDestIdName = strValueOf;
        }
        String str = this.startDestIdName;
        C4448t.c(str);
        return str;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final int getStartDestId() {
        return this.startDestId;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final String getStartDestinationRoute() {
        return this.startDestinationRoute;
    }

    public final void V(int startDestId) {
        W(startDestId);
    }

    @Override // kotlin.r
    public boolean equals(Object other) {
        if (other != null && (other instanceof s)) {
            List listR = m.R(m.g(n.a(this.nodes)));
            s sVar = (s) other;
            Iterator itA = n.a(sVar.nodes);
            while (itA.hasNext()) {
                listR.remove((r) itA.next());
            }
            if (super.equals(other) && this.nodes.r() == sVar.nodes.r() && getStartDestId() == sVar.getStartDestId() && listR.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.r
    public int hashCode() {
        int startDestId = getStartDestId();
        l<r> lVar = this.nodes;
        int iR = lVar.r();
        for (int i10 = 0; i10 < iR; i10++) {
            startDestId = (((startDestId * 31) + lVar.n(i10)) * 31) + lVar.s(i10).hashCode();
        }
        return startDestId;
    }

    @Override // java.lang.Iterable
    public final Iterator<r> iterator() {
        return new b();
    }

    @Override // kotlin.r
    public String s() {
        return getId() != 0 ? super.s() : "the root navigation";
    }

    @Override // kotlin.r
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        r rVarO = O(this.startDestinationRoute);
        if (rVarO == null) {
            rVarO = K(getStartDestId());
        }
        sb2.append(" startDestination=");
        if (rVarO == null) {
            String str = this.startDestinationRoute;
            if (str != null) {
                sb2.append(str);
            } else {
                String str2 = this.startDestIdName;
                if (str2 != null) {
                    sb2.append(str2);
                } else {
                    sb2.append("0x" + Integer.toHexString(this.startDestId));
                }
            }
        } else {
            sb2.append("{");
            sb2.append(rVarO.toString());
            sb2.append("}");
        }
        String string = sb2.toString();
        C4448t.e(string, "sb.toString()");
        return string;
    }

    @Override // kotlin.r
    public r.b x(q navDeepLinkRequest) {
        C4448t.f(navDeepLinkRequest, "navDeepLinkRequest");
        r.b bVarX = super.x(navDeepLinkRequest);
        ArrayList arrayList = new ArrayList();
        Iterator<r> it = iterator();
        while (it.hasNext()) {
            r.b bVarX2 = it.next().x(navDeepLinkRequest);
            if (bVarX2 != null) {
                arrayList.add(bVarX2);
            }
        }
        return (r.b) C4423q.B0(C4423q.p(bVarX, (r.b) C4423q.B0(arrayList)));
    }

    @Override // kotlin.r
    public void y(Context context, AttributeSet attrs) {
        C4448t.f(context, "context");
        C4448t.f(attrs, "attrs");
        super.y(context, attrs);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, R$styleable.NavGraphNavigator);
        C4448t.e(typedArrayObtainAttributes, "context.resources.obtain…vGraphNavigator\n        )");
        W(typedArrayObtainAttributes.getResourceId(R$styleable.NavGraphNavigator_startDestination, 0));
        this.startDestIdName = r.INSTANCE.b(context, this.startDestId);
        G g10 = G.f62060a;
        typedArrayObtainAttributes.recycle();
    }
}
