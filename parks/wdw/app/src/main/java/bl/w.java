package bl;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lbl/w;", "Landroidx/lifecycle/r1;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "error", C4Constants.LogDomain.DEFAULT, "s", "(Ljava/lang/String;)V", "Landroidx/lifecycle/r0;", "a", "Landroidx/lifecycle/r0;", "_sdkErrorData", "Landroidx/lifecycle/m0;", "r", "()Landroidx/lifecycle/m0;", "sdkErrorData", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class w extends r1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final r0<String> _sdkErrorData = new r0<>();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lbl/w$a;", "Landroidx/lifecycle/u1$c;", "<init>", "()V", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements u1.c {
        @NotNull
        public /* bridge */ <T extends r1> T create(@NotNull Class<T> cls, @NotNull z5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        @NotNull
        public /* bridge */ <T extends r1> T create(@NotNull KClass<T> kClass, @NotNull z5.a aVar) {
            return (T) super.create(kClass, aVar);
        }

        @NotNull
        public <T extends r1> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new w();
        }
    }

    @NotNull
    public final m0<String> r() {
        return this._sdkErrorData;
    }

    public final void s(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this._sdkErrorData.postValue(error);
    }
}
