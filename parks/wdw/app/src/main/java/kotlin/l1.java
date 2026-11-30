package kotlin;

import a9.o;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k1;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003B-\b\u0000\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\fBD\b\u0016\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r\u0012\u001b\u0010\u0012\u001a\u0017\u0012\u0004\u0012\u00020\u000f\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0010¢\u0006\u0002\b\u00110\u000e¢\u0006\u0004\b\n\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010\u001fR\"\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b(\u0010)R&\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010*R$\u00101\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00104\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0015028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010*R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u001a058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u000209028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010*¨\u0006<"}, d2 = {"Lu8/l1;", "Lu8/k1;", "D", ResidentOffersDataFactory.EMPTY_STRING, "Lu8/l2;", "navigator", ResidentOffersDataFactory.EMPTY_STRING, "id", ResidentOffersDataFactory.EMPTY_STRING, "route", "<init>", "(Lu8/l2;ILjava/lang/String;)V", "(Lu8/l2;Ljava/lang/String;)V", "Lkotlin/reflect/KClass;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/reflect/KType;", "Lu8/b2;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "(Lu8/l2;Lkotlin/reflect/KClass;Ljava/util/Map;)V", "name", "Lu8/b0;", "argument", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/String;Lu8/b0;)V", "Lu8/e1;", "navDeepLink", "c", "(Lu8/e1;)V", "e", "()Lu8/k1;", "b", "Lu8/l2;", "getNavigator", "()Lu8/l2;", "I", "getId", "()I", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "Ljava/util/Map;", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/lang/CharSequence;", "getLabel", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", "label", ResidentOffersDataFactory.EMPTY_STRING, "f", "arguments", ResidentOffersDataFactory.EMPTY_STRING, "g", "Ljava/util/List;", "deepLinks", "Lu8/x;", "h", "actions", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavDestinationBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestinationBuilder.android.kt\nandroidx/navigation/NavDestinationBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,221:1\n1863#2,2:222\n1863#2,2:224\n1863#2,2:228\n216#3,2:226\n216#3,2:230\n*S KotlinDebug\n*F\n+ 1 NavDestinationBuilder.android.kt\nandroidx/navigation/NavDestinationBuilder\n*L\n70#1:222,2\n143#1:224,2\n179#1:228,2\n178#1:226,2\n180#1:230,2\n*E\n"})
public class l1<D extends k1> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final l2<? extends D> navigator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int id;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String route;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Map<KType, ? extends b2<?>> typeMap;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private CharSequence label;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private Map<String, b0> arguments;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private List<e1> deepLinks;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private Map<Integer, x> actions;

    public l1(@NotNull l2<? extends D> l2Var, int i, @Nullable String str) {
        Intrinsics.checkNotNullParameter(l2Var, "navigator");
        this.navigator = l2Var;
        this.id = i;
        this.route = str;
        this.arguments = new LinkedHashMap();
        this.deepLinks = new ArrayList();
        this.actions = new LinkedHashMap();
    }

    public final void a(@NotNull String name, @NotNull b0 argument) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.arguments.put(name, argument);
    }

    @NotNull
    public D b() {
        D d = (D) e();
        d.B(this.label);
        for (Map.Entry<String, b0> entry : this.arguments.entrySet()) {
            d.d(entry.getKey(), entry.getValue());
        }
        Iterator<T> it = this.deepLinks.iterator();
        while (it.hasNext()) {
            d.e((e1) it.next());
        }
        for (Map.Entry<Integer, x> entry2 : this.actions.entrySet()) {
            d.y(entry2.getKey().intValue(), entry2.getValue());
        }
        String str = this.route;
        if (str != null) {
            d.D(str);
        }
        int i = this.id;
        if (i != -1) {
            d.z(i);
        }
        return d;
    }

    public final void c(@NotNull e1 navDeepLink) {
        Intrinsics.checkNotNullParameter(navDeepLink, "navDeepLink");
        this.deepLinks.add(navDeepLink);
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    @NotNull
    protected D e() {
        return (D) this.navigator.c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l1(@NotNull l2<? extends D> l2Var, @Nullable String str) {
        this(l2Var, -1, str);
        Intrinsics.checkNotNullParameter(l2Var, "navigator");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l1(@NotNull l2<? extends D> l2Var, @Nullable KClass<?> kClass, @NotNull Map<KType, b2<?>> map) {
        KSerializer kSerializerSerializer;
        KSerializer kSerializerSerializer2;
        Intrinsics.checkNotNullParameter(l2Var, "navigator");
        Intrinsics.checkNotNullParameter(map, "typeMap");
        int iJ = (kClass == null || (kSerializerSerializer2 = SerializersKt.serializer(kClass)) == null) ? -1 : o.j(kSerializerSerializer2);
        String strO = null;
        if (kClass != null && (kSerializerSerializer = SerializersKt.serializer(kClass)) != null) {
            strO = o.o(kSerializerSerializer, map, null, 2, null);
        }
        this(l2Var, iJ, strO);
        if (kClass != null) {
            for (u uVar : o.k(SerializersKt.serializer(kClass), map)) {
                this.arguments.put(uVar.d(), uVar.c());
            }
        }
        this.typeMap = map;
    }
}
