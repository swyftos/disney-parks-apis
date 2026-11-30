package androidx.view.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h0;
import androidx.fragment.app.l;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import androidx.view.f0;
import androidx.view.k1;
import androidx.view.m2;
import androidx.view.n;
import androidx.view.o2;
import androidx.view.y1;
import com.baidu.mapsdkplatform.comapi.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@m2.b("dialog")
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0004*\u00013\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002,*B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\"\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u0014J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u0015078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Landroidx/navigation/fragment/b;", "Landroidx/navigation/m2;", "Landroidx/navigation/fragment/b$b;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "", "popUpToIndex", "Landroidx/navigation/f0;", "popUpTo", "", "savedState", "", "j", "(ILandroidx/navigation/f0;Z)V", "entry", "h", "(Landroidx/navigation/f0;)V", "Landroidx/fragment/app/l;", "g", "(Landroidx/navigation/f0;)Landroidx/fragment/app/l;", "popBackStack", "(Landroidx/navigation/f0;Z)V", "f", "()Landroidx/navigation/fragment/b$b;", "", "entries", "Landroidx/navigation/y1;", "navOptions", "Landroidx/navigation/m2$a;", "navigatorExtras", "navigate", "(Ljava/util/List;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)V", "backStackEntry", "onLaunchSingleTop", "Landroidx/navigation/o2;", "state", "onAttach", "(Landroidx/navigation/o2;)V", "a", "Landroid/content/Context;", "b", "Landroidx/fragment/app/FragmentManager;", "", "", "c", "Ljava/util/Set;", "restoredTagsAwaitingAttach", "androidx/navigation/fragment/b$c", d.a, "Landroidx/navigation/fragment/b$c;", "observer", "", "e", "Ljava/util/Map;", "transitioningFragments", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b extends m2<C0027b> {
    private static final a f = new a(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Set<String> restoredTagsAwaitingAttach;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final c observer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Map<String, l> transitioningFragments;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/fragment/b$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.fragment.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/navigation/fragment/b$b;", "Landroidx/navigation/k1;", "Landroidx/navigation/n;", "Landroidx/navigation/m2;", "fragmentNavigator", "<init>", "(Landroidx/navigation/m2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "className", "H", "(Ljava/lang/String;)Landroidx/navigation/fragment/b$b;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "h", "Ljava/lang/String;", "_className", "G", "()Ljava/lang/String;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDialogFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$Destination\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n*L\n1#1,319:1\n1#2:320\n233#3,3:321\n*S KotlinDebug\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$Destination\n*L\n283#1:321,3\n*E\n"})
    public static class C0027b extends k1 implements n {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private String _className;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0027b(m2<? extends C0027b> m2Var) {
            super(m2Var);
            Intrinsics.checkNotNullParameter(m2Var, "fragmentNavigator");
        }

        public final String G() {
            String str = this._className;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        public final C0027b H(String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this._className = className;
            return this;
        }

        @Override // androidx.view.k1
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return other != null && (other instanceof C0027b) && super.equals(other) && Intrinsics.areEqual(this._className, ((C0027b) other)._className);
        }

        @Override // androidx.view.k1
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this._className;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.view.k1
        public void x(Context context, AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            super.x(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, r.a);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(r.b);
            if (string != null) {
                H(string);
            }
            typedArrayObtainAttributes.recycle();
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/navigation/fragment/b$c", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/e0;", "source", "Landroidx/lifecycle/u$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDialogFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$observer$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,319:1\n1755#2,3:320\n528#2,7:323\n388#2,7:331\n528#2,7:338\n1#3:330\n*S KotlinDebug\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$observer$1\n*L\n55#1:320,3\n70#1:323,7\n79#1:331,7\n95#1:338,7\n*E\n"})
    public static final class c implements b0 {

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[u.a.values().length];
                try {
                    iArr[u.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[u.a.ON_RESUME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[u.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[u.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                a = iArr;
            }
        }

        c() {
        }

        public void onStateChanged(e0 source, u.a event) {
            int iNextIndex;
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            int i = a.a[event.ordinal()];
            if (i == 1) {
                l lVar = (l) source;
                Iterable iterable = (Iterable) b.this.getState().c().getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((f0) it.next()).getId(), lVar.getTag())) {
                            return;
                        }
                    }
                }
                lVar.dismiss();
                return;
            }
            Object obj = null;
            if (i == 2) {
                l lVar2 = (l) source;
                for (Object obj2 : (Iterable) b.this.getState().d().getValue()) {
                    if (Intrinsics.areEqual(((f0) obj2).getId(), lVar2.getTag())) {
                        obj = obj2;
                    }
                }
                f0 f0Var = (f0) obj;
                if (f0Var != null) {
                    b.this.getState().f(f0Var);
                    return;
                }
                return;
            }
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                l lVar3 = (l) source;
                for (Object obj3 : (Iterable) b.this.getState().d().getValue()) {
                    if (Intrinsics.areEqual(((f0) obj3).getId(), lVar3.getTag())) {
                        obj = obj3;
                    }
                }
                f0 f0Var2 = (f0) obj;
                if (f0Var2 != null) {
                    b.this.getState().f(f0Var2);
                }
                lVar3.getLifecycle().d(this);
                return;
            }
            l lVar4 = (l) source;
            if (lVar4.requireDialog().isShowing()) {
                return;
            }
            List list = (List) b.this.getState().c().getValue();
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (Intrinsics.areEqual(((f0) listIterator.previous()).getId(), lVar4.getTag())) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            f0 f0Var3 = (f0) CollectionsKt.getOrNull(list, iNextIndex);
            if (!Intrinsics.areEqual(CollectionsKt.lastOrNull(list), f0Var3)) {
                lVar4.toString();
            }
            if (f0Var3 != null) {
                b.this.j(iNextIndex, f0Var3, false);
            }
        }
    }

    public b(Context context, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.restoredTagsAwaitingAttach = new LinkedHashSet();
        this.observer = new c();
        this.transitioningFragments = new LinkedHashMap();
    }

    private final l g(f0 entry) {
        k1 destination = entry.getDestination();
        Intrinsics.checkNotNull(destination, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        C0027b c0027b = (C0027b) destination;
        String strG = c0027b.G();
        if (strG.charAt(0) == '.') {
            strG = this.context.getPackageName() + strG;
        }
        l lVarA = this.fragmentManager.C0().a(this.context.getClassLoader(), strG);
        Intrinsics.checkNotNullExpressionValue(lVarA, "instantiate(...)");
        if (l.class.isAssignableFrom(lVarA.getClass())) {
            l lVar = lVarA;
            lVar.setArguments(entry.b());
            lVar.getLifecycle().a(this.observer);
            this.transitioningFragments.put(entry.getId(), lVar);
            return lVar;
        }
        throw new IllegalArgumentException(("Dialog destination " + c0027b.G() + " is not an instance of DialogFragment").toString());
    }

    private final void h(f0 entry) {
        g(entry).show(this.fragmentManager, entry.getId());
        f0 f0Var = (f0) CollectionsKt.lastOrNull((List) getState().c().getValue());
        boolean zContains = CollectionsKt.contains((Iterable) getState().d().getValue(), f0Var);
        getState().m(entry);
        if (f0Var == null || zContains) {
            return;
        }
        getState().f(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(b bVar, FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
        Intrinsics.checkNotNullParameter(fragment, "childFragment");
        Set<String> set = bVar.restoredTagsAwaitingAttach;
        if (TypeIntrinsics.asMutableCollection(set).remove(fragment.getTag())) {
            fragment.getLifecycle().a(bVar.observer);
        }
        Map<String, l> map = bVar.transitioningFragments;
        TypeIntrinsics.asMutableMap(map).remove(fragment.getTag());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(int popUpToIndex, f0 popUpTo, boolean savedState) {
        f0 f0Var = (f0) CollectionsKt.getOrNull((List) getState().c().getValue(), popUpToIndex - 1);
        boolean zContains = CollectionsKt.contains((Iterable) getState().d().getValue(), f0Var);
        getState().j(popUpTo, savedState);
        if (f0Var == null || zContains) {
            return;
        }
        getState().f(f0Var);
    }

    @Override // androidx.view.m2
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0027b createDestination() {
        return new C0027b(this);
    }

    @Override // androidx.view.m2
    public void navigate(List<f0> entries, y1 navOptions, m2.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (this.fragmentManager.Z0()) {
            return;
        }
        Iterator<f0> it = entries.iterator();
        while (it.hasNext()) {
            h(it.next());
        }
    }

    @Override // androidx.view.m2
    public void onAttach(o2 state) {
        u lifecycle;
        Intrinsics.checkNotNullParameter(state, "state");
        super.onAttach(state);
        for (f0 f0Var : (List) state.c().getValue()) {
            l lVarO0 = this.fragmentManager.o0(f0Var.getId());
            if (lVarO0 == null || (lifecycle = lVarO0.getLifecycle()) == null) {
                this.restoredTagsAwaitingAttach.add(f0Var.getId());
            } else {
                lifecycle.a(this.observer);
            }
        }
        this.fragmentManager.l(new h0() { // from class: androidx.navigation.fragment.a
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                b.i(this.a, fragmentManager, fragment);
            }
        });
    }

    @Override // androidx.view.m2
    public void onLaunchSingleTop(f0 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (this.fragmentManager.Z0()) {
            return;
        }
        l lVar = this.transitioningFragments.get(backStackEntry.getId());
        if (lVar == null) {
            l lVarO0 = this.fragmentManager.o0(backStackEntry.getId());
            lVar = lVarO0 instanceof l ? lVarO0 : null;
        }
        if (lVar != null) {
            lVar.getLifecycle().d(this.observer);
            lVar.dismiss();
        }
        g(backStackEntry).show(this.fragmentManager, backStackEntry.getId());
        getState().h(backStackEntry);
    }

    @Override // androidx.view.m2
    public void popBackStack(f0 popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        if (this.fragmentManager.Z0()) {
            return;
        }
        List list = (List) getState().c().getValue();
        int iIndexOf = list.indexOf(popUpTo);
        Iterator it = CollectionsKt.reversed(list.subList(iIndexOf, list.size())).iterator();
        while (it.hasNext()) {
            l lVarO0 = this.fragmentManager.o0(((f0) it.next()).getId());
            if (lVarO0 != null) {
                lVarO0.dismiss();
            }
        }
        j(iIndexOf, popUpTo, savedState);
    }
}
