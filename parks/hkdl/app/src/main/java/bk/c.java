package bk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lbk/c;", "", "Lzj/a;", "surveyPrefs", "<init>", "(Lzj/a;)V", "a", "Lzj/a;", "Laj/c;", "b", "Laj/c;", "logger", "survey_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final zj.a surveyPrefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final aj.c logger;

    public c(zj.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "surveyPrefs");
        this.surveyPrefs = aVar;
        this.logger = new aj.c("PersistConditionChecker");
    }
}
