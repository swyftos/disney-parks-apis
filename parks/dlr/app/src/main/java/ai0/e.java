package ai0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zh0.h;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013¨\u0006\u0015"}, d2 = {"Lai0/e;", "", "Lai0/c;", "base", "", "Lzh0/h;", "inputs", "Lai0/f;", "records", "Lai0/a;", "errors", "<init>", "(Lai0/c;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "a", "Lai0/c;", "()Lai0/c;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "d", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final c base;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final List<h> inputs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final List<f> records;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final List<a> errors;

    public e(@NotNull c cVar, @Nullable List<h> list, @Nullable List<f> list2, @Nullable List<a> list3) {
        Intrinsics.checkNotNullParameter(cVar, "base");
        this.base = cVar;
        this.inputs = list;
        this.records = list2;
        this.errors = list3;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getBase() {
        return this.base;
    }

    @Nullable
    public final List<a> b() {
        return this.errors;
    }

    @Nullable
    public final List<h> c() {
        return this.inputs;
    }

    @Nullable
    public final List<f> d() {
        return this.records;
    }
}
