package com.disney.wdpro.ma.orion.compose.ui.experiences.toggle.preview;

import com.disney.wdpro.ma.orion.compose.ui.experiences.toggle.OrionLightningLaneToggleComposableData;
import com.disney.wdpro.ma.orion.compose.ui.experiences.toggle.OrionLightningLaneToggleTextConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.experiences.toggle.preview.OrionLightningLaneToggleParameterProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/preview/OrionLightningLaneToggleParameterProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleComposableData;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionLightningLaneToggleParameterProvider implements a<OrionLightningLaneToggleComposableData> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<OrionLightningLaneToggleComposableData> values = SequencesKt.sequenceOf(new OrionLightningLaneToggleComposableData[]{new OrionLightningLaneToggleComposableData(false, new OrionLightningLaneToggleTextConfiguration("Genie+ Lightning Lane FPO", 0, null, 0, 0, 30, null), null, new Function1() { // from class: tz.a
        public final Object invoke(Object obj) {
            return OrionLightningLaneToggleParameterProvider.values$lambda$0(((Boolean) obj).booleanValue());
        }
    }, 4, null), new OrionLightningLaneToggleComposableData(true, new OrionLightningLaneToggleTextConfiguration("Genie+ Lightning Lane FPO", 0, null, 0, 0, 30, null), null, new Function1() { // from class: tz.b
        public final Object invoke(Object obj) {
            return OrionLightningLaneToggleParameterProvider.values$lambda$1(((Boolean) obj).booleanValue());
        }
    }, 4, null)});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit values$lambda$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit values$lambda$1(boolean z) {
        return Unit.INSTANCE;
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<OrionLightningLaneToggleComposableData> getValues() {
        return this.values;
    }
}
