package androidx.view.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h0;
import androidx.fragment.app.m0;
import androidx.lifecycle.b0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s0;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.view.f0;
import androidx.view.k1;
import androidx.view.m2;
import androidx.view.o2;
import androidx.view.y1;
import com.baidu.platform.comapi.map.MapBundleKey;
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
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.StateFlow;
import t5.a;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 W2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004XYZ[B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J'\u0010+\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b)\u0010*J\u001f\u0010.\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\fH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0002H\u0016¢\u0006\u0004\b0\u00101J1\u00105\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u000103H\u0017¢\u0006\u0004\b5\u00106J1\u0010\u001a\u001a\u00020\u00132\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000f072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u00109J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u000fH\u0016¢\u0006\u0004\b;\u0010<J\u0011\u0010=\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010-\u001a\u000203H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010AR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010BR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001f0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR,\u0010I\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f0H0G8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR \u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020M0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f070S8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bT\u0010U¨\u0006\\"}, d2 = {"Landroidx/navigation/fragment/m;", "Landroidx/navigation/m2;", "Landroidx/navigation/fragment/m$c;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "containerId", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V", MapBundleKey.MapObjKey.OBJ_LEVEL, "", "isLoggingEnabled", "(I)Z", "Landroidx/navigation/f0;", "entry", "Landroidx/fragment/app/Fragment;", "fragment", "", "attachObservers", "(Landroidx/navigation/f0;Landroidx/fragment/app/Fragment;)V", "Landroidx/navigation/y1;", "navOptions", "Landroidx/navigation/m2$a;", "navigatorExtras", "navigate", "(Landroidx/navigation/f0;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)V", "Landroidx/fragment/app/m0;", "createFragmentTransaction", "(Landroidx/navigation/f0;Landroidx/navigation/y1;)Landroidx/fragment/app/m0;", "", "id", "isPop", "deduplicate", "addPendingOps", "(Ljava/lang/String;ZZ)V", "Landroidx/navigation/o2;", "state", "onAttach", "(Landroidx/navigation/o2;)V", "attachClearViewModel$navigation_fragment_release", "(Landroidx/fragment/app/Fragment;Landroidx/navigation/f0;Landroidx/navigation/o2;)V", "attachClearViewModel", "popUpTo", "savedState", "popBackStack", "(Landroidx/navigation/f0;Z)V", "createDestination", "()Landroidx/navigation/fragment/m$c;", "className", "Landroid/os/Bundle;", "args", "instantiateFragment", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/fragment/app/Fragment;", "", "entries", "(Ljava/util/List;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)V", "backStackEntry", "onLaunchSingleTop", "(Landroidx/navigation/f0;)V", "onSaveState", "()Landroid/os/Bundle;", "onRestoreState", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "Landroidx/fragment/app/FragmentManager;", "I", "", "savedIds", "Ljava/util/Set;", "", "Lkotlin/Pair;", "pendingOps", "Ljava/util/List;", "getPendingOps$navigation_fragment_release", "()Ljava/util/List;", "Landroidx/lifecycle/b0;", "fragmentObserver", "Landroidx/lifecycle/b0;", "Lkotlin/Function1;", "fragmentViewObserver", "Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/flow/StateFlow;", "getBackStack$navigation_fragment_release", "()Lkotlinx/coroutines/flow/StateFlow;", "backStack", "Companion", "c", com.baidu.mapsdkplatform.comapi.d.a, "b", "a", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@m2.b("fragment")
@SourceDebugExtension({"SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,712:1\n32#2:713\n69#2,2:714\n774#3:716\n865#3,2:717\n1863#3,2:719\n528#3,7:721\n543#3,6:728\n1755#3,3:734\n1863#3,2:737\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator\n*L\n268#1:713\n268#1:714,2\n314#1:716\n314#1:717,2\n322#1:719,2\n99#1:721,7\n148#1:728,6\n247#1:734,3\n273#1:737,2\n*E\n"})
public class m extends m2<c> {
    private static final b Companion = new b(null);
    private static final String KEY_SAVED_IDS = "androidx-nav-fragment:navigator:savedIds";
    private static final String TAG = "FragmentNavigator";
    private final int containerId;
    private final Context context;
    private final FragmentManager fragmentManager;
    private final b0 fragmentObserver;
    private final Function1<f0, b0> fragmentViewObserver;
    private final List<Pair<String, Boolean>> pendingOps;
    private final Set<String> savedIds;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/navigation/fragment/m$a;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "onCleared", "Ljava/lang/ref/WeakReference;", "Lkotlin/Function0;", "a", "Ljava/lang/ref/WeakReference;", "E", "()Ljava/lang/ref/WeakReference;", "F", "(Ljava/lang/ref/WeakReference;)V", "completeTransition", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends r1 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public WeakReference<Function0<Unit>> completeTransition;

        public final WeakReference<Function0<Unit>> E() {
            WeakReference<Function0<Unit>> weakReference = this.completeTransition;
            if (weakReference != null) {
                return weakReference;
            }
            Intrinsics.throwUninitializedPropertyAccessException("completeTransition");
            return null;
        }

        public final void F(WeakReference<Function0<Unit>> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            this.completeTransition = weakReference;
        }

        protected void onCleared() {
            super.onCleared();
            Function0<Unit> function0 = E().get();
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/navigation/fragment/m$b;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "KEY_SAVED_IDS", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, d2 = {"Landroidx/navigation/fragment/m$c;", "Landroidx/navigation/k1;", "Landroidx/navigation/m2;", "fragmentNavigator", "<init>", "(Landroidx/navigation/m2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "className", "H", "(Ljava/lang/String;)Landroidx/navigation/fragment/m$c;", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "h", "Ljava/lang/String;", "_className", "G", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$Destination\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,712:1\n233#2,3:713\n1#3:716\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$Destination\n*L\n570#1:713,3\n*E\n"})
    public static class c extends k1 {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private String _className;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(m2<? extends c> m2Var) {
            super(m2Var);
            Intrinsics.checkNotNullParameter(m2Var, "fragmentNavigator");
        }

        public final String G() {
            String str = this._className;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        public final c H(String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this._className = className;
            return this;
        }

        @Override // androidx.view.k1
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return other != null && (other instanceof c) && super.equals(other) && Intrinsics.areEqual(this._className, ((c) other)._className);
        }

        @Override // androidx.view.k1
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this._className;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.view.k1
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

        @Override // androidx.view.k1
        public void x(Context context, AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            super.x(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, r.c);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(r.d);
            if (string != null) {
                H(string);
            }
            Unit unit = Unit.INSTANCE;
            typedArrayObtainAttributes.recycle();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/navigation/fragment/m$d;", "Landroidx/navigation/m2$a;", "", "Landroid/view/View;", "", "a", "()Ljava/util/Map;", "sharedElements", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements m2.a {
        public final Map<View, String> a() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"androidx/navigation/fragment/m$e", "Landroidx/fragment/app/FragmentManager$o;", "", "onBackStackChanged", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "pop", "onBackStackChangeStarted", "(Landroidx/fragment/app/Fragment;Z)V", "onBackStackChangeCommitted", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$onAttach$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,712:1\n543#2,6:713\n543#2,6:720\n295#2,2:726\n1#3:719\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$onAttach$2\n*L\n174#1:713,6\n188#1:720,6\n195#1:726,2\n*E\n"})
    public static final class e implements FragmentManager.o {
        final /* synthetic */ o2 a;
        final /* synthetic */ m b;

        e(o2 o2Var, m mVar) {
            this.a = o2Var;
            this.b = mVar;
        }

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
            boolean z = pop && this.b.getPendingOps$navigation_fragment_release().isEmpty() && fragment.isRemoving();
            for (Object obj2 : this.b.getPendingOps$navigation_fragment_release()) {
                if (Intrinsics.areEqual(((Pair) obj2).getFirst(), fragment.getTag())) {
                    obj = obj2;
                    break;
                }
            }
            Pair pair = (Pair) obj;
            if (pair != null) {
                this.b.getPendingOps$navigation_fragment_release().remove(pair);
            }
            if (!z && this.b.isLoggingEnabled(2)) {
                Objects.toString(fragment);
                Objects.toString(f0Var);
            }
            boolean z2 = pair != null && ((Boolean) pair.getSecond()).booleanValue();
            if (!pop && !z2 && f0Var == null) {
                throw new IllegalArgumentException(("The fragment " + fragment + " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
            }
            if (f0Var != null) {
                this.b.attachClearViewModel$navigation_fragment_release(fragment, f0Var, this.a);
                if (z) {
                    if (this.b.isLoggingEnabled(2)) {
                        Objects.toString(fragment);
                        f0Var.toString();
                    }
                    this.a.j(f0Var, false);
                }
            }
        }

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
                if (this.b.isLoggingEnabled(2)) {
                    Objects.toString(fragment);
                    Objects.toString(f0Var);
                }
                if (f0Var != null) {
                    this.a.k(f0Var);
                }
            }
        }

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

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public m(Context context, FragmentManager fragmentManager, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.containerId = i;
        this.savedIds = new LinkedHashSet();
        this.pendingOps = new ArrayList();
        this.fragmentObserver = new b0() { // from class: androidx.navigation.fragment.d
            public final void onStateChanged(e0 e0Var, u.a aVar) {
                m.fragmentObserver$lambda$1(this.a, e0Var, aVar);
            }
        };
        this.fragmentViewObserver = new Function1() { // from class: androidx.navigation.fragment.e
            public final Object invoke(Object obj) {
                return m.fragmentViewObserver$lambda$3(this.a, (f0) obj);
            }
        };
    }

    private final void addPendingOps(final String id, boolean isPop, boolean deduplicate) {
        if (deduplicate) {
            CollectionsKt.removeAll(this.pendingOps, new Function1() { // from class: androidx.navigation.fragment.j
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(m.addPendingOps$lambda$16(id, (Pair) obj));
                }
            });
        }
        this.pendingOps.add(TuplesKt.to(id, Boolean.valueOf(isPop)));
    }

    static /* synthetic */ void addPendingOps$default(m mVar, String str, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPendingOps");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        mVar.addPendingOps(str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addPendingOps$lambda$16(String str, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        return Intrinsics.areEqual(pair.getFirst(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attachClearViewModel$lambda$12(f0 f0Var, o2 o2Var, m mVar, Fragment fragment) {
        for (f0 f0Var2 : (Iterable) o2Var.d().getValue()) {
            if (mVar.isLoggingEnabled(2)) {
                Objects.toString(f0Var2);
                Objects.toString(fragment);
            }
            o2Var.f(f0Var2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a attachClearViewModel$lambda$9$lambda$8(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        return new a();
    }

    private final void attachObservers(final f0 entry, final Fragment fragment) {
        fragment.getViewLifecycleOwnerLiveData().observe(fragment, new f(new Function1() { // from class: androidx.navigation.fragment.g
            public final Object invoke(Object obj) {
                return m.attachObservers$lambda$7(this.a, fragment, entry, (e0) obj);
            }
        }));
        fragment.getLifecycle().a(this.fragmentObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attachObservers$lambda$7(m mVar, Fragment fragment, f0 f0Var, e0 e0Var) {
        List<Pair<String, Boolean>> list = mVar.pendingOps;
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
            if (lifecycle.b().isAtLeast(u.b.CREATED)) {
                lifecycle.a((d0) mVar.fragmentViewObserver.invoke(f0Var));
            }
        }
        return Unit.INSTANCE;
    }

    private final m0 createFragmentTransaction(f0 entry, y1 navOptions) {
        k1 destination = entry.getDestination();
        Intrinsics.checkNotNull(destination, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundleB = entry.b();
        String strG = ((c) destination).G();
        if (strG.charAt(0) == '.') {
            strG = this.context.getPackageName() + strG;
        }
        Fragment fragmentA = this.fragmentManager.C0().a(this.context.getClassLoader(), strG);
        Intrinsics.checkNotNullExpressionValue(fragmentA, "instantiate(...)");
        fragmentA.setArguments(bundleB);
        m0 m0VarR = this.fragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(m0VarR, "beginTransaction(...)");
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
            m0VarR.x(enterAnim, exitAnim, popEnterAnim, popExitAnim != -1 ? popExitAnim : 0);
        }
        m0VarR.w(this.containerId, fragmentA, entry.getId());
        m0VarR.z(fragmentA);
        m0VarR.A(true);
        return m0VarR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fragmentObserver$lambda$1(m mVar, e0 e0Var, u.a aVar) {
        Intrinsics.checkNotNullParameter(e0Var, "source");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar == u.a.ON_DESTROY) {
            Fragment fragment = (Fragment) e0Var;
            Object obj = null;
            for (Object obj2 : (Iterable) mVar.getState().d().getValue()) {
                if (Intrinsics.areEqual(((f0) obj2).getId(), fragment.getTag())) {
                    obj = obj2;
                }
            }
            f0 f0Var = (f0) obj;
            if (f0Var != null) {
                if (mVar.isLoggingEnabled(2)) {
                    f0Var.toString();
                    Objects.toString(e0Var);
                }
                mVar.getState().f(f0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b0 fragmentViewObserver$lambda$3(final m mVar, final f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "entry");
        return new b0() { // from class: androidx.navigation.fragment.f
            public final void onStateChanged(e0 e0Var, u.a aVar) {
                m.fragmentViewObserver$lambda$3$lambda$2(this.a, f0Var, e0Var, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fragmentViewObserver$lambda$3$lambda$2(m mVar, f0 f0Var, e0 e0Var, u.a aVar) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar == u.a.ON_RESUME && ((List) mVar.getState().c().getValue()).contains(f0Var)) {
            if (mVar.isLoggingEnabled(2)) {
                Objects.toString(f0Var);
                Objects.toString(e0Var);
            }
            mVar.getState().f(f0Var);
        }
        if (aVar == u.a.ON_DESTROY) {
            if (mVar.isLoggingEnabled(2)) {
                Objects.toString(f0Var);
                Objects.toString(e0Var);
            }
            mVar.getState().f(f0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isLoggingEnabled(int level) {
        return Log.isLoggable("FragmentManager", level) || Log.isLoggable(TAG, level);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttach$lambda$5(o2 o2Var, m mVar, FragmentManager fragmentManager, Fragment fragment) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        List list = (List) o2Var.c().getValue();
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!Intrinsics.areEqual(((f0) objPrevious).getId(), fragment.getTag()));
        f0 f0Var = (f0) objPrevious;
        if (mVar.isLoggingEnabled(2)) {
            Objects.toString(fragment);
            Objects.toString(f0Var);
            Objects.toString(mVar.fragmentManager);
        }
        if (f0Var != null) {
            mVar.attachObservers(f0Var, fragment);
            mVar.attachClearViewModel$navigation_fragment_release(fragment, f0Var, o2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String popBackStack$lambda$14$lambda$13(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        return (String) pair.getFirst();
    }

    public final void attachClearViewModel$navigation_fragment_release(final Fragment fragment, final f0 entry, final o2 state) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(state, "state");
        w1 viewModelStore = fragment.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(a.class), new Function1() { // from class: androidx.navigation.fragment.k
            public final Object invoke(Object obj) {
                return m.attachClearViewModel$lambda$9$lambda$8((a) obj);
            }
        });
        ((a) new u1(viewModelStore, cVar.b(), t5.a.b.c).a(a.class)).F(new WeakReference<>(new Function0() { // from class: androidx.navigation.fragment.l
            public final Object invoke() {
                return m.attachClearViewModel$lambda$12(entry, state, this, fragment);
            }
        }));
    }

    public final StateFlow<List<f0>> getBackStack$navigation_fragment_release() {
        return getState().c();
    }

    public final List<Pair<String, Boolean>> getPendingOps$navigation_fragment_release() {
        return this.pendingOps;
    }

    @Deprecated(message = "Set a custom {@link androidx.fragment.app.FragmentFactory} via\n      {@link FragmentManager#setFragmentFactory(FragmentFactory)} to control\n      instantiation of Fragments.")
    public Fragment instantiateFragment(Context context, FragmentManager fragmentManager, String className, Bundle args) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(className, "className");
        Fragment fragmentA = fragmentManager.C0().a(context.getClassLoader(), className);
        Intrinsics.checkNotNullExpressionValue(fragmentA, "instantiate(...)");
        return fragmentA;
    }

    @Override // androidx.view.m2
    public void navigate(List<f0> entries, y1 navOptions, m2.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (this.fragmentManager.Z0()) {
            return;
        }
        Iterator<f0> it = entries.iterator();
        while (it.hasNext()) {
            navigate(it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // androidx.view.m2
    public void onAttach(final o2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onAttach(state);
        isLoggingEnabled(2);
        this.fragmentManager.l(new h0() { // from class: androidx.navigation.fragment.i
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                m.onAttach$lambda$5(state, this, fragmentManager, fragment);
            }
        });
        this.fragmentManager.m(new e(state, this));
    }

    @Override // androidx.view.m2
    public void onLaunchSingleTop(f0 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (this.fragmentManager.Z0()) {
            return;
        }
        m0 m0VarCreateFragmentTransaction = createFragmentTransaction(backStackEntry, null);
        List list = (List) getState().c().getValue();
        if (list.size() > 1) {
            f0 f0Var = (f0) CollectionsKt.getOrNull(list, CollectionsKt.getLastIndex(list) - 1);
            if (f0Var != null) {
                addPendingOps$default(this, f0Var.getId(), false, false, 6, null);
            }
            addPendingOps$default(this, backStackEntry.getId(), true, false, 4, null);
            this.fragmentManager.k1(backStackEntry.getId(), 1);
            addPendingOps$default(this, backStackEntry.getId(), false, false, 2, null);
            m0VarCreateFragmentTransaction.i(backStackEntry.getId());
        }
        m0VarCreateFragmentTransaction.k();
        getState().g(backStackEntry);
    }

    @Override // androidx.view.m2
    public void onRestoreState(Bundle savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        ArrayList<String> stringArrayList = savedState.getStringArrayList(KEY_SAVED_IDS);
        if (stringArrayList != null) {
            this.savedIds.clear();
            CollectionsKt.addAll(this.savedIds, stringArrayList);
        }
    }

    @Override // androidx.view.m2
    public Bundle onSaveState() {
        if (this.savedIds.isEmpty()) {
            return null;
        }
        return p4.e.a(new Pair[]{TuplesKt.to(KEY_SAVED_IDS, new ArrayList(this.savedIds))});
    }

    @Override // androidx.view.m2
    public void popBackStack(f0 popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        if (this.fragmentManager.Z0()) {
            return;
        }
        List list = (List) getState().c().getValue();
        int iIndexOf = list.indexOf(popUpTo);
        List listSubList = list.subList(iIndexOf, list.size());
        f0 f0Var = (f0) CollectionsKt.first(list);
        f0 f0Var2 = (f0) CollectionsKt.getOrNull(list, iIndexOf - 1);
        if (f0Var2 != null) {
            addPendingOps$default(this, f0Var2.getId(), false, false, 6, null);
        }
        List list2 = listSubList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            f0 f0Var3 = (f0) obj;
            if (SequencesKt.contains(SequencesKt.map(CollectionsKt.asSequence(this.pendingOps), new Function1() { // from class: androidx.navigation.fragment.h
                public final Object invoke(Object obj2) {
                    return m.popBackStack$lambda$14$lambda$13((Pair) obj2);
                }
            }), f0Var3.getId()) || !Intrinsics.areEqual(f0Var3.getId(), f0Var.getId())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            addPendingOps$default(this, ((f0) it.next()).getId(), true, false, 4, null);
        }
        if (savedState) {
            for (f0 f0Var4 : CollectionsKt.reversed(list2)) {
                if (Intrinsics.areEqual(f0Var4, f0Var)) {
                    Objects.toString(f0Var4);
                } else {
                    this.fragmentManager.E1(f0Var4.getId());
                    this.savedIds.add(f0Var4.getId());
                }
            }
        } else {
            this.fragmentManager.k1(popUpTo.getId(), 1);
        }
        if (isLoggingEnabled(2)) {
            Objects.toString(popUpTo);
        }
        getState().j(popUpTo, savedState);
    }

    @Override // androidx.view.m2
    public c createDestination() {
        return new c(this);
    }

    private final void navigate(f0 entry, y1 navOptions, m2.a navigatorExtras) {
        boolean zIsEmpty = ((List) getState().c().getValue()).isEmpty();
        if (navOptions != null && !zIsEmpty && navOptions.getRestoreState() && this.savedIds.remove(entry.getId())) {
            this.fragmentManager.z1(entry.getId());
            getState().m(entry);
            return;
        }
        m0 m0VarCreateFragmentTransaction = createFragmentTransaction(entry, navOptions);
        if (!zIsEmpty) {
            f0 f0Var = (f0) CollectionsKt.lastOrNull((List) getState().c().getValue());
            if (f0Var != null) {
                addPendingOps$default(this, f0Var.getId(), false, false, 6, null);
            }
            addPendingOps$default(this, entry.getId(), false, false, 6, null);
            m0VarCreateFragmentTransaction.i(entry.getId());
        }
        if (navigatorExtras instanceof d) {
            for (Map.Entry<View, String> entry2 : ((d) navigatorExtras).a().entrySet()) {
                m0VarCreateFragmentTransaction.h(entry2.getKey(), entry2.getValue());
            }
        }
        m0VarCreateFragmentTransaction.k();
        if (isLoggingEnabled(2)) {
            Objects.toString(entry);
        }
        getState().m(entry);
    }
}
