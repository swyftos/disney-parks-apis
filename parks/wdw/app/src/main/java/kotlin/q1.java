package kotlin;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.SerializersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tBD\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\n\u0012\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b\u0012\u001b\u0010\u0010\u001a\u0017\u0012\u0004\u0012\u00020\r\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000e¢\u0006\u0002\b\u000f0\f¢\u0006\u0004\b\b\u0010\u0011J%\u0010\u0016\u001a\u00020\u0015\"\b\b\u0000\u0010\u0013*\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010$R\u001c\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00120,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lu8/q1;", "Lu8/l1;", "Lu8/o1;", "Lu8/m2;", "provider", ResidentOffersDataFactory.EMPTY_STRING, "startDestination", "route", "<init>", "(Lu8/m2;Ljava/lang/String;Ljava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/reflect/KClass;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/reflect/KType;", "Lu8/b2;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "(Lu8/m2;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;)V", "Lu8/k1;", "D", "navDestination", ResidentOffersDataFactory.EMPTY_STRING, "j", "(Lu8/l1;)V", "destination", "g", "(Lu8/k1;)V", "h", "()Lu8/o1;", "i", "Lu8/m2;", "k", "()Lu8/m2;", ResidentOffersDataFactory.EMPTY_STRING, "I", "startDestinationId", "Ljava/lang/String;", "startDestinationRoute", "l", "Lkotlin/reflect/KClass;", "startDestinationClass", "m", "Ljava/lang/Object;", "startDestinationObject", ResidentOffersDataFactory.EMPTY_STRING, "n", "Ljava/util/List;", "destinations", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavGraphBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphBuilder.android.kt\nandroidx/navigation/NavGraphBuilder\n+ 2 NavigatorProvider.android.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProvider_androidKt\n*L\n1#1,175:1\n115#2:176\n115#2:177\n115#2:178\n115#2:179\n*S KotlinDebug\n*F\n+ 1 NavGraphBuilder.android.kt\nandroidx/navigation/NavGraphBuilder\n*L\n100#1:176\n109#1:177\n119#1:178\n129#1:179\n*E\n"})
public class q1 extends l1<o1> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final m2 provider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int startDestinationId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private String startDestinationRoute;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private KClass<?> startDestinationClass;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private Object startDestinationObject;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final List<k1> destinations;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(@NotNull m2 m2Var, @NotNull String str, @Nullable String str2) {
        super(m2Var.d(u1.class), str2);
        Intrinsics.checkNotNullParameter(m2Var, "provider");
        Intrinsics.checkNotNullParameter(str, "startDestination");
        this.destinations = new ArrayList();
        this.provider = m2Var;
        this.startDestinationRoute = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(k1 k1Var) {
        Intrinsics.checkNotNullParameter(k1Var, "it");
        String strT = k1Var.t();
        Intrinsics.checkNotNull(strT);
        return strT;
    }

    public final void g(@NotNull k1 destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.destinations.add(destination);
    }

    @Override // kotlin.l1
    @NotNull
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public o1 b() {
        o1 o1Var = (o1) super.b();
        o1Var.G(this.destinations);
        int i = this.startDestinationId;
        if (i == 0 && this.startDestinationRoute == null && this.startDestinationClass == null && this.startDestinationObject == null) {
            if (getRoute() != null) {
                throw new IllegalStateException("You must set a start destination route");
            }
            throw new IllegalStateException("You must set a start destination id");
        }
        String str = this.startDestinationRoute;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            o1Var.W(str);
            return o1Var;
        }
        KClass<?> kClass = this.startDestinationClass;
        if (kClass != null) {
            Intrinsics.checkNotNull(kClass);
            o1Var.X(SerializersKt.serializer(kClass), new Function1() { // from class: u8.p1
                public final Object invoke(Object obj) {
                    return q1.i((k1) obj);
                }
            });
            return o1Var;
        }
        Object obj = this.startDestinationObject;
        if (obj == null) {
            o1Var.S(i);
            return o1Var;
        }
        Intrinsics.checkNotNull(obj);
        o1Var.T(obj);
        return o1Var;
    }

    public final <D extends k1> void j(@NotNull l1<? extends D> navDestination) {
        Intrinsics.checkNotNullParameter(navDestination, "navDestination");
        this.destinations.add(navDestination.b());
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final m2 getProvider() {
        return this.provider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(@NotNull m2 m2Var, @NotNull Object obj, @Nullable KClass<?> kClass, @NotNull Map<KType, b2<?>> map) {
        super(m2Var.d(u1.class), kClass, map);
        Intrinsics.checkNotNullParameter(m2Var, "provider");
        Intrinsics.checkNotNullParameter(obj, "startDestination");
        Intrinsics.checkNotNullParameter(map, "typeMap");
        this.destinations = new ArrayList();
        this.provider = m2Var;
        this.startDestinationObject = obj;
    }
}
