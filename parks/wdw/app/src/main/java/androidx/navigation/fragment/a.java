package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h0;
import androidx.fragment.app.n0;
import androidx.view.b0;
import androidx.view.d0;
import androidx.view.e0;
import androidx.view.r1;
import androidx.view.s0;
import androidx.view.u;
import androidx.view.u1;
import androidx.view.w1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.f0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k1;
import kotlin.l2;
import kotlin.n2;
import kotlin.sequences.SequencesKt;
import kotlin.y1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y8.p;
import z5.CreationExtras;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004S=TUB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u00100J1\u00103\u001a\u00020\u00132\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u00107J\u0011\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010,\u001a\u000208H\u0016¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u001dR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001f0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010CR,\u0010K\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f0F0E8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010MR \u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020L0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010P¨\u0006V"}, d2 = {"Landroidx/navigation/fragment/a;", "Lu8/l2;", "Landroidx/navigation/fragment/a$c;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", ResidentOffersDataFactory.EMPTY_STRING, "containerId", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V", "level", ResidentOffersDataFactory.EMPTY_STRING, "N", "(I)Z", "Lu8/f0;", "entry", "Landroidx/fragment/app/Fragment;", "fragment", ResidentOffersDataFactory.EMPTY_STRING, "F", "(Lu8/f0;Landroidx/fragment/app/Fragment;)V", "Lu8/y1;", "navOptions", "Lu8/l2$a;", "navigatorExtras", "O", "(Lu8/f0;Lu8/y1;Lu8/l2$a;)V", "Landroidx/fragment/app/n0;", "I", "(Lu8/f0;Lu8/y1;)Landroidx/fragment/app/n0;", ResidentOffersDataFactory.EMPTY_STRING, "id", "isPop", "deduplicate", "z", "(Ljava/lang/String;ZZ)V", "Lu8/n2;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "i", "(Lu8/n2;)V", "E", "(Landroidx/fragment/app/Fragment;Lu8/f0;Lu8/n2;)V", "popUpTo", "savedState", "n", "(Lu8/f0;Z)V", "H", "()Landroidx/navigation/fragment/a$c;", ResidentOffersDataFactory.EMPTY_STRING, "entries", "g", "(Ljava/util/List;Lu8/y1;Lu8/l2$a;)V", "backStackEntry", "j", "(Lu8/f0;)V", "Landroid/os/Bundle;", "m", "()Landroid/os/Bundle;", "l", "(Landroid/os/Bundle;)V", "d", "Landroid/content/Context;", "e", "Landroidx/fragment/app/FragmentManager;", "f", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/util/Set;", "savedIds", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/Pair;", "h", "Ljava/util/List;", "M", "()Ljava/util/List;", "pendingOps", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/b0;", "fragmentObserver", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "fragmentViewObserver", "k", "c", "b", "a", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@l2.b("fragment")
@SourceDebugExtension({"SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,712:1\n32#2:713\n69#2,2:714\n774#3:716\n865#3,2:717\n1863#3,2:719\n528#3,7:721\n543#3,6:728\n1755#3,3:734\n1863#3,2:737\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator\n*L\n268#1:713\n268#1:714,2\n314#1:716\n314#1:717,2\n322#1:719,2\n99#1:721,7\n148#1:728,6\n247#1:734,3\n273#1:737,2\n*E\n"})
public class a extends l2<c> {

