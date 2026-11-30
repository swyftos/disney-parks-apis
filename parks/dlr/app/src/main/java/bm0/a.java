package bm0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ljava/util/Date;", Utils.Str.EMPTY_STRING, "millis", "a", "(Ljava/util/Date;J)Ljava/util/Date;", "core_release"}, k = 2, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\nio/heap/core/common/util/ExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,124:1\n1179#2,2:125\n1253#2,4:127\n1238#2,4:148\n1#3:131\n467#4,7:132\n515#4:139\n500#4,6:140\n442#4:146\n392#4:147\n515#4:152\n500#4,6:153\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\nio/heap/core/common/util/ExtensionsKt\n*L\n13#1:125,2\n13#1:127,4\n104#1:148,4\n51#1:132,7\n90#1:139\n90#1:140,6\n104#1:146\n104#1:147\n115#1:152\n115#1:153,6\n*E\n"})
public final class a {
    @NotNull
    public static final Date a(@NotNull Date date, long j) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return new Date(date.getTime() + j);
    }
}
