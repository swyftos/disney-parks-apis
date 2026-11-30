package y8;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h0;
import androidx.view.b0;
import androidx.view.e0;
import androidx.view.u;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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
import kotlin.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.k1;
import kotlin.l2;
import kotlin.n2;
import kotlin.y1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006*\u00013\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002:;B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\"\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u0014J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00104R \u00109\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u0015068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Ly8/b;", "Lu8/l2;", "Ly8/b$b;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", ResidentOffersDataFactory.EMPTY_STRING, "popUpToIndex", "Lu8/f0;", "popUpTo", ResidentOffersDataFactory.EMPTY_STRING, "savedState", ResidentOffersDataFactory.EMPTY_STRING, "w", "(ILu8/f0;Z)V", "entry", "u", "(Lu8/f0;)V", "Landroidx/fragment/app/l;", "t", "(Lu8/f0;)Landroidx/fragment/app/l;", "n", "(Lu8/f0;Z)V", "s", "()Ly8/b$b;", ResidentOffersDataFactory.EMPTY_STRING, "entries", "Lu8/y1;", "navOptions", "Lu8/l2$a;", "navigatorExtras", "g", "(Ljava/util/List;Lu8/y1;Lu8/l2$a;)V", "backStackEntry", "j", "Lu8/n2;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "i", "(Lu8/n2;)V", "d", "Landroid/content/Context;", "e", "Landroidx/fragment/app/FragmentManager;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "f", "Ljava/util/Set;", "restoredTagsAwaitingAttach", "y8/b$c", "Ly8/b$c;", "observer", ResidentOffersDataFactory.EMPTY_STRING, "h", "Ljava/util/Map;", "transitioningFragments", "b", "a", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@l2.b("dialog")
public final class b extends l2<C0334b> {

    @NotNull
    private static final a i = new a(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Set<String> restoredTagsAwaitingAttach;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final c observer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final Map<String, androidx.fragment.app.l> transitioningFragments;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ly8/b$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "TAG", "Ljava/lang/String;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: y8.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Ly8/b$b;", "Lu8/k1;", "Lu8/n;", "Lu8/l2;", "fragmentNavigator", "<init>", "(Lu8/l2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", ResidentOffersDataFactory.EMPTY_STRING, "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", ResidentOffersDataFactory.EMPTY_STRING, "className", "G", "(Ljava/lang/String;)Ly8/b$b;", ResidentOffersDataFactory.EMPTY_STRING, "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "h", "Ljava/lang/String;", "_className", "F", "()Ljava/lang/String;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDialogFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$Destination\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n*L\n1#1,319:1\n1#2:320\n233#3,3:321\n*S KotlinDebug\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$Destination\n*L\n283#1:321,3\n*E\n"})
    public static class C0334b extends k1 implements kotlin.n {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        private String _className;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0334b(@NotNull l2<? extends C0334b> l2Var) {
            super(l2Var);
            Intrinsics.checkNotNullParameter(l2Var, "fragmentNavigator");
        }

        @NotNull
        public final String F() {
            String str = this._className;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        @NotNull
        public final C0334b G(@NotNull String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this._className = className;
            return this;
        }

        @Override // kotlin.k1
        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return other != null && (other instanceof C0334b) && super.equals(other) && Intrinsics.areEqual(this._className, ((C0334b) other)._className);
        }

        @Override // kotlin.k1
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this._className;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // kotlin.k1
        public void x(@NotNull Context context, @NotNull AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            super.x(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, p.DialogFragmentNavigator);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(p.DialogFragmentNavigator_android_name);
            if (string != null) {
                G(string);
            }
            typedArrayObtainAttributes.recycle();
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"y8/b$c", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/e0;", "source", "Landroidx/lifecycle/u$a;", "event", ResidentOffersDataFactory.EMPTY_STRING, "onStateChanged", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

        @Override // androidx.view.b0
        public void onStateChanged(e0 source, u.a event) {
            int iNextIndex;
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            int i = a.a[event.ordinal()];
            if (i == 1) {
                androidx.fragment.app.l lVar = (androidx.fragment.app.l) source;
                Iterable iterable = (Iterable) b.this.d().c().getValue();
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
                androidx.fragment.app.l lVar2 = (androidx.fragment.app.l) source;
                for (Object obj2 : (Iterable) b.this.d().d().getValue()) {
                    if (Intrinsics.areEqual(((f0) obj2).getId(), lVar2.getTag())) {
                        obj = obj2;
                    }
                }
                f0 f0Var = (f0) obj;
                if (f0Var != null) {
                    b.this.d().f(f0Var);
                    return;
                }
                return;
            }
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                androidx.fragment.app.l lVar3 = (androidx.fragment.app.l) source;
                for (Object obj3 : (Iterable) b.this.d().d().getValue()) {
                    if (Intrinsics.areEqual(((f0) obj3).getId(), lVar3.getTag())) {
                        obj = obj3;
                    }
                }
                f0 f0Var2 = (f0) obj;
                if (f0Var2 != null) {
                    b.this.d().f(f0Var2);
                }
                lVar3.getLifecycle().d(this);
                return;
            }
            androidx.fragment.app.l lVar4 = (androidx.fragment.app.l) source;
            if (lVar4.requireDialog().isShowing()) {
                return;
            }
            List list = (List) b.this.d().c().getValue();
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
                b.this.w(iNextIndex, f0Var3, false);
            }
        }
    }

