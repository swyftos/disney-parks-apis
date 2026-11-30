package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/State;", "Ljava/io/Serializable;", "initial", "", "processing", "nfcLostConnection", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInitial", "()Ljava/lang/String;", "getProcessing", "getNfcLostConnection", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class State implements Serializable {

    @Nullable
    private final String initial;

    @Nullable
    private final String nfcLostConnection;

    @Nullable
    private final String processing;

    public State() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public String getInitial() {
        return this.initial;
    }

    @Nullable
    public String getNfcLostConnection() {
        return this.nfcLostConnection;
    }

    @Nullable
    public String getProcessing() {
        return this.processing;
    }

    public State(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.initial = str;
        this.processing = str2;
        this.nfcLostConnection = str3;
    }

    public /* synthetic */ State(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
