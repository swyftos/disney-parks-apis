package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SequenceDetector.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\tR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/util/SequenceDetector;", "", "<init>", "()V", "time", "", "Ljava/lang/Long;", "timeFinal", "enabled", "", "state", "", "step1", "", "step2", "step3", "isValid", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nSequenceDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SequenceDetector.kt\ncom/go/disney/disneycruise/util/SequenceDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
public final class SequenceDetector {
    private boolean enabled;
    private int state = 1;
    private Long time;
    private Long timeFinal;

    @Inject
    public SequenceDetector() {
    }

    public final void step1() {
        int i = this.state;
        if (i == 1 || i == 2) {
            this.time = Long.valueOf(new Date().getTime());
            this.state = 2;
            this.enabled = false;
            this.timeFinal = null;
            return;
        }
        if (i == 3) {
            this.state = 1;
            return;
        }
        if (i != 4) {
            return;
        }
        this.state = 1;
        this.enabled = true;
        Long l = this.time;
        if (l != null) {
            this.timeFinal = Long.valueOf(new Date().getTime() - l.longValue());
        }
    }

    public final void step2() {
        int i;
        if (this.state == 2) {
            i = 3;
        } else {
            this.enabled = false;
            this.timeFinal = null;
            i = 1;
        }
        this.state = i;
    }

    public final void step3() {
        int i;
        if (this.state == 3) {
            i = 4;
        } else {
            this.enabled = false;
            this.timeFinal = null;
            i = 1;
        }
        this.state = i;
    }

    public final boolean isValid() {
        Long l = this.timeFinal;
        return l != null && l.longValue() <= 5000 && this.enabled;
    }
}
