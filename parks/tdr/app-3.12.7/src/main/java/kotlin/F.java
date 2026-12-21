package kotlin;

import p314y0.e;

/* JADX INFO: compiled from: NavOptionsBuilder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@p144kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\t¨\u0006\u000f"}, d2 = {"LN1/F;", "", "<init>", "()V", "", "a", "Z", "()Z", "setInclusive", "(Z)V", "inclusive", "<set-?>", "b", "c", "saveState", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean inclusive;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean saveState;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getInclusive() {
        return this.inclusive;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getSaveState() {
        return this.saveState;
    }

    public final void c(boolean z10) {
        this.saveState = z10;
    }
}
