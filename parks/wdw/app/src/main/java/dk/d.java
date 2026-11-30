package dk;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Ldk/d;", ResidentOffersDataFactory.EMPTY_STRING, "Ldk/e;", "targetingValidator", "Ldk/c;", "persistConditionChecker", "<init>", "(Ldk/e;Ldk/c;)V", "a", "Ldk/e;", "b", "Ldk/c;", "Lcj/c;", "c", "Lcj/c;", "logger", "survey_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final e targetingValidator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final c persistConditionChecker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    public d(e eVar, c cVar) {
        Intrinsics.checkNotNullParameter(eVar, "targetingValidator");
        Intrinsics.checkNotNullParameter(cVar, "persistConditionChecker");
        this.targetingValidator = eVar;
        this.persistConditionChecker = cVar;
        this.logger = new cj.c("CSQSurveyEligibilityChecker");
    }

    public /* synthetic */ d(e eVar, c cVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new e(null, null, 3, null) : eVar, cVar);
    }
}
