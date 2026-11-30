package t9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import r9.d;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\r8WX\u0096\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u0012"}, d2 = {"Lt9/b;", "Lq9/c;", "Lr9/d;", "openHelper", "<init>", "(Lr9/d;)V", ResidentOffersDataFactory.EMPTY_STRING, "fileName", "Lt9/a;", "b", "(Ljava/lang/String;)Lt9/a;", "a", "Lr9/d;", ResidentOffersDataFactory.EMPTY_STRING, "()Z", "hasConnectionPool$annotations", "()V", "hasConnectionPool", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements q9.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d openHelper;

    public b(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "openHelper");
        this.openHelper = dVar;
    }

    @Override // q9.c
    @JvmName(name = "hasConnectionPool")
    public boolean a() {
        return true;
    }

    @Override // q9.c
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a open(@NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String name = this.openHelper.getName();
        if (name == null) {
            if (!Intrinsics.areEqual(fileName, ":memory:")) {
                throw new IllegalArgumentException(("This driver is configured to open an in-memory database but a file-based named '" + fileName + "' was requested.").toString());
            }
        } else if (!Intrinsics.areEqual(name, fileName) && !Intrinsics.areEqual(StringsKt.substringAfterLast$default(name, '/', (String) null, 2, (Object) null), StringsKt.substringAfterLast$default(fileName, '/', (String) null, 2, (Object) null))) {
            throw new IllegalArgumentException(("This driver is configured to open a database named '" + this.openHelper.getName() + "' but '" + fileName + "' was requested.").toString());
        }
        return new a(this.openHelper.getWritableDatabase());
    }
}
