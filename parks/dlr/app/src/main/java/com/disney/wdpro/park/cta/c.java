package com.disney.wdpro.park.cta;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.dash.dao.s;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.ExperienceCTAsModel;
import com.disney.wdpro.facilityui.fragments.detail.q;
import com.disney.wdpro.support.views.j;
import ho.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;
import zg0.l;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/park/cta/c;", "Lho/b;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/dash/dao/s;", "experienceCtasDAO", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lho/e;", "findOnMapProvider", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/dash/dao/s;Lkotlinx/coroutines/l0;Lho/e;)V", "", "d", "()V", "e", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "finderDetailModel", "", "Lcom/disney/wdpro/support/views/j;", "a", "(Lcom/disney/wdpro/facilityui/fragments/detail/q;)Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/dash/dao/s;", "Lkotlinx/coroutines/l0;", "Lho/e;", "Lro/x;", "finderItem", "Lro/x;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/disney/wdpro/facility/model/ExperienceCTAsModel$CTASection;", "cachedCTAs", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDynamicCTAProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicCTAProvider.kt\ncom/disney/wdpro/park/cta/DynamicCTAProvider\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n216#2,2:118\n216#2,2:121\n1#3:120\n*S KotlinDebug\n*F\n+ 1 DynamicCTAProvider.kt\ncom/disney/wdpro/park/cta/DynamicCTAProvider\n*L\n48#1:118,2\n109#1:121,2\n*E\n"})
public final class c implements ho.b {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final ConcurrentHashMap<String, ExperienceCTAsModel.CTASection> cachedCTAs;

    @NotNull
    private final Context context;

    @NotNull
    private final s experienceCtasDAO;

    @NotNull
    private final e findOnMapProvider;
    private x finderItem;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final p0 scope;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.cta.DynamicCTAProvider$1", f = "DynamicCTAProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            c.this.d();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.cta.DynamicCTAProvider$getCTAs$2", f = "DynamicCTAProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            c.this.d();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.cta.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.cta.DynamicCTAProvider$getCTAs$4", f = "DynamicCTAProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0005c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C0005c(Continuation<? super C0005c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new C0005c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            c.this.e();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public c(@NotNull Context context, @NotNull k kVar, @NotNull s sVar, @Named("ioDispatcher") @NotNull l0 l0Var, @NotNull e eVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(sVar, "experienceCtasDAO");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(eVar, "findOnMapProvider");
        this.context = context;
        this.analyticsHelper = kVar;
        this.experienceCtasDAO = sVar;
        this.ioDispatcher = l0Var;
        this.findOnMapProvider = eVar;
        this.cachedCTAs = new ConcurrentHashMap<>();
        p0 p0VarA = q0.a(l0Var);
        this.scope = p0VarA;
        i.d(p0VarA, (CoroutineContext) null, (r0) null, new a(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        Object obj;
        ExperienceCTAsModel experienceCTAsModel;
        Map ctas;
        try {
            Result.Companion companion = Result.Companion;
            g gVarA = this.experienceCtasDAO.a();
            Unit unit = null;
            if (gVarA != null && (experienceCTAsModel = (ExperienceCTAsModel) CollectionsKt.firstOrNull(gVarA)) != null && (ctas = experienceCTAsModel.getCtas()) != null) {
                for (Map.Entry entry : ctas.entrySet()) {
                    this.cachedCTAs.put((String) entry.getKey(), (ExperienceCTAsModel.CTASection) entry.getValue());
                }
                unit = Unit.INSTANCE;
            }
            obj = Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Result.exceptionOrNull-impl(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        ExperienceCTAsModel experienceCTAsModel;
        Map ctas;
        g gVarA = this.experienceCtasDAO.a();
        if (gVarA == null || (experienceCTAsModel = (ExperienceCTAsModel) CollectionsKt.firstOrNull(gVarA)) == null || (ctas = experienceCTAsModel.getCtas()) == null) {
            return;
        }
        for (Map.Entry entry : ctas.entrySet()) {
            String str = (String) entry.getKey();
            ExperienceCTAsModel.CTASection cTASection = (ExperienceCTAsModel.CTASection) entry.getValue();
            if (!Intrinsics.areEqual(this.cachedCTAs.get(str), cTASection)) {
                this.cachedCTAs.put(str, cTASection);
            }
        }
    }

    @NotNull
    public List<j> a(@Nullable q finderDetailModel) {
        Set setEmptySet;
        ExperienceCTAsModel.CTASection cTASection;
        x xVar;
        ExperienceCTAsModel.DeeplinkCta deeplinkCta;
        String deepLink;
        if (finderDetailModel != null) {
            x xVarN = finderDetailModel.n();
            Intrinsics.checkNotNullExpressionValue(xVarN, "getFinderItem(...)");
            this.finderItem = xVarN;
        }
        if (finderDetailModel == null || (setEmptySet = finderDetailModel.p()) == null) {
            setEmptySet = SetsKt.emptySet();
        }
        if (com.disney.wdpro.facilityui.util.c.Companion.f(setEmptySet)) {
            return new ArrayList();
        }
        if (this.cachedCTAs.isEmpty()) {
            i.e(this.ioDispatcher, new b(null));
        }
        ArrayList arrayList = new ArrayList();
        x xVar2 = this.finderItem;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderItem");
            xVar2 = null;
        }
        CTAConfigurable cTAConfigurableT1 = xVar2.t1();
        if (cTAConfigurableT1 != null) {
            for (CTAConfigurable.CtaData ctaData : cTAConfigurableT1.getDetail()) {
                if (!setEmptySet.contains(ctaData.getId()) && (cTASection = this.cachedCTAs.get(ctaData.getId())) != null) {
                    if (finderDetailModel != null && !finderDetailModel.J() && (deeplinkCta = cTASection.getDeeplinkCta()) != null) {
                        ExperienceCTAsModel.DeeplinkCta deeplinkCta2 = cTASection.getDeeplinkCta();
                        deeplinkCta.setDeepLink(String.valueOf((deeplinkCta2 == null || (deepLink = deeplinkCta2.getDeepLink()) == null) ? null : l.a.a(deepLink, MapsKt.mapOf(new Pair(com.disney.wdpro.park.deeplink.s.PRESENTATION_STYLE, "STACK")))));
                    }
                    String id = ctaData.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    x xVar3 = this.finderItem;
                    if (xVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("finderItem");
                        xVar = null;
                    } else {
                        xVar = xVar3;
                    }
                    arrayList.add(new com.disney.wdpro.park.cta.b(id, cTASection, xVar, this.context, this.analyticsHelper));
                }
            }
        }
        x xVar4 = this.finderItem;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderItem");
            xVar4 = null;
        }
        if (!(xVar4 instanceof ro.d)) {
            i.d(this.scope, (CoroutineContext) null, (r0) null, new C0005c(null), 3, (Object) null);
            return arrayList;
        }
        List<j> listA = this.findOnMapProvider.a(finderDetailModel);
        Intrinsics.checkNotNullExpressionValue(listA, "getCTAs(...)");
        return listA;
    }
}
