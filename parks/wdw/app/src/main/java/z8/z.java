package z8;

import android.net.Uri;
import android.os.Bundle;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.d2;
import kotlin.e1;
import kotlin.i1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k1;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\f2\u000e\u0010\u000e\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001fH\u0000¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\rH\u0000¢\u0006\u0004\b$\u0010%J'\u0010'\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u000e\u0010&\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001fH\u0000¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u00103\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R \u00109\u001a\b\u0012\u0004\u0012\u00020\u0006048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R.\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0:8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010B\u001a\u00020A2\u0006\u0010B\u001a\u00020A8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR.\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bI\u0010.\u001a\u0004\bJ\u00100\"\u0004\bK\u00102R\u001e\u0010N\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010M¨\u0006O"}, d2 = {"Lz8/z;", ResidentOffersDataFactory.EMPTY_STRING, "Lu8/k1;", "destination", "<init>", "(Lu8/k1;)V", "Lu8/e1;", "deepLink", "Landroid/net/Uri;", "Landroidx/navigation/NavUri;", "uri", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "Lu8/b0;", "arguments", ResidentOffersDataFactory.EMPTY_STRING, "p", "(Lu8/e1;Landroid/net/Uri;Ljava/util/Map;)Z", "navDeepLink", ResidentOffersDataFactory.EMPTY_STRING, "i", "(Lu8/e1;)V", "route", "Lu8/k1$b;", "t", "(Ljava/lang/String;)Lu8/k1$b;", "Lu8/i1;", "navDeepLinkRequest", "s", "(Lu8/i1;)Lu8/k1$b;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "r", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "argumentName", "argument", "g", "(Ljava/lang/String;Lu8/b0;)V", "args", "j", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "a", "Lu8/k1;", "getDestination", "()Lu8/k1;", "b", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "v", "(Ljava/lang/String;)V", "idName", ResidentOffersDataFactory.EMPTY_STRING, "c", "Ljava/util/List;", "l", "()Ljava/util/List;", "deepLinks", ResidentOffersDataFactory.EMPTY_STRING, "d", "Ljava/util/Map;", "k", "()Ljava/util/Map;", "setArguments$navigation_common_release", "(Ljava/util/Map;)V", ResidentOffersDataFactory.EMPTY_STRING, "id", "e", "I", "m", "()I", "u", "(I)V", "f", "o", "w", "Lkotlin/Lazy;", "Lkotlin/Lazy;", "routeDeepLink", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavDestinationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestinationImpl.kt\nandroidx/navigation/internal/NavDestinationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,213:1\n1#2:214\n1#2:234\n27#3:215\n46#3:216\n32#3,4:217\n31#3,7:227\n126#4:221\n153#4,3:222\n37#5,2:225\n106#6:235\n106#6:237\n90#6:238\n46#7:236\n*S KotlinDebug\n*F\n+ 1 NavDestinationImpl.kt\nandroidx/navigation/internal/NavDestinationImpl\n*L\n193#1:234\n193#1:215\n193#1:216\n193#1:217,4\n193#1:227,7\n193#1:221\n193#1:222,3\n193#1:225,2\n193#1:235\n198#1:237\n161#1:238\n193#1:236\n*E\n"})
public final class z {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final k1 destination;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private String idName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final List<e1> deepLinks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private Map<String, kotlin.b0> arguments;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int id;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private String route;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private Lazy<e1> routeDeepLink;

    public z(@NotNull k1 k1Var) {
        Intrinsics.checkNotNullParameter(k1Var, "destination");
        this.destination = k1Var;
        this.deepLinks = new ArrayList();
        this.arguments = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(e1 e1Var, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return !e1Var.q().contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 f(String str) {
        return new e1.a().d(str).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(e1 e1Var, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return !e1Var.q().contains(str);
    }

    private final boolean p(e1 deepLink, Uri uri, Map<String, kotlin.b0> arguments) {
        final Bundle bundleX = deepLink.x(uri, arguments);
        return kotlin.d0.a(arguments, new Function1() { // from class: z8.y
            public final Object invoke(Object obj) {
                return Boolean.valueOf(z.q(bundleX, (String) obj));
            }
        }).isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return !n9.c.b(n9.c.a(bundle), str);
    }

    public final void g(@NotNull String argumentName, @NotNull kotlin.b0 argument) {
        Intrinsics.checkNotNullParameter(argumentName, "argumentName");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.arguments.put(argumentName, argument);
    }

    public final void i(@NotNull final e1 navDeepLink) {
        Intrinsics.checkNotNullParameter(navDeepLink, "navDeepLink");
        List<String> listA = kotlin.d0.a(this.arguments, new Function1() { // from class: z8.v
            public final Object invoke(Object obj) {
                return Boolean.valueOf(z.h(navDeepLink, (String) obj));
            }
        });
        if (listA.isEmpty()) {
            this.deepLinks.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + navDeepLink.getUriPattern() + " can't be used to open destination " + this.destination + ".\nFollowing required arguments are missing: " + listA).toString());
    }

    @Nullable
    public final Bundle j(@Nullable Bundle args) {
        Pair[] pairArr;
        if (args == null && this.arguments.isEmpty()) {
            return null;
        }
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = t4.e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        n9.k.a(bundleA);
        for (Map.Entry<String, kotlin.b0> entry2 : this.arguments.entrySet()) {
            entry2.getValue().e(entry2.getKey(), bundleA);
        }
        if (args != null) {
            n9.k.b(n9.k.a(bundleA), args);
            for (Map.Entry<String, kotlin.b0> entry3 : this.arguments.entrySet()) {
                String key = entry3.getKey();
                kotlin.b0 value = entry3.getValue();
                if (!value.getIsDefaultValueUnknown() && !value.f(key, bundleA)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + key + "' in argument savedState. " + value.a().getName() + " expected.").toString());
                }
            }
        }
        return bundleA;
    }

