package hp;

import com.disney.wdpro.facility.model.CarouselCTAsModel;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u000e"}, d2 = {"Lhp/l;", "Ljs/c;", "Lep/w;", "database", "Lep/i;", "channel", "<init>", "(Lep/w;Lep/i;)V", "Lcom/disney/wdpro/facility/model/CarouselCTAsModel;", "a", "()Lcom/disney/wdpro/facility/model/CarouselCTAsModel;", "Lep/w;", "Lep/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBDashboardCarouselCTAsDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBDashboardCarouselCTAsDAO.kt\ncom/disney/wdpro/dash/dao/CBDashboardCarouselCTAsDAO\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,27:1\n23#2:28\n*S KotlinDebug\n*F\n+ 1 CBDashboardCarouselCTAsDAO.kt\ncom/disney/wdpro/dash/dao/CBDashboardCarouselCTAsDAO\n*L\n22#1:28\n*E\n"})
public final class l implements js.c {
    private final ln0.i channel;
    private final ln0.w database;

    public l(ln0.w wVar, ln0.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // js.c
    public CarouselCTAsModel a() {
        ln0.w wVar = this.database;
        dp.g document = wVar.getDocument(wVar.getDocumentMetaId("dashboard-carouselcta-module", this.channel), CarouselCTAsModel.class, new kp.j(CarouselCTAsModel.class));
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return (CarouselCTAsModel) CollectionsKt.firstOrNull(document);
    }
}
