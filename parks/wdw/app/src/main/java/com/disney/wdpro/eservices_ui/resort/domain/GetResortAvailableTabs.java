package com.disney.wdpro.eservices_ui.resort.domain;

import com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredArrivalAdapter;
import com.disney.wdpro.eservices_ui.resort.config.ResortReservationTabs;
import com.disney.wdpro.eservices_ui.resort.data.usecase.UseCaseInput;
import com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import gp.x;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/domain/GetResortAvailableTabs;", "Lcom/disney/wdpro/eservices_ui/resort/data/usecase/UseCaseInput;", "Lgp/x;", "", "Lcom/disney/wdpro/eservices_ui/resort/config/ResortReservationTabs;", "Lcom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManager;", "resortFacilitiesUIManager", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManager;)V", "input", "call", "(Lgp/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManager;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nGetResortAvailableTabs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetResortAvailableTabs.kt\ncom/disney/wdpro/eservices_ui/resort/domain/GetResortAvailableTabs\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1869#2,2:47\n*S KotlinDebug\n*F\n+ 1 GetResortAvailableTabs.kt\ncom/disney/wdpro/eservices_ui/resort/domain/GetResortAvailableTabs\n*L\n21#1:47,2\n*E\n"})
public class GetResortAvailableTabs implements UseCaseInput<x, List<? extends ResortReservationTabs>> {

    @NotNull
    private final ResortFacilitiesUIManager resortFacilitiesUIManager;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.domain.GetResortAvailableTabs$call$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.domain.GetResortAvailableTabs", f = "GetResortAvailableTabs.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {RequiredArrivalAdapter.END_TIME}, m = "call$suspendImpl", n = {"$this", "input", "availableTabs", "$this$forEach$iv", "element$iv", "tab", "$i$f$forEach", "$i$a$-forEach-GetResortAvailableTabs$call$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetResortAvailableTabs.call$suspendImpl(GetResortAvailableTabs.this, null, this);
        }
    }

    @Inject
    public GetResortAvailableTabs(@NotNull ResortFacilitiesUIManager resortFacilitiesUIManager) {
        Intrinsics.checkNotNullParameter(resortFacilitiesUIManager, "resortFacilitiesUIManager");
        this.resortFacilitiesUIManager = resortFacilitiesUIManager;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x012b A[LOOP:0: B:15:0x0068->B:40:0x012b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00ac -> B:27:0x00b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    static /* synthetic */ java.lang.Object call$suspendImpl(com.disney.wdpro.eservices_ui.resort.domain.GetResortAvailableTabs r17, gp.x r18, kotlin.coroutines.Continuation<? super java.util.List<? extends com.disney.wdpro.eservices_ui.resort.config.ResortReservationTabs>> r19) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.eservices_ui.resort.domain.GetResortAvailableTabs.call$suspendImpl(com.disney.wdpro.eservices_ui.resort.domain.GetResortAvailableTabs, gp.x, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.disney.wdpro.eservices_ui.resort.data.usecase.UseCaseInput
    @Nullable
    public Object call(@Nullable x xVar, @NotNull Continuation<? super List<? extends ResortReservationTabs>> continuation) {
        return call$suspendImpl(this, xVar, continuation);
    }
}
