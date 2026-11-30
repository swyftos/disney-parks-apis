package m9;

import k9.d;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8WX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lm9/b;", "Lj9/c;", "Lk9/d;", "openHelper", "<init>", "(Lk9/d;)V", "", "fileName", "Lm9/a;", "c", "(Ljava/lang/String;)Lm9/a;", "a", "Lk9/d;", "", "b", "()Z", "hasConnectionPool$annotations", "()V", "hasConnectionPool", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements j9.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final d openHelper;

    public b(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "openHelper");
        this.openHelper = dVar;
    }

    @Override // j9.c
    @JvmName(name = "hasConnectionPool")
    public boolean b() {
        return true;
    }

    @Override // j9.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a a(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String str = this.openHelper.getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String();
        if (str == null) {
            if (!Intrinsics.areEqual(fileName, ":memory:")) {
                throw new IllegalArgumentException(("This driver is configured to open an in-memory database but a file-based named '" + fileName + "' was requested.").toString());
            }
        } else if (!Intrinsics.areEqual(str, fileName) && !Intrinsics.areEqual(StringsKt.substringAfterLast$default(str, '/', (String) null, 2, (Object) null), StringsKt.substringAfterLast$default(fileName, '/', (String) null, 2, (Object) null))) {
            throw new IllegalArgumentException(("This driver is configured to open a database named '" + this.openHelper.getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String() + "' but '" + fileName + "' was requested.").toString());
        }
        return new a(this.openHelper.getWritableDatabase());
    }
}
