package P1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.L;
import androidx.navigation.fragment.R$styleable;
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.InterfaceC0865k;
import androidx.p005lifecycle.InterfaceC0867m;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.C;
import kotlin.E;
import kotlin.InterfaceC0585d;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.j;
import kotlin.jvm.internal.V;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import kotlin.r;
import kotlin.w;

/* JADX INFO: compiled from: DialogFragmentNavigator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002-.B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001b\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010*¨\u0006/"}, d2 = {"LP1/c;", "LO1/C;", "LP1/c$b;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "LO1/j;", "entry", "Lza/G;", "o", "(LO1/j;)V", "popUpTo", "", "savedState", "j", "(LO1/j;Z)V", "n", "()LP1/c$b;", "", "entries", "LO1/w;", "navOptions", "LO1/C$a;", "navigatorExtras", "e", "(Ljava/util/List;LO1/w;LO1/C$a;)V", "LO1/E;", "state", "f", "(LO1/E;)V", "c", "Landroid/content/Context;", "d", "Landroidx/fragment/app/FragmentManager;", "", "", "Ljava/util/Set;", "restoredTagsAwaitingAttach", "Landroidx/lifecycle/k;", "Landroidx/lifecycle/k;", "observer", "g", "a", "b", "navigation-fragment_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
@C.b("dialog")
public final class c extends C<b> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a f3706g = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Set<String> restoredTagsAwaitingAttach;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0865k observer;

    /* JADX INFO: compiled from: DialogFragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LP1/c$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "navigation-fragment_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: DialogFragmentNavigator.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"LP1/c$b;", "LO1/r;", "LO1/d;", "LO1/C;", "fragmentNavigator", "<init>", "(LO1/C;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lza/G;", "y", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "className", "K", "(Ljava/lang/String;)LP1/c$b;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "l", "Ljava/lang/String;", "_className", "J", "()Ljava/lang/String;", "navigation-fragment_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static class b extends r implements InterfaceC0585d {

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private String _className;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C<? extends b> c5) {
            super(c5);
            t.f(c5, "fragmentNavigator");
        }

        public final String J() {
            String str = this._className;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            if (str != null) {
                return str;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }

        public final b K(String className) {
            t.f(className, "className");
            this._className = className;
            return this;
        }

        @Override // kotlin.r
        public boolean equals(Object other) {
            return other != null && (other instanceof b) && super.equals(other) && t.a(this._className, ((b) other)._className);
        }

        @Override // kotlin.r
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this._className;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // kotlin.r
        public void y(Context context, AttributeSet attrs) {
            t.f(context, "context");
            t.f(attrs, "attrs");
            super.y(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, R$styleable.DialogFragmentNavigator);
            t.e(typedArrayObtainAttributes, "context.resources.obtain…ntNavigator\n            )");
            String string = typedArrayObtainAttributes.getString(R$styleable.DialogFragmentNavigator_android_name);
            if (string != null) {
                K(string);
            }
            typedArrayObtainAttributes.recycle();
        }
    }

    public c(Context context, FragmentManager fragmentManager) {
        t.f(context, "context");
        t.f(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.restoredTagsAwaitingAttach = new LinkedHashSet();
        this.observer = new InterfaceC0865k() { // from class: P1.a
            @Override // androidx.p005lifecycle.InterfaceC0865k
            public final void h(InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar) {
                c.p(this.f3704a, interfaceC0867m, aVar);
            }
        };
    }

    private final void o(j entry) {
        b bVar = (b) entry.getDestination();
        String strJ = bVar.J();
        if (strJ.charAt(0) == '.') {
            strJ = this.context.getPackageName() + strJ;
        }
        Fragment fragmentA = this.fragmentManager.z0().a(this.context.getClassLoader(), strJ);
        t.e(fragmentA, "fragmentManager.fragment…ader, className\n        )");
        if (!DialogInterfaceOnCancelListenerC0843o.class.isAssignableFrom(fragmentA.getClass())) {
            throw new IllegalArgumentException(("Dialog destination " + bVar.J() + " is not an instance of DialogFragment").toString());
        }
        DialogInterfaceOnCancelListenerC0843o dialogInterfaceOnCancelListenerC0843o = (DialogInterfaceOnCancelListenerC0843o) fragmentA;
        dialogInterfaceOnCancelListenerC0843o.setArguments(entry.getArguments());
        dialogInterfaceOnCancelListenerC0843o.getLifecycle().a(this.observer);
        dialogInterfaceOnCancelListenerC0843o.N(this.fragmentManager, entry.getId());
        b().h(entry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(c cVar, InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar) {
        Object objPrevious;
        t.f(cVar, "this$0");
        t.f(interfaceC0867m, "source");
        t.f(aVar, "event");
        if (aVar == AbstractC0862h.a.ON_CREATE) {
            DialogInterfaceOnCancelListenerC0843o dialogInterfaceOnCancelListenerC0843o = (DialogInterfaceOnCancelListenerC0843o) interfaceC0867m;
            Iterable iterable = (Iterable) cVar.b().b().getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (t.a(((j) it.next()).getId(), dialogInterfaceOnCancelListenerC0843o.getTag())) {
                        return;
                    }
                }
            }
            dialogInterfaceOnCancelListenerC0843o.w();
            return;
        }
        if (aVar == AbstractC0862h.a.ON_STOP) {
            DialogInterfaceOnCancelListenerC0843o dialogInterfaceOnCancelListenerC0843o2 = (DialogInterfaceOnCancelListenerC0843o) interfaceC0867m;
            if (dialogInterfaceOnCancelListenerC0843o2.H().isShowing()) {
                return;
            }
            List list = (List) cVar.b().b().getValue();
            ListIterator listIterator = list.listIterator(list.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!t.a(((j) objPrevious).getId(), dialogInterfaceOnCancelListenerC0843o2.getTag()));
            if (objPrevious == null) {
                throw new IllegalStateException(("Dialog " + dialogInterfaceOnCancelListenerC0843o2 + " has already been popped off of the Navigation back stack").toString());
            }
            j jVar = (j) objPrevious;
            if (!t.a(q.z0(list), jVar)) {
                Log.i("DialogFragmentNavigator", "Dialog " + dialogInterfaceOnCancelListenerC0843o2 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
            }
            cVar.j(jVar, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(c cVar, FragmentManager fragmentManager, Fragment fragment) {
        t.f(cVar, "this$0");
        t.f(fragmentManager, "<anonymous parameter 0>");
        t.f(fragment, "childFragment");
        Set<String> set = cVar.restoredTagsAwaitingAttach;
        if (V.a(set).remove(fragment.getTag())) {
            fragment.getLifecycle().a(cVar.observer);
        }
    }

    @Override // kotlin.C
    public void e(List<j> entries, w navOptions, C.a navigatorExtras) {
        t.f(entries, "entries");
        if (this.fragmentManager.W0()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator<j> it = entries.iterator();
        while (it.hasNext()) {
            o(it.next());
        }
    }

    @Override // kotlin.C
    public void f(E state) {
        AbstractC0862h lifecycle;
        t.f(state, "state");
        super.f(state);
        for (j jVar : (List) state.b().getValue()) {
            DialogInterfaceOnCancelListenerC0843o dialogInterfaceOnCancelListenerC0843o = (DialogInterfaceOnCancelListenerC0843o) this.fragmentManager.n0(jVar.getId());
            if (dialogInterfaceOnCancelListenerC0843o == null || (lifecycle = dialogInterfaceOnCancelListenerC0843o.getLifecycle()) == null) {
                this.restoredTagsAwaitingAttach.add(jVar.getId());
            } else {
                lifecycle.a(this.observer);
            }
        }
        this.fragmentManager.m(new L() { // from class: P1.b
            @Override // androidx.fragment.app.L
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                c.q(this.f3705a, fragmentManager, fragment);
            }
        });
    }

    @Override // kotlin.C
    public void j(j popUpTo, boolean savedState) {
        t.f(popUpTo, "popUpTo");
        if (this.fragmentManager.W0()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) b().b().getValue();
        Iterator it = q.M0(list.subList(list.indexOf(popUpTo), list.size())).iterator();
        while (it.hasNext()) {
            Fragment fragmentN0 = this.fragmentManager.n0(((j) it.next()).getId());
            if (fragmentN0 != null) {
                fragmentN0.getLifecycle().c(this.observer);
                ((DialogInterfaceOnCancelListenerC0843o) fragmentN0).w();
            }
        }
        b().g(popUpTo, savedState);
    }

    @Override // kotlin.C
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public b a() {
        return new b(this);
    }
}
