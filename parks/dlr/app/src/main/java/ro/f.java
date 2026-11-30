package ro;

import android.content.Context;
import com.disney.wdpro.facilityui.n2;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lro/f;", "Lro/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends b {
    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Pattern patternCompile = Pattern.compile(context.getString(n2.finder_list_sorter_english_regex));
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        super(patternCompile);
    }
}
