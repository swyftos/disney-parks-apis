package hl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import il.a0;
import il.i;
import il.k;
import il.m;
import il.o;
import il.q;
import il.s;
import il.u;
import il.w;
import il.y;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\b\u0007\u0018\u00002\u00020\u0001B\u0081\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\"\u00100R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b7\u00109\u001a\u0004\b*\u0010:R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b(\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b$\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b5\u0010CR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b3\u0010D\u001a\u0004\b1\u0010ER\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b?\u0010F\u001a\u0004\bA\u0010GR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b.\u0010JR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b,\u0010K\u001a\u0004\b&\u0010LR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bH\u0010O¨\u0006P"}, d2 = {"Lhl/g;", C4Constants.LogDomain.DEFAULT, "Lil/s;", "orderListUseCase", "Lil/q;", "orderDetailUseCase", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "uiConfigUseCase", "Lil/a;", "configProductListUseCase", "Lil/w;", "profileSessionUseCase", "Lil/o;", "myExperienceUseCase", "Lil/e;", "myExperienceDetailUseCase", "Lil/m;", "myExperienceTemplateUseCase", "Lil/y;", "redemptionStatusUseCase", "Lil/k;", "myExperienceServeMethodUseCase", "Lil/i;", "myExperienceNoteSectionUseCase", "Lil/u;", "prepareFoodSectionUseCase", "Lil/g;", "myExperienceMyOrderSectionUseCase", "Lil/c;", "myExpAlertMessageUseCase", "Lil/a0;", "translationUseCase", "<init>", "(Lil/s;Lil/q;Lcom/disney/hkdlcore/domain/UiConfigUseCase;Lil/a;Lil/w;Lil/o;Lil/e;Lil/m;Lil/y;Lil/k;Lil/i;Lil/u;Lil/g;Lil/c;Lil/a0;)V", "a", "Lil/s;", "i", "()Lil/s;", "b", "Lil/q;", "h", "()Lil/q;", "c", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "n", "()Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "d", "Lil/a;", "()Lil/a;", "e", "Lil/w;", "k", "()Lil/w;", "f", "Lil/o;", "g", "()Lil/o;", "Lil/e;", "()Lil/e;", "Lil/m;", "getMyExperienceTemplateUseCase", "()Lil/m;", "Lil/y;", "l", "()Lil/y;", "j", "Lil/k;", "()Lil/k;", "Lil/i;", "()Lil/i;", "Lil/u;", "()Lil/u;", "m", "Lil/g;", "()Lil/g;", "Lil/c;", "()Lil/c;", "o", "Lil/a0;", "()Lil/a0;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final s orderListUseCase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final q orderDetailUseCase;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final UiConfigUseCase uiConfigUseCase;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final il.a configProductListUseCase;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final w profileSessionUseCase;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final o myExperienceUseCase;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final il.e myExperienceDetailUseCase;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final m myExperienceTemplateUseCase;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final y redemptionStatusUseCase;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final k myExperienceServeMethodUseCase;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final i myExperienceNoteSectionUseCase;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final u prepareFoodSectionUseCase;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final il.g myExperienceMyOrderSectionUseCase;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final il.c myExpAlertMessageUseCase;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final a0 translationUseCase;

    @Inject
    public g(s sVar, q qVar, UiConfigUseCase uiConfigUseCase, il.a aVar, w wVar, o oVar, il.e eVar, m mVar, y yVar, k kVar, i iVar, u uVar, il.g gVar, il.c cVar, a0 a0Var) {
        Intrinsics.checkNotNullParameter(sVar, "orderListUseCase");
        Intrinsics.checkNotNullParameter(qVar, "orderDetailUseCase");
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        Intrinsics.checkNotNullParameter(aVar, "configProductListUseCase");
        Intrinsics.checkNotNullParameter(wVar, "profileSessionUseCase");
        Intrinsics.checkNotNullParameter(oVar, "myExperienceUseCase");
        Intrinsics.checkNotNullParameter(eVar, "myExperienceDetailUseCase");
        Intrinsics.checkNotNullParameter(mVar, "myExperienceTemplateUseCase");
        Intrinsics.checkNotNullParameter(yVar, "redemptionStatusUseCase");
        Intrinsics.checkNotNullParameter(kVar, "myExperienceServeMethodUseCase");
        Intrinsics.checkNotNullParameter(iVar, "myExperienceNoteSectionUseCase");
        Intrinsics.checkNotNullParameter(uVar, "prepareFoodSectionUseCase");
        Intrinsics.checkNotNullParameter(gVar, "myExperienceMyOrderSectionUseCase");
        Intrinsics.checkNotNullParameter(cVar, "myExpAlertMessageUseCase");
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        this.orderListUseCase = sVar;
        this.orderDetailUseCase = qVar;
        this.uiConfigUseCase = uiConfigUseCase;
        this.configProductListUseCase = aVar;
        this.profileSessionUseCase = wVar;
        this.myExperienceUseCase = oVar;
        this.myExperienceDetailUseCase = eVar;
        this.myExperienceTemplateUseCase = mVar;
        this.redemptionStatusUseCase = yVar;
        this.myExperienceServeMethodUseCase = kVar;
        this.myExperienceNoteSectionUseCase = iVar;
        this.prepareFoodSectionUseCase = uVar;
        this.myExperienceMyOrderSectionUseCase = gVar;
        this.myExpAlertMessageUseCase = cVar;
        this.translationUseCase = a0Var;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final il.a getConfigProductListUseCase() {
        return this.configProductListUseCase;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final il.c getMyExpAlertMessageUseCase() {
        return this.myExpAlertMessageUseCase;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final il.e getMyExperienceDetailUseCase() {
        return this.myExperienceDetailUseCase;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final il.g getMyExperienceMyOrderSectionUseCase() {
        return this.myExperienceMyOrderSectionUseCase;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final i getMyExperienceNoteSectionUseCase() {
        return this.myExperienceNoteSectionUseCase;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final k getMyExperienceServeMethodUseCase() {
        return this.myExperienceServeMethodUseCase;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final o getMyExperienceUseCase() {
        return this.myExperienceUseCase;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final q getOrderDetailUseCase() {
        return this.orderDetailUseCase;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final s getOrderListUseCase() {
        return this.orderListUseCase;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final u getPrepareFoodSectionUseCase() {
        return this.prepareFoodSectionUseCase;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final w getProfileSessionUseCase() {
        return this.profileSessionUseCase;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final y getRedemptionStatusUseCase() {
        return this.redemptionStatusUseCase;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final a0 getTranslationUseCase() {
        return this.translationUseCase;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final UiConfigUseCase getUiConfigUseCase() {
        return this.uiConfigUseCase;
    }
}
