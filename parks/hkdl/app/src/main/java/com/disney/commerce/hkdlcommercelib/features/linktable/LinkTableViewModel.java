package com.disney.commerce.hkdlcommercelib.features.linktable;

import androidx.lifecycle.r1;
import com.couchbase.lite.internal.core.C4Constants;
import kn0.a;
import kn0.g;
import kn0.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import ln0.c0;
import ln0.d0;
import ln0.i;
import ln0.j0;
import ln0.k;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003J\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0003R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u001d8\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 ¨\u0006&"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "scannerRegex", "manualInputRegex", "poiLocationConfigUrl", C4Constants.LogDomain.DEFAULT, "routeToScannerTicket", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "clearTableNumber", "validatedTableNumber", "updateTableNumber", "(Ljava/lang/String;)V", "showAlert", "Lln0/d0;", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState;", "_linkTableUiState", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "linkTableUiState", "Lkotlinx/coroutines/flow/StateFlow;", "getLinkTableUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkn0/g;", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/RouteToScannerRegexData;", "_routeToScannerTicket", "Lkn0/g;", "Lln0/i;", "Lln0/i;", "getRouteToScannerTicket", "()Lln0/i;", "Lln0/c0;", "_routeBack", "Lln0/c0;", "routeBack", "getRouteBack", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLinkTableViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkTableViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,63:1\n230#2,5:64\n*S KotlinDebug\n*F\n+ 1 LinkTableViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableViewModel\n*L\n51#1:64,5\n*E\n"})
public final class LinkTableViewModel extends r1 {
    public static final int $stable = 8;
    private final d0<LinkTableUiState> _linkTableUiState;
    private final c0<Unit> _routeBack;
    private final g<RouteToScannerRegexData> _routeToScannerTicket;
    private final StateFlow<LinkTableUiState> linkTableUiState;
    private final i<Unit> routeBack;
    private final i<RouteToScannerRegexData> routeToScannerTicket;

    public LinkTableViewModel() {
        d0<LinkTableUiState> d0VarA = s0.a(new LinkTableUiState.PendingToLink(false, 1, null));
        this._linkTableUiState = d0VarA;
        this.linkTableUiState = k.c(d0VarA);
        g<RouteToScannerRegexData> gVarB = j.b(-2, (a) null, (Function1) null, 6, (Object) null);
        this._routeToScannerTicket = gVarB;
        this.routeToScannerTicket = k.W(gVarB);
        c0<Unit> c0VarB = j0.b(0, 1, (a) null, 4, (Object) null);
        this._routeBack = c0VarB;
        this.routeBack = k.d0(k.b(c0VarB), 1);
    }

    public final void clearTableNumber() {
        this._linkTableUiState.h(new LinkTableUiState.PendingToLink(false, 1, null));
    }

    public final StateFlow<LinkTableUiState> getLinkTableUiState() {
        return this.linkTableUiState;
    }

    public final i<Unit> getRouteBack() {
        return this.routeBack;
    }

    public final i<RouteToScannerRegexData> getRouteToScannerTicket() {
        return this.routeToScannerTicket;
    }

    public final void routeToScannerTicket(String scannerRegex, String manualInputRegex, String poiLocationConfigUrl) {
        Intrinsics.checkNotNullParameter(scannerRegex, "scannerRegex");
        Intrinsics.checkNotNullParameter(manualInputRegex, "manualInputRegex");
        Intrinsics.checkNotNullParameter(poiLocationConfigUrl, "poiLocationConfigUrl");
        this._routeToScannerTicket.d(new RouteToScannerRegexData(scannerRegex, manualInputRegex, poiLocationConfigUrl));
    }

    public final void showAlert() {
        Object value;
        Object value2;
        if (this._linkTableUiState.getValue() instanceof LinkTableUiState.PendingToLink) {
            d0<LinkTableUiState> d0Var = this._linkTableUiState;
            do {
                value = d0Var.getValue();
                value2 = this._linkTableUiState.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableUiState.PendingToLink");
            } while (!d0Var.b(value, ((LinkTableUiState.PendingToLink) value2).copy(true)));
        }
    }

    public final void updateTableNumber(String validatedTableNumber) {
        Intrinsics.checkNotNullParameter(validatedTableNumber, "validatedTableNumber");
        this._linkTableUiState.h(new LinkTableUiState.Linked(validatedTableNumber));
        this._routeBack.h(Unit.INSTANCE);
    }
}
