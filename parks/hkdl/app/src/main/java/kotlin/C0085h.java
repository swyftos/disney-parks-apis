package kotlin;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import o0.d2;

/* JADX INFO: renamed from: kh0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lkh0/h;", "Lkh0/c0;", MMEConstants.EMPTY, MMEConstants.EMPTY, "Lo0/d2;", "inlineContent", "<init>", "(Ljava/util/Map;)V", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class C0085h implements c0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map<String, d2> inlineContent;

    public C0085h(Map<String, d2> map) {
        Intrinsics.checkNotNullParameter(map, "inlineContent");
        this.inlineContent = map;
    }

    @Override // kotlin.c0
    public Map<String, d2> a() {
        return this.inlineContent;
    }
}
