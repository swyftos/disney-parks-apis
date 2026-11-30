package yi0;

import android.text.format.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0010J\u001d\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0010J\u001d\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\tJ\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\rJ\u0015\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lyi0/c;", "", "<init>", "()V", "", "before", "after", "", "a", "(JJ)I", "timestamp", "", "h", "(J)Z", "currentTimestamp", "d", "(JJ)Z", "", "l", "(J)Ljava/lang/String;", "j", "(JJ)Ljava/lang/String;", "f", "c", "b", "e", "seconds", "i", "(I)I", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateUtils.kt\ncom/salesforce/android/smi/ui/internal/common/domain/DateUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public final class c {

    @NotNull
    public static final c a = new c();

    private c() {
    }

    private final int a(long before, long after) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return (int) (timeUnit.toDays(after) - timeUnit.toDays(before));
    }

    private final boolean d(long timestamp, long currentTimestamp) {
        return a(timestamp, currentTimestamp) <= 7;
    }

    public static /* synthetic */ boolean g(c cVar, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = new Date().getTime();
        }
        return cVar.f(j, j2);
    }

    private final boolean h(long timestamp) {
        return DateUtils.isToday(timestamp + 86400000);
    }

    public static /* synthetic */ String k(c cVar, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = new Date().getTime();
        }
        return cVar.j(j, j2);
    }

    public final int b(long before, long after) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return (int) (timeUnit.toSeconds(after) - timeUnit.toSeconds(before));
    }

    public final boolean c(long before, long after) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(before);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(after);
        return calendar.get(6) != calendar2.get(6);
    }

    public final boolean e(long timestamp) {
        return DateUtils.isToday(timestamp);
    }

    public final boolean f(long timestamp, long currentTimestamp) {
        return b(timestamp, currentTimestamp) < 5;
    }

    public final int i(int seconds) {
        return (int) Math.ceil(((double) seconds) / ((double) 60));
    }

    @NotNull
    public final String j(long timestamp, long currentTimestamp) {
        if (e(timestamp) || h(timestamp)) {
            return DateUtils.getRelativeTimeSpanString(timestamp, currentTimestamp, 86400000L).toString() + " - " + l(timestamp);
        }
        if (d(timestamp, currentTimestamp)) {
            String str = new SimpleDateFormat("EEE - hh:mm aa", d.a.a()).format(new Date(timestamp));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = new SimpleDateFormat("MMM d - hh:mm aa", d.a.a()).format(new Date(timestamp));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @NotNull
    public final String l(long timestamp) {
        String str = new SimpleDateFormat("hh:mm aa", d.a.a()).format(new Date(timestamp));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
