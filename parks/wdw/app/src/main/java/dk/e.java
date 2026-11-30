package dk;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Ldk/e;", ResidentOffersDataFactory.EMPTY_STRING, "Ldk/b;", "lotteryGenerator", "Ldk/a;", "languageProvider", "<init>", "(Ldk/b;Ldk/a;)V", "a", "Ldk/b;", "b", "Ldk/a;", "Lcj/c;", "c", "Lcj/c;", "logger", "survey_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTargetingValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TargetingValidator.kt\ncom/contentsquare/android/survey/targeting/TargetingValidator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1747#2,3:76\n1747#2,3:79\n*S KotlinDebug\n*F\n+ 1 TargetingValidator.kt\ncom/contentsquare/android/survey/targeting/TargetingValidator\n*L\n26#1:76,3\n59#1:79,3\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b lotteryGenerator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final a languageProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    public e(b bVar, a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "lotteryGenerator");
        Intrinsics.checkNotNullParameter(aVar, "languageProvider");
        this.lotteryGenerator = bVar;
        this.languageProvider = aVar;
        this.logger = new cj.c("TargetingValidator");
    }

    public /* synthetic */ e(b bVar, a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new b() : bVar, (i & 2) != 0 ? new a() : aVar);
    }
}
