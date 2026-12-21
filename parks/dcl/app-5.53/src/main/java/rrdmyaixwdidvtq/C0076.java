package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰννΰνΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u001c\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\u0002\u0010\u0007J3\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u000b0\u000e¢\u0006\u0002\u0010\u000fJ!\u0010\u0010\u001a\u0004\u0018\u0001H\u000b\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0005¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0005¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0005R\u001e\u0010\b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataCollectionResults;", "", "evals", "", "Lkotlin/Pair;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "(Ljava/util/List;)V", "results", "", "getOrElse", "T", AnalyticsConstants.EVENT_ID, "fallback", "Lkotlin/Function1;", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "getOrNull", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;)Ljava/lang/Object;", "getOrThrow", "getRaw", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0076 {

    /* JADX INFO: renamed from: у04430443у044304430443, reason: contains not printable characters */
    public static int f14804430443044304430443 = 78;

    /* JADX INFO: renamed from: у0443у0443044304430443, reason: contains not printable characters */
    public static int f14904430443044304430443 = 1;

    /* JADX INFO: renamed from: уу04430443044304430443, reason: contains not printable characters */
    public static int f15004430443044304430443 = 2;

    /* JADX INFO: renamed from: ууу0443044304430443, reason: contains not printable characters */
    public static int f1510443044304430443;

    /* JADX INFO: renamed from: ѓ04530453045304530453ѓ, reason: contains not printable characters */
    private final Map<C0114<?>, InterfaceC0064> f15204530453045304530453;

    public C0076(List<? extends Pair<? extends C0114<?>, ? extends InterfaceC0064>> list) {
        Intrinsics.checkNotNullParameter(list, "evals");
        this.f15204530453045304530453 = MapsKt.toMap(list);
    }

    /* JADX INFO: renamed from: ы044B044Bыыыы, reason: contains not printable characters */
    public static int m2028044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: ы044Bыыыыы, reason: contains not printable characters */
    public static int m2029044B() {
        return 62;
    }

    /* JADX INFO: renamed from: ыы044Bыыыы, reason: contains not printable characters */
    public static int m2030044B() {
        return 2;
    }

    /* JADX INFO: renamed from: є0454045404540454єє, reason: contains not printable characters */
    public final <T> InterfaceC0064 m20310454045404540454(C0114<T> c0114) {
        Intrinsics.checkNotNullParameter(c0114, AnalyticsConstants.EVENT_ID);
        Map<C0114<?>, InterfaceC0064> map = this.f15204530453045304530453;
        int i = f14804430443044304430443;
        if ((i * (m2028044B044B() + i)) % f15004430443044304430443 != 0) {
            f14804430443044304430443 = m2029044B();
            f1510443044304430443 = 63;
        }
        return map.get(c0114);
    }

    /* JADX INFO: renamed from: є0454є04540454єє, reason: contains not printable characters */
    public final <T> T m2032045404540454(C0114<T> c0114) {
        Intrinsics.checkNotNullParameter(c0114, AnalyticsConstants.EVENT_ID);
        InterfaceC0064 interfaceC0064 = this.f15204530453045304530453.get(c0114);
        int i = f14804430443044304430443;
        if ((i * (f14904430443044304430443 + i)) % f15004430443044304430443 != 0) {
            f14804430443044304430443 = m2029044B();
            f1510443044304430443 = 15;
        }
        if (interfaceC0064 instanceof C0096) {
            return (T) ((C0096) interfaceC0064).m21180454();
        }
        if (interfaceC0064 == null) {
            throw new NoSuchElementException(c0114 + " was not collected");
        }
        if (!(interfaceC0064 instanceof C0071)) {
            C0456.f1863043E043E.m3814047F("Datum " + c0114 + " unavailable due to " + interfaceC0064, new Object[0]);
            return null;
        }
        int i2 = f14804430443044304430443;
        if ((i2 * (f14904430443044304430443 + i2)) % f15004430443044304430443 != 0) {
            f14804430443044304430443 = m2029044B();
            f1510443044304430443 = m2029044B();
        }
        C0456.f1863043E043E.m3807047F047F047F047F("Datum " + c0114 + " unavailable due to " + interfaceC0064, new Object[0]);
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: єє045404540454єє, reason: contains not printable characters */
    public final <T> T m2033045404540454(C0114<T> c0114) throws Exception {
        Intrinsics.checkNotNullParameter(c0114, AnalyticsConstants.EVENT_ID);
        InterfaceC0064 interfaceC0064 = this.f15204530453045304530453.get(c0114);
        if (interfaceC0064 instanceof C0096) {
            return (T) ((C0096) interfaceC0064).m21180454();
        }
        if (interfaceC0064 instanceof C0088) {
            throw ((C0088) interfaceC0064).m2082042304230423();
        }
        if (interfaceC0064 instanceof C0071) {
            IllegalStateException illegalStateException = new IllegalStateException((c0114 + " unavialable due an error: " + ((C0071) interfaceC0064).m20130423042304230423()).toString());
            int i = f14804430443044304430443;
            if (((f14904430443044304430443 + i) * i) % f15004430443044304430443 == f1510443044304430443) {
                throw illegalStateException;
            }
            f14804430443044304430443 = 74;
            f1510443044304430443 = 25;
            throw illegalStateException;
        }
        if (interfaceC0064 instanceof C0078) {
            throw new IllegalStateException((c0114 + " unavailable due to missing disclosure: " + ((C0078) interfaceC0064).m20420423042304230423()).toString());
        }
        if (interfaceC0064 instanceof C0080) {
            throw new IllegalStateException((c0114 + " unavailable due to missing permission: " + ((C0080) interfaceC0064).m20480423042304230423()).toString());
        }
        if (Intrinsics.areEqual(interfaceC0064, C0061.f82042104210421) ? true : Intrinsics.areEqual(interfaceC0064, C0097.f2890421042104210421)) {
            throw new Exception("Datum " + c0114 + " is not available on this device");
        }
        if (interfaceC0064 instanceof C0113) {
            throw new IllegalStateException(("No DataProvider found for " + c0114).toString());
        }
        if (interfaceC0064 == null) {
            throw new NoSuchElementException(c0114 + " was not collected");
        }
        NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
        int i2 = f14804430443044304430443;
        if (((f14904430443044304430443 + i2) * i2) % f15004430443044304430443 == f1510443044304430443) {
            throw noWhenBranchMatchedException;
        }
        f14804430443044304430443 = m2029044B();
        f1510443044304430443 = 60;
        throw noWhenBranchMatchedException;
    }

    /* JADX INFO: renamed from: єєє04540454єє, reason: contains not printable characters */
    public final <T> T m203404540454(C0114<T> c0114, Function1<? super InterfaceC0064, ? extends T> function1) {
        Intrinsics.checkNotNullParameter(c0114, AnalyticsConstants.EVENT_ID);
        Intrinsics.checkNotNullParameter(function1, "fallback");
        InterfaceC0064 interfaceC0064 = this.f15204530453045304530453.get(c0114);
        if (interfaceC0064 instanceof C0096) {
            T t = (T) ((C0096) interfaceC0064).m21180454();
            int i = f14804430443044304430443;
            if (((f14904430443044304430443 + i) * i) % f15004430443044304430443 != f1510443044304430443) {
                f14804430443044304430443 = 91;
                f1510443044304430443 = m2029044B();
            }
            return t;
        }
        if (interfaceC0064 == null) {
            throw new NoSuchElementException(c0114 + " was not collected");
        }
        int i2 = f14804430443044304430443;
        if (((f14904430443044304430443 + i2) * i2) % m2030044B() != f1510443044304430443) {
            f14804430443044304430443 = m2029044B();
            f1510443044304430443 = 91;
        }
        return (T) function1.invoke(interfaceC0064);
    }
}