    @NotNull
    public final Map<String, kotlin.b0> k() {
        return this.arguments;
    }

    @NotNull
    public final List<e1> l() {
        return this.deepLinks;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getIdName() {
        return this.idName;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    public final boolean r(@NotNull String route, @Nullable Bundle arguments) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (Intrinsics.areEqual(this.route, route)) {
            return true;
        }
        k1.b bVarT = t(route);
        if (Intrinsics.areEqual(this.destination, bVarT != null ? bVarT.getDestination() : null)) {
            return bVarT.e(arguments);
        }
        return false;
    }

    @Nullable
    public final k1.b s(@NotNull i1 navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        if (this.deepLinks.isEmpty()) {
            return null;
        }
        k1.b bVar = null;
        for (e1 e1Var : this.deepLinks) {
            Uri uri = navDeepLinkRequest.getUri();
            if (e1Var.N(navDeepLinkRequest)) {
                Bundle bundleV = uri != null ? e1Var.v(uri, this.arguments) : null;
                int iK = e1Var.k(uri);
                String str = navDeepLinkRequest.getCom.disney.wdpro.analytics.f.KEY_TRACK_ACTION java.lang.String();
                boolean z = str != null && Intrinsics.areEqual(str, e1Var.getCom.disney.wdpro.analytics.f.KEY_TRACK_ACTION java.lang.String());
                String mimeType = navDeepLinkRequest.getMimeType();
                int iC = mimeType != null ? e1Var.C(mimeType) : -1;
                if (bundleV == null) {
                    if (z || iC > -1) {
                        if (p(e1Var, uri, this.arguments)) {
                        }
                    }
                }
                k1.b bVar2 = new k1.b(this.destination, bundleV, e1Var.getIsExactDeepLink(), iK, z, iC);
                if (bVar == null || bVar2.compareTo(bVar) > 0) {
                    bVar = bVar2;
                }
            }
        }
        return bVar;
    }

    @Nullable
    public final k1.b t(@NotNull String route) {
        e1 e1Var;
        Uri uriA;
        Bundle bundleV;
        Intrinsics.checkNotNullParameter(route, "route");
        Lazy<e1> lazy = this.routeDeepLink;
        if (lazy == null || (e1Var = (e1) lazy.getValue()) == null || (bundleV = e1Var.v((uriA = d2.a(k1.INSTANCE.c(route))), this.arguments)) == null) {
            return null;
        }
        return new k1.b(this.destination, bundleV, e1Var.getIsExactDeepLink(), e1Var.k(uriA), false, -1);
    }

    public final void u(int i) {
        this.id = i;
        this.idName = null;
    }

    public final void v(@Nullable String str) {
        this.idName = str;
    }

    public final void w(@Nullable String str) {
        if (str == null) {
            u(0);
        } else {
            if (StringsKt.isBlank(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            final String strC = k1.INSTANCE.c(str);
            final e1 e1VarA = new e1.a().d(strC).a();
            List<String> listA = kotlin.d0.a(this.arguments, new Function1() { // from class: z8.w
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(z.e(e1VarA, (String) obj));
                }
            });
            if (!listA.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + str + "\" for destination " + this.destination + ". Following required arguments are missing: " + listA).toString());
            }
            this.routeDeepLink = LazyKt.lazy(new Function0() { // from class: z8.x
                public final Object invoke() {
                    return z.f(strC);
                }
            });
            u(strC.hashCode());
        }
        this.route = str;
    }
}
