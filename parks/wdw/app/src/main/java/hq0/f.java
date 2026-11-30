package hq0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lhq0/f;", "Lhq0/c;", "Lgq0/a;", EADetailsManagerImpl.TYPE, "", "startOffset", "endOffset", "<init>", "(Lgq0/a;II)V", "", "Lhq0/a;", "getChildren", "()Ljava/util/List;", "children", "e", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class f extends c {

    @NotNull
    private static final ArrayList<a> f = new ArrayList<>(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull gq0.a aVar, int i, int i2) {
        super(aVar, i, i2);
        Intrinsics.checkNotNullParameter(aVar, EADetailsManagerImpl.TYPE);
    }

    @Override // hq0.a
    @NotNull
    public List<a> getChildren() {
        return f;
    }
}