    @NotNull
    private static final b k = new b(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int containerId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Set<String> savedIds;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final List<Pair<String, Boolean>> pendingOps;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final b0 fragmentObserver;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final Function1<f0, b0> fragmentViewObserver;

    /* JADX INFO: renamed from: androidx.navigation.fragment.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/navigation/fragment/a$a;", "Landroidx/lifecycle/r1;", "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "onCleared", "Ljava/lang/ref/WeakReference;", "Lkotlin/Function0;", "a", "Ljava/lang/ref/WeakReference;", "r", "()Ljava/lang/ref/WeakReference;", "s", "(Ljava/lang/ref/WeakReference;)V", "completeTransition", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0035a extends r1 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public WeakReference<Function0<Unit>> completeTransition;

        @Override // androidx.view.r1
        protected void onCleared() {
            super.onCleared();
            Function0<Unit> function0 = r().get();
            if (function0 != null) {
                function0.invoke();
            }
        }

        @NotNull
        public final WeakReference<Function0<Unit>> r() {
            WeakReference<Function0<Unit>> weakReference = this.completeTransition;
            if (weakReference != null) {
                return weakReference;
            }
            Intrinsics.throwUninitializedPropertyAccessException("completeTransition");
            return null;
        }

        public final void s(@NotNull WeakReference<Function0<Unit>> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            this.completeTransition = weakReference;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/navigation/fragment/a$b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "TAG", "Ljava/lang/String;", "KEY_SAVED_IDS", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, d2 = {"Landroidx/navigation/fragment/a$c;", "Lu8/k1;", "Lu8/l2;", "fragmentNavigator", "<init>", "(Lu8/l2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", ResidentOffersDataFactory.EMPTY_STRING, "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", ResidentOffersDataFactory.EMPTY_STRING, "className", "G", "(Ljava/lang/String;)Landroidx/navigation/fragment/a$c;", "toString", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "h", "Ljava/lang/String;", "_className", "F", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$Destination\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,712:1\n233#2,3:713\n1#3:716\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$Destination\n*L\n570#1:713,3\n*E\n"})
    public static class c extends k1 {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        private String _className;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull l2<? extends c> l2Var) {
            super(l2Var);
            Intrinsics.checkNotNullParameter(l2Var, "fragmentNavigator");
        }

        @NotNull
        public final String F() {
            String str = this._className;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        @NotNull
        public final c G(@NotNull String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this._className = className;
            return this;
        }

        @Override // kotlin.k1
        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return other != null && (other instanceof c) && super.equals(other) && Intrinsics.areEqual(this._className, ((c) other)._className);
        }

        @Override // kotlin.k1
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this._className;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // kotlin.k1
        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(" class=");
            String str = this._className;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @Override // kotlin.k1
        public void x(@NotNull Context context, @NotNull AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            super.x(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, p.FragmentNavigator);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(p.FragmentNavigator_android_name);
            if (string != null) {
                G(string);
            }
            Unit unit = Unit.INSTANCE;
            typedArrayObtainAttributes.recycle();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/navigation/fragment/a$d;", "Lu8/l2$a;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/view/View;", ResidentOffersDataFactory.EMPTY_STRING, "a", "()Ljava/util/Map;", "sharedElements", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements l2.a {
        @NotNull
        public final Map<View, String> a() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"androidx/navigation/fragment/a$e", "Landroidx/fragment/app/FragmentManager$o;", ResidentOffersDataFactory.EMPTY_STRING, "onBackStackChanged", "()V", "Landroidx/fragment/app/Fragment;", "fragment", ResidentOffersDataFactory.EMPTY_STRING, "pop", "onBackStackChangeStarted", "(Landroidx/fragment/app/Fragment;Z)V", "onBackStackChangeCommitted", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$onAttach$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,712:1\n543#2,6:713\n543#2,6:720\n295#2,2:726\n1#3:719\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$onAttach$2\n*L\n174#1:713,6\n188#1:720,6\n195#1:726,2\n*E\n"})
    public static final class e implements FragmentManager.o {
        final /* synthetic */ n2 a;
        final /* synthetic */ a b;

        e(n2 n2Var, a aVar) {
            this.a = n2Var;
            this.b = aVar;
        }

        @Override // androidx.fragment.app.FragmentManager.o
        public void onBackStackChangeCommitted(Fragment fragment, boolean pop) {
            Object obj;
            Object objPrevious;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            List listPlus = CollectionsKt.plus((Collection) this.a.c().getValue(), (Iterable) this.a.d().getValue());
            ListIterator listIterator = listPlus.listIterator(listPlus.size());
            do {
                obj = null;
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!Intrinsics.areEqual(((f0) objPrevious).getId(), fragment.getTag()));
            f0 f0Var = (f0) objPrevious;
            boolean z = pop && this.b.M().isEmpty() && fragment.isRemoving();
            for (Object obj2 : this.b.M()) {
                if (Intrinsics.areEqual(((Pair) obj2).getFirst(), fragment.getTag())) {
                    obj = obj2;
                    break;
                }
            }
            Pair pair = (Pair) obj;
            if (pair != null) {
                this.b.M().remove(pair);
            }
            if (!z && this.b.N(2)) {
                Objects.toString(fragment);
                Objects.toString(f0Var);
            }
            boolean z2 = pair != null && ((Boolean) pair.getSecond()).booleanValue();
            if (!pop && !z2 && f0Var == null) {
                throw new IllegalArgumentException(("The fragment " + fragment + " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
            }
            if (f0Var != null) {
                this.b.E(fragment, f0Var, this.a);
                if (z) {
                    if (this.b.N(2)) {
                        Objects.toString(fragment);
                        f0Var.toString();
                    }
                    this.a.j(f0Var, false);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.o
        public void onBackStackChangeStarted(Fragment fragment, boolean pop) {
            Object objPrevious;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (pop) {
                List list = (List) this.a.c().getValue();
                ListIterator listIterator = list.listIterator(list.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!Intrinsics.areEqual(((f0) objPrevious).getId(), fragment.getTag()));
                f0 f0Var = (f0) objPrevious;
                if (this.b.N(2)) {
                    Objects.toString(fragment);
                    Objects.toString(f0Var);
                }
                if (f0Var != null) {
                    this.a.k(f0Var);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.o
        public void onBackStackChanged() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 a;

        f(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.a = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.view.s0
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public a(@NotNull Context context, @NotNull FragmentManager fragmentManager, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.containerId = i;
        this.savedIds = new LinkedHashSet();
        this.pendingOps = new ArrayList();
        this.fragmentObserver = new b0() { // from class: y8.c
            @Override // androidx.view.b0
            public final void onStateChanged(e0 e0Var, u.a aVar) {
                androidx.navigation.fragment.a.J(this.a, e0Var, aVar);
            }
        };
        this.fragmentViewObserver = new Function1() { // from class: y8.d
            public final Object invoke(Object obj) {
                return androidx.navigation.fragment.a.K(this.a, (f0) obj);
            }
        };
    }

    static /* synthetic */ void A(a aVar, String str, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPendingOps");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        aVar.z(str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(String str, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        return Intrinsics.areEqual(pair.getFirst(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(f0 f0Var, n2 n2Var, a aVar, Fragment fragment) {
        for (f0 f0Var2 : (Iterable) n2Var.d().getValue()) {
            if (aVar.N(2)) {
                Objects.toString(f0Var2);
                Objects.toString(fragment);
            }
            n2Var.f(f0Var2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0035a D(CreationExtras creationExtras) {
        Intrinsics.checkNotNullParameter(creationExtras, "$this$initializer");
        return new C0035a();
    }

    private final void F(final f0 entry, final Fragment fragment) {
        fragment.getViewLifecycleOwnerLiveData().observe(fragment, new f(new Function1() { // from class: y8.g
            public final Object invoke(Object obj) {
                return androidx.navigation.fragment.a.G(this.a, fragment, entry, (e0) obj);
            }
        }));
        fragment.getLifecycle().a(this.fragmentObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(a aVar, Fragment fragment, f0 f0Var, e0 e0Var) {
        List<Pair<String, Boolean>> list = aVar.pendingOps;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Pair) it.next()).getFirst(), fragment.getTag())) {
                    z = true;
                    break;
                }
            }
        }
        if (e0Var != null && !z) {
            u lifecycle = fragment.getViewLifecycleOwner().getLifecycle();
            if (lifecycle.getCom.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String().isAtLeast(u.b.CREATED)) {
                lifecycle.a((d0) aVar.fragmentViewObserver.invoke(f0Var));
            }
        }
        return Unit.INSTANCE;
    }

    private final n0 I(f0 entry, y1 navOptions) {
        k1 destination = entry.getDestination();
        Intrinsics.checkNotNull(destination, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundleB = entry.b();
        String strF = ((c) destination).F();
        if (strF.charAt(0) == '.') {
            strF = this.context.getPackageName() + strF;
        }
        Fragment fragmentA = this.fragmentManager.D0().a(this.context.getClassLoader(), strF);
        Intrinsics.checkNotNullExpressionValue(fragmentA, "instantiate(...)");
        fragmentA.setArguments(bundleB);
        n0 n0VarR = this.fragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        int enterAnim = navOptions != null ? navOptions.getEnterAnim() : -1;
        int exitAnim = navOptions != null ? navOptions.getExitAnim() : -1;
        int popEnterAnim = navOptions != null ? navOptions.getPopEnterAnim() : -1;
        int popExitAnim = navOptions != null ? navOptions.getPopExitAnim() : -1;
        if (enterAnim != -1 || exitAnim != -1 || popEnterAnim != -1 || popExitAnim != -1) {
            if (enterAnim == -1) {
                enterAnim = 0;
            }
            if (exitAnim == -1) {
                exitAnim = 0;
            }
            if (popEnterAnim == -1) {
                popEnterAnim = 0;
            }
            n0VarR.y(enterAnim, exitAnim, popEnterAnim, popExitAnim != -1 ? popExitAnim : 0);
        }
        n0VarR.w(this.containerId, fragmentA, entry.getId());
        n0VarR.A(fragmentA);
        n0VarR.B(true);
        return n0VarR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(a aVar, e0 e0Var, u.a aVar2) {
        Intrinsics.checkNotNullParameter(e0Var, "source");
        Intrinsics.checkNotNullParameter(aVar2, "event");
        if (aVar2 == u.a.ON_DESTROY) {
            Fragment fragment = (Fragment) e0Var;
            Object obj = null;
            for (Object obj2 : (Iterable) aVar.d().d().getValue()) {
                if (Intrinsics.areEqual(((f0) obj2).getId(), fragment.getTag())) {
                    obj = obj2;
                }
            }
            f0 f0Var = (f0) obj;
            if (f0Var != null) {
                if (aVar.N(2)) {
                    f0Var.toString();
                    Objects.toString(e0Var);
                }
                aVar.d().f(f0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b0 K(final a aVar, final f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "entry");
        return new b0() { // from class: y8.f
            @Override // androidx.view.b0
            public final void onStateChanged(e0 e0Var, u.a aVar2) {
                androidx.navigation.fragment.a.L(this.a, f0Var, e0Var, aVar2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(a aVar, f0 f0Var, e0 e0Var, u.a aVar2) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        Intrinsics.checkNotNullParameter(aVar2, "event");
        if (aVar2 == u.a.ON_RESUME && ((List) aVar.d().c().getValue()).contains(f0Var)) {
            if (aVar.N(2)) {
                Objects.toString(f0Var);
                Objects.toString(e0Var);
            }
            aVar.d().f(f0Var);
        }
        if (aVar2 == u.a.ON_DESTROY) {
            if (aVar.N(2)) {
                Objects.toString(f0Var);
                Objects.toString(e0Var);
            }
            aVar.d().f(f0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean N(int level) {
        return Log.isLoggable("FragmentManager", level) || Log.isLoggable("FragmentNavigator", level);
    }

    private final void O(f0 entry, y1 navOptions, l2.a navigatorExtras) {
        boolean zIsEmpty = ((List) d().c().getValue()).isEmpty();
        if (navOptions != null && !zIsEmpty && navOptions.getRestoreState() && this.savedIds.remove(entry.getId())) {
            this.fragmentManager.A1(entry.getId());
            d().m(entry);
            return;
        }
        n0 n0VarI = I(entry, navOptions);
        if (!zIsEmpty) {
            f0 f0Var = (f0) CollectionsKt.lastOrNull((List) d().c().getValue());
            if (f0Var != null) {
                A(this, f0Var.getId(), false, false, 6, null);
            }
            A(this, entry.getId(), false, false, 6, null);
            n0VarI.i(entry.getId());
        }
        if (navigatorExtras instanceof d) {
            for (Map.Entry<View, String> entry2 : ((d) navigatorExtras).a().entrySet()) {
                n0VarI.h(entry2.getKey(), entry2.getValue());
            }
        }
        n0VarI.k();
        if (N(2)) {
            Objects.toString(entry);
        }
        d().m(entry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(n2 n2Var, a aVar, FragmentManager fragmentManager, Fragment fragment) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        List list = (List) n2Var.c().getValue();
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!Intrinsics.areEqual(((f0) objPrevious).getId(), fragment.getTag()));
        f0 f0Var = (f0) objPrevious;
        if (aVar.N(2)) {
            Objects.toString(fragment);
            Objects.toString(f0Var);
            Objects.toString(aVar.fragmentManager);
        }
        if (f0Var != null) {
            aVar.F(f0Var, fragment);
            aVar.E(fragment, f0Var, n2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Q(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        return (String) pair.getFirst();
    }

    private final void z(final String id, boolean isPop, boolean deduplicate) {
        if (deduplicate) {
            CollectionsKt.removeAll(this.pendingOps, new Function1() { // from class: y8.i
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(androidx.navigation.fragment.a.B(id, (Pair) obj));
                }
            });
        }
        this.pendingOps.add(TuplesKt.to(id, Boolean.valueOf(isPop)));
    }

    public final void E(@NotNull final Fragment fragment, @NotNull final f0 entry, @NotNull final n2 state) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(state, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
        w1 viewModelStore = fragment.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        z5.c cVar = new z5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(C0035a.class), new Function1() { // from class: y8.j
            public final Object invoke(Object obj) {
                return androidx.navigation.fragment.a.D((CreationExtras) obj);
            }
        });
        ((C0035a) new u1(viewModelStore, cVar.b(), CreationExtras.b.c).a(C0035a.class)).s(new WeakReference<>(new Function0() { // from class: y8.k
            public final Object invoke() {
                return androidx.navigation.fragment.a.C(entry, state, this, fragment);
            }
        }));
    }

    @Override // kotlin.l2
    @NotNull
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public c c() {
        return new c(this);
    }

    @NotNull
    public final List<Pair<String, Boolean>> M() {
        return this.pendingOps;
    }

    @Override // kotlin.l2
    public void g(@NotNull List<f0> entries, @Nullable y1 navOptions, @Nullable l2.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (this.fragmentManager.a1()) {
            return;
        }
        Iterator<f0> it = entries.iterator();
        while (it.hasNext()) {
            O(it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // kotlin.l2
    public void i(@NotNull final n2 state) {
        Intrinsics.checkNotNullParameter(state, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
        super.i(state);
        N(2);
        this.fragmentManager.l(new h0() { // from class: y8.e
            @Override // androidx.fragment.app.h0
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                androidx.navigation.fragment.a.P(state, this, fragmentManager, fragment);
            }
        });
        this.fragmentManager.m(new e(state, this));
    }

    @Override // kotlin.l2
    public void j(@NotNull f0 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (this.fragmentManager.a1()) {
            return;
        }
        n0 n0VarI = I(backStackEntry, null);
        List list = (List) d().c().getValue();
        if (list.size() > 1) {
            f0 f0Var = (f0) CollectionsKt.getOrNull(list, CollectionsKt.getLastIndex(list) - 1);
            if (f0Var != null) {
                A(this, f0Var.getId(), false, false, 6, null);
            }
            A(this, backStackEntry.getId(), true, false, 4, null);
            this.fragmentManager.l1(backStackEntry.getId(), 1);
            A(this, backStackEntry.getId(), false, false, 2, null);
            n0VarI.i(backStackEntry.getId());
        }
        n0VarI.k();
        d().g(backStackEntry);
    }

    @Override // kotlin.l2
    public void l(@NotNull Bundle savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        ArrayList<String> stringArrayList = savedState.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.savedIds.clear();
            CollectionsKt.addAll(this.savedIds, stringArrayList);
        }
    }

    @Override // kotlin.l2
    @Nullable
    public Bundle m() {
        if (this.savedIds.isEmpty()) {
            return null;
        }
        return t4.e.a(new Pair[]{TuplesKt.to("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.savedIds))});
    }

    @Override // kotlin.l2
    public void n(@NotNull f0 popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        if (this.fragmentManager.a1()) {
            return;
        }
        List list = (List) d().c().getValue();
        int iIndexOf = list.indexOf(popUpTo);
        List listSubList = list.subList(iIndexOf, list.size());
        f0 f0Var = (f0) CollectionsKt.first(list);
        f0 f0Var2 = (f0) CollectionsKt.getOrNull(list, iIndexOf - 1);
        if (f0Var2 != null) {
            A(this, f0Var2.getId(), false, false, 6, null);
        }
        List list2 = listSubList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            f0 f0Var3 = (f0) obj;
            if (SequencesKt.contains(SequencesKt.map(CollectionsKt.asSequence(this.pendingOps), new Function1() { // from class: y8.h
                public final Object invoke(Object obj2) {
                    return androidx.navigation.fragment.a.Q((Pair) obj2);
                }
            }), f0Var3.getId()) || !Intrinsics.areEqual(f0Var3.getId(), f0Var.getId())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            A(this, ((f0) it.next()).getId(), true, false, 4, null);
        }
        if (savedState) {
            for (f0 f0Var4 : CollectionsKt.reversed(list2)) {
                if (Intrinsics.areEqual(f0Var4, f0Var)) {
                    Objects.toString(f0Var4);
                } else {
                    this.fragmentManager.F1(f0Var4.getId());
                    this.savedIds.add(f0Var4.getId());
                }
            }
        } else {
            this.fragmentManager.l1(popUpTo.getId(), 1);
        }
        if (N(2)) {
            Objects.toString(popUpTo);
        }
        d().j(popUpTo, savedState);
    }
}
