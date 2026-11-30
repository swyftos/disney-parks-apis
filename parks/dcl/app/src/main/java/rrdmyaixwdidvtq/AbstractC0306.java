package rrdmyaixwdidvtq;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰνΰΰνν, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u001f\u0010\f\u001a\u0004\u0018\u00010\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R \u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "T", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "soleId", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "requirements", "Lcom/inmobile/sse/datacollection/providers/DataProviderRequirementsHelper;", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lcom/inmobile/sse/datacollection/providers/DataProviderRequirementsHelper;)V", "dataProvided", "", "getDataProvided", "()Ljava/util/List;", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AbstractC0306<T> implements InterfaceC0307 {

    /* JADX INFO: renamed from: Ѫ046A046A046A046AѪѪ, reason: contains not printable characters */
    public static int f2799046A046A046A046A = 2;

    /* JADX INFO: renamed from: Ѫ046AѪ046A046AѪѪ, reason: contains not printable characters */
    public static int f2800046A046A046A = 0;

    /* JADX INFO: renamed from: ѪѪ046A046A046AѪѪ, reason: contains not printable characters */
    public static int f2801046A046A046A = 1;

    /* JADX INFO: renamed from: ѪѪѪ046A046AѪѪ, reason: contains not printable characters */
    public static int f2802046A046A = 75;

    /* JADX INFO: renamed from: С04210421СС04210421, reason: contains not printable characters */
    private final C0347<T> f28030421042104210421;

    /* JADX INFO: renamed from: С0421С0421С04210421, reason: contains not printable characters */
    private final List<C0347<T>> f28040421042104210421;

    /* JADX INFO: renamed from: ССС0421С04210421, reason: contains not printable characters */
    private final C0331 f2805042104210421;

    public AbstractC0306(C0347<T> soleId, C0331 c0331) {
        Intrinsics.checkNotNullParameter(soleId, "soleId");
        this.f28030421042104210421 = soleId;
        this.f2805042104210421 = c0331;
        this.f28040421042104210421 = CollectionsKt.listOf(soleId);
    }

    public /* synthetic */ AbstractC0306(C0347 c0347, C0331 c0331, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0347, (i & 2) != 0 ? null : c0331);
    }

    /* JADX INFO: renamed from: Ѫ046AѪѪѪ046AѪ, reason: contains not printable characters */
    public static int m9349046A046A() {
        return 2;
    }

    /* JADX INFO: renamed from: ѪѪѪѪѪ046AѪ, reason: contains not printable characters */
    public static int m9350046A() {
        return 46;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0307
    /* JADX INFO: renamed from: Х042504250425ХХХ, reason: contains not printable characters */
    public final Object mo9351042504250425(C0347<?> c0347, Continuation<Object> continuation) {
        InterfaceC0297 interfaceC0297M9452042304230423;
        C0331 c0331 = this.f2805042104210421;
        if (c0331 != null) {
            int i = f2802046A046A;
            if (((f2801046A046A046A + i) * i) % m9349046A046A() != f2800046A046A046A) {
                f2802046A046A = 52;
                f2800046A046A046A = 68;
            }
            interfaceC0297M9452042304230423 = c0331.m9452042304230423();
        } else {
            interfaceC0297M9452042304230423 = null;
        }
        if (interfaceC0297M9452042304230423 != null) {
            return interfaceC0297M9452042304230423;
        }
        if (!Intrinsics.areEqual(c0347, this.f28030421042104210421)) {
            return null;
        }
        Object objMo92910464046404640464 = mo92910464046404640464(continuation);
        int i2 = f2802046A046A;
        if (((f2801046A046A046A + i2) * i2) % f2799046A046A046A046A != f2800046A046A046A) {
            f2802046A046A = 65;
            f2800046A046A046A = 35;
        }
        return objMo92910464046404640464;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0307
    /* JADX INFO: renamed from: ХХ04250425ХХХ, reason: contains not printable characters */
    public List<C0347<T>> mo935204250425() {
        int i = f2802046A046A;
        int i2 = f2801046A046A046A;
        if (((i + i2) * i) % f2799046A046A046A046A != f2800046A046A046A) {
            if (((i2 + i) * i) % m9349046A046A() != f2800046A046A046A) {
                f2802046A046A = m9350046A();
                f2800046A046A046A = 79;
            }
            f2802046A046A = m9350046A();
            f2800046A046A046A = m9350046A();
        }
        return this.f28040421042104210421;
    }

    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public abstract Object mo92910464046404640464(Continuation<? super T> continuation);
}
