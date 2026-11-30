package com.disney.wdpro.opp.dine.monitoring.menu_item;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorderImpl;
import hq.b;
import hq.c;
import hq.e;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$AddItemParams;", "params", "", "addItem", "(Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$AddItemParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$LoadImageParams;", "loadImage", "(Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$LoadImageParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", ServicesConstants.URL_PARAM_SWID, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderMenuItemEventRecorderImpl implements MobileOrderMenuItemEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileOrderEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileOrderMenuItemEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.recorder = mobileOrderEventRecorder;
        this.authenticationManager = fVar;
        this.swid = LazyKt.lazy(new Function0() { // from class: x20.a
            public final Object invoke() {
                return MobileOrderMenuItemEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileOrderMenuItemEventRecorderImpl mobileOrderMenuItemEventRecorderImpl) {
        return a.a(mobileOrderMenuItemEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorder
    public void addItem(@NotNull MobileOrderMenuItemEventRecorder.AddItemParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderMenuItemEventRecorder.AddItemParams.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = qq.a.MenuItem.getSection();
        String eventName = params.getEventName();
        MobileOrderMenuItemEventRecorder.AddItemParams.Failure failure = (MobileOrderMenuItemEventRecorder.AddItemParams.Failure) params;
        b bVar = new b(swid, (String) null, section, eventName, failure.getState(), failure.getLogType(), (String) null, failure.getErrorDescription(), "Invalid", 66, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(oq.a.FacilityId.getKey(), failure.getFacilityId());
        String key = oq.a.ItemName.getKey();
        String itemName = failure.getItemName();
        if (itemName == null) {
            itemName = "";
        }
        map.put(key, itemName);
        map.put(oq.a.ItemUUID.getKey(), failure.getItemUUID());
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorder
    public void loadImage(@NotNull MobileOrderMenuItemEventRecorder.LoadImageParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderMenuItemEventRecorder.LoadImageParams.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = qq.a.MenuItem.getSection();
        String eventName = params.getEventName();
        MobileOrderMenuItemEventRecorder.LoadImageParams.Failure failure = (MobileOrderMenuItemEventRecorder.LoadImageParams.Failure) params;
        c state = failure.getState();
        e logType = failure.getLogType();
        Exception error = failure.getError();
        b bVar = new b(swid, (String) null, section, eventName, state, logType, (String) null, error != null ? error.getMessage() : null, (String) null, 322, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(oq.a.FacilityId.getKey(), failure.getFacilityId());
        map.put(oq.a.ItemUUID.getKey(), failure.getItemUUID());
        map.put(oq.a.Url.getKey(), failure.getUrl());
        map.put(oq.a.ItemName.getKey(), failure.getItemName());
        map.put(oq.a.StackTrace.getKey(), z.a(failure.getError()));
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
