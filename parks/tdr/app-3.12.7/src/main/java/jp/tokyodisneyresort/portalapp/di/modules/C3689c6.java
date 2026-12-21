package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.c6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ_\u0010%\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\rH\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020$H\u0007¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010'\u001a\u00020\rH\u0007¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u0002022\u0006\u0010'\u001a\u00020\rH\u0007¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010'\u001a\u00020\rH\u0007¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002082\u0006\u0010+\u001a\u00020$H\u0007¢\u0006\u0004\b9\u0010:¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/c6;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "g", "(Lv8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "f", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "LR7/l;", "fastPassLogic", "Lp8/C;", "ticketLogic", "Lg8/k;", "premierAccessLogic", "LQ7/f;", "facilityLogic", "Lq8/a;", "ticketAndHistoryLogic", "Lh8/h;", "priorityPassLogic", "La8/f;", "mobileOrderLogic", "Lb8/e;", "myPlanLogic", "LK7/a;", "creditLogic", "Lf8/f;", "parkLogic", "Lw8/V3;", "e", "(LR7/l;Lp8/C;Lg8/k;LQ7/f;Lq8/a;Lh8/h;La8/f;Lb8/e;LK7/a;Lf8/f;)Lw8/V3;", "activityStore", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "i", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "activityCreator", "Lx8/b;", "h", "(Lw8/V3;)Lx8/b;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "d", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "c", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;", "b", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;", "Ly8/b;", "a", "(Lw8/V3;)Ly8/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3689c6 {
    public final p322y8.b a(p296w8.V3 activityCreator) {
        C4448t.f(activityCreator, "activityCreator");
        return activityCreator;
    }

    public final ContentTimeSelectScreenShareStore b(RefactoredFastPassScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }

    public final FacilityDetailScreenStore c(RefactoredFastPassScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }

    public final FacilitySelectScreenStore d(RefactoredFastPassScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }

    public final p296w8.V3 e(R7.l fastPassLogic, p205p8.C ticketLogic, p088g8.k premierAccessLogic, Q7.f facilityLogic, p218q8.a ticketAndHistoryLogic, p101h8.h priorityPassLogic, p009a8.f mobileOrderLogic, p023b8.e myPlanLogic, K7.a creditLogic, p075f8.f parkLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(premierAccessLogic, "premierAccessLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C4448t.f(priorityPassLogic, "priorityPassLogic");
        C4448t.f(mobileOrderLogic, "mobileOrderLogic");
        C4448t.f(myPlanLogic, "myPlanLogic");
        C4448t.f(creditLogic, "creditLogic");
        C4448t.f(parkLogic, "parkLogic");
        return new p296w8.V3(fastPassLogic, premierAccessLogic, ticketLogic, facilityLogic, ticketAndHistoryLogic, priorityPassLogic, mobileOrderLogic, myPlanLogic, creditLogic, parkLogic);
    }

    public final RefactoredFastPassScreenStore f(RefactoredFastPassActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (RefactoredFastPassScreenStore) new androidx.p013lifecycle.K(activity, viewModelFactory).a(RefactoredFastPassScreenStore.class);
    }

    public final androidx.p013lifecycle.I g(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new RefactoredFastPassScreenStore(dispatcher);
    }

    public final p309x8.b h(p296w8.V3 activityCreator) {
        C4448t.f(activityCreator, "activityCreator");
        return activityCreator;
    }

    public final TicketSelectScreenStore i(RefactoredFastPassScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }
}
