package z5;

import androidx.view.r1;
import androidx.view.u1;
import b6.j;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\"\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lz5/b;", "Landroidx/lifecycle/u1$c;", ResidentOffersDataFactory.EMPTY_STRING, "Lz5/f;", "initializers", "<init>", "([Lz5/f;)V", "Landroidx/lifecycle/r1;", "VM", "Ljava/lang/Class;", "modelClass", "Lz5/a;", "extras", "create", "(Ljava/lang/Class;Lz5/a;)Landroidx/lifecycle/r1;", "b", "[Lz5/f;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements u1.c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final f<?>[] initializers;

    public b(@NotNull f<?>... fVarArr) {
        Intrinsics.checkNotNullParameter(fVarArr, "initializers");
        this.initializers = fVarArr;
    }

    @Override // androidx.lifecycle.u1.c
    @NotNull
    public <VM extends r1> VM create(@NotNull Class<VM> modelClass, @NotNull CreationExtras extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        j jVar = j.a;
        KClass<VM> kotlinClass = JvmClassMappingKt.getKotlinClass(modelClass);
        f<?>[] fVarArr = this.initializers;
        return (VM) jVar.b(kotlinClass, extras, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }
}
