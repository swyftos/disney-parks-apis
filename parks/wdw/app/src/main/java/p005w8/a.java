package p005w8;

import androidx.view.b1;
import androidx.view.r1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x1.k;
import x8.b;
import x8.c;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lw8/a;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/b1;", "handle", "<init>", "(Landroidx/lifecycle/b1;)V", ResidentOffersDataFactory.EMPTY_STRING, "onCleared", "()V", ResidentOffersDataFactory.EMPTY_STRING, "a", "Ljava/lang/String;", "IdKey", "b", "r", "()Ljava/lang/String;", "id", "Lx8/c;", "Lx1/k;", "c", "Lx8/c;", "s", "()Lx8/c;", "t", "(Lx8/c;)V", "saveableStateHolderRef", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavBackStackEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryProvider.kt\nandroidx/navigation/compose/BackStackEntryIdViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class a extends r1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String IdKey = "SaveableStateHolder_BackStackEntryKey";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public c<k> saveableStateHolderRef;

    public a(@NotNull b1 b1Var) {
        String strD = (String) b1Var.b("SaveableStateHolder_BackStackEntryKey");
        if (strD == null) {
            strD = b.d();
            b1Var.d("SaveableStateHolder_BackStackEntryKey", strD);
        }
        this.id = strD;
    }

    @Override // androidx.view.r1
    protected void onCleared() {
        super.onCleared();
        k kVarB = s().b();
        if (kVarB != null) {
            kVarB.e(this.id);
        }
        s().a();
    }

    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final c<k> s() {
        c<k> cVar = this.saveableStateHolderRef;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("saveableStateHolderRef");
        return null;
    }

    public final void t(@NotNull c<k> cVar) {
        this.saveableStateHolderRef = cVar;
    }
}
