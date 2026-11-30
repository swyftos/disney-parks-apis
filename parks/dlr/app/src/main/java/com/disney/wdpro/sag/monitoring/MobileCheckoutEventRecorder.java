package com.disney.wdpro.sag.monitoring;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import gq.b;
import gq.c;
import hq.d;
import java.util.List;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "Lgq/b;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "scanAndGoFeatureToggles", "Lgq/c;", "secretConfigWrapper", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;Lgq/c;)V", "", "nrIdentifier$delegate", "Lkotlin/Lazy;", "getNrIdentifier", "()Ljava/lang/String;", "nrIdentifier", "", "blockList", "Ljava/util/List;", "getBlockList", "()Ljava/util/List;", "Lhq/d;", "eventName", "Lhq/d;", "getEventName", "()Lhq/d;", "identifier", "Ljava/lang/String;", "getIdentifier", "", "loggingEnabled", "Z", "getLoggingEnabled", "()Z", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MobileCheckoutEventRecorder extends b {
    public static final int $stable = 8;

    @NotNull
    private final List<String> blockList;

    @NotNull
    private final d eventName;

    @NotNull
    private final String identifier;
    private final boolean loggingEnabled;

    /* JADX INFO: renamed from: nrIdentifier$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy nrIdentifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MobileCheckoutEventRecorder(@NotNull o oVar, @NotNull ScanAndGoFeatureToggles scanAndGoFeatureToggles, @NotNull c cVar) {
        super(oVar, cVar);
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(scanAndGoFeatureToggles, "scanAndGoFeatureToggles");
        Intrinsics.checkNotNullParameter(cVar, "secretConfigWrapper");
        this.nrIdentifier = LazyKt.lazy(new Function0() { // from class: m60.a
            public final Object invoke() {
                return MobileCheckoutEventRecorder.nrIdentifier_delegate$lambda$0();
            }
        });
        this.blockList = scanAndGoFeatureToggles.getNewRelicLoggingBlockList();
        this.eventName = d.MobileCheckout;
        this.identifier = getNrIdentifier();
        this.loggingEnabled = scanAndGoFeatureToggles.isNewRelicLogEnabled();
    }

    private final String getNrIdentifier() {
        return (String) this.nrIdentifier.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String nrIdentifier_delegate$lambda$0() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public List<String> getBlockList() {
        return this.blockList;
    }

    @NotNull
    public d getEventName() {
        return this.eventName;
    }

    @NotNull
    public String getIdentifier() {
        return this.identifier;
    }

    public boolean getLoggingEnabled() {
        return this.loggingEnabled;
    }
}
