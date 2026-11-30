package ok0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lok0/k;", "Lnk0/i;", "Lsi0/h;", "Lcom/salesforce/android/smi/ui/a;", "Lnk0/j;", "<init>", "()V", "configuration", "a", "(Lnk0/j;)Lcom/salesforce/android/smi/ui/a;", "c", "()Lcom/salesforce/android/smi/ui/a;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k extends si0.h<com.salesforce.android.smi.ui.a, nk0.j> implements nk0.i {

    @NotNull
    public static final k g = new k();
    public static final int h = 8;

    private k() {
        super(new Function1() { // from class: ok0.i
            public final Object invoke(Object obj) {
                return k.m((nk0.j) obj);
            }
        }, (Function1) null, new Function2() { // from class: ok0.j
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(k.n((nk0.j) obj, (nk0.j) obj2));
            }
        }, 2, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.salesforce.android.smi.ui.a m(nk0.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "it");
        return h.INSTANCE.a(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(nk0.j jVar, nk0.j jVar2) {
        Intrinsics.checkNotNullParameter(jVar2, "newArg");
        return !Intrinsics.areEqual(jVar, jVar2);
    }

    @NotNull
    public synchronized com.salesforce.android.smi.ui.a a(@NotNull nk0.j configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return (com.salesforce.android.smi.ui.a) h(configuration);
    }

    @Nullable
    public com.salesforce.android.smi.ui.a c() {
        return (com.salesforce.android.smi.ui.a) i();
    }
}
