package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.MediatorLiveData;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\b\u001a\u00020\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commons/livedata/TriggerableLiveData;", "T", "Landroidx/lifecycle/MediatorLiveData;", "nullable", "", "(Z)V", "getNullable", "()Z", "trigger", "", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class TriggerableLiveData<T> extends MediatorLiveData<T> {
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
