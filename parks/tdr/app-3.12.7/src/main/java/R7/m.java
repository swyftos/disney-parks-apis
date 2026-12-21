package R7;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenFastPassService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassAttractionService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassService;
import jp.tokyodisneyresort.portalapp.domain.apis.StandbyPassAttractionService;

/* JADX INFO: compiled from: FastPassLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class m implements p022b7.d<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<CtokenFastPassService> f10585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<CtokenStandbyPassService> f10586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<StandbyPassAttractionService> f10587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<CtokenStandbyPassAttractionService> f10588d;

    public m(p139k7.b<CtokenFastPassService> bVar, p139k7.b<CtokenStandbyPassService> bVar2, p139k7.b<StandbyPassAttractionService> bVar3, p139k7.b<CtokenStandbyPassAttractionService> bVar4) {
        this.f10585a = bVar;
        this.f10586b = bVar2;
        this.f10587c = bVar3;
        this.f10588d = bVar4;
    }

    public static m a(p139k7.b<CtokenFastPassService> bVar, p139k7.b<CtokenStandbyPassService> bVar2, p139k7.b<StandbyPassAttractionService> bVar3, p139k7.b<CtokenStandbyPassAttractionService> bVar4) {
        return new m(bVar, bVar2, bVar3, bVar4);
    }

    public static l c(CtokenFastPassService ctokenFastPassService, CtokenStandbyPassService ctokenStandbyPassService, StandbyPassAttractionService standbyPassAttractionService, CtokenStandbyPassAttractionService ctokenStandbyPassAttractionService) {
        return new l(ctokenFastPassService, ctokenStandbyPassService, standbyPassAttractionService, ctokenStandbyPassAttractionService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c(this.f10585a.get(), this.f10586b.get(), this.f10587c.get(), this.f10588d.get());
    }
}
