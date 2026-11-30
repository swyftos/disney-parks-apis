package com.disney.wdpro.opp.dine.monitoring.menu_item;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorderImpl;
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
import xq.b;
import xq.c;
import xq.e;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;", "recorder", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", ServicesConstants.URL_PARAM_SWID, "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "addItem", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$AddItemParams;", "loadImage", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$LoadImageParams;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderMenuItemEventRecorderImpl implements MobileOrderMenuItemEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileOrderEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileOrderMenuItemEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.recorder = mobileOrderEventRecorder;
        this.authenticationManager = authenticationManager;
        this.swid = LazyKt.lazy(new Function0() { // from class: l30.a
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
        String section = gr.a.MenuItem.getSection();
        String eventName = params.getEventName();
        MobileOrderMenuItemEventRecorder.AddItemParams.Failure failure = (MobileOrderMenuItemEventRecorder.AddItemParams.Failure) params;
        b bVar = new b(swid, (String) null, section, eventName, failure.getState(), failure.getLogType(), (String) null, failure.getErrorDescription(), "Invalid", 66, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(er.a.FacilityId.getKey(), failure.getFacilityId());
        String key = er.a.ItemName.getKey();
        String itemName = failure.getItemName();
        if (itemName == null) {
            itemName = "";
        }
        map.put(key, itemName);
        map.put(er.a.ItemUUID.getKey(), failure.getItemUUID());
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
        String section = gr.a.MenuItem.getSection();
        String eventName = params.getEventName();
        MobileOrderMenuItemEventRecorder.LoadImageParams.Failure failure = (MobileOrderMenuItemEventRecorder.LoadImageParams.Failure) params;
        c state = failure.getState();
        e logType = failure.getLogType();
        Exception error = failure.getError();
        b bVar = new b(swid, (String) null, section, eventName, state, logType, (String) null, error != null ? error.getMessage() : null, (String) null, 322, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(er.a.FacilityId.getKey(), failure.getFacilityId());
        map.put(er.a.ItemUUID.getKey(), failure.getItemUUID());
        map.put(er.a.Url.getKey(), failure.getUrl());
        map.put(er.a.ItemName.getKey(), failure.getItemName());
        map.put(er.a.StackTrace.getKey(), z.a(failure.getError()));
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
