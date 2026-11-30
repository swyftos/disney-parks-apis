package androidx.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.collection.m1;
import com.baidu.mapsdkplatform.comapi.d;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.serialization.KSerializer;
import p8.a;
import s8.b0;
import s8.h;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010)\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 a2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0001bB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u000b2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010 ¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J9\u0010)\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010%\u001a\u00020$2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0010H\u0007¢\u0006\u0004\b.\u0010/J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u000100H\u0086\u0002¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u00020$¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000e¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\u000b\"\b\b\u0000\u0010:*\u0002092\u0006\u00106\u001a\u00028\u0000¢\u0006\u0004\b;\u0010<J7\u0010A\u001a\u00020\u000b\"\u0004\b\u0000\u0010:2\f\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000=2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000e0?H\u0007¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u000eH\u0016¢\u0006\u0004\bC\u0010DJ\u001a\u0010F\u001a\u00020\u00102\b\u0010E\u001a\u0004\u0018\u000109H\u0096\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020$H\u0016¢\u0006\u0004\bH\u0010IR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR+\u0010S\u001a\u00020$2\u0006\u0010N\u001a\u00020$8G@BX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bO\u0010I\"\u0004\bP\u00105*\u0004\bQ\u0010RR!\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010T8GX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\bU\u0010V*\u0004\bW\u0010RR\u0014\u0010Y\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010DR/\u0010]\u001a\u0004\u0018\u00010\u000e2\b\u0010N\u001a\u0004\u0018\u00010\u000e8F@BX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bZ\u0010D\"\u0004\b[\u00108*\u0004\b\\\u0010RR\u001b\u0010`\u001a\u00020\u000e8GX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b^\u0010D*\u0004\b_\u0010R¨\u0006c"}, d2 = {"Landroidx/navigation/o1;", "Landroidx/navigation/k1;", "", "Landroidx/navigation/m2;", "navGraphNavigator", "<init>", "(Landroidx/navigation/m2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "route", "", "searchChildren", "searchParent", "lastVisited", "Landroidx/navigation/k1$b;", "U", "(Ljava/lang/String;ZZLandroidx/navigation/k1;)Landroidx/navigation/k1$b;", "Landroidx/navigation/i1;", "navDeepLinkRequest", "R", "(Landroidx/navigation/i1;ZZLandroidx/navigation/k1;)Landroidx/navigation/k1$b;", "v", "(Landroidx/navigation/i1;)Landroidx/navigation/k1$b;", "node", "G", "(Landroidx/navigation/k1;)V", "", "nodes", "H", "(Ljava/util/Collection;)V", "", "resId", "I", "(I)Landroidx/navigation/k1;", "matchingDest", "L", "(ILandroidx/navigation/k1;ZLandroidx/navigation/k1;)Landroidx/navigation/k1;", "J", "(Ljava/lang/String;)Landroidx/navigation/k1;", "searchParents", "K", "(Ljava/lang/String;Z)Landroidx/navigation/k1;", "", "iterator", "()Ljava/util/Iterator;", "startDestId", "W", "(I)V", "startDestRoute", "Z", "(Ljava/lang/String;)V", "", "T", "X", "(Ljava/lang/Object;)V", "Lkotlinx/serialization/KSerializer;", "serializer", "Lkotlin/Function1;", "parseRoute", "a0", "(Lkotlinx/serialization/KSerializer;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ls8/b0;", "h", "Ls8/b0;", "impl", "<set-?>", "P", "b0", "getStartDestinationId$delegate", "(Landroidx/navigation/o1;)Ljava/lang/Object;", "startDestinationId", "Landroidx/collection/m1;", "N", "()Landroidx/collection/m1;", "getNodes$delegate", "n", "displayName", "Q", "setStartDestinationRoute", "getStartDestinationRoute$delegate", "startDestinationRoute", "O", "getStartDestDisplayName$delegate", "startDestDisplayName", "i", "a", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavGraph.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraph.android.kt\nandroidx/navigation/NavGraph\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 SparseArray.kt\nandroidx/collection/SparseArrayKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,304:1\n233#2,3:305\n22#3:308\n62#3,4:311\n1228#4,2:309\n*S KotlinDebug\n*F\n+ 1 NavGraph.android.kt\nandroidx/navigation/NavGraph\n*L\n49#1:305,3\n263#1:308\n270#1:311,4\n265#1:309,2\n*E\n"})
public class o1 extends k1 implements Iterable<k1>, KMappedMarker {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final b0 impl;

