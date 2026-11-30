package dk;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Ldk/c;", ResidentOffersDataFactory.EMPTY_STRING, "Lbk/a;", "surveyPrefs", "<init>", "(Lbk/a;)V", "a", "Lbk/a;", "Lcj/c;", "b", "Lcj/c;", "logger", "survey_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final bk.a surveyPrefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    public c(bk.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "surveyPrefs");
        this.surveyPrefs = aVar;
        this.logger = new cj.c("PersistConditionChecker");
    }
}
