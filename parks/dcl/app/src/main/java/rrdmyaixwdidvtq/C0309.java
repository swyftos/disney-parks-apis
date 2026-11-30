package rrdmyaixwdidvtq;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.fallback_indication.element.FallbackIndicationElement;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰννΰνΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u001c\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\u0002\u0010\u0007J3\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u000b0\u000e¢\u0006\u0002\u0010\u000fJ!\u0010\u0010\u001a\u0004\u0018\u0001H\u000b\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0005¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0005¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0005R\u001e\u0010\b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataCollectionResults;", "", "evals", "", "Lkotlin/Pair;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "(Ljava/util/List;)V", "results", "", "getOrElse", "T", "id", FallbackIndicationElement.ELEMENT, "Lkotlin/Function1;", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "getOrNull", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;)Ljava/lang/Object;", "getOrThrow", "getRaw", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0309 {

    /* JADX INFO: renamed from: у04430443у044304430443, reason: contains not printable characters */
    public static int f281104430443044304430443 = 78;

    /* JADX INFO: renamed from: у0443у0443044304430443, reason: contains not printable characters */
    public static int f281204430443044304430443 = 1;

    /* JADX INFO: renamed from: уу04430443044304430443, reason: contains not printable characters */
    public static int f281304430443044304430443 = 2;

    /* JADX INFO: renamed from: ууу0443044304430443, reason: contains not printable characters */
    public static int f28140443044304430443;

    /* JADX INFO: renamed from: ѓ04530453045304530453ѓ, reason: contains not printable characters */
    private final Map<C0347<?>, InterfaceC0297> f281504530453045304530453;

    public C0309(List<? extends Pair<? extends C0347<?>, ? extends InterfaceC0297>> evals) {
        Intrinsics.checkNotNullParameter(evals, "evals");
        this.f281504530453045304530453 = MapsKt.toMap(evals);
    }

    /* JADX INFO: renamed from: ы044B044Bыыыы, reason: contains not printable characters */
    public static int m9358044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: ы044Bыыыыы, reason: contains not printable characters */
    public static int m9359044B() {
        return 62;
    }

    /* JADX INFO: renamed from: ыы044Bыыыы, reason: contains not printable characters */
    public static int m9360044B() {
        return 2;
    }

    /* JADX INFO: renamed from: є0454045404540454єє, reason: contains not printable characters */
    public final <T> InterfaceC0297 m93610454045404540454(C0347<T> id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<C0347<?>, InterfaceC0297> map = this.f281504530453045304530453;
        int i = f281104430443044304430443;
        if ((i * (m9358044B044B() + i)) % f281304430443044304430443 != 0) {
            f281104430443044304430443 = m9359044B();
            f28140443044304430443 = 63;
        }
        return map.get(id);
    }

    /* JADX INFO: renamed from: є0454є04540454єє, reason: contains not printable characters */
    public final <T> T m9362045404540454(C0347<T> id) {
        Intrinsics.checkNotNullParameter(id, "id");
        InterfaceC0297 interfaceC0297 = this.f281504530453045304530453.get(id);
        int i = f281104430443044304430443;
        if ((i * (f281204430443044304430443 + i)) % f281304430443044304430443 != 0) {
            f281104430443044304430443 = m9359044B();
            f28140443044304430443 = 15;
        }
        if (interfaceC0297 instanceof C0329) {
            return (T) ((C0329) interfaceC0297).m94480454();
        }
        if (interfaceC0297 == null) {
            throw new NoSuchElementException(id + " was not collected");
        }
        if (!(interfaceC0297 instanceof C0304)) {
            C0689.f4526043E043E.m11144047F("Datum " + id + " unavailable due to " + interfaceC0297, new Object[0]);
            return null;
        }
        int i2 = f281104430443044304430443;
        if ((i2 * (f281204430443044304430443 + i2)) % f281304430443044304430443 != 0) {
            f281104430443044304430443 = m9359044B();
            f28140443044304430443 = m9359044B();
        }
        C0689.f4526043E043E.m11137047F047F047F047F("Datum " + id + " unavailable due to " + interfaceC0297, new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: єє045404540454єє, reason: contains not printable characters */
    public final <T> T m9363045404540454(C0347<T> id) throws Exception {
        Intrinsics.checkNotNullParameter(id, "id");
        InterfaceC0297 interfaceC0297 = this.f281504530453045304530453.get(id);
        if (interfaceC0297 instanceof C0329) {
            return (T) ((C0329) interfaceC0297).m94480454();
        }
        if (interfaceC0297 instanceof C0321) {
            throw ((C0321) interfaceC0297).m9412042304230423();
        }
        if (interfaceC0297 instanceof C0304) {
            IllegalStateException illegalStateException = new IllegalStateException((id + " unavialable due an error: " + ((C0304) interfaceC0297).m93430423042304230423()).toString());
            int i = f281104430443044304430443;
            if (((f281204430443044304430443 + i) * i) % f281304430443044304430443 == f28140443044304430443) {
                throw illegalStateException;
            }
            f281104430443044304430443 = 74;
            f28140443044304430443 = 25;
            throw illegalStateException;
        }
        if (interfaceC0297 instanceof C0311) {
            throw new IllegalStateException((id + " unavailable due to missing disclosure: " + ((C0311) interfaceC0297).m93720423042304230423()).toString());
        }
        if (interfaceC0297 instanceof C0313) {
            throw new IllegalStateException((id + " unavailable due to missing permission: " + ((C0313) interfaceC0297).m93780423042304230423()).toString());
        }
        if (Intrinsics.areEqual(interfaceC0297, C0294.f2745042104210421) ? true : Intrinsics.areEqual(interfaceC0297, C0330.f29520421042104210421)) {
            throw new Exception("Datum " + id + " is not available on this device");
        }
        if (interfaceC0297 instanceof C0346) {
            throw new IllegalStateException(("No DataProvider found for " + id).toString());
        }
        if (interfaceC0297 == null) {
            throw new NoSuchElementException(id + " was not collected");
        }
        NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
        int i2 = f281104430443044304430443;
        if (((f281204430443044304430443 + i2) * i2) % f281304430443044304430443 == f28140443044304430443) {
            throw noWhenBranchMatchedException;
        }
        f281104430443044304430443 = m9359044B();
        f28140443044304430443 = 60;
        throw noWhenBranchMatchedException;
    }

    /* JADX INFO: renamed from: єєє04540454єє, reason: contains not printable characters */
    public final <T> T m936404540454(C0347<T> id, Function1<? super InterfaceC0297, ? extends T> fallback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        InterfaceC0297 interfaceC0297 = this.f281504530453045304530453.get(id);
        if (interfaceC0297 instanceof C0329) {
            T t = (T) ((C0329) interfaceC0297).m94480454();
            int i = f281104430443044304430443;
            if (((f281204430443044304430443 + i) * i) % f281304430443044304430443 != f28140443044304430443) {
                f281104430443044304430443 = 91;
                f28140443044304430443 = m9359044B();
            }
            return t;
        }
        if (interfaceC0297 == null) {
            throw new NoSuchElementException(id + " was not collected");
        }
        int i2 = f281104430443044304430443;
        if (((f281204430443044304430443 + i2) * i2) % m9360044B() != f28140443044304430443) {
            f281104430443044304430443 = m9359044B();
            f28140443044304430443 = 91;
        }
        return fallback.invoke(interfaceC0297);
    }
}
