package jq0;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\u0004\u0018\u00010\f2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\rR&\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "T", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "soleId", "Lcom/inmobile/sse/datacollection/providers/DataProviderRequirementsHelper;", "requirements", "<init>", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lcom/inmobile/sse/datacollection/providers/DataProviderRequirementsHelper;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", OrionDeepLinkConstants.ID_KEY, "", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "dataProvided", "Ljava/util/List;", "getDataProvided", "()Ljava/util/List;", "Lcom/inmobile/sse/datacollection/providers/DataProviderRequirementsHelper;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class d<T> implements e {
    public static int d = 75;
    public static int e = 0;
    public static int f = 1;
    public static int g = 2;

    @NotNull
    private final o<T> a;

    @Nullable
    private final rrdmyaixwdidvtq.k b;

    @NotNull
    private final List<o<T>> c;

    public d(@NotNull o<T> oVar, @Nullable rrdmyaixwdidvtq.k kVar) {
        Intrinsics.checkNotNullParameter(oVar, "soleId");
        this.a = oVar;
        this.b = kVar;
        this.c = CollectionsKt.listOf(oVar);
    }

    public static int g() {
        return 2;
    }

    public static int h() {
        return 46;
    }

    @Override // jq0.e
    @NotNull
    public List<o<T>> c() {
        int i = d;
        int i2 = f;
        if (((i + i2) * i) % g != e) {
            if (((i2 + i) * i) % g() != e) {
                d = h();
                e = 79;
            }
            d = h();
            e = h();
        }
        return this.c;
    }

    @Override // jq0.e
    @Nullable
    public final Object d(@NotNull o<?> oVar, @NotNull Continuation<Object> continuation) {
        rrdmyaixwdidvtq.c cVarA;
        rrdmyaixwdidvtq.k kVar = this.b;
        if (kVar != null) {
            int i = d;
            if (((f + i) * i) % g() != e) {
                d = 52;
                e = 68;
            }
            cVarA = kVar.a();
        } else {
            cVarA = null;
        }
        if (cVarA != null) {
            return cVarA;
        }
        if (!Intrinsics.areEqual(oVar, this.a)) {
            return null;
        }
        Object objF = f(continuation);
        int i2 = d;
        if (((f + i2) * i2) % g != e) {
            d = 65;
            e = 35;
        }
        return objF;
    }

    @Nullable
    public abstract Object f(@NotNull Continuation<? super T> continuation);

    public /* synthetic */ d(o oVar, rrdmyaixwdidvtq.k kVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, (i & 2) != 0 ? null : kVar);
    }
}