    public b(@NotNull Context context, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.restoredTagsAwaitingAttach = new LinkedHashSet();
        this.observer = new c();
        this.transitioningFragments = new LinkedHashMap();
    }

    private final androidx.fragment.app.l t(f0 entry) {
        k1 destination = entry.getDestination();
        Intrinsics.checkNotNull(destination, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        C0334b c0334b = (C0334b) destination;
        String strF = c0334b.F();
        if (strF.charAt(0) == '.') {
            strF = this.context.getPackageName() + strF;
        }
        Fragment fragmentA = this.fragmentManager.D0().a(this.context.getClassLoader(), strF);
        Intrinsics.checkNotNullExpressionValue(fragmentA, "instantiate(...)");
        if (androidx.fragment.app.l.class.isAssignableFrom(fragmentA.getClass())) {
            androidx.fragment.app.l lVar = (androidx.fragment.app.l) fragmentA;
            lVar.setArguments(entry.b());
            lVar.getLifecycle().a(this.observer);
            this.transitioningFragments.put(entry.getId(), lVar);
            return lVar;
        }
        throw new IllegalArgumentException(("Dialog destination " + c0334b.F() + " is not an instance of DialogFragment").toString());
    }

    private final void u(f0 entry) {
        t(entry).show(this.fragmentManager, entry.getId());
        f0 f0Var = (f0) CollectionsKt.lastOrNull((List) d().c().getValue());
        boolean zContains = CollectionsKt.contains((Iterable) d().d().getValue(), f0Var);
        d().m(entry);
        if (f0Var == null || zContains) {
            return;
        }
        d().f(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(b bVar, FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
        Intrinsics.checkNotNullParameter(fragment, "childFragment");
        Set<String> set = bVar.restoredTagsAwaitingAttach;
        if (TypeIntrinsics.asMutableCollection(set).remove(fragment.getTag())) {
            fragment.getLifecycle().a(bVar.observer);
        }
        Map<String, androidx.fragment.app.l> map = bVar.transitioningFragments;
        TypeIntrinsics.asMutableMap(map).remove(fragment.getTag());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(int popUpToIndex, f0 popUpTo, boolean savedState) {
        f0 f0Var = (f0) CollectionsKt.getOrNull((List) d().c().getValue(), popUpToIndex - 1);
        boolean zContains = CollectionsKt.contains((Iterable) d().d().getValue(), f0Var);
        d().j(popUpTo, savedState);
        if (f0Var == null || zContains) {
            return;
        }
        d().f(f0Var);
    }

    @Override // kotlin.l2
    public void g(@NotNull List<f0> entries, @Nullable y1 navOptions, @Nullable l2.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (this.fragmentManager.a1()) {
            return;
        }
        Iterator<f0> it = entries.iterator();
        while (it.hasNext()) {
            u(it.next());
        }
    }

    @Override // kotlin.l2
    public void i(@NotNull n2 state) {
        u lifecycle;
        Intrinsics.checkNotNullParameter(state, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
        super.i(state);
        for (f0 f0Var : (List) state.c().getValue()) {
            androidx.fragment.app.l lVar = (androidx.fragment.app.l) this.fragmentManager.p0(f0Var.getId());
            if (lVar == null || (lifecycle = lVar.getLifecycle()) == null) {
                this.restoredTagsAwaitingAttach.add(f0Var.getId());
            } else {
                lifecycle.a(this.observer);
            }
        }
        this.fragmentManager.l(new h0() { // from class: y8.a
            @Override // androidx.fragment.app.h0
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                b.v(this.a, fragmentManager, fragment);
            }
        });
    }

    @Override // kotlin.l2
    public void j(@NotNull f0 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (this.fragmentManager.a1()) {
            return;
        }
        androidx.fragment.app.l lVar = this.transitioningFragments.get(backStackEntry.getId());
        if (lVar == null) {
            Fragment fragmentP0 = this.fragmentManager.p0(backStackEntry.getId());
            lVar = fragmentP0 instanceof androidx.fragment.app.l ? (androidx.fragment.app.l) fragmentP0 : null;
        }
        if (lVar != null) {
            lVar.getLifecycle().d(this.observer);
            lVar.dismiss();
        }
        t(backStackEntry).show(this.fragmentManager, backStackEntry.getId());
        d().h(backStackEntry);
    }

    @Override // kotlin.l2
    public void n(@NotNull f0 popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        if (this.fragmentManager.a1()) {
            return;
        }
        List list = (List) d().c().getValue();
        int iIndexOf = list.indexOf(popUpTo);
        Iterator it = CollectionsKt.reversed(list.subList(iIndexOf, list.size())).iterator();
        while (it.hasNext()) {
            Fragment fragmentP0 = this.fragmentManager.p0(((f0) it.next()).getId());
            if (fragmentP0 != null) {
                ((androidx.fragment.app.l) fragmentP0).dismiss();
            }
        }
        w(iIndexOf, popUpTo, savedState);
    }

    @Override // kotlin.l2
    @NotNull
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C0334b c() {
        return new C0334b(this);
    }
}
