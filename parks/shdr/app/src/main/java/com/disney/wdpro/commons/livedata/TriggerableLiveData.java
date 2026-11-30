package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.MediatorLiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commons/livedata/TriggerableLiveData;", "T", "Landroidx/lifecycle/MediatorLiveData;", "nullable", "", "<init>", "(Z)V", "getNullable", "()Z", "trigger", "", "android-ref-commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TriggerableLiveData<T> extends MediatorLiveData {
    private final boolean nullable;

    public TriggerableLiveData() {
        this(false, 1, null);
    }

    public TriggerableLiveData(boolean z) {
        this.nullable = z;
    }

    public /* synthetic */ TriggerableLiveData(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    public final boolean getNullable() {
        return this.nullable;
    }

    public final void trigger() {
        if (getValue() != null || this.nullable) {
            setValue(getValue());
        }
    }
}
