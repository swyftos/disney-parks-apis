package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InterstitialStatesModel;", "Ljava/io/Serializable;", "unlinkedBand", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialStateModel;", "linkedBand", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialStateModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialStateModel;)V", "getUnlinkedBand", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialStateModel;", "getLinkedBand", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class InterstitialStatesModel implements Serializable {

    @Nullable
    private final InsterstitialStateModel linkedBand;

    @Nullable
    private final InsterstitialStateModel unlinkedBand;

    /* JADX WARN: Illegal instructions before constructor call */
    public InterstitialStatesModel() {
        InsterstitialStateModel insterstitialStateModel = null;
        this(insterstitialStateModel, insterstitialStateModel, 3, insterstitialStateModel);
    }

    @Nullable
    public InsterstitialStateModel getLinkedBand() {
        return this.linkedBand;
    }

    @Nullable
    public InsterstitialStateModel getUnlinkedBand() {
        return this.unlinkedBand;
    }

    public InterstitialStatesModel(@Nullable InsterstitialStateModel insterstitialStateModel, @Nullable InsterstitialStateModel insterstitialStateModel2) {
        this.unlinkedBand = insterstitialStateModel;
        this.linkedBand = insterstitialStateModel2;
    }

    public /* synthetic */ InterstitialStatesModel(InsterstitialStateModel insterstitialStateModel, InsterstitialStateModel insterstitialStateModel2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : insterstitialStateModel, (i & 2) != 0 ? null : insterstitialStateModel2);
    }
}
