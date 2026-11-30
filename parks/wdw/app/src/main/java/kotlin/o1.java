package kotlin;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.collection.m1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v8.a;
import z8.b0;
import z8.h;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010)\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 `2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0001aB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u000b2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010 ¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J9\u0010)\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010%\u001a\u00020$2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0010H\u0007¢\u0006\u0004\b.\u0010/J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u000100H\u0086\u0002¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u00020$¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000e¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u000b\"\b\b\u0000\u0010:*\u0002092\u0006\u00106\u001a\u00028\u0000¢\u0006\u0004\b:\u0010;J7\u0010@\u001a\u00020\u000b\"\u0004\b\u0000\u0010:2\f\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000<2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000e0>H\u0007¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010CJ\u001a\u0010E\u001a\u00020\u00102\b\u0010D\u001a\u0004\u0018\u000109H\u0096\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020$H\u0016¢\u0006\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR+\u0010R\u001a\u00020$2\u0006\u0010M\u001a\u00020$8G@BX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bN\u0010H\"\u0004\bO\u00105*\u0004\bP\u0010QR!\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010S8GX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\bT\u0010U*\u0004\bV\u0010QR\u0014\u0010X\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010CR/\u0010\\\u001a\u0004\u0018\u00010\u000e2\b\u0010M\u001a\u0004\u0018\u00010\u000e8F@BX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bY\u0010C\"\u0004\bZ\u00108*\u0004\b[\u0010QR\u001b\u0010_\u001a\u00020\u000e8GX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b]\u0010C*\u0004\b^\u0010Q¨\u0006b"}, d2 = {"Lu8/o1;", "Lu8/k1;", ResidentOffersDataFactory.EMPTY_STRING, "Lu8/l2;", "navGraphNavigator", "<init>", "(Lu8/l2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", ResidentOffersDataFactory.EMPTY_STRING, "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", ResidentOffersDataFactory.EMPTY_STRING, "route", ResidentOffersDataFactory.EMPTY_STRING, "searchChildren", "searchParent", "lastVisited", "Lu8/k1$b;", "R", "(Ljava/lang/String;ZZLu8/k1;)Lu8/k1$b;", "Lu8/i1;", "navDeepLinkRequest", "P", "(Lu8/i1;ZZLu8/k1;)Lu8/k1$b;", "v", "(Lu8/i1;)Lu8/k1$b;", "node", "F", "(Lu8/k1;)V", ResidentOffersDataFactory.EMPTY_STRING, "nodes", "G", "(Ljava/util/Collection;)V", ResidentOffersDataFactory.EMPTY_STRING, "resId", "H", "(I)Lu8/k1;", "matchingDest", "K", "(ILu8/k1;ZLu8/k1;)Lu8/k1;", "I", "(Ljava/lang/String;)Lu8/k1;", "searchParents", "J", "(Ljava/lang/String;Z)Lu8/k1;", ResidentOffersDataFactory.EMPTY_STRING, "iterator", "()Ljava/util/Iterator;", "startDestId", "S", "(I)V", "startDestRoute", "W", "(Ljava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "T", "(Ljava/lang/Object;)V", "Lkotlinx/serialization/KSerializer;", "serializer", "Lkotlin/Function1;", "parseRoute", "X", "(Lkotlinx/serialization/KSerializer;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lz8/b0;", "h", "Lz8/b0;", "impl", "<set-?>", "N", "Y", "getStartDestinationId$delegate", "(Lu8/o1;)Ljava/lang/Object;", "startDestinationId", "Landroidx/collection/m1;", "L", "()Landroidx/collection/m1;", "getNodes$delegate", "o", "displayName", "O", "setStartDestinationRoute", "getStartDestinationRoute$delegate", "startDestinationRoute", "M", "getStartDestDisplayName$delegate", "startDestDisplayName", "i", "a", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavGraph.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraph.android.kt\nandroidx/navigation/NavGraph\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 SparseArray.kt\nandroidx/collection/SparseArrayKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,304:1\n233#2,3:305\n22#3:308\n62#3,4:311\n1228#4,2:309\n*S KotlinDebug\n*F\n+ 1 NavGraph.android.kt\nandroidx/navigation/NavGraph\n*L\n49#1:305,3\n263#1:308\n270#1:311,4\n265#1:309,2\n*E\n"})
public class o1 extends k1 implements Iterable<k1>, KMappedMarker {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final b0 impl;

    /* JADX INFO: renamed from: u8.o1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lu8/o1$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lu8/o1;", "Lu8/k1;", "d", "(Lu8/o1;)Lu8/k1;", "Lkotlin/sequences/Sequence;", "b", "(Lu8/o1;)Lkotlin/sequences/Sequence;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
            return o1Var.H(o1Var.N());
        }

        @NotNull
        public final Sequence<k1> b(@NotNull o1 o1Var) {
            Intrinsics.checkNotNullParameter(o1Var, "<this>");
            return SequencesKt.generateSequence(o1Var, new Function1() { // from class: u8.n1
                public final Object invoke(Object obj) {
                    return o1.Companion.c((k1) obj);
                }
            });
        }

        @JvmStatic
        @NotNull
        public final k1 d(@NotNull o1 o1Var) {
            Intrinsics.checkNotNullParameter(o1Var, "<this>");
            return (k1) SequencesKt.last(b(o1Var));
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(@NotNull l2<? extends o1> l2Var) {
        super(l2Var);
        Intrinsics.checkNotNullParameter(l2Var, "navGraphNavigator");
        this.impl = new b0(this);
    }

    private final void Y(int i) {
        this.impl.z(i);
    }

    public final void F(@NotNull k1 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.impl.b(node);
    }

    public final void G(@NotNull Collection<? extends k1> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.impl.c(nodes);
    }

    @Nullable
    public final k1 H(int resId) {
        return this.impl.d(resId);
    }

    @Nullable
    public final k1 I(@Nullable String route) {
        return this.impl.e(route);
    }

    @Nullable
    public final k1 J(@NotNull String route, boolean searchParents) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.impl.f(route, searchParents);
    }

    @Nullable
    public final k1 K(int resId, @Nullable k1 lastVisited, boolean searchChildren, @Nullable k1 matchingDest) {
        return this.impl.g(resId, lastVisited, searchChildren, matchingDest);
    }

    @NotNull
    public final m1<k1> L() {
        return this.impl.j();
    }

    @NotNull
    public final String M() {
        return this.impl.k();
    }

    public final int N() {
        return this.impl.n();
    }

    @Nullable
    public final String O() {
        return this.impl.getStartDestinationRoute();
    }

    @Nullable
    public final k1.b P(@NotNull i1 navDeepLinkRequest, boolean searchChildren, boolean searchParent, @NotNull k1 lastVisited) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        Intrinsics.checkNotNullParameter(lastVisited, "lastVisited");
        return this.impl.r(super.v(navDeepLinkRequest), navDeepLinkRequest, searchChildren, searchParent, lastVisited);
    }

    @Nullable
    public final k1.b R(@NotNull String route, boolean searchChildren, boolean searchParent, @NotNull k1 lastVisited) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(lastVisited, "lastVisited");
        return this.impl.s(route, searchChildren, searchParent, lastVisited);
    }

    public final void S(int startDestId) {
        this.impl.v(startDestId);
    }

    public final /* synthetic */ void T(Object startDestRoute) {
        Intrinsics.checkNotNullParameter(startDestRoute, "startDestRoute");
        this.impl.w(startDestRoute);
    }

    public final void W(@NotNull String startDestRoute) {
        Intrinsics.checkNotNullParameter(startDestRoute, "startDestRoute");
        this.impl.x(startDestRoute);
    }

    public final <T> void X(@NotNull KSerializer<T> serializer, @NotNull Function1<? super k1, String> parseRoute) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(parseRoute, "parseRoute");
        this.impl.y(serializer, parseRoute);
    }

    @Override // kotlin.k1
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && (other instanceof o1) && super.equals(other)) {
            o1 o1Var = (o1) other;
            if (L().p() == o1Var.L().p() && N() == o1Var.N()) {
                for (k1 k1Var : SequencesKt.asSequence(androidx.collection.o1.b(L()))) {
                    if (!Intrinsics.areEqual(k1Var, o1Var.L().e(k1Var.p()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.k1
    public int hashCode() {
        int iN = N();
        m1<k1> m1VarL = L();
        int iP = m1VarL.p();
        for (int i = 0; i < iP; i++) {
            iN = (((iN * 31) + m1VarL.j(i)) * 31) + ((k1) m1VarL.r(i)).hashCode();
        }
        return iN;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<k1> iterator() {
        return this.impl.p();
    }

    @Override // kotlin.k1
    @NotNull
    public String o() {
        return this.impl.i(super.o());
    }

    @Override // kotlin.k1
    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        k1 k1VarI = I(O());
        if (k1VarI == null) {
            k1VarI = H(N());
        }
        sb.append(" startDestination=");
        if (k1VarI != null) {
            sb.append("{");
            sb.append(k1VarI.toString());
            sb.append("}");
        } else if (O() != null) {
            sb.append(O());
        } else if (this.impl.getStartDestIdName() != null) {
            sb.append(this.impl.getStartDestIdName());
        } else {
            sb.append("0x" + Integer.toHexString(this.impl.getStartDestId()));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // kotlin.k1
    @Nullable
    public k1.b v(@NotNull i1 navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        return this.impl.q(super.v(navDeepLinkRequest), navDeepLinkRequest);
    }

    @Override // kotlin.k1
    public void x(@NotNull Context context, @NotNull AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        super.x(context, attrs);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, a.NavGraphNavigator);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        Y(typedArrayObtainAttributes.getResourceId(a.NavGraphNavigator_startDestination, 0));
        this.impl.t(k1.INSTANCE.d(new h(context), this.impl.getStartDestId()));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }
}
