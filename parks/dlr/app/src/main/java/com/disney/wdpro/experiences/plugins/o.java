package com.disney.wdpro.experiences.plugins;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/experiences/plugins/o;", "Lcom/disney/wdpro/experiences/plugins/j;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "value", "experiences-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class o extends j {
    public static final int $stable = 0;

    @NotNull
    public static final o INSTANCE = new o();

    private o() {
        super(null);
    }

    @Override // com.disney.wdpro.experiences.plugins.j
    @NotNull
    /* JADX INFO: renamed from: a */
    public String getValue() {
        return "AppOpen: Auth token Set";
    }

    public boolean equals(@Nullable Object other) {
        return this == other || (other instanceof o);
    }

    public int hashCode() {
        return 1651932362;
    }

    @NotNull
    public String toString() {
        return "OpenedWithoutAuthReady";
    }
}
