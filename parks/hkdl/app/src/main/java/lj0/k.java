package lj0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Llj0/k;", "Lkj0/i;", "Lqh0/h;", "Lcom/salesforce/android/smi/ui/a;", "Lkj0/j;", "<init>", "()V", "a", "()Lcom/salesforce/android/smi/ui/a;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k extends qh0.h<com.salesforce.android.smi.ui.a, kj0.j> implements kj0.i {
    public static final k g = new k();
    public static final int h = 8;

    private k() {
        super(new Function1() { // from class: lj0.i
            public final Object invoke(Object obj) {
                return k.k((kj0.j) obj);
            }
        }, (Function1) null, new Function2() { // from class: lj0.j
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(k.l((kj0.j) obj, (kj0.j) obj2));
            }
        }, 2, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.salesforce.android.smi.ui.a k(kj0.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "it");
        return h.INSTANCE.a(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(kj0.j jVar, kj0.j jVar2) {
        Intrinsics.checkNotNullParameter(jVar2, "newArg");
        return !Intrinsics.areEqual(jVar, jVar2);
    }

    public com.salesforce.android.smi.ui.a a() {
        return (com.salesforce.android.smi.ui.a) g();
    }
}