    /* JADX INFO: renamed from: androidx.navigation.o1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/navigation/o1$a;", "", "<init>", "()V", "Landroidx/navigation/o1;", "Landroidx/navigation/k1;", d.a, "(Landroidx/navigation/o1;)Landroidx/navigation/k1;", "Lkotlin/sequences/Sequence;", "b", "(Landroidx/navigation/o1;)Lkotlin/sequences/Sequence;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k1 c(k1 k1Var) {
            Intrinsics.checkNotNullParameter(k1Var, "it");
            if (!(k1Var instanceof o1)) {
                return null;
            }
            o1 o1Var = (o1) k1Var;
            return o1Var.I(o1Var.P());
        }

        public final Sequence<k1> b(o1 o1Var) {
            Intrinsics.checkNotNullParameter(o1Var, "<this>");
            return SequencesKt.generateSequence(o1Var, new Function1() { // from class: androidx.navigation.n1
                public final Object invoke(Object obj) {
                    return o1.Companion.c((k1) obj);
                }
            });
        }

        @JvmStatic
        public final k1 d(o1 o1Var) {
            Intrinsics.checkNotNullParameter(o1Var, "<this>");
            return (k1) SequencesKt.last(b(o1Var));
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(m2<? extends o1> m2Var) {
        super(m2Var);
        Intrinsics.checkNotNullParameter(m2Var, "navGraphNavigator");
        this.impl = new b0(this);
    }

    private final void b0(int i) {
        this.impl.z(i);
    }

    public final void G(k1 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.impl.b(node);
    }

    public final void H(Collection<? extends k1> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.impl.c(nodes);
    }

    public final k1 I(int resId) {
        return this.impl.d(resId);
    }

    public final k1 J(String route) {
        return this.impl.e(route);
    }

    public final k1 K(String route, boolean searchParents) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.impl.f(route, searchParents);
    }

    public final k1 L(int resId, k1 lastVisited, boolean searchChildren, k1 matchingDest) {
        return this.impl.g(resId, lastVisited, searchChildren, matchingDest);
    }

    public final m1<k1> N() {
        return this.impl.j();
    }

    public final String O() {
        return this.impl.k();
    }

    public final int P() {
        return this.impl.n();
    }

    public final String Q() {
        return this.impl.getStartDestinationRoute();
    }

    public final k1.b R(i1 navDeepLinkRequest, boolean searchChildren, boolean searchParent, k1 lastVisited) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        Intrinsics.checkNotNullParameter(lastVisited, "lastVisited");
        return this.impl.r(super.v(navDeepLinkRequest), navDeepLinkRequest, searchChildren, searchParent, lastVisited);
    }

    public final k1.b U(String route, boolean searchChildren, boolean searchParent, k1 lastVisited) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(lastVisited, "lastVisited");
        return this.impl.s(route, searchChildren, searchParent, lastVisited);
    }

    public final void W(int startDestId) {
        this.impl.v(startDestId);
    }

    public final /* synthetic */ void X(Object startDestRoute) {
        Intrinsics.checkNotNullParameter(startDestRoute, "startDestRoute");
        this.impl.w(startDestRoute);
    }

    public final void Z(String startDestRoute) {
        Intrinsics.checkNotNullParameter(startDestRoute, "startDestRoute");
        this.impl.x(startDestRoute);
    }

    public final <T> void a0(KSerializer<T> serializer, Function1<? super k1, String> parseRoute) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(parseRoute, "parseRoute");
        this.impl.y(serializer, parseRoute);
    }

    @Override // androidx.view.k1
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && (other instanceof o1) && super.equals(other)) {
            o1 o1Var = (o1) other;
            if (N().p() == o1Var.N().p() && P() == o1Var.P()) {
                for (k1 k1Var : SequencesKt.asSequence(androidx.collection.o1.b(N()))) {
                    if (!Intrinsics.areEqual(k1Var, o1Var.N().e(k1Var.o()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.view.k1
    public int hashCode() {
        int iP = P();
        m1<k1> m1VarN = N();
        int iP2 = m1VarN.p();
        for (int i = 0; i < iP2; i++) {
            iP = (((iP * 31) + m1VarN.l(i)) * 31) + ((k1) m1VarN.r(i)).hashCode();
        }
        return iP;
    }

    @Override // java.lang.Iterable
    public final Iterator<k1> iterator() {
        return this.impl.p();
    }

    @Override // androidx.view.k1
    public String n() {
        return this.impl.i(super.n());
    }

    @Override // androidx.view.k1
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        k1 k1VarJ = J(Q());
        if (k1VarJ == null) {
            k1VarJ = I(P());
        }
        sb.append(" startDestination=");
        if (k1VarJ != null) {
            sb.append("{");
            sb.append(k1VarJ.toString());
            sb.append("}");
        } else if (Q() != null) {
            sb.append(Q());
        } else if (this.impl.getStartDestIdName() != null) {
            sb.append(this.impl.getStartDestIdName());
        } else {
            sb.append("0x" + Integer.toHexString(this.impl.getStartDestId()));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // androidx.view.k1
    public k1.b v(i1 navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        return this.impl.q(super.v(navDeepLinkRequest), navDeepLinkRequest);
    }

    @Override // androidx.view.k1
    public void x(Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        super.x(context, attrs);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, a.v);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        b0(typedArrayObtainAttributes.getResourceId(a.w, 0));
        this.impl.t(k1.INSTANCE.d(new h(context), this.impl.getStartDestId()));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }
}
